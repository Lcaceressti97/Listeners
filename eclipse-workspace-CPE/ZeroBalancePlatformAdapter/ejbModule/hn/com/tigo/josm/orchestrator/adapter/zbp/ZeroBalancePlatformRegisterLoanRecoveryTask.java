package hn.com.tigo.josm.orchestrator.adapter.zbp;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.ZeroBalanceAdapter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.constants.Parameter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.RegisterLoanRecoveryOperation;

/**
 * The Class RegisterLoanRecoveryTask is used to execute the operation RegisterLoanRecoveryOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformRegisterLoanRecoveryTask")
public class ZeroBalancePlatformRegisterLoanRecoveryTask extends AbstractTask<RegisterLoanRecoveryOperation, ZeroBalanceDriver> implements Task{

	/** Attribute that determine adapter. */
	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new RegisterLoanRecoveryTask.
	 */
	public ZeroBalancePlatformRegisterLoanRecoveryTask() {
		super();
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<ZeroBalanceDriver> getSingletonAdapter() {
		return adapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected RegisterLoanRecoveryOperation createRequest(final TaskRequestType taskType) throws AdapterException {	

		final String idLoan = ZeroBalanceAdapter.getParameterValue(Parameter.ID_PRESTAMO.getValue(), taskType);
		validateParameter(Parameter.ID_PRESTAMO.getValue(), idLoan, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.ID_PRESTAMO.getValue(), idLoan);
	
		final String chartype = ZeroBalanceAdapter.getParameterValue(Parameter.CHARTYPE.getValue(), taskType);
		validateParameter(Parameter.CHARTYPE.getValue(), chartype, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(Parameter.CHARTYPE.getValue(), chartype);

		final String chargeAmount = ZeroBalanceAdapter.getParameterValue(Parameter.CHARGE_AMOUNT.getValue(), taskType);
		validateParameter(Parameter.CHARGE_AMOUNT.getValue(), chargeAmount, AdapterValidationType.DECIMAL, true);
		printParameterValue(Parameter.CHARGE_AMOUNT.getValue(), chargeAmount);

		final String family = ZeroBalanceAdapter.getParameterValue(Parameter.FAMILY.getValue(), taskType);
		validateParameter(Parameter.FAMILY.getValue(), family, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.FAMILY.getValue(), family);
	
		final String msisdn = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN.getValue(), taskType);
		validateParameter(Parameter.MSISDN.getValue(), msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN.getValue(), msisdn);

		final String amount = ZeroBalanceAdapter.getParameterValue(Parameter.AMOUNT.getValue(), taskType);
		validateParameter(Parameter.AMOUNT.getValue(), amount, AdapterValidationType.DECIMAL, true);
		printParameterValue(Parameter.AMOUNT.getValue(), amount);

		final String debt = ZeroBalanceAdapter.getParameterValue(Parameter.DEBT.getValue(), taskType);
		validateParameter(Parameter.DEBT.getValue(), debt, AdapterValidationType.DECIMAL, true);
		printParameterValue(Parameter.DEBT.getValue(), debt);

		final String idTransaction = ZeroBalanceAdapter.getParameterValue(Parameter.ID_TRANSACTION.getValue(), taskType);
		validateParameter(Parameter.ID_TRANSACTION.getValue(), idTransaction, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(Parameter.ID_TRANSACTION.getValue(), idTransaction);

		final RegisterLoanRecoveryOperation commiRequest = new RegisterLoanRecoveryOperation(idLoan, chartype,
				chargeAmount, family, amount, msisdn, debt, idTransaction);
		return commiRequest;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
}
