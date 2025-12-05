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
import hn.com.tigo.josm.orchestrator.ms.driver.config.Attributes;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class obtains a response file of type json of the attributes 
 * per subscriber by including parameters: subscriber, profile, attribute.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 20/06/2018 11:50:35 AM 2018
 */
public class GetAttributeOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/** Attribute that determine profile. */
	private final String profile;

	/** Attribute that determine attribute. */
	private final String attribute;

	/**
	 * Instantiates a new gets the attributes values operation.
	 *
	 * @param subscriber the subscriber
	 * @param profile the profile
	 * @param attribute the attribute
	 */
	public GetAttributeOperation(final long subscriber, final String profile, final String attribute) {
		this.subscriber = subscriber;
		this.profile = profile;
		this.attribute = attribute;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		MasterStatusUtilities.getSubscriberProfile(this.subscriber, this.profile);

		final Object[] params = { this.subscriber, this.profile, this.attribute };
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetAttributesValues(),
				ConsistencyLevel.ONE, params);
		
		if(result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessage(),
					EnumMasterStatusResponse.NO_ATTRIBUTES_FOUND.getMessageDetail(), null);
		}
		
		final Attributes attributes = new Attributes();
		attributes.setComments(result.get(0).getComments());
		attributes.setName(result.get(0).getAttribute());
		attributes.setProfileType(result.get(0).getProfileType());
		attributes.setRegisterDate(result.get(0).getRegisterDate());
		attributes.setTransactionId(result.get(0).getTransactionId());
		attributes.setValue(result.get(0).getValue());
		
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
		final ParameterArray parameterArray = new ParameterArray();

		try {
			final String json = mapper.writeValueAsString(attributes);
			parameterArray.getParameter().add(buildNewParameter(MasterStatusConstants.JSON_RESPONSE, json));
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), parameterArray);

	}
}
