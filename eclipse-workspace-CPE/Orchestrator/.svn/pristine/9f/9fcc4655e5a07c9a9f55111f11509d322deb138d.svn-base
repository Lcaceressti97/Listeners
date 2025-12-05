/**
 * ManagedDebuggerJMX.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger.manager;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.LocalBean;
import javax.ejb.Singleton;
import javax.ejb.Startup;

/**
 * DebuggerManagerStarted.
 * 
 * Class that allow to stat the jmx of the debugger manager.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 13/03/2015 11:18:09
 */
@Singleton
@LocalBean
@Startup
public class DebuggerManagerStarted {

	/** Attribute that determine monitoringDebugger. */
	private DebuggerManager debuggerManager = DebuggerManager.getInstance();

	/**
	 * Instantiates a new managed debugger jmx.
	 */
	public DebuggerManagerStarted() {

	}

	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	@PostConstruct
	private void registerInJMX() {
		debuggerManager.registerInJMX();
	}

	/**
	 * Unregister of MBean Server when monitoring ends.
	 */
	@PreDestroy
	public void unregisterFromJMX() {
		debuggerManager.unregisterFromJMX();
	}

}
