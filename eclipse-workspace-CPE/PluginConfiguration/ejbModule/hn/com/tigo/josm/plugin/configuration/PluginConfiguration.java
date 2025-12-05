/**
 * PluginConfiguration.java
 * PluginConfiguration
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.plugin.configuration;

import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.exceptions.enumerators.GatewayPolicyErrorCode;
import hn.com.tigo.josm.common.interfaces.PluginConfigurationLocal;
import hn.com.tigo.josm.common.interfaces.PluginConfigurationRemote;
import hn.com.tigo.josm.common.util.GatewayRemoteConstant;
import hn.com.tigo.josm.plugin.configuration.dto.ConfigurationType;
import hn.com.tigo.josm.plugin.configuration.dto.PluginConfigurationResponse;
import hn.com.tigo.josm.plugin.configuration.dto.PluginConfigurationType;
import hn.com.tigo.josm.plugin.configuration.util.PluginConfigurationCache;
import hn.com.tigo.josm.plugin.configuration.util.ValidateMultipleSchema;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.ejb.Stateless;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.apache.log4j.Logger;

/**
 * PluginConfiguration.
 * 
 * This class, it allows to obtain the values of configuration of the different
 * plugin.
 *
 * @author Alexis Berrio - Harold Castillo
 * @version 1.0
 * @since 23/01/2015 12:01:16 PM 2015
 */
@Stateless
public class PluginConfiguration implements PluginConfigurationLocal, PluginConfigurationRemote {

	
	/** This attribute will store an instance of log4j for BrokerTest class. */
	private static final Logger LOGGER = Logger.getLogger(PluginConfiguration.class);
	
	/**
	 * Constant that determine the property key for the path of directory
	 * hierarchy in properties file.
	 */
	private static final String ROUTE = "route";

	/** Constants that determine the path of the properties file for JOSM. */
	private static final String PROPERTIES_PATH = "./properties/josm.properties";

	/**
	 * Attribute that encapsulates the properties of the JOSM project in a
	 * object {@link Properties} type.
	 */
	private static Properties _properties;

	/** Attribute that determine the cache for the encapsulation in memory. */
	private PluginConfigurationCache _pluginConfigurationCache;

	/**
	 * Attribute that determines the parent object of the scheme for the
	 * different configuration.
	 */
	private PluginConfigurationType _pluginConfigurationType;

	/**
	 * Attribute that determines the object that contains the method of
	 * validation of schemas for plugins.
	 */
	private ValidateMultipleSchema _validateMultipleSchema;

	/**
	 * Constructor that instantiates a new plugin configuration and and loading
	 * properties.
	 *
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	public PluginConfiguration() throws GatewayPolicyException {

		_pluginConfigurationCache = PluginConfigurationCache.getInstance();
		this.loadProperties();
		this.loadPluginConfigurationProperties(GatewayRemoteConstant.XML_PLUGIN_CONFIGURATION_PROPERTIES);
		
		_validateMultipleSchema = new ValidateMultipleSchema( _pluginConfigurationType.getPolicyXsdArray()
				.getXsdNameList());

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.interfaces.PluginConfigurationLocal#getConfiguration
	 * (java.lang.String, java.lang.String)
	 */
	@Override
	public ConfigurationType getConfiguration(final String xmlFile, final String instanceId)
			throws GatewayPolicyException {

		Map<String, ConfigurationType> policyInstanceMap = null;

		final Boolean containsInstance = _pluginConfigurationCache.getPluginConfigurationPolicyMap()
				.containsKey(xmlFile);

		// Search request policy into pluginConfigurationCache
		if (containsInstance && isValidateCacheExpirationTime()) {
			policyInstanceMap = _pluginConfigurationCache
					.getPluginConfigurationPolicyMap().get(xmlFile);
		}
		else {
			policyInstanceMap = new HashMap<String, ConfigurationType>();
			// Load policy object from XML policy file
			final PluginConfigurationResponse pluginConfigurationResponse = getPluginConfigurationResponse(xmlFile);
			for (JAXBElement<? extends ConfigurationType> conf : pluginConfigurationResponse
					.getConfiguration()) {
				policyInstanceMap.put(conf.getValue().getInstanceId(), conf.getValue());
			}
			_pluginConfigurationCache.getPluginConfigurationPolicyMap().put(xmlFile, policyInstanceMap);
		}

		if (!policyInstanceMap.containsKey(instanceId)) {
			
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML_POLICY.getError(),
					GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML_POLICY.getMessage().concat(xmlFile));
		}

