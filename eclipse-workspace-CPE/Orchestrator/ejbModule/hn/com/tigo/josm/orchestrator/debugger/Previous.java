/**
 * Previous.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.exceptions.BPMNExecutionException;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.orchestrator.Engine;

import org.apache.log4j.Logger;

/**
 * Previous.
 * 
 * Class that defines the state previous task in the debugger of the bpm.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 12/03/2015 10:05:10
 */
public class Previous implements State {
	
	/**
	 * This attribute will store an instance of log4j for MonitoringDebugger
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(MonitoringDebugger.class);
	
	/** Attribute that determine the {@link MonitoringDebugger} instance. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();  

	/**
	 * Instantiates a new previous.
	 */
	public Previous(){
		
	}
	
	/* (non-Javadoc)
	 * @see hn.com.josm.tigo.orchestrator.debugger.State#doAction(hn.com.tigo.josm.common.broker.compiler.task.AbstractElement)
	 */
	@Override
	public boolean doAction() throws OrchestratorException {

		boolean stateAction = Boolean.FALSE;
		
		final StateContext stateContext = new StateContext(new Paused());
		final AbstractElement element = monitoringDebugger.getDebuggingThread().getStack().popElement();
		
		if (element != null) {

			try {
				final AbstractElement elementCloned = element.clone();
				final Engine engineCloned = monitoringDebugger.getDebuggingThread().clone();
				engineCloned.executeCompensationCurrentElement(elementCloned);
				monitoringDebugger.getExecutionContextStack().pop();
				monitoringDebugger.getDebuggingThread().setElement(element);
				monitoringDebugger.getDebuggingThread().setStateContext(stateContext);
				stateAction = Boolean.TRUE;
			} catch (BPMNExecutionException e) {
				throw new OrchestratorException(e.getErrorCode(),
						"Failed to compensate during the go back step in the debugging ",e);
			} catch (CloneNotSupportedException e1) {
				LOGGER.error("Failed to clone the element in previous operation");
			}

		}

		return stateAction;
	}

}
