package hn.com.tigo.josm.orchestrator.adapter.calllocking;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.calllocking.driver.core.CallLockingDriver;
import hn.com.tigo.josm.calllocking.driver.operations.GetListNumbers;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.calllocking.utils.CallLockingAdapterContants;

/**
 * The class GetListByNumberTask It exposes the operation GetListByNumberTask
 * the beams of a web service which is responsible for communicating with
 * CallLockingDriver to obtain if a certain number is on the block list of a
 * certain company to IGW platform.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 09-ago-2017
 */
@WebService
@Stateless(mappedName = "GetListByNumberTask")
public class GetListByNumberTask extends AbstractTask<GetListNumbers, CallLockingDriver> implements Task {

	/** Attribute it contains The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetListByNumberTask.class);

	/**  EJB Call Injection CallLockingAdapter. */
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

		final String number = CallLockingAdapter.getParameterValue(CallLockingAdapterContants.PARAM_PHONE_NUMBER,
				taskType);
		printParameterValue(CallLockingAdapterContants.PARAM_PHONE_NUMBER, number);
		validateParameter(CallLockingAdapterContants.PARAM_PHONE_NUMBER, number, AdapterValidationType.NUMERIC,
				Boolean.TRUE);
		if (!(number.length() == 8)) {
			final String msg = String.format(CallLockingAdapterContants.MSG_INVALID_PARAMETER_LENGTH,
					CallLockingAdapterContants.PARAM_PHONE_NUMBER, 8);
			LOGGER.error(msg);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, msg);
		}

		final String companyId = CallLockingAdapter.getParameterValue(CallLockingAdapterContants.PARAM_COMPANY_ID,
				taskType);
		printParameterValue(CallLockingAdapterContants.PARAM_COMPANY_ID, companyId);
		validateParameter(CallLockingAdapterContants.PARAM_COMPANY_ID, companyId, AdapterValidationType.NUMERIC,
				Boolean.TRUE);

		return new GetListNumbers(number, companyId, CallLockingAdapterContants.GET_ONE_VALUE_LIST);
	}

}
