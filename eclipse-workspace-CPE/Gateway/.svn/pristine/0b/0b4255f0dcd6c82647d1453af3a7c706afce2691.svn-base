package hn.com.tigo.josm.gateway.services.gateway.cache;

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

import hn.com.tigo.josm.common.broker.compiler.task.BrokerConstants;
import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.configuration.dto.BrokerConfig;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.MessageCacheRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.jdbc.entities.MessageBundle;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class MessageCache implements MessageCacheRemote{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MessageCache.class);
	
	/** The Constant GET_CONFIGURATION_MESSAGE. */
	private static final String GET_CONFIGURATION_MESSAGE = "getCache Message ";

	/** Attribute that determine configurationJOSM. */	
	private ConfigurationJosmRemote _configurationJOSM;

	/** The service session. */
	@EJB
	private ServiceSession _serviceSession;
	
	/** Attribute that determine _bpmCompiler. */
	private Map<String, CacheData<MessageBundle>> _message;
	
	/**
	 * Attribute that determine the last time configuration date was loaded.
	 */
	private Date _configDate;
	
	/** Attribute that determine the configuration cache timeout configuration. */
	private Long _configExpiration;
	
	/** Attribute that determine _expirationTime. */
	private Integer _expirationTime;
	
	public MessageCache() {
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
		_message = new Hashtable<String, CacheData<MessageBundle>>();
		_configDate = new Date();
		_configExpiration = 0L;
	}

	

	/**
	 * Gets the cache bpm.
	 *
	 * @param productFamilyId the product family id
	 * @param orderType the order type
	 * @return the cache bpm
	 * @throws BrokerException the broker exception
	 */
	public CacheData<MessageBundle>  getCacheMessage(final Long productId, final int errorCode) throws GatewayException {

		CacheData<MessageBundle> cache;
		final String keyMessage = createKey(productId, errorCode);
		
		
   		try{
   			
			LOGGER.info(GET_CONFIGURATION_MESSAGE + keyMessage);
			cache = _message.get(keyMessage);
			if (cache == null) {
				LOGGER.info(GET_CONFIGURATION_MESSAGE+ keyMessage + " Instance new cache");
				cache = loadMessage(productId, errorCode, keyMessage);
				
			}else{
				final Calendar current = Calendar.getInstance();
				final Calendar expirationDateTime = cache.getExpirationDateTime();
				if (expirationDateTime.before(current)) {
					LOGGER.info(GET_CONFIGURATION_MESSAGE + keyMessage + " [Expired] Instance new cache");
					cache = loadMessage(productId, errorCode, keyMessage);
					
				}
			}
   		}catch(GatewayException e){
   			LOGGER.error(e);
   			throw e;
   		}
   			
		return cache;
	}
	

	/**
	 * Load message.
	 * 
	 * @param productId the product id
	 * @param errorCode the error code
	 * @param lock the lock
	 * @return the cache data
	 * @throws GatewayException the gateway exception
	 */
	private CacheData<MessageBundle> loadMessage(final long productId, final int errorCode, final String keyMessage) throws GatewayException {
		
		final CacheData<MessageBundle> cache = new CacheData<MessageBundle>();
		SessionBase sessionBase = null;
		List<MessageBundle> lstMessage = null;
		
		try {			
		    	sessionBase = _serviceSession.getSessionBase(JOSMConstants.PARTITION_FILE);
			final MessageBundle productSatetment = new MessageBundle(sessionBase);
			lstMessage = productSatetment.executeSelectStatement(MessageBundle.SELECT_STATEMENT, productId, errorCode);

			MessageBundle message = null;
			if (!lstMessage.isEmpty()) {
				message = lstMessage.get(0);
			}

			final Integer expirationTime = getExpirationTime();
			final Calendar current = Calendar.getInstance();
			current.add(Calendar.MILLISECOND, expirationTime);
			cache.setExpirationDateTime(current);
			cache.setData(message);
			_message.put(keyMessage, cache);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw new GatewayException(e.getErrorCode(), e.getMessage(),e);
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
	private Integer getExpirationTime() throws GatewayException{
		final boolean expired = (new Date().getTime() - _configDate.getTime()) >= _configExpiration;
		if (expired || _expirationTime == null) {
			try {
				final ResponseJOSM responseJOSM = _configurationJOSM.getConfiguration(BrokerConstants.REQUEST_CONFIG);
				final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
				_expirationTime = brokerConfig.getCacheParametersTime();
			}catch (JAXBException | IOException e) {
				LOGGER.error(e);
				throw new GatewayException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(),
						MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), BrokerConstants.REQUEST_CONFIG), e);
			}
		}
		return _expirationTime;	
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.Resetable#resetCache()
	 */
	@Override
	public void resetCache() {
		this.initCache();
	}
	
	@Override
	public void resetCacheByProductAndError(final long productId, final int errorCode){
		final String keyMessage = createKey(productId, errorCode);
		
		_message.remove(keyMessage);
	}


	@Override
	public Date getMessageCacheExpiration(long productId, int errorCode) {
		final String keyMessage = createKey(productId, errorCode);
		Date cacheExpiration = null;
		CacheData<MessageBundle> cache = _message.get(keyMessage);
		
		if(cache != null){
			cacheExpiration = cache.getExpirationDateTime().getTime();
		}
		
		return cacheExpiration;
	}

	/**
	 * Method responsible to creates the key of cache map.
	 *
	 * @param productId the product id
	 * @param errorCode the error code
	 * @return the string
	 */
	private String createKey(final long productId, final int errorCode) {
		final String keyFormat = "%s|%s";
		final String keyMessage = String.format(keyFormat, productId,errorCode);
		return keyMessage;
	}

}
