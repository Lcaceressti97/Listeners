package hn.com.tigo.josm.broker.common;

import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;

/**
 * A factory for creating MockTask objects.
 */
public class MockTaskFactory extends AbstractTaskFactory {

	/**
	 * Gets the service task JNDI.
	 *
	 * @param taskName
	 *            the task name
	 * @return the service task JNDI
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	@Override
	public String getServiceTaskJNDI(String taskName) throws BPMNCompilerException {
		return "java:global.MonitoringManagerEAR.MonitoringManager.MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
	}

}
