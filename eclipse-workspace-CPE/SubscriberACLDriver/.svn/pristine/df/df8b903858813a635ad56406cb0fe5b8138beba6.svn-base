package hn.com.tigo.josm.driver.subscriber.acl.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The SubscriberACLListEntity class is an entity that defines the subscriber
 * associated with an access control list.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 21/07/2015 02:42:11 PM 2015
 */
public class SubscriberACLListEntity extends EntityBase<SubscriberACLListEntity>{

	/** Attribute that determine a Constant of SELECT_SUBSCRIBER_QUERY. */
	public static final String SELECT_SUBSCRIBER_QUERY = "SELECT SUBSCRIBER_ACL_LIST_ID, SUBSCRIBER_ACL_ID, SUBSCRIBER_ID, CREATED FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ? AND SUBSCRIBER_ACL_ID = ?";
	
	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_QUERY. */
	public static final String INSERT_SUBSCRIBER_QUERY = "INSERT INTO SUBSCRIBER_ACL_LIST ( SUBSCRIBER_ACL_ID, SUBSCRIBER_ID, CREATED ) values ( ?, ?, ?)";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER_QUERY. */
	public static final String DELETE_SUBSCRIBER_QUERY = "DELETE FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ? AND SUBSCRIBER_ACL_ID = ?";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER_ALL_QUERY. */
	public static final String DELETE_SUBSCRIBER_ALL_QUERY = "DELETE FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ?";
	
	/** Attribute that determine subscriberACLListId. */
	private long subscriberACLListId;
	
	/** Attribute that determine subscriberACLId. */
	private long subscriberACLId;
	
	/** Attribute that determine subscriberId. */
	private String subscriberId;
	
	/** Attribute that determine created. */
	private Date created;
	
	/**
	 * Instantiates a new subscriber acl list entity.
	 */
	public SubscriberACLListEntity(){
		
	}
	
	/**
	 * Instantiates a new subscriber acl list entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public SubscriberACLListEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	/**
	 * Method responsible to gets the subscriber acl list id.
	 *
	 * @return the subscriber acl list id
	 */
	public long getSubscriberACLListId() {
		return subscriberACLListId;
	}

	/**
	 * Method responsible to sets the subscriber acl list id.
	 *
	 * @param subscriberACLListId the new subscriber acl list id
	 */
	public void setSubscriberACLListId(long subscriberACLListId) {
		this.subscriberACLListId = subscriberACLListId;
	}

	/**
	 * Method responsible to gets the subscriber acl id.
	 *
	 * @return the subscriber acl id
	 */
	public long getSubscriberACLId() {
		return subscriberACLId;
	}

	/**
	 * Method responsible to sets the subscriber acl id.
	 *
	 * @param subscriberACLId the new subscriber acl id
	 */
	public void setSubscriberACLId(long subscriberACLId) {
		this.subscriberACLId = subscriberACLId;
	}

	/**
	 * Method responsible to gets the subscriber id.
	 *
	 * @return the subscriber id
	 */
	public String getSubscriberId() {
		return subscriberId;
	}

	/**
	 * Method responsible to sets the subscriber id.
	 *
	 * @param subscriberId the new subscriber id
	 */
	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	/**
	 * Method responsible to gets the created date.
	 *
	 * @return the created
	 */
	public Date getCreated() {
		return created;
	}

	/**
	 * Method responsible to sets the created date.
	 *
	 * @param created the new created
	 */
	public void setCreated(Date created) {
		this.created = created;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<SubscriberACLListEntity> fillList(ResultSet resultSet)
			throws PersistenceException {
		final List<SubscriberACLListEntity> result = new ArrayList<SubscriberACLListEntity>();

		try {
			while (resultSet.next()) {
				final SubscriberACLListEntity subscriberList = new SubscriberACLListEntity();
				subscriberList.setSubscriberACLListId(resultSet.getLong("SUBSCRIBER_ACL_LIST_ID"));
				subscriberList.setSubscriberACLId(resultSet.getLong("SUBSCRIBER_ACL_ID"));
				subscriberList.setSubscriberId(resultSet.getString("SUBSCRIBER_ID"));
				subscriberList.setCreated(resultSet.getDate("CREATED"));
				result.add(subscriberList);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Method responsible to creates the sql parameters.
	 *
	 * @param subscriberACLId the subscriber acl id
	 * @return the object[]
	 */
	public Object[] createSQLParameters(final long subscriberACLId){
		final Object[] params = {
			subscriberACLId,
			this.subscriberId,
			this.created
		};
		return params;
	}
}
