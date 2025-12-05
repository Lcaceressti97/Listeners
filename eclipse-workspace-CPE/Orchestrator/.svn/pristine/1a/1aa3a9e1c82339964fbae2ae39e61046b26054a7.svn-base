/**
 * DebuggerManager.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger.manager;

import hn.com.tigo.josm.orchestrator.debugger.MonitoringDebugger;
import hn.com.tigo.josm.orchestrator.dto.EnumStateDebug;

import java.lang.management.ManagementFactory;

import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;

import org.apache.log4j.Logger;

/**
 * DebuggerManager, session bean that implements the oprations of the DebuggerManagerMXBean.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 5/06/2015 9:28:25
 */
public class DebuggerManager implements DebuggerManagerMXBean {
	
	/**
	 * This attribute will store an instance of log4j for MonitoringDebugger
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(MonitoringDebugger.class);

	/** Attribute that determine monitoringDebugger. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();
	
	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;

	/** Contains the objectName for jmx. */
	private ObjectName _objectName;
	
	/** Attribute that determine the debugger manager instance. */
	private static DebuggerManager debuggerManager;
	
	/**
	 * Instantiates a new debugger manager.
	 */
	private DebuggerManager() {
		
	}
	
	/**
	 * Gets the single instance of MonitoringDebugger.
	 *
	 * @return single instance of MonitoringDebugger
	 */
	public static synchronized DebuggerManager getInstance() {

		if (debuggerManager == null) {
			debuggerManager = new DebuggerManager();
		}

		return debuggerManager;
	}
	
	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	public void registerInJMX() {

		try {
			_objectName = new ObjectName("hn.com.tigo.josm.debugger:type=" + this.getClass().getName());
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
	public void unregisterFromJMX() {

		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}

	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.debugger.manager.DebuggerManagerMXBean#on()
	 */
	@Override
	public String on() {

		String message = EnumStateDebug.DEBUGGER_ALREADY_ON.value();

		if (!monitoringDebugger.isRegistered()) {
			monitoringDebugger.registerInJMX();
			message = EnumStateDebug.SUCCESSFUL_ACTION.value();
		}

		return message;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.debugger.manager.DebuggerManagerMXBean#off()
	 */
	@Override
	public String off() {

		String message = EnumStateDebug.DEBUGGER_ALREADY_OFF.value();

		if (monitoringDebugger.isRegistered()) {
			monitoringDebugger.unregisterFromJMX();
			message = EnumStateDebug.SUCCESSFUL_ACTION.value();
		}

		return message;
	}

}
