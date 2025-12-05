package hn.com.tigo.josm.driver.subscriber.acl;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.driver.subscriber.acl.entities.SubscriberACLEntity;
import hn.com.tigo.josm.driver.subscriber.acl.entities.SubscriberACLListEntity;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The SubscriberACLDriver class has as main function to add and remove
 * subscribers of access control lists.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/07/2015 02:16:41 PM 2015
 */
public class SubscriberACLDriver {

	/** Attribute that determine a Constant of ADD_CASE. */
	private static final String ADD_CASE = "ADD";

	/** Attribute that determine a Constant of REMOVE_CASE. */
	private static final String REMOVE_CASE = "REMOVE";
	
	/** Attribute that determine a Constant of REMOVE_CASE. */
	private static final String REMOVE_ALL_CASE = "REMOVE_ALL";

	/** Attribute that determine a Constant of GET_CASE. */
	private static final String GET_CASE = "GET";
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(SubscriberACLDriver.class);
	
	/** Attribute that determine the partitioning file name. */
	public static final String PARTITION_FILE = "SubscriberACLPolicy";
	
	/** Attribute that determine the ServiceSession instance. */
	private ServiceSession _serviceSession;
	
	/**
	 * Instantiates a new subscriber acl driver.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public SubscriberACLDriver() throws AdapterException{
		this.initServiceSession();
	}
	
	
	/**
	 * Method responsible to execute transaction that gets, adds or removes a
	 * subscriber to access control list.
	 * 
	 * @param subscriberId
	 *            the subscriber id
	 * @param subscriberAclId
	 *            the subscriber acl id
	 * @param action
	 *            the action
	 * @return the boolean
	 * @throws AdapterException
	 *             the adapter exception
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public Boolean executeSQLSubscriberACL(final long subscriberId, final long subscriberAclId, final String action) 
			throws AdapterException, PersistenceException{
		
		SessionBase sessionBase = null;
		Boolean existsSubscriber = null;
		try {
			sessionBase = _serviceSession.getSessionPartitioning(subscriberId, PARTITION_FILE);
			final SubscriberACLListEntity subscriberACL = createEntity(subscriberId, subscriberAclId, sessionBase);
			
			if (action.equals(REMOVE_ALL_CASE)) {
				subscriberACL.executeDeleteStatement(SubscriberACLListEntity.DELETE_SUBSCRIBER_ALL_QUERY,
						subscriberId);
				LOGGER.info("The subscriber "+ subscriberId +" has been deleted from all lists");
				return false;
			}
			
			if(validateList(subscriberAclId, sessionBase)){
				LOGGER.error("Subscription list not found");
				throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, "Access control list not found");
			}
			
			existsSubscriber = validateSubscriberContaint(subscriberACL);
			
			if(action.equals(GET_CASE)){
				return existsSubscriber;
			} else if(action.equals(ADD_CASE) && !existsSubscriber){
					final Object[] params = subscriberACL.createSQLParameters(subscriberAclId);
					subscriberACL.executeInsertStatement(SubscriberACLListEntity.INSERT_SUBSCRIBER_QUERY, params);
					LOGGER.info("The subscriber "+ subscriberId +" been added to the list");
					
			} else if(action.equals(REMOVE_CASE) && existsSubscriber) {
				subscriberACL.executeDeleteStatement(SubscriberACLListEntity.DELETE_SUBSCRIBER_QUERY,
						subscriberId, subscriberAclId);
				LOGGER.info("The subscriber "+ subscriberId +" has been deleted of the list");
			}
			
		} catch (PersistenceException e) {
			final String msg = "Error storing the record in the database "; 
			LOGGER.error(msg + e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, msg, e);
		} finally {
			if(sessionBase!= null) {
				sessionBase.close();
			}
		}
		return existsSubscriber;
	}
	
	
	/**
	 * Responsible for validating method if there is access control list in the database.
	 *
	 * @param subscriberACLid the subscriber ac lid
	 * @param sessionBase the session base
	 * @return true, if successful
	 * @throws PersistenceException the persistence exception
	 */
	private boolean validateList(final long subscriberACLid, final SessionBase sessionBase) throws PersistenceException{
		List<SubscriberACLEntity> subscriberList = new ArrayList<SubscriberACLEntity>(); 
		final SubscriberACLEntity subscriberEntity = new SubscriberACLEntity(sessionBase);
		subscriberList = subscriberEntity.executeSelectStatement(SubscriberACLEntity.SUBSCRIBER_ACL_BY_ID, subscriberACLid);
		return subscriberList.isEmpty();
	}
	
	
	/**
	 * Method responsible for validating whether the subscriber exists in the
	 * database.
	 * 
	 * @param entity
	 *            the entity
	 * @return true, if successful
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	private boolean validateSubscriberContaint(final SubscriberACLListEntity entity) throws PersistenceException {
		List<SubscriberACLListEntity> entityList = new ArrayList<SubscriberACLListEntity>();
		entityList = entity.executeSelectStatement(SubscriberACLListEntity.SELECT_SUBSCRIBER_QUERY, 
				entity.getSubscriberId(), entity.getSubscriberACLId());
		return !entityList.isEmpty();
	}
	
	/**
	 * Initializes the driver of service session.
	 *
	 * @throws AdapterException the adapter exception
	 */
	private void initServiceSession() throws AdapterException {

		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			_serviceSession = serviceLocator.getService(InterfaceFactory.SUBSCRIBER_ACL_ADAPTER_PERSISTENCE_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(AdapterErrorCode.SERVICE_NOT_FOUND, e);
			throw new AdapterException(AdapterErrorCode.SERVICE_NOT_FOUND, e.getMessage(), e);
		}
	}
	
	/**
	 * Method responsible to creates any entity SubscriberACLListEntity.
	 *
	 * @param subscriberId the subscriber id
	 * @param subscriberAclId the subscriber acl id
	 * @param sessionBase the session base
	 * @return the subscriber acl list entity
	 * @throws PersistenceException the persistence exception
	 */
	public SubscriberACLListEntity createEntity(final long subscriberId,
			final long subscriberAclId, final SessionBase sessionBase) throws PersistenceException {
		final SubscriberACLListEntity subscriberACL = new SubscriberACLListEntity(sessionBase);
		subscriberACL.setSubscriberACLId(subscriberAclId);
		subscriberACL.setSubscriberId(String.valueOf(subscriberId));
		subscriberACL.setCreated(new Date());
		return subscriberACL;
	}
}
