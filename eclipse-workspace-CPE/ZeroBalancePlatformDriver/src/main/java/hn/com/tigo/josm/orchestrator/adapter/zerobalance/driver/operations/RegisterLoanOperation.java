package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.Arrays;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * RegisterLoanOperation This class implements the operation to be executed in the RegisterLoanTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 30/05/2018
 */
public class RegisterLoanOperation extends AbstractDriver{
	
	/** Attribute that determine msisdn. */
	private final String msisdn;
	
	/** Attribute that determine product. */
	private final String product;
	
	/** Attribute that determine amount. */
	private final String amount;
	
	/** Attribute that determine commission. */
	private final String commission;
	
	/** Attribute that determine family. */
	private final String family;
	
	/** Attribute that determine idTrasaction. */
	private final String idTrasaction;
	
	/**
	 * Constructor for RegisterLoanOperation.
	 *
	 * @param msisdn the msisdn
	 * @param product the product
	 * @param amount the amount
	 * @param commission the commission
	 * @param family the family
	 * @param idTrasaction the id trasaction
	 */
	public RegisterLoanOperation(String msisdn, String product, String amount, String commission, String family,
			String idTrasaction) {
		super();
		this.msisdn = msisdn;
		this.product = product;
		this.amount = amount;
		this.commission = commission;
		this.family = family;
		this.idTrasaction = idTrasaction = idTrasaction == null || idTrasaction.isEmpty() ? "0" : idTrasaction;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final Double totalDebt = Double.parseDouble(amount) + Double.parseDouble(commission);
		final String reqMsisdn = Parameter.REQUEST_MSISDN.getValue() + msisdn;
		final String reqAmount = Parameter.REQUEST_AMOUNT.getValue() + amount;
		final String reqCommission = Parameter.REQUEST_COMISSION.getValue() + commission;
		final String reqTotalDebt = Parameter.REQUEST_TOTALDEBT.getValue() + totalDebt;
		final String reqTotalDue = Parameter.REQUEST_TOTALDUE.getValue() + totalDebt;
		final String reqProduct = Parameter.REQUEST_PRODUCTID.getValue() + product;
		final String reqFamily = Parameter.REQUEST_FAMILYID.getValue() + family;
		final String reqTransaction = Parameter.REQUEST_TRANSACTIONID.getValue() + idTrasaction;
		final List<String> parameters = Arrays.asList(reqMsisdn, reqAmount, reqCommission, reqTotalDebt,
				Parameter.REQUEST_STATUS.getValue(), reqTotalDue, reqProduct, reqFamily, reqTransaction);
		
		final String endpoint = buildEnpoint(Attribute.REGISTER_LOAN.getType(), Attribute.REGISTER_LOAN.getAction(),
				Attribute.REGISTER_LOAN.getMethod(), parameters);
	
		final String response = super.post(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.REGISTER_LOAN, response);
	}

}
