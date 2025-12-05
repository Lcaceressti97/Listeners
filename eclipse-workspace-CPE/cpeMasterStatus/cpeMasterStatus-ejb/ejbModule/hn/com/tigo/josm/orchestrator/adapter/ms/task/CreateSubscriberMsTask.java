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
import hn.com.tigo.josm.orchestrator.adapter.ms.CpeMasterStatusAdapter;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberOperation;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class provides a web service for the creation of subscribers, 
 * and obtains input parameters: subscriber and subscriber type.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 6/06/2018 07:56:17 AM 2018
 */
@WebService
@Stateless(mappedName = "CreateSubscriberMsTask")
public class CreateSubscriberMsTask extends AbstractTask<CreateSubscriberOperation, Driver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private CpeMasterStatusAdapter adapter;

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

		final String subscriber = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtilities.validateLong(subscriber);
		entity.setSubscriberNumber(Long.parseLong(subscriber));
		
		
		final String type = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER_TYPE, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER_TYPE, type);
		validateParameter(MasterStatusConstants.SUBSCRIBER_TYPE, type, AdapterValidationType.ALFANUMERIC, true);
		entity.setType(type);

		return new CreateSubscriberOperation(entity);
	}

}
