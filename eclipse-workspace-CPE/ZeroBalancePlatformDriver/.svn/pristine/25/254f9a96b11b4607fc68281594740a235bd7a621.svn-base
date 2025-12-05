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
 * This class allows to cancel a loan recovery.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 01:55:18 PM
 */
public class CancelLoanRecoveryOperation extends AbstractDriver {
	
	/** The MSISDN of the subscriber. */
	private final String msisdn;
	
	/** The recovery identifier. */
	private final String recoveryID;
	
	/** The transaction identifier. */
	private final String transactionID;

	/**
	 * Instantiates a new operation for cancellation's loan recovery.
	 *
	 * @param msisdn the MSISDN
	 * @param recoveryID the recovery identifier
	 * @param transactionID the transaction identifier
	 */
	public CancelLoanRecoveryOperation(final String msisdn, final String recoveryID, final String transactionID) {
		super();
		this.msisdn = msisdn;
		this.recoveryID = recoveryID;
		this.transactionID = transactionID == null || transactionID.isEmpty() ? "0" : transactionID;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		
		final List<String> parameters = Arrays.asList(msisdn, recoveryID, transactionID);
		final String endpoint = buildEnpoint(Attribute.CANCEL_LOAN_RECOVERY.getType(), Attribute.CANCEL_LOAN_RECOVERY.getAction(),
				Attribute.CANCEL_LOAN_RECOVERY.getMethod(), parameters);
		
		final String response = super.delete(endpoint);

		return ResponseFactory.getTaskResponseType(Attribute.CANCEL_LOAN_RECOVERY, response);
	}

}
