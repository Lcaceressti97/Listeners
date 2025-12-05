package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import java.util.List;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileDetailEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileUniqueEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class performs the insertion operation of change number of a new subscriber in the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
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
	 * @param oldSubscriber
	 *            the old subscriber
	 * @param newSubscriber
	 *            the new subscriber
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

		MasterStatusUtilities.getValidSubscriber(this.newSubscriber);

		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberEntity> result = MasterStatusUtilities.getSubscriber(this.oldSubscriber);

		final Object[] params = { result.get(0).getClient(), this.newSubscriber, result.get(0).getType() };
		entity.execute(ConnectionFactory.getInsertSubscriber(), ConsistencyLevel.ONE, params);

		this.updateProfiles();
		this.updateProfileDetail();
		this.updateProfileUnique();

		final Object[] deleteParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriber(), ConsistencyLevel.ONE, deleteParams);

		LOGGER.info("Subscriber updated succesfuly");
		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), null);

	}

	/**
	 * Update profiles.
	 */
	private void updateProfiles() {

		final Object[] getParams = { this.oldSubscriber };
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetSubscriberByProfiles(),
				ConsistencyLevel.ONE, getParams);

		for (SubscriberProfileEntity element : result) {
			final Object[] params = { this.newSubscriber, element.getProfileType(), element.getProfile(),
					element.getAttribute(), element.getValue(), element.getComments(), element.getTransactionId() };
			entity.execute(ConnectionFactory.getInsertSubscriberProfile(), ConsistencyLevel.ONE, params);
		}

		final Object[] deleteProfileParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriberProfile(), ConsistencyLevel.ONE, deleteProfileParams);

	}

	/**
	 * Update profile detail.
	 */
	private void updateProfileDetail() {
		final Object[] getParams = { this.oldSubscriber };
		final SubscriberProfileDetailEntity entity = new SubscriberProfileDetailEntity(
				ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileDetailEntity> resultDetail = entity
				.execute(ConnectionFactory.getGetSubscriberProfilesDetail(), ConsistencyLevel.ONE, getParams);

		for (SubscriberProfileDetailEntity element : resultDetail) {
			final Object[] params = { this.newSubscriber, element.getProfileType(), element.getProfile(),
					element.getAttribute(), element.getValue(), element.getComments(), element.getTransactionId() };
			entity.execute(ConnectionFactory.getInsertSubscriberProfileDetail(), ConsistencyLevel.ONE, params);
		}

		final Object[] deleteProfileParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriberProfileDetail(), ConsistencyLevel.ONE, deleteProfileParams);
	}

	/**
	 * Update profile unique.
	 */
	private void updateProfileUnique() {
		final Object[] getParams = { this.oldSubscriber };

		final SubscriberProfileUniqueEntity entity = new SubscriberProfileUniqueEntity(
				ConnectionFactory.getConnectionManager());
		final List<SubscriberProfileUniqueEntity> resultUnique = entity
				.execute(ConnectionFactory.getGetSubscriberProfileUnique(), ConsistencyLevel.ONE, getParams);

		for (SubscriberProfileUniqueEntity element : resultUnique) {
			final Object[] params = { this.newSubscriber, element.getProfileType(), element.getProfile(),
					element.getAttribute(), element.getValue(), element.getComments(), element.getTransactionId() };
			entity.execute(ConnectionFactory.getInsertSubscriberProfileUnique(), ConsistencyLevel.ONE, params);
		}

		final Object[] deleteProfileParams = { this.oldSubscriber };
		entity.execute(ConnectionFactory.getDeleteSubscriberProfileUnique(), ConsistencyLevel.ONE, deleteProfileParams);
	}

}
