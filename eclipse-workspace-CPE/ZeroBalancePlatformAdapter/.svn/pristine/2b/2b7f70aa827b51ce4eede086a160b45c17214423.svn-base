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
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.RegisterLoanOperation;

/**
 * The Class RegisterLoanTask is used to execute the operation RegisterLoanOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformRegisterLoanTask")
public class ZeroBalancePlatformRegisterLoanTask extends AbstractTask<RegisterLoanOperation, ZeroBalanceDriver> implements Task{

	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new RegisterLoanTask.
	 */
	public ZeroBalancePlatformRegisterLoanTask() {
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
	protected RegisterLoanOperation createRequest(final TaskRequestType taskType) throws AdapterException {	

		final String msisdn = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN.getValue(), taskType);
		validateParameter(Parameter.MSISDN.getValue(), msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN.getValue(), msisdn);

		final String product = ZeroBalanceAdapter.getParameterValue(Parameter.PRODUCT.getValue(), taskType);
		validateParameter(Parameter.PRODUCT.getValue(), product, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.PRODUCT.getValue(), product);

		final String commission = ZeroBalanceAdapter.getParameterValue(Parameter.COMMISSION.getValue(), taskType);
		validateParameter(Parameter.COMMISSION.getValue(), commission, AdapterValidationType.DECIMAL, true);
		printParameterValue(Parameter.COMMISSION.getValue(), commission);

		final String amount = ZeroBalanceAdapter.getParameterValue(Parameter.AMOUNT.getValue(), taskType);
		validateParameter(Parameter.AMOUNT.getValue(), amount, AdapterValidationType.DECIMAL, true);
		printParameterValue(Parameter.AMOUNT.getValue(), amount);

		final String family = ZeroBalanceAdapter.getParameterValue(Parameter.FAMILY.getValue(), taskType);
		validateParameter(Parameter.FAMILY.getValue(), family, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.FAMILY.getValue(), family);

		final String idTransaction = ZeroBalanceAdapter.getParameterValue(Parameter.ID_TRANSACTION.getValue(), taskType);
		validateParameter(Parameter.ID_TRANSACTION.getValue(), idTransaction, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(Parameter.ID_TRANSACTION.getValue(), idTransaction);
		
		final RegisterLoanOperation commiRequest = new RegisterLoanOperation(msisdn, product, amount, commission,
				family, idTransaction);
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
