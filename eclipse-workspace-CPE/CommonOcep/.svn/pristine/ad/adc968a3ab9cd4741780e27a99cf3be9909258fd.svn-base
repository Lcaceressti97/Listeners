package hn.com.tigo.ne.common.utils;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.configuration.As400QueueConfiguration;
import hn.com.tigo.ne.as400.configuration.ConfigurationUtil;
import hn.com.tigo.ne.as400.configuration.EndpointRest;
import hn.com.tigo.ne.as400.configuration.ExclusionEvents;
import hn.com.tigo.ne.as400.configuration.RetriesConfiguration;
import hn.com.tigo.ne.as400.configuration.StatusChangeConfiguration;
import hn.com.tigo.ne.as400.configuration.AgentsOcepConfiguration;
import hn.com.tigo.ne.as400.configuration.SuperRecargaCPEConfiguration;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;

/**
 * ConfigurationService.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/03/2018 04:20:01 PM 2018
 */
public final class ConfigurationService {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ConfigurationService.class);

	/**
	 * Instantiates a new configuration service.
	 */
	private ConfigurationService() {
	}

	/**
	 * Gets the file from the server and sends the byte array.
	 *
	 * @param path
	 *            the path
	 * @return the byte array from system
	 */
	public static byte[] getFileFromSystem(final String path) {
		final ByteArrayOutputStream out = new ByteArrayOutputStream();
		final byte[] buffer = new byte[1024];

		try (final FileInputStream stream = new FileInputStream(path)) {

			int index = 0;
			while ((index = stream.read(buffer)) != -1) {
				out.write(buffer, 0, index);
			}

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}

		return out.toByteArray();
	}

	/**
	 * Load.
	 *
	 * @param resource
	 *            the resource
	 * @return the properties
	 */
	public static Properties load(final String resource) {

		final Properties prop = new Properties();
		try (final FileInputStream fileInputStream = new FileInputStream(resource)) {
			prop.load(fileInputStream);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}

		return prop;
	}

	/**
	 * Gets the as 400 agent configuration.
	 *
	 * @return the as 400 agent configuration
	 */
	public static As400AgentConfiguration getAs400AgentConfiguration() {
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/NE_AS400_Consumer/NE_AS400_Consumer.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, As400AgentConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the provisioning agent configuration.
	 *
	 * @return the provisioning agent configuration
	 */
	public static As400AgentConfiguration getProvisioningAgentConfiguration() {
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/NE_AS400_Consumer/NE_Provisioning_Consumer.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, As400AgentConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the AS 400 config.
	 *
	 * @return the AS 400 config
	 */
	public static AS400Config getAS400Config() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/NE_AS400/NE_AS400.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, AS400Config.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the configuration.
	 *
	 * @return the configuration
	 */
	public static ConfigurationUtil getConfiguration() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/ConfigurationRedis.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, ConfigurationUtil.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the event.
	 *
	 * @return the event
	 */
	public static ExclusionEvents getEvent() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/ExclusionEvents.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, ExclusionEvents.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the as 400 queue configuration.
	 *
	 * @return the as 400 queue configuration
	 */
	public static As400QueueConfiguration getAs400QueueConfiguration() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/AS400/As400QueueConfiguration.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, As400QueueConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}
	
	/**
	 * Gets the endpoint.
	 *
	 * @return the endpoint
	 */
	public static EndpointRest getEndpoint() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/EndpointRest.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, EndpointRest.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}
	
	
	
	/**
	 * Gets the agents ocep configuration.
	 *
	 * @return the agents ocep configuration
	 */
	public static AgentsOcepConfiguration getAgentsOcepConfiguration() {
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/AgentsOcepConfiguration/AgentsOcepConfiguration.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, AgentsOcepConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the retries configuration.
	 *
	 * @return the retries configuration
	 */
	public static RetriesConfiguration getRetriesConfiguration() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/RetriesConfiguration/RetriesConfiguration.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, RetriesConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Gets the generic queue configuration.
	 *
	 * @return the generic queue configuration
	 */
	public static GenericQueueConfiguration getGenericQueueConfiguration() {
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/RetriesConfiguration/GenericQueueConfiguration.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, GenericQueueConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}
	
	/**
	 * Gets the super recarga CPE configuration.
	 *
	 * @return the super recarga CPE configuration
	 */
	public static SuperRecargaCPEConfiguration getSuperRecargaCPEConfiguration() {
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/SuperRecargaCPE/SuperRecargaCPE.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, SuperRecargaCPEConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}
	
	public static StatusChangeConfiguration getStatusChangeConfiguration() {
		final byte[] result = ConfigurationService
				.getFileFromSystem("./properties/AgentStatusChange/AgentStatusChange.json");

		try {
			final String s = new String(result, StandardCharsets.UTF_8);
			return ObjectFactoryCache.getInstance().getMapper().readValue(s, StatusChangeConfiguration.class);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new IllegalArgumentException(e);
		}
	}
}