		return policyInstanceMap.get(instanceId);

	}

	/**
	 * Checks if is valid the cache expiration time.
	 *
	 * @return true, is valid the cache expiration time
	 * @see {@link Boolean}
	 */
	private Boolean isValidateCacheExpirationTime() {
		final Calendar cacheExpirationTime = Calendar.getInstance();
		cacheExpirationTime.setTime(_pluginConfigurationCache.getDateInitCache());
		cacheExpirationTime.add(Calendar.MILLISECOND, Integer.valueOf(_pluginConfigurationType.getDelayCache()));

		
		LOGGER.info("Expiration Time : ".concat(String.valueOf(cacheExpirationTime.getTime())));
		LOGGER.info("Actual Time : ".concat(String.valueOf(Calendar.getInstance().getTime())));
		
		if (cacheExpirationTime.getTime().before(Calendar.getInstance().getTime())) {
			_pluginConfigurationCache.reset();

			return Boolean.FALSE;
		}

		return Boolean.TRUE;
	}

	/**
	 * Method responsible of mapping the file path for a configuration file
	 * given a package name.
	 * 
	 * @param request
	 *            the package name of the configuration to be retrieved.
	 * @return the path within the directory hierarchy for the desired
	 *         configuration.
	 */
	public String mapFilePath(final String request) {

		final String filePath = request.replace(".", File.separator);
		final StringBuilder sb = new StringBuilder();
		sb.append(filePath).append(".xml");

		return sb.toString();
	}

	/**
	 * Method that gets the plugin configuration response and validate the
	 * multiple schema.
	 *
	 * @return the plugin configuration response
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	private PluginConfigurationResponse getPluginConfigurationResponse(String xmlFile) throws GatewayPolicyException {

		PluginConfigurationResponse pluginConfigurationResponse = null;

		final String path = _properties.getProperty(ROUTE).concat(mapFilePath(xmlFile));
		final File file = new File(path);
		
		try {
			
			
			final JAXBContext jaxbContext = JAXBContext.newInstance(PluginConfigurationResponse.class);
			final Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			_validateMultipleSchema.validate(file);
			pluginConfigurationResponse = PluginConfigurationResponse.class.cast(jaxbUnmarshaller
					.unmarshal(file));
		} catch (JAXBException e) {
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_XML_FILE.getError(),
					String.format(GatewayPolicyErrorCode.GATW_POL_XML_FILE.getMessage(),file.getName())
					, e);
		}

		return pluginConfigurationResponse;

	}

	/**
	 * Method that allows to load the properties of the project of
	 * configurations of the plugin..
	 *
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	private void loadPluginConfigurationProperties(String xmlFile) throws GatewayPolicyException {

		final String path = _properties.getProperty(ROUTE).concat(mapFilePath(xmlFile));
		File file = new File(path);
		
		try {

			final JAXBContext jaxbContext = JAXBContext.newInstance(PluginConfigurationType.class);
			final Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			_pluginConfigurationType = PluginConfigurationType.class.cast(jaxbUnmarshaller.unmarshal(file));

		} catch (JAXBException e) {
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_XML_FILE.getError(),
					String.format(GatewayPolicyErrorCode.GATW_POL_XML_FILE.getMessage(),"")
					, e);
		}

	}

	/**
	 * Loads properties form the file system.
	 *
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	private void loadProperties() throws GatewayPolicyException {

		try {

			if (_properties == null) {
				final InputStream in = new FileInputStream(new File(PROPERTIES_PATH));
				_properties = new Properties();
				_properties.load(in);
			}

		} catch (IOException e) {
			
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_LOADING_PROPERTIES.getError(),
					String.format(GatewayPolicyErrorCode.GATW_POL_LOADING_PROPERTIES.getMessage(),PROPERTIES_PATH)
					, e);
		}

	}

}
