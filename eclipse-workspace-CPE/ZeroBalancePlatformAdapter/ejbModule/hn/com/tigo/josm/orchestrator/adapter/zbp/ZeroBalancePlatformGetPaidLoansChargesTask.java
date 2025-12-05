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
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.GetPaidLoansChargesOperation;

/**
 * The Class GetPaidLoansChargesTask is used to execute the operation GetPaidLoansChargesOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformGetPaidLoansChargesTask")
public class ZeroBalancePlatformGetPaidLoansChargesTask extends AbstractTask<GetPaidLoansChargesOperation, ZeroBalanceDriver> implements Task{

	/** Attribute that determine adapter. */
	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new GetPaidLoansChargesTask.
	 */
	public ZeroBalancePlatformGetPaidLoansChargesTask() {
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
	protected GetPaidLoansChargesOperation createRequest(final TaskRequestType taskType) throws AdapterException {	
		
		final String msisdn = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN.getValue(), taskType);
		validateParameter(Parameter.MSISDN.getValue(), msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN.getValue(), msisdn);
		
		return new GetPaidLoansChargesOperation(msisdn);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
}
