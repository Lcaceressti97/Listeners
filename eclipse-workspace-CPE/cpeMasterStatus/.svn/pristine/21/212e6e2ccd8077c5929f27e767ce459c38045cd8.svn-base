package hn.com.tigo.josm.orchestrator.adapter.ms.jmx;

import java.lang.management.ManagementFactory;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.LocalBean;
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

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;

/**
 * CpeMasterStatusManagerMXBean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 10/08/2018 09:44:28 AM 2018
 */
@Singleton
@Startup
@LocalBean
public class CpeMasterStatusManagerMXBean implements ICpeMasterStatusMXBean {
	
	/**
	 * This attribute will store an instance of log4j for MonitoringDebugger
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(CpeMasterStatusManagerMXBean.class);
	
	/**
	 * Attribute that determine platformMBeanServer.
	 */
	private MBeanServer _platformMBeanServer;

	/**
	 * Contains the objectName for jmx.
	 */
	private ObjectName _objectName;
	
	/**
	 * Register in JMX.
	 */
	@PostConstruct
	public void registerInJMX() {

		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=CpeMasterStatusManager");
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (InstanceAlreadyExistsException e) {
			unregisterFromJMX();
			registerInJMX();
		} catch (MalformedObjectNameException | MBeanRegistrationException | NotCompliantMBeanException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalStateException("Problem during registration of monitoring into JMX ", e);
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
			LOGGER.error(e.getMessage(), e);
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.ms.jmx.ICpeMasterStatusMXBean#resetCache()
	 */
	@Override
	public void resetCache() {
		try {
			ConnectionFactory.getConection();
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalStateException(e.getMessage(), e);
		}
	}

}
