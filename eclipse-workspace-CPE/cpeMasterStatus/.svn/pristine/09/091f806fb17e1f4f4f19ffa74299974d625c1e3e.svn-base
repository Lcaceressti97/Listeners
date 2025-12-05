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
import hn.com.tigo.josm.orchestrator.ms.driver.config.Profiles;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileDetailEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class obtains a json response type file of the attributes per subscriber 
 * through the inclusion parameters: subscriber and profile.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 19/06/2018 02:21:52 PM 2018
 */
public class GetAtributesByProfileOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/** Attribute that determine profile. */
	private final String profile;

	/**
	 * Instantiates a new gets the atributes by profile.
	 *
	 * @param subscriber the subscriber
	 * @param profile the profile
	 */
	public GetAtributesByProfileOperation(final long subscriber, final String profile) {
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
		
		if(result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessage(),
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail(), null);
		}

		final Profiles profileTmp = new Profiles();
		profileTmp.setName(result.get(0).getProfile());
		profileTmp.getAttributes().addAll(this.getAttributesByProfile(result));
		
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
		final ParameterArray parameterArray = new ParameterArray();

		try {
			final String json = mapper.writeValueAsString(profileTmp);
			parameterArray.getParameter().add(buildNewParameter(MasterStatusConstants.JSON_RESPONSE, json));
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), parameterArray);
	}

	/**
	 * Gets the attributes by profile.
	 *
	 * @param result the result
	 * @return the attributes by profile
	 */
	private List<String> getAttributesByProfile(List<SubscriberProfileDetailEntity> result) {
		final List<String> attributes = new ArrayList<>();
		for (SubscriberProfileDetailEntity element : result) {
			attributes.add(element.getAttribute());
		}
		return attributes;
	}

}
