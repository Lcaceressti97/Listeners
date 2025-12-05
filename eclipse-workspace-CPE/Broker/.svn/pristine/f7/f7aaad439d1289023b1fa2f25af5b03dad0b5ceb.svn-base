/**
 * BrokerCache.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.cache;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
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
import hn.com.tigo.josm.broker.compiler.BPMNCompiler;
import hn.com.tigo.josm.broker.compiler.ExecutionBlockGenerator;
import hn.com.tigo.josm.broker.compiler.FileBPMNProvider;
import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.BrokerConstants;
import hn.com.tigo.josm.common.configuration.dto.BrokerConfig;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.BrokerCacheRemote;
import hn.com.tigo.josm.common.interfaces.BrokerLocal;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.util.JOSMConstants;
import hn.com.tigo.josm.jdbc.entities.AdapterBpmFileVersion;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Session Bean implementation class BrokerCache. This Bean implement stores the
 * compilations of bpm's by product family
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 13/02/2015 03:15:37 PM 2015
 */
@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class BrokerCache implements BrokerCacheRemote {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(BrokerCache.class);

	/** The Constant GET_CONFIGURATION_MESSAGE. */
	private static final String GET_CONFIGURATION_MESSAGE = "getCache ";

	/** Attribute that determine configurationJOSM. */	
	private ConfigurationJosmRemote configurationJOSM;

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	/** Attribute that determine _taskFactory. */
	@EJB
	private TaskFactory _taskFactory;

	/** Attribute that determine _broker. */
	@EJB
	private BrokerLocal _broker;

	/** Attribute that determine _bpmCompiler. */
	private Map<String, CacheBpm> _bpmCompiler;

	/** Attribute that determine the last time configuration date was loaded. */
	private Date _configDate;

	/**
	 * Attribute that determine the configuration cache timeout configuration.
	 */
	private Long _configExpiration;

	/** Attribute that determine _expirationTime. */
	private Integer _expirationTime;
	
	/**
	 * Instantiates a new broker cache.
	 */
	public BrokerCache() {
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
		_bpmCompiler = new Hashtable<String, CacheBpm>();
		_configDate = new Date();
		_configExpiration = 0L;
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
	public CacheBpm getCacheBpm(final Long productFamilyId, final EnumOrderType orderType) throws BrokerException {

		CacheBpm cache;
		final String keyBpm = createKey(productFamilyId, orderType);

		try {

			LOGGER.info(GET_CONFIGURATION_MESSAGE + keyBpm);
			cache = _bpmCompiler.get(keyBpm);
			if (cache == null) {
				LOGGER.info(GET_CONFIGURATION_MESSAGE + keyBpm + " Instance new cache");
				cache = getActualBpmVersionProduct(productFamilyId, orderType, keyBpm);
			} else {
				final Calendar current = Calendar.getInstance();
				final Calendar expirationDateTime = cache.getExpirationDateTime();
				if (expirationDateTime.before(current)) {
					LOGGER.info(GET_CONFIGURATION_MESSAGE + keyBpm + " [Expired] Instance new cache");
					cache = getActualBpmVersionProduct(productFamilyId, orderType, keyBpm);
				}

			}

		} catch (BrokerException e) {
			LOGGER.error(e);
			throw e;

		}

		return cache;
	}

	/**
	 * Gets the actual bpm version product.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param orderType
	 *            the order type
	 * @param lock
	 *            the lock
	 * @return the actual bpm version product
	 * @throws BrokerException
	 *             the broker exception
	 */
	private CacheBpm getActualBpmVersionProduct(final Long productFamilyId, final EnumOrderType orderType, final String keyBpm) throws BrokerException {

		final CacheBpm cache = new CacheBpm();

		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionBase(JOSMConstants.PARTITION_FILE);
			final AdapterBpmFileVersion currentBPM = new AdapterBpmFileVersion(sessionBase);

			List<AdapterBpmFileVersion> currentBPMList = currentBPM.executeSelectStatement(AdapterBpmFileVersion.SELECT_STATEMENT, productFamilyId,
					orderType.value());
			if (currentBPMList.isEmpty()) {
				final String errorMessage = MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), "BPMN Family");
				LOGGER.error(errorMessage);
				throw new BrokerException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(), errorMessage);
			}

			AdapterBpmFileVersion adapterBpmFileVersion = currentBPMList.get(0);

			if (adapterBpmFileVersion.getCompiled() == null) {
				_broker.compileBpmn(productFamilyId, orderType.toString());
				currentBPMList = currentBPM.executeSelectStatement(AdapterBpmFileVersion.SELECT_STATEMENT, productFamilyId, orderType.value());
				adapterBpmFileVersion = currentBPMList.get(0);
			}

			final AbstractElement abstractElement = (AbstractElement) arrayBytesToObject(adapterBpmFileVersion.getCompiled());

			cache.setData(abstractElement);

			final Integer expirationTime = getExpirationTime();
			cache.setSourceXml(adapterBpmFileVersion.getValue());
			final Calendar current = Calendar.getInstance();
			current.add(Calendar.MILLISECOND, expirationTime);
			cache.setExpirationDateTime(current);
			_bpmCompiler.put(keyBpm, cache);

		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw new BrokerException(e.getMessage(), e);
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
	 * Method that compiles a bpmn and returns a Lexer.
	 * 
	 * @param xmlBpmInputStream
	 *            the input stream of a bpmn.
	 * @return BPMNLexer the lexer.
	 * @throws BPMNCompilerException
	 *             the compiler exception.
	 */
	public ExecutionBlockGenerator compileBpmn(InputStream xmlBpmInputStream) throws BPMNCompilerException {

		final FileBPMNProvider provider = new FileBPMNProvider();
		provider.setFile(xmlBpmInputStream);

		final BPMNCompiler compiler = new BPMNCompiler();
		return compiler.compile(provider, _taskFactory);
	}

	/**
	 * Gets the expiration time.
	 *
	 * @return the expiration time
	 * @throws BrokerException
	 *             the broker exception
	 */
	private Integer getExpirationTime() throws BrokerException {
		final boolean expired = (new Date().getTime() - _configDate.getTime()) >= _configExpiration;
		if (expired || _expirationTime == null) {
			try {
				final ResponseJOSM responseJOSM = configurationJOSM.getConfiguration(BrokerConstants.REQUEST_CONFIG);
				final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
				_expirationTime = brokerConfig.getCacheBpmTimeCompile();
				_configExpiration = responseJOSM.getConfigurations().getConfigExpiration();
			} catch (JAXBException | IOException e) {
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
	public void resetCacheByBpmn(final Long productFamilyId, final EnumOrderType orderType) {
		final String keyBpm = createKey(productFamilyId, orderType);

		_bpmCompiler.remove(keyBpm);
	}

	@Override
	public Date getCacheExpiration(final Long productFamilyId, final EnumOrderType orderType) {
		final String keyBpm = createKey(productFamilyId, orderType);
		Date cacheExpiration = null;
		final CacheBpm cache = _bpmCompiler.get(keyBpm);

		if (cache != null) {
			cacheExpiration = cache.getExpirationDateTime().getTime();
		}

		return cacheExpiration;
	}

	/**
	 * Method responsible to convert object to array bytes.
	 *
	 * @param object
	 *            the object
	 * @return the byte[]
	 * @throws BrokerException
	 *             the broker exception
	 */
	private Object arrayBytesToObject(final byte[] arrayBytes) throws BrokerException {
		ByteArrayInputStream inStream = null;
		ObjectInput objectIn = null;
		Object result = null;

		try {
			inStream = new ByteArrayInputStream(arrayBytes);
			objectIn = new ObjectInputStream(inStream);
			result = objectIn.readObject();

		} catch (IOException | ClassNotFoundException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BrokerException(EnumValidateResponse.UNHANDLED_ERROR.getCode(), e.getMessage(), e);
		} finally {
			try {
				if (inStream != null) {
					inStream.close();
				}
			} catch (IOException e) {
				LOGGER.warn("Could dont close ByteArrayInputStream" + e.getMessage());
			}

			try {
				if (objectIn != null) {
					objectIn.close();
				}
			} catch (IOException e) {
				LOGGER.warn("Could dont close ObjectInput" + e.getMessage());
			}
		}

		return result;

	}

	/**
	 * Method responsible to creates the key of cache.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param orderType
	 *            the order type
	 * @return the string
	 */
	private String createKey(final Long productFamilyId, final EnumOrderType orderType) {
		final String keyFormat = "%s|%s";
		final String keyBpm = String.format(keyFormat, productFamilyId, orderType.value());
		return keyBpm;
	}

}
