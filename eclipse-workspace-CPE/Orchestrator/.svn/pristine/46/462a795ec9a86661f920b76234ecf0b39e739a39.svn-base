/**
 * Resume.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.exceptions.OrchestratorException;

/**
 * Resume.
 * 
 * Class that defines the state state task in the debugger of the bpm.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 12/03/2015 15:49:33
 */
public class Resume implements State {
	
	/** Attribute that determine the {@link MonitoringDebugger} instance. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance(); 

	/**
	 * Instantiates a new resume.
	 */
	public Resume(){
		
	}
	/* (non-Javadoc)
	 * @see hn.com.josm.tigo.orchestrator.debugger.State#doAction()
	 */
	@Override
	public boolean doAction() throws OrchestratorException {
		
		final StateContext stateContext = new StateContext();
		stateContext.setState(new Running());
		
		monitoringDebugger.getDebuggingThread().internalExecute(false);
		monitoringDebugger.getDebuggingThread().setStateContext(stateContext);
		monitoringDebugger.getExecutionContextStack().push(monitoringDebugger.getVariableContext());
		
		return Boolean.FALSE;
	}

}
