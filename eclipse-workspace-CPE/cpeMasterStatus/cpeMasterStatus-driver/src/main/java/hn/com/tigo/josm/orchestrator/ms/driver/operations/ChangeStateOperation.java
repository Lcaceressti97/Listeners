package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.List;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumStates;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberHistoryEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileDetailEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileHistoryEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileUniqueEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class performs the subscriber state change operation in the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 7/06/2018 12:39:22 PM 2018
 */
public class ChangeStateOperation extends AbstractDriver {

	/** Attribute that determine subscriber. */
	private final long subscriber;

	/** Attribute that determine state. */
	private final int state;

	/**
	 * Instantiates a new change state operation.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @param state
	 *            the state
	 */
	public ChangeStateOperation(final long subscriber, final int state) {
		this.subscriber = subscriber;
		this.state = state;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final List<SubscriberEntity> result = MasterStatusUtilities.getSubscriber(this.subscriber);

		final Object[] params = { this.state, this.subscriber };
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		entity.execute(ConnectionFactory.getUpdateState(), ConsistencyLevel.ONE, params);

		if (this.state == EnumStates.INACTIVE.getCode()) {
			final Object[] insertParams = { result.get(0).getClient(), this.subscriber, result.get(0).getType() };
			final SubscriberHistoryEntity entityHistory = new SubscriberHistoryEntity(
					ConnectionFactory.getConnectionManager());
			entityHistory.execute(ConnectionFactory.getInsertSubscriberHistory(), ConsistencyLevel.ONE, insertParams);

			this.updateSubscriberProfileHistory();
		}

		LOGGER.info("State updated succesfuly");
		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), null);

	}

	/**
	 * Update subscriber profile history.
	 */
	private void updateSubscriberProfileHistory() {
		final Object[] getParams = { this.subscriber };
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetSubscriberByProfiles(),
				ConsistencyLevel.ONE, getParams);

		final SubscriberProfileHistoryEntity entityHistory = new SubscriberProfileHistoryEntity(
				ConnectionFactory.getConnectionManager());
		for (SubscriberProfileEntity element : result) {
			final Object[] params = { this.subscriber, element.getProfileType(), element.getProfile(),
					element.getAttribute(), element.getValue(), element.getComments(), element.getTransactionId() };
			entityHistory.execute(ConnectionFactory.getInsertSubscriberProfileHistory(), ConsistencyLevel.ONE, params);
		}

		final Object[] deleteProfileParams = { this.subscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriberProfile(), ConsistencyLevel.ONE, deleteProfileParams);
		
		final SubscriberProfileDetailEntity entity2 = new SubscriberProfileDetailEntity(ConnectionFactory.getConnectionManager());
		entity2.execute(ConnectionFactory.getDeleteSubscriberProfileDetail(), ConsistencyLevel.ONE, deleteProfileParams);
		
		final SubscriberProfileUniqueEntity entity3 = new SubscriberProfileUniqueEntity(ConnectionFactory.getConnectionManager());
		entity3.execute(ConnectionFactory.getDeleteSubscriberProfileUnique(), ConsistencyLevel.ONE, deleteProfileParams);
	}

}
