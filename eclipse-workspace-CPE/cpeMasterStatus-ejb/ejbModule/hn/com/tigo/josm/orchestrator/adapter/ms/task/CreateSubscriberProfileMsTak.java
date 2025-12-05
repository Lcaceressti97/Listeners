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
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberProfileOperation;

/**
 * CreateSubscriberProfileMsTak.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 6/06/2018 08:08:19 AM 2018
 */
@WebService
@Stateless(mappedName = "CreateSubscriberProfileMsTak")
public class CreateSubscriberProfileMsTak extends AbstractTask<CreateSubscriberProfileOperation, Driver>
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
	protected CreateSubscriberProfileOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		
		final String subscriber = MasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtil.validateLong(subscriber);
		entity.setSubscriberNumber(Long.parseLong(subscriber));
		
		final String profileType = MasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE_TYPE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE_TYPE, profileType);
		validateParameter(MasterStatusConstants.PROFILE_TYPE, profileType, AdapterValidationType.ALFANUMERIC, true);
		entity.setProfileType(profileType);
		
		final String profile = MasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE, profile);
		validateParameter(MasterStatusConstants.PROFILE, profile, AdapterValidationType.ALFANUMERIC, true);
		entity.setProfile(profile);
		
		final String attribute = MasterStatusAdapter.getParameterValue(MasterStatusConstants.ATTRIBUTE, taskType);
		printParameterValue(MasterStatusConstants.ATTRIBUTE, attribute);
		validateParameter(MasterStatusConstants.ATTRIBUTE, attribute, AdapterValidationType.ALFANUMERIC, true);
		entity.setAttribute(attribute);
		
		final String value = MasterStatusAdapter.getParameterValue(MasterStatusConstants.VALUE, taskType);
		printParameterValue(MasterStatusConstants.VALUE, value);
		validateParameter(MasterStatusConstants.VALUE, value, AdapterValidationType.ALFANUMERIC, true);
		entity.setValue(value);
		
		final String comments = MasterStatusAdapter.getParameterValue(MasterStatusConstants.COMMENTS, taskType);
		printParameterValue(MasterStatusConstants.COMMENTS, comments);
		validateParameter(MasterStatusConstants.COMMENTS, comments, AdapterValidationType.ALFANUMERIC, true);
		entity.setComments(comments);
		
		entity.setTransactionId(taskType.getTransactionId());
		
		return new CreateSubscriberProfileOperation(entity);
	}

}
