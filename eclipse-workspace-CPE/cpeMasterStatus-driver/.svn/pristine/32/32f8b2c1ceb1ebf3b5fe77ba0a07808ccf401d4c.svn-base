package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.List;

import com.datastax.driver.core.ConsistencyLevel;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;

/**
 * GetSubscriberOperation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 5/06/2018 01:52:45 PM 2018
 */
public class GetSubscriberOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/**
	 * Instantiates a new gets the subscriber operation.
	 *
	 * @param subscriber the subscriber
	 */
	public GetSubscriberOperation(final long subscriber) {
		this.subscriber = subscriber;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final Object[] params = { this.subscriber };
		final List<SubscriberEntity> result = entity.execute(ConnectionFactory.getGetSubscriber(),
				ConsistencyLevel.ONE, params);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail(), null);
		}

		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
		final ParameterArray parameterArray = new ParameterArray();
		
		try {
			final String json = mapper.writeValueAsString(result.get(0));
			parameterArray.getParameter().add(buildNewParameter(MasterStatusConstants.JSON_RESPONSE, json));
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return super.createResponse(AdapterErrorCode.OK.getError(), AdapterErrorCode.OK.getMessage(), parameterArray);
	}

}
