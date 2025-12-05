package hn.com.tigo.josm.orchestrator.ms.driver.core;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * This class instantiates a new driver object and executes driver operation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 5/06/2018 09:27:07 AM 2018
 */
public class Driver {

	/**
	 * Instantiates a new driver.
	 */
	public Driver() {
	}

	/**
	 * Execute driver operation.
	 *
	 * @param operation
	 *            the operation
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType execute(final AbstractDriver operation) throws AdapterException {
		return operation.execute();
	}
}
