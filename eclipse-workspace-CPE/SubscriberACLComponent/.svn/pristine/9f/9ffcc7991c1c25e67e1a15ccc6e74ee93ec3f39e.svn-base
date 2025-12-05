package hn.com.tigo.josm.subscriber.acl.component.entities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The SubscriberACLEntity class is an entity that defines an access control
 * list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/07/2015 02:32:20 PM
 */
public class SubscriberACLEntity extends EntityBase<SubscriberACLEntity> {

    /**
     * Attribute that determine a Constant of SELECT_QUERY.
     */
    public static final String SELECT_QUERY = "SELECT SUBSCRIBER_ACL_ID, INSTANCE_NAME, FIELDS, DESCRIPTION, READONLY FROM SUBSCRIBER_ACL";

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ACL_BY_ID.
     */
    public static final String SUBSCRIBER_ACL_BY_ID
            = "SELECT SUBSCRIBER_ACL_ID, INSTANCE_NAME, FIELDS, DESCRIPTION, READONLY FROM SUBSCRIBER_ACL WHERE SUBSCRIBER_ACL_ID = ?";

    /**
     * Attribute that determine subscriberAclId.
     */
    private long subscriberAclId;

    /**
     * Attribute that determine instanceName.
     */
    private String instanceName;

    /**
     * Attribute that determine fields.
     */
    private String fields;

    /**
     * Attribute that determine description.
     */
    private String description;

    /**
     * Attribute that determine readOnly.
     */
    private boolean readOnly;

    /**
     * Method that instantiates a SubscriberACLEntity object.
     */
    public SubscriberACLEntity() {
    }

    /**
     * Method that instantiates a SubscriberACLEntity object.
     *
     * @param sessionBase the session base
     * @throws PersistenceException the persistence exception
     */
    public SubscriberACLEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
    }

    /**
     * Method responsible to get the access control list identifier.
     *
     * @return the subscriber acl id
     */
    public long getSubscriberAclId() {
        return subscriberAclId;
    }

    /**
     * Method responsible to set the access control list identifier.
     *
     * @param subscriberAclId the new subscriber acl id
     */
    public void setSubscriberAclId(final long subscriberAclId) {
        this.subscriberAclId = subscriberAclId;
    }

    /**
     * Method responsible to gets the instance name.
     *
     * @return the instance name
     */
    public String getInstanceName() {
        return instanceName;
    }

    /**
     * Method responsible to sets the instance name.
     *
     * @param instanceName the new instance name
     */
    public void setInstanceName(final String instanceName) {
        this.instanceName = instanceName;
    }

    /**
     * Method responsible to gets the fields.
     *
     * @return the fields
     */
    public String getFields() {
        return fields;
    }

    /**
     * Method responsible to sets the fields.
     *
     * @param fields the new fields
     */
    public void setFields(final String fields) {
        this.fields = fields;
    }

    /**
     * Method responsible to gets the description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Method responsible to sets the description.
     *
     * @param description the new description
     */
    public void setDescription(final String description) {
        this.description = description;
    }

    /**
     * Method responsible to checks if is read only.
     *
     * @return true, if is read only
     */
    public boolean isReadOnly() {
        return readOnly;
    }

    /**
     * Method responsible to sets the read only.
     *
     * @param readOnly the new read only
     */
    public void setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
     */
    @Override
    protected List<SubscriberACLEntity> fillList(final ResultSet resultSet)
            throws PersistenceException {
        final List<SubscriberACLEntity> result = new ArrayList<SubscriberACLEntity>();

        try {
            while (resultSet.next()) {
                final SubscriberACLEntity subscriber = new SubscriberACLEntity();
                subscriber.setSubscriberAclId(resultSet.getLong("SUBSCRIBER_ACL_ID"));
                subscriber.setInstanceName(resultSet.getString("INSTANCE_NAME"));
                subscriber.setFields(resultSet.getString("FIELDS"));
                subscriber.setDescription(resultSet.getString("DESCRIPTION"));
                subscriber.setReadOnly(resultSet.getBoolean("READONLY"));
                result.add(subscriber);
            }
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

        return result;
    }

    /**
     * Method responsible to creates the sql parameters.
     *
     * @return the object[]
     */
    public Object[] createSQLParameters() {
        return new Object[]{this.subscriberAclId,
            this.instanceName,
            this.fields,
            this.description,
            this.readOnly
        };
    }

}
