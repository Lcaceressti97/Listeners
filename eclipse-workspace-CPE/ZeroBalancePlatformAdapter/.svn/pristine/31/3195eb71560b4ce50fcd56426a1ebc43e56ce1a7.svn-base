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
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations.ChangeNumberOperation;

/**
 * The Class ChangeNumberTask is used to execute the operation ChangeNumberOperation.
 * The response is an error or success Code , Description and Parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 05/06/2018 
 */
@WebService
@Stateless(mappedName = "ZeroBalancePlatformChangeNumberTask")
public class ZeroBalancePlatformChangeNumberTask extends AbstractTask<ChangeNumberOperation, ZeroBalanceDriver> implements Task{
	
	/** Attribute that determine adapter. */
	@EJB
	private ZeroBalanceAdapter adapter;
	
	/**
	 * Instantiates a new ChangeNumberTask.
	 */
	public ZeroBalancePlatformChangeNumberTask() {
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
	protected ChangeNumberOperation createRequest(final TaskRequestType taskType) throws AdapterException {	
		
		final String msisdnOld = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN_OLD.getValue(), taskType);
		validateParameter(Parameter.MSISDN_OLD.getValue(), msisdnOld, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN_OLD.getValue(), msisdnOld);
			
		final String msisdnNew = ZeroBalanceAdapter.getParameterValue(Parameter.MSISDN_NEW.getValue(), taskType);
		validateParameter(Parameter.MSISDN_NEW.getValue(), msisdnNew, AdapterValidationType.NUMERIC, true);
		printParameterValue(Parameter.MSISDN_NEW.getValue(), msisdnNew);
			
		return new ChangeNumberOperation(msisdnOld,msisdnNew);
	}
	

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ZeroBalanceDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
