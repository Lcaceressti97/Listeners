package hn.com.tigo.josm.orchestrator.ms.driver.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import com.datastax.driver.mapping.annotations.Column;
import com.datastax.driver.mapping.annotations.Table;

import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.dao.EntityBase;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;

/**
 * This class has the attributes for the history table of subscriber in the database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 7/06/2018 12:23:54 PM 2018
 */
@Table(keyspace = MasterStatusConstants.KEY_SPACE, name = MasterStatusConstants.TABLE_SUBSCRIBER_HISTORY)
public class SubscriberHistoryEntity extends EntityBase<SubscriberHistoryEntity> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine client. */
	@Column(name = "id_client")
	private UUID client;

	/** Attribute that determine subscriberNumber. */
	@Column(name = "subscriber_number")
	private long subscriberNumber;

	/** Attribute that determine state. */
	@Column(name = "state")
	private int state;

	/** Attribute that determine created. */
	@Column(name = "created")
	private Date created;

	/** Attribute that determine type. */
	@Column(name = "client_type")
	private String type;

	/**
	 * Instantiates a new subscriber entity.
	 */
	public SubscriberHistoryEntity() {
		super();
	}

	/**
	 * Instantiates a new subscriber entity.
	 *
	 * @param connectionManager
	 *            the connection manager
	 */
	public SubscriberHistoryEntity(final ConnectionManager connectionManager) {
		super(connectionManager, SubscriberHistoryEntity.class);
	}

	/**
	 * Gets the client.
	 *
	 * @return the client
	 */
	public UUID getClient() {
		return client;
	}

	/**
	 * Sets the client.
	 *
	 * @param client
	 *            the new client
	 */
	public void setClient(UUID client) {
		this.client = client;
	}

	/**
	 * Gets the subscriber number.
	 *
	 * @return the subscriber number
	 */
	public long getSubscriberNumber() {
		return subscriberNumber;
	}

	/**
	 * Sets the subscriber number.
	 *
	 * @param subscriberNumber
	 *            the new subscriber number
	 */
	public void setSubscriberNumber(long subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	/**
	 * Gets the state.
	 *
	 * @return the state
	 */
	public int getState() {
		return state;
	}

	/**
	 * Sets the state.
	 *
	 * @param state
	 *            the new state
	 */
	public void setState(int state) {
		this.state = state;
	}

	/**
	 * Gets the created.
	 *
	 * @return the created
	 */
	public Date getCreated() {
		return new Date(this.created.getTime());
	}

	/**
	 * Sets the created.
	 *
	 * @param created
	 *            the new created
	 */
	public void setCreated(Date created) {
		this.created = new Date(created.getTime());
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type
	 *            the new type
	 */
	public void setType(String type) {
		this.type = type;
	}

}
