package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.ArrayList;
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
import hn.com.tigo.josm.orchestrator.ms.driver.config.Attributes;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileDetailEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class obtains a response file of type json of the attributes
 * values per subscriber by including parameters: subscriber, profile.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 19/06/2018 04:21:09 PM 2018
 */
public class GetAttributesValuesOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/** Attribute that determine profile. */
	private final String profile;

	/**
	 * Instantiates a new gets the attributes values operation.
	 *
	 * @param subscriber            the subscriber
	 * @param profile            the profile
	 */
	public GetAttributesValuesOperation(final long subscriber, final String profile) {
		this.subscriber = subscriber;
		this.profile = profile;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		MasterStatusUtilities.getSubscriberProfile(this.subscriber, this.profile);

		final Object[] profileParams = { this.subscriber, this.profile };
		final SubscriberProfileDetailEntity entity = new SubscriberProfileDetailEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileDetailEntity> result = entity
				.execute(ConnectionFactory.getGetSubscriberProfileDetailByAttribute(), ConsistencyLevel.ONE, profileParams);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessage(),
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail(), null);
		}

		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
		final ParameterArray parameterArray = new ParameterArray();

		try {
			final String json = mapper.writeValueAsString(this.getAttributes(result));
			parameterArray.getParameter().add(buildNewParameter(MasterStatusConstants.JSON_RESPONSE, json));
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), parameterArray);

	}

	/**
	 * Gets the attributes.
	 *
	 * @param result the result
	 * @return the attributes
	 */
	private List<Attributes> getAttributes(List<SubscriberProfileDetailEntity> result) {
		
		final List<Attributes> response = new ArrayList<>();
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		for (SubscriberProfileDetailEntity element : result) {
			final Object[] params = { this.subscriber, this.profile, element.getAttribute() };
			final List<SubscriberProfileEntity> list = entity.execute(ConnectionFactory.getGetAttributesValues(),
					ConsistencyLevel.ONE, params);			
			final Attributes attributes = new Attributes();
			attributes.setComments(list.get(0).getComments());
			attributes.setName(list.get(0).getAttribute());
			attributes.setProfileType(list.get(0).getProfileType());
			attributes.setRegisterDate(list.get(0).getRegisterDate());
			attributes.setTransactionId(list.get(0).getTransactionId());
			attributes.setValue(list.get(0).getValue());
			response.add(attributes);
		}
		return response;
	}

}
