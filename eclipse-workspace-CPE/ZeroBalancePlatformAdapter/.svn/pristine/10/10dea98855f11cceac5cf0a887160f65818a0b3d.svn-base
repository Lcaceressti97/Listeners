package hn.com.tigo.josm.orchestrator.adapter.zbp;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.ZeroBalanceAdapter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.constants.Parameter;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.ZeroBalanceDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.ChangeStatusOperation;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.util.ZeroBalanceUtilies;

/**
 * The Class ChangeStatusTask is used to execute the operation ChangeStatusOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformChangeStatusTask")
public class ZeroBalancePlatformChangeStatusTask extends AbstractTask<ChangeStatusOperation, ZeroBalanceDriver> implements Task{
	
	/** Attribute that determine adapter. */
	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new ChangeStatusTask.
	 */
	public ZeroBalancePlatformChangeStatusTask() {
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
	protected ChangeStatusOperation createRequest(final TaskRequestType taskType) throws AdapterException {	
		final String subscriberId = ZeroBalanceAdapter.getParameterValue(Parameter.SUBSCRIBER_ID.getValue(), taskType);
		validateParameter(Parameter.SUBSCRIBER_ID.getValue(), subscriberId, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.SUBSCRIBER_ID.getValue(), subscriberId);
		
		final String oldStatus = ZeroBalanceAdapter.getParameterValue(Parameter.OLD_STATUS.getValue(), taskType);
		validateParameter(Parameter.OLD_STATUS.getValue(), oldStatus, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.OLD_STATUS.getValue(), oldStatus);
		ZeroBalanceUtilies.validateInteger(oldStatus);
			
		final String newStatus = ZeroBalanceAdapter.getParameterValue(Parameter.NEW_STATUS.getValue(), taskType);
		validateParameter(Parameter.NEW_STATUS.getValue(), newStatus, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.NEW_STATUS.getValue(), newStatus);
		ZeroBalanceUtilies.validateInteger(newStatus);
			
		return new ChangeStatusOperation(subscriberId,oldStatus,newStatus);
		
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
