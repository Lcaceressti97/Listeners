package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * Response. 
 * This class implements an interface to construct the responses for the driver operations.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018 
 */
public interface Response {
	
	/**
	 * Method that generates the response. This method is overrided in each kind of operation response class.
	 *
	 * @return TaskResponseType	
	 * 			The response.
	 */
	TaskResponseType generate() throws AdapterException;

}
