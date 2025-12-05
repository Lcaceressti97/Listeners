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
 * ChangeNumberOperation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 7/06/2018 12:39:36 PM 2018
 */
public class ChangeNumberOperation extends AbstractDriver {

	/** Attribute that determine oldSubscriber. */
	private final long oldSubscriber;

	/** Attribute that determine newSubscriber. */
	private final long newSubscriber;

	/**
	 * Instantiates a new change number operation.
	 *
	 * @param oldSubscriber the old subscriber
	 * @param newSubscriber the new subscriber
	 */
	public ChangeNumberOperation(final long oldSubscriber, final long newSubscriber) {
		this.oldSubscriber = oldSubscriber;
		this.newSubscriber = newSubscriber;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final Object[] getParams = { this.oldSubscriber };
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberEntity> result = entity.execute(ConnectionFactory.getGetSubscriber(), ConsistencyLevel.ONE,
				getParams);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail(), null);
		}

		final Object[] params = { result.get(0).getClient(), this.newSubscriber, result.get(0).getType() };
		entity.execute(ConnectionFactory.getInsertSubscriber(), ConsistencyLevel.ONE, params);

		this.updateProfiles();

		final Object[] deleteParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriber(), ConsistencyLevel.ONE, deleteParams);

		LOGGER.info("Subscriber updated succesfuly");
		return super.createResponse(AdapterErrorCode.OK.getError(), AdapterErrorCode.OK.getMessage(), null);

	}

	/**
	 * Update profiles.
	 */
	private void updateProfiles() {
		final Object[] getParams = { this.oldSubscriber };
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetSubscriberProfiles(),
				ConsistencyLevel.ONE, getParams);

		for (SubscriberProfileEntity element : result) {
			final Object[] params = { this.newSubscriber, element.getProfileType(), element.getProfile(),
					element.getAttribute(), element.getValue(), element.getComments(), element.getTransactionId() };
			entity.execute(ConnectionFactory.getInsertSubscriberProfile(), ConsistencyLevel.ONE, params);
		}

		final Object[] deleteProfileParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriberProfile(), ConsistencyLevel.ONE, deleteProfileParams);
	}

}
