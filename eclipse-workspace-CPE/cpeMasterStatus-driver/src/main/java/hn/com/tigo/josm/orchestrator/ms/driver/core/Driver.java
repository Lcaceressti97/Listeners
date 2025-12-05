package hn.com.tigo.josm.orchestrator.ms.driver.core;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * Driver.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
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
	 * Execute.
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
