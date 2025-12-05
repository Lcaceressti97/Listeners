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
import hn.com.tigo.josm.common.interfaces.PolicyCacheRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.jdbc.entities.PluginData;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class PolicyCache implements PolicyCacheRemote {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MessageCache.class);

	/** The Constant GET_CONFIGURATION_MESSAGE. */
	private static final String GET_CONFIGURATION_MESSAGE = "getCache Policy ";

	/** Attribute that determine configurationJOSM. */
	private ConfigurationJosmRemote _configurationJOSM;

	/** The service session. */
	@EJB
	private ServiceSession _serviceSession;

	/** Attribute that determine _bpmCompiler. */
	private Map<String, CacheData<List<PluginData>>> _policy;

	/**
	 * Attribute that determine the last time configuration date was loaded.
	 */
	private Date _configDate;

	/** Attribute that determine the configuration cache timeout configuration. */
	private Long _configExpiration;

	/** Attribute that determine _expirationTime. */
	private Integer _expirationTime;

	/**
	 * Inits the cache.
	 */
	@PostConstruct
	public void initCache() {
		_policy = new Hashtable<String, CacheData<List<PluginData>>>();
		_configDate = new Date();
		_configExpiration = 0L;
	}

	public PolicyCache() {
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			_configurationJOSM = locator.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the cache bpm.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param orderType
	 *            the order type
	 * @return the cache bpm
	 * @throws BrokerException
	 *             the broker exception
	 */
	public CacheData<List<PluginData>> getCachePolicies(final long productId, final EnumOrderType orderType)
			throws GatewayException {

		CacheData<List<PluginData>> cache;
		final String keyMessage = createKey(productId, orderType);

		try {

			LOGGER.info(GET_CONFIGURATION_MESSAGE + keyMessage);
			cache = _policy.get(keyMessage);
			if (cache == null) {
				LOGGER.info(GET_CONFIGURATION_MESSAGE + keyMessage + " Instance new cache");
				cache = loadPolicies(productId, orderType, keyMessage);
			} else {
				final Calendar current = Calendar.getInstance();
				final Calendar expirationDateTime = cache.getExpirationDateTime();
				if (expirationDateTime.before(current)) {
					LOGGER.info(GET_CONFIGURATION_MESSAGE + keyMessage + " [Expired] Instance new cache");
					cache = loadPolicies(productId, orderType, keyMessage);
				}
			}
		} catch (GatewayException e) {
			LOGGER.error(e);
			throw e;

		}

		return cache;
	}

	/**
	 * Load product param.
	 *
	 * @param productId
	 *            the product id
	 * @param orderType
	 *            the order type
	 * @return the cache data
	 * @throws BrokerException
	 *             the broker exception
	 */
	private CacheData<List<PluginData>> loadPolicies(final long productId, final EnumOrderType orderType,
			final String keyMessage) throws GatewayException {

		final CacheData<List<PluginData>> cache = new CacheData<List<PluginData>>();
		SessionBase sessionBase = null;
		try {
			sessionBase = _serviceSession.getSessionBase(JOSMConstants.PARTITION_FILE);
			final PluginData pluginData = new PluginData(sessionBase);
			final List<PluginData> listPluginDatas = pluginData.executeSelectStatement(PluginData.SELECT_STATEMENT,
					productId, orderType.value());

			final Integer expirationTime = getExpirationTime();

			final Calendar current = Calendar.getInstance();
			current.add(Calendar.MILLISECOND, expirationTime);
			cache.setExpirationDateTime(current);
			cache.setData(listPluginDatas);
			_policy.put(keyMessage, cache);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw new GatewayException(e.getErrorCode(), e.getMessage(), e);
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}

		return cache;
	}

	/**
	 * Gets the expiration time.
	 *
	 * @return the expiration time
	 * @throws BrokerException
	 *             the broker exception
	 */
	private Integer getExpirationTime() throws GatewayException {
		final boolean expired = (new Date().getTime() - _configDate.getTime()) >= _configExpiration;
		if (expired || _expirationTime == null) {
			try {
				final ResponseJOSM responseJOSM = _configurationJOSM.getConfiguration(BrokerConstants.REQUEST_CONFIG);
				final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
				_expirationTime = brokerConfig.getCacheParametersTime();
			} catch (JAXBException | IOException e) {
				LOGGER.error(e);
				throw new GatewayException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(), MessageFormat.format(
						EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), BrokerConstants.REQUEST_CONFIG), e);
			}
		}
		LOGGER.info("Expiration Time: " + String.valueOf(_expirationTime));
		return _expirationTime;
	}

	@Override
	public void resetCache() {
		this.initCache();
	}

	@Override
	public void resetCacheByProductAndOrder(final long productId, final EnumOrderType orderType) {
		final String keyMessage = createKey(productId, orderType);

		_policy.remove(keyMessage);
	}

	@Override
	public Date getPolicyCacheExpiration(long productId, EnumOrderType orderType) {
		final String keyMessage = createKey(productId, orderType);
		Date cacheExpiration = null;
		CacheData<List<PluginData>> cache = _policy.get(keyMessage);

		if (cache != null) {
			cacheExpiration = cache.getExpirationDateTime().getTime();
		}

		return cacheExpiration;
	}

	/**
	 * Method responsible creates the key.
	 *
	 * @param productId
	 *            the product id
	 * @param orderType
	 *            the order type
	 * @return the string
	 */
	private String createKey(final long productId, final EnumOrderType orderType) {
		final String keyFormat = "%s|%s";
		final String keyMessage = String.format(keyFormat, productId, orderType.value());
		return keyMessage;
	}

}
