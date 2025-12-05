package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.List;
import java.util.UUID;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;

/**
 * This class performs the insertion operation of a new subscriber in the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 5/06/2018 10:25:05 AM 2018
 */
public class CreateSubscriberOperation extends AbstractDriver {

	/** Attribute that determine entity. */
	private final SubscriberEntity entity;

	/**
	 * Instantiates a new creates the subscriber operation.
	 *
	 * @param entity
	 *            the entity
	 */
	public CreateSubscriberOperation(final SubscriberEntity entity) {
		this.entity = entity;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final Object[] getParams = { entity.getSubscriberNumber() };
		final List<SubscriberEntity> result = entity.execute(ConnectionFactory.getGetSubscriber(), ConsistencyLevel.ONE,
				getParams);

		if (!result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessageDetail(), null);

		}

		final Object[] params = { UUID.randomUUID(), entity.getSubscriberNumber(), entity.getType() };
		entity.execute(ConnectionFactory.getInsertSubscriber(), ConsistencyLevel.ONE, params);
		LOGGER.info("Subscriber inserted succesfuly");
		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), null);
	}

}
