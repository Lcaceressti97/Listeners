
/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * This class has the operations of number change, it has as parameters oldMisidn, newMsisdn.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 03:40:26 PM
 */
public class ChangeNumberOperation extends AbstractDriver{

	/** The MSISDN old. */
	private final String oldMsisdn;
	
	/** The MSISDN new. */
	private final String newMsisdn;
	
	/**
	 * Instantiates a new change number operation.
	 *
	 * @param msisdnOld the old MSISDN.
	 * @param msisdnNew the new MSISDN.
	 */
	public ChangeNumberOperation(final String msisdnOld, final String msisdnNew) {
		super();
		this.oldMsisdn = msisdnOld;
		this.newMsisdn = msisdnNew;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final List<String> parameters = Arrays.asList(oldMsisdn, newMsisdn);
		final String endpoint = buildEnpoint(Attribute.CHANGE_NUMBER.getType(), Attribute.CHANGE_NUMBER.getAction(),
				Attribute.CHANGE_NUMBER.getMethod(), parameters);
		final String response = super.post(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.CHANGE_NUMBER, response);
	}
	
}
