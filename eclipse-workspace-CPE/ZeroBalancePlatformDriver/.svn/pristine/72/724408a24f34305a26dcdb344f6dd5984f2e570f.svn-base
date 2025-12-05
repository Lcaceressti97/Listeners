package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * ChangeStatusOperation This class implements the operation to be executed in the ChangeStatusTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018
 */
public class ChangeStatusOperation extends AbstractDriver{
	
	/** The subscriber id. */
	private final String subscriberId;
	
	/** The MSISDN old. */
	private final String oldStatus;
	
	/** The MSISDN new. */
	private final String newStatus;

	/**
	 * Instantiates a new Change Status Operation.
	 *
	 * @param subscriberId the subscriber Id.
	 * @param oldStatus the old status.
	 * @param newStatus the new status.
	 */
	public ChangeStatusOperation(String subscriberId, String oldStatus, String newStatus) {
		super();
		this.subscriberId = subscriberId;
		this.oldStatus = oldStatus;
		this.newStatus = newStatus;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final List<String> parameters = Arrays.asList(subscriberId, oldStatus, newStatus);
		final String endpoint = buildEnpoint(Attribute.CHANGE_STATUS.getType(), Attribute.CHANGE_STATUS.getAction(),
				Attribute.CHANGE_STATUS.getMethod(), parameters);
		final String response = super.post(endpoint);

		return ResponseFactory.getTaskResponseType(Attribute.CHANGE_STATUS, response);
	}
	
}
