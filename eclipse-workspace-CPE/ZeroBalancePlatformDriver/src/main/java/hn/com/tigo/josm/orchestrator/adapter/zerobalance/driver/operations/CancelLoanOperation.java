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
 * This class has the cancellation operations of loans, ask as parameters msisdn, loanId, transactionId.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018 09:36:02 AM
 */
public class CancelLoanOperation extends AbstractDriver {

	/** The MSISDN of the subscriber. */
	private final String msisdn;

	/** The loan identifier. */
	private final String loanID;

	/** The transaction identifier. */
	private final String transactionID;

	/**
	 * Instantiates a new operation for cancellation's loan.
	 *
	 * @param msisdn            the MSISDN of the subscriber
	 * @param loanID            the loan identifier
	 * @param transactionID            the transaction identifier
	 */
	public CancelLoanOperation(final String msisdn, final String loanID, final String transactionID) {
		super();
		this.msisdn = msisdn;
		this.loanID = loanID;
		this.transactionID = transactionID == null || transactionID.isEmpty() ? "0" : transactionID;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final List<String> parameters = Arrays.asList(msisdn, loanID, transactionID);
		final String endpoint = buildEnpoint(Attribute.CANCEL_LOAN.getType(), Attribute.CANCEL_LOAN.getAction(),
				Attribute.CANCEL_LOAN.getMethod(), parameters);

		final String response = super.delete(endpoint);

		return ResponseFactory.getTaskResponseType(Attribute.CANCEL_LOAN, response);
	}

}
