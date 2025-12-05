package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * GetPaidLoansChargesOperation This class implements the operation to be
 * executed in the GetPaidLoansChargesTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018
 */
public class GetPaidLoansChargesOperation extends AbstractDriver {

	/** Attribute that determine msisdn. */
	private final String msisdn;

	/**
	 * Constructor for GetPaidLoansChargesOperation.
	 * 
	 * @param msisdn
	 *            Users phone number.
	 */
	public GetPaidLoansChargesOperation(String msisdn) {
		super();
		this.msisdn = msisdn;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final List<String> parameters = Arrays.asList(msisdn);
		final String endpoint = buildEnpoint(Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getType(),
				Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getAction(),
				Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT.getMethod(), parameters);
		final String response = super.get(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.GET_PAID_LOAN_DETAILS_BY_CLIENT, response);
	}

}
