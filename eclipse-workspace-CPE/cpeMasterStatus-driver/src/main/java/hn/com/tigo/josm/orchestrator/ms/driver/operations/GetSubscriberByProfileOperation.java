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
import hn.com.tigo.josm.orchestrator.ms.driver.config.Attribute;
import hn.com.tigo.josm.orchestrator.ms.driver.config.SubscriberProfileDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;

/**
 * GetSubscriberByProfileOperation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 5/06/2018 03:12:52 PM 2018
 */
public class GetSubscriberByProfileOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/** Attribute that determine profile. */
	private final String profile;

	/**
	 * Instantiates a new gets the subscriber by profile operation.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @param profile
	 *            the profile
	 */
	public GetSubscriberByProfileOperation(final long subscriber, final String profile) {
		this.subscriber = subscriber;
		this.profile = profile;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final Object[] params = { this.profile, this.subscriber };
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetSubscriberByProfile(),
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
			final SubscriberProfileDetail subscriberProfileDetail = this.generateSubscriberProfileDetail(result);
			final String json = mapper.writeValueAsString(subscriberProfileDetail);
			parameterArray.getParameter().add(buildNewParameter(MasterStatusConstants.JSON_RESPONSE, json));
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return super.createResponse(AdapterErrorCode.OK.getError(), AdapterErrorCode.OK.getMessage(), parameterArray);
	}

	/**
	 * Generate subscriber profile detail.
	 *
	 * @param result
	 *            the result
	 * @return the subscriber profile detail
	 */
	private SubscriberProfileDetail generateSubscriberProfileDetail(final List<SubscriberProfileEntity> result) {
		final SubscriberProfileDetail response = new SubscriberProfileDetail();
		for (SubscriberProfileEntity element : result) {
			final Attribute attribute = new Attribute();
			attribute.setComment(element.getComments());
			attribute.setName(element.getAttribute());
			attribute.setRegisterDate(element.getRegisterDate());
			attribute.setTransactionId(element.getTransactionId());
			attribute.setValue(element.getValue());
			response.getAttributes().add(attribute);
		}

		response.setProfile(this.profile);
		response.setProfileType(result.get(0).getProfileType());
		response.setSubscriber(this.subscriber);

		return response;
	}

}
