package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.calllocking.driver.operations.GetListNumbers;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.calllocking.utils.CallLockingAdapterContants;

/**
 * The class GetAllNumberListTask It exposes the operation GetAllNumberListTask
 * the beams of a web service which is responsible for communicating with
 * CallLockingDriver to obtain all numbers block to IGW platform.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 09-ago-2017
 */
@WebService
@Stateless(mappedName = "GetAllNumberListTask")
public class GetAllNumberListTask extends AbstractTask<GetListNumbers, CallLockingDriver> implements Task {

	/** EJB Call Injection CallLockingAdapter. */
	@EJB
	private CallLockingAdapter callLockingAdapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CallLockingDriver> getSingletonAdapter() {
		return callLockingAdapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CallLockingDriver driver) throws AdapterException {
		return driver.executeDriver(request);

	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetListNumbers createRequest(TaskRequestType taskType) throws AdapterException {

		final String companyId = CallLockingAdapter.getParameterValue(CallLockingAdapterContants.PARAM_COMPANY_ID,
				taskType);
		printParameterValue(CallLockingAdapterContants.PARAM_COMPANY_ID, companyId);
		validateParameter(CallLockingAdapterContants.PARAM_COMPANY_ID, companyId, AdapterValidationType.NUMERIC,
				Boolean.TRUE);

		return new GetListNumbers(null, companyId, CallLockingAdapterContants.GET_ALL_NUMBERS);
	}

}
