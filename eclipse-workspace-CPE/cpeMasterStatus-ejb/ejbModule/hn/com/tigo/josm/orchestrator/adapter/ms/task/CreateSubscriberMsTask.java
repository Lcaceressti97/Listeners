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
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberOperation;

/**
 * CreateSubscriberMsTask.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 6/06/2018 07:56:17 AM 2018
 */
@WebService
@Stateless(mappedName = "CreateSubscriberMsTask")
public class CreateSubscriberMsTask extends AbstractTask<CreateSubscriberOperation, Driver> implements Task {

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
	protected CreateSubscriberOperation createRequest(TaskRequestType taskType) throws AdapterException {

		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());

		final String subscriber = MasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtil.validateLong(subscriber);
		entity.setSubscriberNumber(Long.parseLong(subscriber));
		
		
		final String type = MasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER_TYPE, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER_TYPE, type);
		validateParameter(MasterStatusConstants.SUBSCRIBER_TYPE, type, AdapterValidationType.ALFANUMERIC, true);
		entity.setType(type);

		return new CreateSubscriberOperation(entity);
	}

}
