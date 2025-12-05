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
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.CancelLoanOperation;

/**
 * The Class CancelLoanTask is used to execute the operation CancelLoanOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformCancelLoanTask")
public class ZeroBalancePlatformCancelLoanTask extends AbstractTask<CancelLoanOperation, ZeroBalanceDriver> implements Task{
	
	/** Attribute that determine adapter. */
	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new CancelLoanTask.
	 */
	public ZeroBalancePlatformCancelLoanTask() {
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
	protected CancelLoanOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		
		final String msisdn = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN.getValue(), taskType);
		validateParameter(Parameter.MSISDN.getValue(), msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN.getValue(), msisdn);
		
		final String idPrestamo = ZeroBalanceAdapter.getParameterValue(Parameter.ID_PRESTAMO.getValue(), taskType);
		validateParameter(Parameter.ID_PRESTAMO.getValue(), idPrestamo, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.ID_PRESTAMO.getValue(), idPrestamo);

		final String idTransaction = ZeroBalanceAdapter.getParameterValue(Parameter.ID_TRANSACTION.getValue(), taskType);
		validateParameter(Parameter.ID_TRANSACTION.getValue(), idTransaction, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(Parameter.ID_TRANSACTION.getValue(), idTransaction);

		return new CancelLoanOperation(msisdn,idPrestamo,idTransaction);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
