/**
 * ParameterCache.java
 * Gateway
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.cache;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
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

import hn.com.tigo.josm.broker.business.Broker;
import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.configuration.dto.BrokerConfig;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.ParameterCacheRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.jdbc.entities.ProductParam;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Session Bean implementation class ParameterCache.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 25/02/2015 06:53:09 PM 2015
 */
@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class ParameterCache implements ParameterCacheRemote{
	
	/** This attribute will store an instance of log4j for Broker class. */
	private static final Logger LOGGER = Logger.getLogger(ParameterCache.class);
	
	/** Attribute that determine configurationJOSM. */
	private ConfigurationJosmRemote configurationJOSM;
	
	/** The service session. */
	@EJB
	private ServiceSession serviceSession;
	
	/** Attribute that determine _loadParameters. */
	private Map<String, CacheData<List<Parameter>>> _loadParameters;
	
	/**
	 * Instantiates a new parameter cache.
	 */
	public ParameterCache(){
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			configurationJOSM = locator.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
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
		_loadParameters = new Hashtable<String, CacheData<List<Parameter>>>();
	}
	
	
	/**
	 * Enrich and validate additional parameters of the OrderRequestDetail.
	 *
	 * @param orderRequestDetail the order request detail
	 * @throws BrokerException the broker exception
	 */
	public void enrichParameters(final OrderRequestDetail orderRequestDetail) throws BrokerException{
		
		final long productId = orderRequestDetail.getProductId();
		final EnumOrderType orderType = orderRequestDetail.getOrderType();

		final String key = createKey(productId, orderType);
		
		CacheData<List<Parameter>> cache;
		
		try{
			cache = _loadParameters.get(key);
			if (cache == null) {
				LOGGER.info("PARAMETERS CACHE IS NULL FOR PRODUCT "+productId+" "+orderType);
				cache = loadProductParam(productId, orderType, key);
								
			}else{
				final Calendar current = Calendar.getInstance();
				final Calendar expirationDateTime = cache.getExpirationDateTime();
				if (expirationDateTime.before(current)) {
					LOGGER.info("PARAMETERS CACHE EXPIRED FOR PRODUCT "+productId+" "+orderType);
					cache = loadProductParam(productId, orderType, key);
				}
				
			} 

		} catch (BrokerException e) {
			LOGGER.error(e);
   			throw e;
		}
		
		AdditionalParameters parametersOrder = orderRequestDetail.getAdditionalParameters();
		if(parametersOrder == null){
			parametersOrder = new AdditionalParameters();
			orderRequestDetail.setAdditionalParameters(parametersOrder);
		}
		
		final List<Parameter> parametersLoad = cache.getData();
		final Map<String, String> parametersMap = createParametersMap(parametersOrder.getParameter());
		
		for(final Parameter parameter : parametersLoad){
			
			if(parameter.isSetValue()){
				parametersOrder.getParameter().add(parameter);
			}else{
				final String value = parametersMap.get(parameter.getKey());
				if(value == null){
					throw new BrokerException(
							EnumValidateResponse.ADDITIONAL_PARAM_REQUIRED_ERROR.getCode(),
							MessageFormat.format(
									EnumValidateResponse.ADDITIONAL_PARAM_REQUIRED_ERROR.getMessage(),
									parameter.getKey(), productId));
				}
			}
		}
		
		
	}
	
	
	/**
	 * Creates the parameters map.
	 *
	 * @param parameters the parameters
	 * @return the map
	 */
	private Map<String, String> createParametersMap(final List<Parameter> parameters){
		final Map<String, String> map = new HashMap<String, String>(parameters.size());
		
		for(final Parameter param: parameters){
			map.put(param.getKey(), param.getValue());
		}
		return map;
		
	}
	
	
	/**
	 * Load product param.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 * @param lock the lock
	 * @return the cache data
	 * @throws BrokerException the broker exception
	 */
	public CacheData<List<Parameter>> loadProductParam(final long productId, final EnumOrderType orderType, final String key) throws BrokerException {
		
		final CacheData<List<Parameter>> cache = new CacheData<List<Parameter>>();
		SessionBase sessionBase = null;
		try {					
			sessionBase = serviceSession.getSessionBase(JOSMConstants.PARTITION_FILE);
			final ProductParam productParamSatetment = new ProductParam(sessionBase);

			final List<ProductParam> listParams = productParamSatetment.executeSelectStatement(ProductParam.SELECT_STATEMENT,
					productId, orderType.value());

			final List<Parameter> listProductParams = new ArrayList<Parameter>();
			Parameter param;
			for (ProductParam productParam : listParams) {
				LOGGER.info(productParam.getName() + " " + productParam.getValue());
				param = new Parameter();
				param.setKey(productParam.getName());
				if ("1".equals(productParam.getIsAdditional())) {
					param.setValue(null);
				} else {
					param.setValue(productParam.getValue());
				}

				listProductParams.add(param);
			}

			final Integer expirationTime = getExpirationTime();

			final Calendar current = Calendar.getInstance();
			current.add(Calendar.MILLISECOND, expirationTime);
			cache.setExpirationDateTime(current);
			cache.setData(listProductParams);
			_loadParameters.put(key, cache);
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
		try {
			
			final ResponseJOSM responseJOSM = configurationJOSM.getConfiguration(Broker.class.getName());
			final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
			return brokerConfig.getCacheParametersTime();
			
		}catch (JAXBException | IOException e) {
			
			LOGGER.info(e.getMessage(),e);
			throw new BrokerException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(),
				MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), Broker.class.getName()));
		}
		
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.Resetable#resetCache()
	 */
	@Override
	public void resetCache() {
		this.initCache();
	}

	/**
	 * Method responsible to reset parameter cache by product and order.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 */
	public void resetCacheByProductAndOrder(final long productId, final EnumOrderType orderType){
		final String key = createKey(productId, orderType);
		
		_loadParameters.remove(key);
	}
	
	@Override
	public Date getProducCacheExpiration(final long productId, final EnumOrderType orderType){
		final String key = createKey(productId, orderType);
		Date cacheExpiration = null;
		
		CacheData<List<Parameter>> cache = _loadParameters.get(key);
		
		if(cache != null){
			cacheExpiration = cache.getExpirationDateTime().getTime();
		}
		
		return cacheExpiration;
	}

	/**
	 * Method responsible to creates the key of cache.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 * @return the string
	 */
	private String createKey(final long productId, final EnumOrderType orderType) {
		final String keyFormat = "%s|%s";
		final String key = String.format(keyFormat, productId,orderType.value());
		return key;
	}
	
}
