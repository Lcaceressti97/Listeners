package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * RecycleSubscriberOperation This class implements the operation to be executed in the RecycleSubscriberTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class RecycleSubscriberOperation extends AbstractDriver{
	
	/** Attribute that determine msisdn. */
	private final String msisdn;
	
	/**
	 * Constructor for RecycleSubscriberOperation.
	 * @param msisdn
	 * 		Users phone number.
	 */
	public RecycleSubscriberOperation(String msisdn) {
		super();
		this.msisdn = msisdn;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final List<String> parameters = Arrays.asList(msisdn);
		final String endpoint = buildEnpoint(Attribute.RECYCLE_SUBSCRIBER.getType(), Attribute.RECYCLE_SUBSCRIBER.getAction(),
				Attribute.RECYCLE_SUBSCRIBER.getMethod(), parameters);
		final String response = super.post(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.RECYCLE_SUBSCRIBER, response);
	}

}
