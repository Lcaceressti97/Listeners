package hn.com.tigo.josm.broker.cache;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.ejb.ConcurrencyManagement;
import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Singleton;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.broker.business.TaskFactory;
import hn.com.tigo.josm.common.broker.compiler.task.BrokerConstants;
import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.configuration.dto.BrokerConfig;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.ProductCacheRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.jdbc.entities.Product;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Singleton class used to store the information of the products.
 * @author Saul Villasenor
 * @version 1.0
 * @since 10/25/2016 1:50:08 PM
 */
@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class ProductCache implements ProductCacheRemote {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ProductCache.class);
	
	/** The Constant GET_CONFIGURATION_MESSAGE. */
	private static final String GET_CONFIGURATION_MESSAGE = "getCache Product ";
	
	/** The constant that defines the PRODUCT_STATE_FALSE. */
	private static final String PRODUCT_STATE_FALSE = "The product is invalid: ";
	
	/** The constant that defines the PRODUCT STATE OK. */
	private static final String PRODUCT_STATE_OK = "The product is valid: ";

	/** Attribute that determine configurationJOSM. */	
	private ConfigurationJosmRemote _configurationJOSM;

	/** The service session. */
	@EJB
	private ServiceSession _serviceSession;
	
	/** Attribute that determine _taskFactory. */
	@EJB
	private TaskFactory _taskFactory;

	/** Attribute that determine _bpmCompiler. */
	private Map<String, CacheData<Product>> _product;
	
	/**
	 * Attribute that determine the last time configuration date was loaded.
	 */
	private Date _configDate;
	
    /** Attribute that determine the configuration cache timeout configuration. */
	private Long _configExpiration;
	
	/** Attribute that determine _expirationTime. */
	private Integer _expirationTime;
	
	public ProductCache() {
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			_configurationJOSM = locator.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}
	
	/**
	 * Inits the cache.
	 */
	@PostConstruct
	public void initCache() {		
		_product = new Hashtable<String, CacheData<Product>>();
		_configDate = new Date();
		_configExpiration = 0L;
	}

	

	/**
	 * Gets the cache bpm.
	 *
	 * @param productId the product id
	 * @param orderIndex the index of the order
	 * @return the cache bpm
	 * @throws BrokerException the broker exception
	 */
	public CacheData<Product> getCacheProduct(final Long productId, final EnumOrderType orderType, final int orderIndex) throws BrokerException {

		CacheData<Product> cache;
		final String keyProduct = productId + "|" + orderType;
		
   		try{
   			
			LOGGER.info(GET_CONFIGURATION_MESSAGE + keyProduct);
			cache = _product.get(keyProduct);
			if (cache == null) {
				LOGGER.info(GET_CONFIGURATION_MESSAGE+ keyProduct + " Instance new cache");
				cache = loadProduct(productId, orderType, orderIndex);	
				return cache;
			}
			
			if (cache.getData().isProductState()) {

				final Calendar current = Calendar.getInstance();
				final Calendar expirationDateTime = cache.getExpirationDateTime();
				if (expirationDateTime.before(current)) {
					LOGGER.info(GET_CONFIGURATION_MESSAGE + keyProduct	+ " [Expired] Instance new cache");
					cache = loadProduct(productId, orderType, orderIndex);
				}
			} else {
				LOGGER.error(PRODUCT_STATE_FALSE + keyProduct);
				throw new BrokerException(orderIndex, EnumValidateResponse.PRODUCT_INVALID.getCode(),
						String.format(EnumValidateResponse.PRODUCT_INVALID.getMessage(), productId, orderType), null);
			}
			
			
   		} catch(BrokerException e){
   			LOGGER.error(e.getMessage());
   			throw e;
   			
   		}
   		
		return cache;
	}

	
	/**
	 * Method responsible to Load product of database and store it in cache.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 * @param orderIndex the order index
	 * @return the cache data
	 * @throws BrokerException the broker exception
	 */
	private CacheData<Product> loadProduct(final Long productId, final EnumOrderType orderType, final int orderIndex) throws BrokerException {
				
		final CacheData<Product> cache = new CacheData<Product>();
		SessionBase sessionBase = null;
		try {
			sessionBase = _serviceSession.getSessionBase(JOSMConstants.PARTITION_FILE);
			final Product productSatetment = new Product(sessionBase);

			final List<Product> productist = productSatetment.executeSelectStatement(Product.SELECT_STATEMENT,productId);
			if (productist.isEmpty()) {
				final String errorMessage = String.format(EnumValidateResponse.PRODUCT_NOT_EXISTS.getMessage(), String.valueOf(productId));
				LOGGER.info(errorMessage);
				throw new BrokerException(orderIndex, EnumValidateResponse.PRODUCT_NOT_EXISTS.getCode(),errorMessage, null);
			}
			final Product product = productist.get(0);
			final Integer expirationTime = getExpirationTime();

			final Calendar current = Calendar.getInstance();
			current.add(Calendar.MILLISECOND, expirationTime);
			cache.setExpirationDateTime(current);
			cache.setData(product);
			_product.put(productId + "|" + orderType, cache);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw new BrokerException(e.getErrorCode(), e.getMessage(), e);
		} finally{
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(),e);
			}
		}

		return cache;
	}
	
	
	/**
	 * Gets the expiration time.
	 *
	 * @return the expiration time
	 * @throws BrokerException the broker exception
	 */
	private Integer getExpirationTime() throws BrokerException{
		final boolean expired = (new Date().getTime() - _configDate.getTime()) >= _configExpiration;
		if (expired || _expirationTime == null) {
			try {
				final ResponseJOSM responseJOSM = _configurationJOSM.getConfiguration(BrokerConstants.REQUEST_CONFIG);
				final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
				_expirationTime = brokerConfig.getCacheParametersTime();
			}catch (JAXBException | IOException e) {
				LOGGER.error(e);
				throw new BrokerException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(),
						MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), BrokerConstants.REQUEST_CONFIG), e);
			}
		}
		return _expirationTime;	
	}

	@Override
	public void resetCache() {
		this.initCache();
	}

	@Override
	public void resetProductCacheById(long productId, final EnumOrderType orderType) {
		_product.remove(productId + "|" + orderType);
	}

	@Override
	public Date getProductCacheExpiration(final long productId, final EnumOrderType orderType) {
		Date cacheExpiration = null;
		CacheData<Product> cache = _product.get(productId + "|" + orderType);
		
		if(cache != null){
			cacheExpiration = cache.getExpirationDateTime().getTime();
		}
		return cacheExpiration;
	}



	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.ProductCacheRemote#changeStatusProduct(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType, java.lang.Boolean)
	 */
	@Override
	public String changeStatusProduct(final Long productId, final EnumOrderType orderType, final Boolean enable) {
		final String cacheKey = productId + "|" + orderType;
		if (_product.containsKey(cacheKey)) {
			Product product = null;
			final CacheData<Product> cache = _product.get(cacheKey);

			if (cache != null) {
				product = cache.getData();
				product.setProductState(enable);
				final CacheData<Product> newCache = new CacheData<Product>();
				newCache.setExpirationDateTime(cache.getExpirationDateTime());
				newCache.setData(product);

				_product.remove(cacheKey);
				_product.put(cacheKey, newCache);
			}
			return PRODUCT_STATE_OK + cacheKey + " [new State: " + enable + "]";
		} else {
			return PRODUCT_STATE_FALSE + cacheKey;
		}

	}

}
