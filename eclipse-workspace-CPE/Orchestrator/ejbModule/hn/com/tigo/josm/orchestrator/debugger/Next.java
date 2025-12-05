/**
 * Next.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.exceptions.OrchestratorException;

/**
 * Next.
 * 
 * Class that defines the state next task in the debugger of the bpm
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 12/03/2015 10:04:51
 */
public class Next implements State {
	
	/** Attribute that determine the {@link MonitoringDebugger} instance. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();
	
	/**
	 * Instantiates a new next.
	 */
	public Next(){
		
	}

	/* (non-Javadoc)
	 * @see hn.com.josm.tigo.orchestrator.debugger.State#doAction(hn.com.tigo.josm.common.broker.compiler.task.AbstractElement)
	 */
	@Override
	public boolean doAction() throws OrchestratorException {

		final StateContext stateContext = new StateContext(new Running());

		monitoringDebugger.getDebuggingThread().internalExecute(false);
		monitoringDebugger.getDebuggingThread().setStateContext(stateContext);
		monitoringDebugger.getExecutionContextStack().push(monitoringDebugger.getVariableContext());
		monitoringDebugger.suspend();

		return Boolean.FALSE;
	}

}
