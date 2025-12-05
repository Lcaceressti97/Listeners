/**
 * State.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.exceptions.OrchestratorException;

/**
 * State.
 *	
 * Interface that allow to define the states actions.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 12/03/2015 9:58:11
 */
public interface State {

	/**
	 * Method that allow execute the action of the state.
	 *
	 * @return true, if necessary continue without executing the task.
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	boolean doAction() throws OrchestratorException;

}
