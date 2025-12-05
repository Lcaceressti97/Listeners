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
 * RegisterLoanRecoveryOperation This class implements the operation to be executed in the RegisterLoanRecoveryTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class RegisterLoanRecoveryOperation extends AbstractDriver{
	
	/** Attribute that determine idLoan. */
	private final String idLoan;
	
	/** Attribute that determine charType. */
	private final String charType;
	
	/** Attribute that determine chargeAmount. */
	private final String chargeAmount;
	
	/** Attribute that determine family. */
	private final String family;
	
	/** Attribute that determine amount. */
	private final String amount;
	
	/** Attribute that determine msisdn. */
	private final String msisdn;
	
	/** Attribute that determine debt. */
	private final String debt;
	
	/** Attribute that determine idTrasaction. */
	private final String idTrasaction;
	
	/**
	 * Constructor for RegisterLoanRecoveryOperation.
	 *
	 * @param idLoan the id loan
	 * @param charType the char type
	 * @param chargeAmount the charge amount
	 * @param family the family
	 * @param amount the amount
	 * @param msisdn the msisdn
	 * @param debt the debt
	 * @param idTrasaction the id trasaction
	 */
	public RegisterLoanRecoveryOperation(String idLoan, String charType, String chargeAmount, String family,
			String amount, String msisdn, String debt, String idTrasaction) {
		super();
		this.idLoan = idLoan;
		this.charType = charType;
		this.chargeAmount = chargeAmount;
		this.family = family;
		this.amount = amount;
		this.msisdn = msisdn;
		this.debt = debt;
		this.idTrasaction  = idTrasaction == null || idTrasaction.isEmpty() ? "0" : idTrasaction;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final String reqIdLoan = Parameter.REQUEST_LOANID.getValue() + idLoan;
		final String reqMsisdn = Parameter.REQUEST_MSISDN.getValue() + msisdn;
		final String reqCharType = Parameter.REQUEST_CHARGETYPE.getValue() + charType;
		final String reqAmount = Parameter.REQUEST_AMOUNT.getValue() + amount;
		final String reqDebt = Parameter.REQUEST_TOTALDEBT.getValue() + debt;
		final String reqChargeAmount = Parameter.REQUEST_CHARGEAMOUNT.getValue() + chargeAmount;
		final String reqFamily = Parameter.REQUEST_FAMILYID.getValue() + family;
		final String reqIdTransaction = Parameter.REQUEST_TRANSACTIONID.getValue() + idTrasaction;
		final List<String> parameters = Arrays.asList(reqIdLoan,reqMsisdn,reqCharType,reqAmount,reqDebt,reqChargeAmount,reqFamily,reqIdTransaction);

		final String endpoint = buildEnpoint(Attribute.REGISTER_LOAN_RECOVERY.getType(), Attribute.REGISTER_LOAN_RECOVERY.getAction(),
				Attribute.REGISTER_LOAN_RECOVERY.getMethod(), parameters);
		
		final String response = super.post(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.REGISTER_LOAN_RECOVERY, response);
	}
	
}
