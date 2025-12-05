package hn.com.tigo.josm.broker.common;

import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;

/**
 * A factory for creating AbstractTask objects.
 */
public abstract class AbstractTaskFactory {

	/**
	 * Gets the service task JNDI.
	 *
	 * @param taskName
	 *            the task name
	 * @return the service task JNDI
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public abstract String getServiceTaskJNDI(String taskName) throws BPMNCompilerException;

}
