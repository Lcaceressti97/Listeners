package hn.com.tigo.josm.monitor.listener.cache;

import hn.com.tigo.josm.common.cache.JOSMMonitoringListenerCache;
import hn.com.tigo.josm.common.interfaces.MonitoringListenerCacheMXBean;

import java.lang.management.ManagementFactory;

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
 * The NotificationListenerCacheManager is a singleton that managements the
 * MBean component in JMX.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/11/2016 04:20:06 PM
 */
@Singleton
@Startup
public class NotificationListenerCacheManager implements MonitoringListenerCacheMXBean {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(NotificationListenerCacheManager.class);

	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;

	/** Contains the objectName for jmx. */
	private ObjectName _objectName;

	/**
	 * Construct method that instantiates a new notification listener cache
	 * manager.
	 */
	public NotificationListenerCacheManager() {

	}

	/**
	 * Method responsible to register the in the JMX.
	 */
	@PostConstruct
	public void registerInJMX() {
		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=MonitoringListenerCacheManager");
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.interfaces.MonitoringListenerCacheMXBean#
	 * resetCache()
	 */
	@Override
	public void resetCache() {
		JOSMMonitoringListenerCache.getInstance().reset();
	}

}
