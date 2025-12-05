package hn.com.tigo.josm.gateway.services.cacheManager;

import java.lang.management.ManagementFactory;
import java.util.List;

import hn.com.tigo.josm.common.interfaces.ServiceLocatorCacheMXBean;
import hn.com.tigo.josm.common.locator.ServiceLocator;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;

import org.apache.log4j.Logger;

/**
 * The ServiceLocatorCache class is responsible to manage the cache reset operations.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 24/08/2016 04:04:15 PM
 */
@Singleton
@Startup
public class ServiceLocatorCache implements ServiceLocatorCacheMXBean{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GatewayCacheManager.class);
	
	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;
	
	/** Contains the objectName for jmx. */
	private ObjectName _objectName;
	
	/**
	 * Construct method that instantiates a new service locator cache.
	 */
	public ServiceLocatorCache(){
		
	}
	
	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	@PostConstruct
	public void registerInJMX() {
		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=ServiceLocatorCacheManager");
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			LOGGER.error("Failed to register the debugger bean in the JMX", e);
		}

	}

	/**
	 * Unregister of MBean Server when monitoring ends.
	 */
	@PreDestroy
	public void unregisterFromJMX() {
		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}

	}
	
	@Override
	public void resetCache() {
		final ServiceLocator serviceLocator = ServiceLocator.getInstance();
		serviceLocator.resetAllCache();
	}

	@Override
	public List<String> viewJNDICache() {
		final ServiceLocator serviceLocator = ServiceLocator.getInstance();
		final List<String> cacheList = serviceLocator.getJNDICacheList();
		return cacheList;
	}

	@Override
	public String resetCacheByJNDIName(final String jndiName) {
		if(jndiName == null || jndiName.equals("")){
			return "The input parameter is null";
		}
		
		final ServiceLocator serviceLocator = ServiceLocator.getInstance();
		final String response = serviceLocator.removeJNDICache(jndiName);	
		return response;
	}

}
