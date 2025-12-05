package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.UpdateStatusNotification;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.SiebelAdapter;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

/**
 * SiebelUpdateStatusNotificationTask.
 * This class provides the necessary methods for creating a request and use it to execute the UpdateStatusNotification by the SiebelDriver
 *
 * @author David Diaz
 * @since 11/05/2018 2:37 P.M.
 * @version 1.0
 */
@WebService
@Stateless(mappedName = "SiebelUpdateStatusNotificationTask")
public class SiebelUpdateStatusNotificationTask extends AbstractTask<UpdateStatusNotification, SiebelDriver> implements Task {

	/** The adapter instance */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected UpdateStatusNotification createRequest(final TaskRequestType taskType) throws AdapterException {
		
		final String suscriber = SiebelAdapter.getParameterValue(SiebelAdapterConstant.SUSCRIBER, taskType);
		printParameterValue(SiebelAdapterConstant.SUSCRIBER, suscriber);
		validateParameter(SiebelAdapterConstant.SUSCRIBER, suscriber, AdapterValidationType.NUMERIC, true);
		
		final String currentStatus = SiebelAdapter.getParameterValue(SiebelAdapterConstant.CURRENT_STATUS, taskType);
		printParameterValue(SiebelAdapterConstant.CURRENT_STATUS, currentStatus);
		validateParameter(SiebelAdapterConstant.CURRENT_STATUS, currentStatus, AdapterValidationType.ALFANUMERIC, true);
		
		final String previousStatus = SiebelAdapter.getParameterValue(SiebelAdapterConstant.PREVIOUS_STATUS, taskType);
		printParameterValue(SiebelAdapterConstant.PREVIOUS_STATUS, previousStatus);
		validateParameter(SiebelAdapterConstant.PREVIOUS_STATUS, previousStatus, AdapterValidationType.ALFANUMERIC, true);
		
		final String annex = SiebelAdapter.getParameterValue(SiebelAdapterConstant.ANNEX, taskType);
		printParameterValue(SiebelAdapterConstant.ANNEX, annex);
		validateParameter(SiebelAdapterConstant.ANNEX, annex, AdapterValidationType.NUMERIC, true);
		
		final UpdateStatusNotification updateStatusNotification = new UpdateStatusNotification(suscriber, currentStatus,
				previousStatus, annex);
		return updateStatusNotification;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<SiebelDriver> getSingletonAdapter() {
		return adapter;
	}
}
