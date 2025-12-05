/**
 * Paused.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.exceptions.OrchestratorException;

/**
 * Paused.
 * 
 * Class that defines the state of pause of the bpm.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 12/03/2015 10:04:32
 */
public class Paused implements State {
	
	/** Attribute that determine the {@link MonitoringDebugger} instance. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();
	
	/**
	 * Instantiates a new paused.
	 */
	public Paused(){
		
	}
	
	/* (non-Javadoc)
	 * @see hn.com.josm.tigo.orchestrator.debugger.State#doAction(hn.com.tigo.josm.common.broker.compiler.task.AbstractElement)
	 */
	@Override
	public boolean doAction() throws OrchestratorException {
		monitoringDebugger.suspend();
		return Boolean.FALSE;
	}

}
