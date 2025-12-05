package hn.com.tigo.josm.orchestrator.adapter.ms.task;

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
import hn.com.tigo.josm.orchestrator.adapter.ms.MasterStatusAdapter;
import hn.com.tigo.josm.orchestrator.adapter.ms.util.MasterStatusUtil;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.GetSubscriberByProfileOperation;

/**
 * GetSubscriberByProfileMsTask.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 6/06/2018 08:11:49 AM 2018
 */
@WebService
@Stateless(mappedName = "GetSubscriberByProfileMsTask")
public class GetSubscriberByProfileMsTask extends AbstractTask<GetSubscriberByProfileOperation, Driver>
		implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private MasterStatusAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<Driver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(Driver driver) throws AdapterException {
		return driver.execute(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetSubscriberByProfileOperation createRequest(TaskRequestType taskType) throws AdapterException {

		final String subscriber = MasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtil.validateLong(subscriber);

		final String profile = MasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE, profile);
		validateParameter(MasterStatusConstants.PROFILE, profile, AdapterValidationType.ALFANUMERIC, true);

		return new GetSubscriberByProfileOperation(Long.parseLong(subscriber), profile);
	}

}
