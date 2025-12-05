package hn.com.tigo.josm.subscriber.acl.component.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The SubscriberACLListEntity class is an entity that defines the subscriber
 * associated with an access control list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/07/2015 02:42:11 PM
 */
public class SubscriberACLListEntity extends EntityBase<SubscriberACLListEntity> {
    private static final String LOCALE_COUNTRY = "HN";

	private static final String LOCALE_LANGUAGE = "es";

	/**
     * Attribute that determine a Constant of SELECT_SUBSCRIBER_QUERY.
     */
    public static final String SELECT_SUBSCRIBER_QUERY
            = "SELECT SUBSCRIBER_ACL_LIST_ID, SUBSCRIBER_ACL_ID, SUBSCRIBER_ID, CREATED FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ? AND SUBSCRIBER_ACL_ID = ?";

    /**
     * Attribute that determine a Constant of INSERT_SUBSCRIBER_QUERY.
     */
    public static final String INSERT_SUBSCRIBER_QUERY = "INSERT INTO SUBSCRIBER_ACL_LIST ( SUBSCRIBER_ACL_ID, SUBSCRIBER_ID, CREATED ) values ( ?, ?, ?)";

    /**
     * Attribute that determine a Constant of DELETE_SUBSCRIBER_QUERY.
     */
    public static final String DELETE_SUBSCRIBER_QUERY = "DELETE FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ? AND SUBSCRIBER_ACL_ID = ?";

    /**
     * Attribute that determine a Constant of DELETE_SUBSCRIBER_ALL_QUERY.
     */
    public static final String DELETE_SUBSCRIBER_ALL_QUERY = "DELETE FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ?";

    /** The Constant GET_ALL_QUERY. */
    public static final String GET_ALL_QUERY = "SELECT SUBSCRIBER_ACL_LIST_ID, SUBSCRIBER_ACL_ID, SUBSCRIBER_ID, CREATED FROM SUBSCRIBER_ACL_LIST WHERE SUBSCRIBER_ID = ?";

    /**
     * Attribute that determine subscriberACLListId.
     */
    private long subscriberACLListId;

    /**
     * Attribute that determine subscriberACLId.
     */
    private long subscriberACLId;

    /**
     * Attribute that determine subscriberId.
     */
    private String subscriberId;

    /**
     * Attribute that determine created.
     */
    private Date created;

	/** The locale. */
	private Locale locale;

    /**
     * Instantiates a new subscriber acl list entity.
     */
    public SubscriberACLListEntity() {
    	this.locale = new Locale(LOCALE_LANGUAGE, LOCALE_COUNTRY);
    }

    /**
     * Instantiates a new subscriber acl list entity.
     *
     * @param sessionBase the session base
     * @throws PersistenceException the persistence exception
     */
    public SubscriberACLListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        this.locale = new Locale(LOCALE_LANGUAGE, LOCALE_COUNTRY);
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
    public void setSubscriberACLListId(final long subscriberACLListId) {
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
    public void setSubscriberACLId(final long subscriberACLId) {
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
    public void setSubscriberId(final String subscriberId) {
        this.subscriberId = subscriberId;
    }

    /**
     * Method responsible to gets the created date.
     *
     * @return the created
     */
    public Date getCreated() {
    	Calendar date = Calendar.getInstance(locale);
    	date.setTime(created);
        return date.getTime();
    }

    /**
     * Method responsible to sets the created date.
     *
     * @param created the new created
     */
    public void setCreated(final Date created) {
    	Calendar date = Calendar.getInstance(locale);
    	date.setTime(created);
        this.created = date.getTime();
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
     */
    @Override
    protected List<SubscriberACLListEntity> fillList(final ResultSet resultSet)
            throws PersistenceException {
        final List<SubscriberACLListEntity> result = new ArrayList<>();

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
    public Object[] createSQLParameters(final long subscriberACLId) {
        return new Object[]{subscriberACLId,
            this.subscriberId,
            this.created
        };
    }
}
