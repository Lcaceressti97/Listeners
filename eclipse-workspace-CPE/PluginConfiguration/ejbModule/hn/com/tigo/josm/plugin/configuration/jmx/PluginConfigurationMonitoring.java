/**
 * PluginMonitoring.java
 * PluginConfiguration
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.plugin.configuration.jmx;

import static javax.ejb.LockType.READ;
import hn.com.tigo.josm.common.jmx.PluginConfigurationMonitoringRemote;
import hn.com.tigo.josm.plugin.configuration.util.PluginConfigurationCache;

import java.lang.management.ManagementFactory;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Lock;
import javax.ejb.LockType;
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
 * PluginMonitoring.
 * 
 * Class that implements the JMX plugin and contains the operations of the
 * interface.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 2/02/2015 11:19:57 AM
 */
@Singleton
@Lock(READ)
@Startup
public class PluginConfigurationMonitoring implements PluginConfigurationMonitoringMXBean,
		PluginConfigurationMonitoringRemote {

	/** This attribute will store an instance of log4j for PluginConfigurationMonitoring class. */
	private static final Logger LOGGER = Logger.getLogger(PluginConfigurationMonitoring.class);

	/** Attribute that determine pluginConfigurationCache. */
	private PluginConfigurationCache _pluginConfigurationCache = PluginConfigurationCache.getInstance();

	/** Contains the objectName . */
	private ObjectName _objectName;

	/** Constains a PlatformMBeanServer value. **/
	private MBeanServer _platformMBeanServer;

	/**
	 * Register in jmx. This postconstruct method initializes the plaform Mbean
	 * server and instantiating a gateway object into the mbean server
	 */
	@PostConstruct
	public void registerInJMX() {

		try {
			_objectName = new ObjectName("hn.com.tigo.josm.plugin.configuration:type="
					+ this.getClass().getName());
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			throw new IllegalStateException("Problem during registration of Monitoring into JMX ", e);
		}

	}

	/**
	 * Unregister from jmx. Unregister de MBean Server when monitoring ends
	 */
	@PreDestroy
	public void unregisterFromJMX() {

		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of Monitoring into JMX ", e);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.plugin.configuration.jmx.PluginMonitoringMXBean#removePolicy
	 * (hn.com.tigo.josm.plugin.configuration.dto.ConfigurationType)
	 */
	@Override
	@Lock(LockType.WRITE)
	public void removePolicy(final String configurationType) {

		if (_pluginConfigurationCache.getPluginConfigurationPolicyMap().containsKey(configurationType)) {
			_pluginConfigurationCache.getPluginConfigurationPolicyMap().remove(configurationType);
			LOGGER.info("Remove policy for configuration type ".concat(configurationType).concat(
					" successful"));
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.plugin.configuration.jmx.PluginMonitoringMXBean#
	 * resetPolicies()
	 */
	@Override
	@Lock(LockType.WRITE)
	public void resetPolicies() {
		_pluginConfigurationCache.reset();
		LOGGER.info("Remove policies successful");
	}

}
