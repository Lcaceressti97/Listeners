package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.List;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;

/**
 * CreateSubscriberProfielOperation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 5/06/2018 11:08:09 AM 2018
 */
public class CreateSubscriberProfileOperation extends AbstractDriver {

	/** Attribute that determine entity. */
	private final SubscriberProfileEntity entity;

	/**
	 * Instantiates a new creates the subscriber profiel operation.
	 *
	 * @param entity
	 *            the entity
	 */
	public CreateSubscriberProfileOperation(final SubscriberProfileEntity entity) {
		this.entity = entity;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		
		final SubscriberEntity subscriberEntity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final Object[] getParams = { entity.getSubscriberNumber() };
		final List<SubscriberEntity> result = subscriberEntity.execute(ConnectionFactory.getGetSubscriber(), ConsistencyLevel.ONE,
				getParams);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail(), null);
		}
		
		final Object[] params = { entity.getSubscriberNumber(), entity.getProfileType(), entity.getProfile(),
				entity.getAttribute(), entity.getValue(), entity.getComments(), entity.getTransactionId() };
		entity.execute(ConnectionFactory.getInsertSubscriberProfile(), ConsistencyLevel.ONE, params);
		LOGGER.info("Subscriber profile inserted succesfuly");
		return super.createResponse(AdapterErrorCode.OK.getError(), AdapterErrorCode.OK.getMessage(), null);
	}

}
