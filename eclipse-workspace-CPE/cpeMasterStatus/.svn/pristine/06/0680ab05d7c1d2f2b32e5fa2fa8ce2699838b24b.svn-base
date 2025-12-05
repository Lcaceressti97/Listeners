package hn.com.tigo.josm.orchestrator.ms.driver.operations;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.config.AttributeDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.config.ProfileDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileDetailEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileUniqueEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class performs the operation of inserting a new subscriber profile into
 * the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 5/06/2018 11:08:09 AM 2018
 */
public class CreateSubscriberProfileOperation extends AbstractDriver {

	/** Attribute that determine entity. */
	private final SubscriberProfileEntity entity;

	/** Attribute that determine profileDetail. */
	private final ProfileDetail profileDetail;

	/**
	 * Instantiates a new creates the subscriber profiel operation.
	 *
	 * @param entity            the entity
	 * @param profileDetail            the profile detail
	 */
	public CreateSubscriberProfileOperation(final SubscriberProfileEntity entity, final ProfileDetail profileDetail) {
		this.entity = entity;
		this.profileDetail = profileDetail;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ms.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		MasterStatusUtilities.getSubscriber(this.entity.getSubscriberNumber());

		final SubscriberProfileDetailEntity entityDetail = new SubscriberProfileDetailEntity(
				ConnectionFactory.getConnectionManager());

		final SubscriberProfileUniqueEntity entityUnique = new SubscriberProfileUniqueEntity(
				ConnectionFactory.getConnectionManager());

		for (AttributeDetail element : this.profileDetail.getAtributeList()) {
			final Object[] params = { this.entity.getSubscriberNumber(), this.entity.getProfileType(),
					this.entity.getProfile(), element.getName(), element.getValue(), this.entity.getComments(),
					this.entity.getTransactionId() };
			this.entity.execute(ConnectionFactory.getInsertSubscriberProfile(), ConsistencyLevel.ONE, params);
			entityDetail.execute(ConnectionFactory.getInsertSubscriberProfileDetail(), ConsistencyLevel.ONE, params);
			entityUnique.execute(ConnectionFactory.getInsertSubscriberProfileUnique(), ConsistencyLevel.ONE, params);
		}

		LOGGER.info("Subscriber profile inserted succesfuly");
		return super.createResponse(EnumMasterStatusResponse.SUCCESS.getCode(),
				EnumMasterStatusResponse.SUCCESS.getMessage(), null);
	}

}
