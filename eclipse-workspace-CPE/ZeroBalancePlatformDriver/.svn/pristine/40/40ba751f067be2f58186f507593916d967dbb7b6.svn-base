package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * GetTotalDebtOperation This class implements the operation to be executed in the GetTotalDebtTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 30/05/2018
 */
public class GetTotalDebtOperation extends AbstractDriver{
	
	/** Attribute that determine msisdn. */
	private final String msisdn;
	
	/**
	 * Constructor for GetTotalDebtOperation.
	 * @param msisdn
	 * 			Users phone number.
	 */
	public GetTotalDebtOperation(String msisdn) {
		super();
		this.msisdn = msisdn;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final List<String> parameters = Arrays.asList(msisdn);
		final String endpoint = buildEnpoint(Attribute.GET_TOTAL_DEBT.getType(), Attribute.GET_TOTAL_DEBT.getAction(),
				Attribute.GET_TOTAL_DEBT.getMethod(), parameters);
		final String response = super.get(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.GET_TOTAL_DEBT, response);
	}

}
