package hn.com.tigo.josm.orchestrator.adapter.ms.task;

import java.io.IOException;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.ms.CpeMasterStatusAdapter;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.config.ProfileDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberProfileOperation;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 *  This CreateSubscriberProfileMsTak class provides a web service that creates profiles per subscriber 
 *  and obtains input parameters: subscriber, profile type, profile, comments, profile details.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 6/06/2018 08:08:19 AM 2018
 */
@WebService
@Stateless(mappedName = "CreateSubscriberProfileMsTak")
public class CreateSubscriberProfileMsTak extends AbstractTask<CreateSubscriberProfileOperation, Driver>
		implements Task {
	
	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(CreateSubscriberProfileMsTak.class);
	
	/** The object factory cache. */
	private static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();
	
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
	protected CreateSubscriberProfileOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		
		final String subscriber = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtilities.validateLong(subscriber);
		entity.setSubscriberNumber(Long.parseLong(subscriber));
		
		final String profileType = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE_TYPE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE_TYPE, profileType);
		validateParameter(MasterStatusConstants.PROFILE_TYPE, profileType, AdapterValidationType.ALFANUMERIC, true);
		entity.setProfileType(profileType);
		
		final String profile = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE, profile);
		validateParameter(MasterStatusConstants.PROFILE, profile, AdapterValidationType.ALFANUMERIC, true);
		entity.setProfile(profile);
				
		final String comments = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.COMMENTS, taskType);
		printParameterValue(MasterStatusConstants.COMMENTS, comments);
		validateParameter(MasterStatusConstants.COMMENTS, comments, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		entity.setComments(comments);
		
		entity.setTransactionId(taskType.getTransactionId());
		
		final String json = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE_DETAIL, taskType);
		printParameterValue(MasterStatusConstants.PROFILE_DETAIL, json);
		validateParameter(MasterStatusConstants.PROFILE_DETAIL, json, AdapterValidationType.ALFANUMERIC_ALL, true);
		
		ProfileDetail profileDetail = null;
		
		try {
			final ObjectMapper mapper = objectFactoryCache.getObjectMapper();
			profileDetail = mapper.readValue(json, ProfileDetail.class);			
		} catch (IOException e) {
			LOGGER.error(e);			
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage(), e);
		}
		
		return new CreateSubscriberProfileOperation(entity, profileDetail);
	}

}
