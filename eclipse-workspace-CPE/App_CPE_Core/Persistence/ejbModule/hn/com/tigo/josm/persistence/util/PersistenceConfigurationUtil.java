package hn.com.tigo.josm.persistence.util;

import hn.com.tigo.josm.common.configuration.dto.Configuration;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;

import java.io.IOException;
import java.util.Hashtable;

import javax.naming.Context;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;

/**
 * The PersistenceConfigurationUtil is a class responsible to get the configuration from XML File.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 6/04/2016 12:21:28 PM 2016
 */
public final class PersistenceConfigurationUtil {

	/**
	 * This attribute will store an instance of log4j for PersistenceConstants
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(PersistenceConstants.class);
	
	/**
	 * Attribute that determine a constant with the initial context parameters
	 * map.
	 */
	private static Hashtable<String, String> initialContextParameters;
	
	/**
	 * Instantiates a new persistence configuration util.
	 */
	private PersistenceConfigurationUtil(){
		
	}
	
	/**
	 * Gets the configuration.
	 *
	 * @return the configuration
	 */
	private static Configuration getConfiguration(){
		ResponseJOSM responseDTO = null;
		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			final ConfigurationJosmRemote configurationJosmRemote = serviceLocator
					.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
			final String request = PersistenceConstants.CONFIGURATION_PATH.concat(PersistenceConstants.CONFIGURATION_DEFAULT_FILE);
			responseDTO = configurationJosmRemote.getConfiguration(request);
		} catch (ServiceLocatorException | JAXBException | IOException e) {
			LOGGER.error("Failed to obtain the configurations of the persistence project", e);
			return null;
		}
		
		return  responseDTO.getConfigurations().getConfigurationType();
	}

	/**
	 * Gets the initial context.
	 *
	 * @return the initial context
	 */
	public static Hashtable<String, String> getInitialContext(){
		
		final Configuration configuration = getConfiguration();
		if(configuration != null){
			initialContextParameters = new Hashtable<String, String>();
			initialContextParameters.put(Context.INITIAL_CONTEXT_FACTORY, configuration.getInitialContextFactory());
			initialContextParameters.put(Context.PROVIDER_URL, configuration.getProviderUrl());
		}
		
		return initialContextParameters;
	}
}
