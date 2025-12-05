/**
 * Running.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;

/**
 * Running.
 * 
 * Class that defines the state of running of the bpm.
 *
 * @author Harold Castillo
 * @version 1.0 
 * @since 12/03/2015 10:03:29
 */
public class Running implements State{
	
	/** Attribute that determine the {@link MonitoringDebugger} instance. */
	private MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();

	/**
	 * Instantiates a new running.
	 */
	public Running(){
		
	}
	/* (non-Javadoc)
	 * @see hn.com.josm.tigo.orchestrator.debugger.State#doAction(hn.com.tigo.josm.common.broker.compiler.task.AbstractElement)
	 */
	@Override
	public boolean doAction() throws OrchestratorException {

		final AbstractElement element = monitoringDebugger.getDebuggingThread().getElement();
		
		if (monitoringDebugger.getBreakPointList().contains(element.getName())) {
			monitoringDebugger.getExecutionContextStack().push(monitoringDebugger.getVariableContext());
			monitoringDebugger.suspend();
		} else {
			monitoringDebugger.getDebuggingThread().internalExecute(false);
			monitoringDebugger.getExecutionContextStack().push(monitoringDebugger.getVariableContext());
		}

		return Boolean.FALSE;
	}

}
