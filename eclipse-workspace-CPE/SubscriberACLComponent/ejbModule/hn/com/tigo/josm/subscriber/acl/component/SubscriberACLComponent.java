package hn.com.tigo.josm.subscriber.acl.component;

import java.util.Date;
import java.util.List;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLEntity;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLListEntity;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest.Actions;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLResponse;
import static hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponentConstants.*;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import org.apache.log4j.Logger;

/**
 * Class responsible to execute the ADD, REMOVE and GET operations for the subscriber ACL.
 *
 * @author Saul Villasenor, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.1
 * @since 26/06/2016 08:55:17 AM
 */
@Stateless
@LocalBean
public class SubscriberACLComponent {
	/**
	 * Attribute that determine a Constant of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(SubscriberACLComponent.class);

	/**
	 * Attribute that determine the ServiceSession instance.
	 */
	@EJB
	private ServiceSession serviceSession;

	/**
	 * Default constructor.
	 */
	public SubscriberACLComponent() {
	}

	/**
	 * Method responsible to execute transaction that gets, adds or removes a
	 * subscriber to access control list.
	 *
	 * @param request the request
	 * @return the boolean
	 * @throws AdapterException the adapter exception
	 */
	public SubscriberACLResponse executeSQLSubscriberACL(final SubscriberACLRequest request) throws AdapterException {
		SessionBase sessionBase = null;
		SubscriberACLResponse response;
		try {
			response = new SubscriberACLResponse();
			long subscriberId = Long.parseLong(request.getEntity().getSubscriberId());
			long subscriberAclId = request.getEntity().getSubscriberACLId();
			sessionBase = serviceSession.getSessionBase(subscriberId, PARTITION_FILE);
			final SubscriberACLListEntity subscriberACL = createEntity(subscriberId, subscriberAclId, sessionBase);

			if (request.getAction().equals(Actions.GET_ALL)) {
				//LA OPCIÓN INDICA QUE SE DEBEN DE OBTENER TODOS LOS REGISTROS PARA EL SUBSCRIBER ENVIADO
				List<SubscriberACLListEntity> entityList = subscriberACL.executeSelectStatement(SubscriberACLListEntity.GET_ALL_QUERY, subscriberId);
				LOGGER.info(String.format(RETRIEVING_LISTS_MESSAGE, subscriberId));
				response.setExists(Boolean.FALSE);
				response.setEntity(entityList);
			}else if (request.getAction().equals(Actions.REMOVE_ALL)) {
				//LA OPCIÓN INDICA QUE SE DEBEN DE ELIMINAR TODOS LOS REGISTROS PARA EL SUBSCRIBER ENVIADO
				subscriberACL.executeDeleteStatement(SubscriberACLListEntity.DELETE_SUBSCRIBER_ALL_QUERY, subscriberId);
				LOGGER.info(String.format(DELETE_ALL_LISTS_MESSAGE, subscriberId));
				response.setExists(Boolean.FALSE);
			}else if (validateList(subscriberAclId, sessionBase)) {
				//SE EVALÚA SI EXISTE LA LISTA INDICADA
				LOGGER.error(ERROR_SUBSCRIPTION_LIST_NOT_FOUND);
				throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, ERROR_ACCESS_CONTROL_LIST_NOT_FOUND);
			}else{
				//SE EVALÚA SI EL SUSCRIPTOR EXISTE O NO EN LA LISTA INDICADA
				Boolean existsSubscriber = validateSubscriberExists(subscriberACL);
				processIndividualAction(request, existsSubscriber, response,
						subscriberId, subscriberAclId, subscriberACL);
			}
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(),e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage(), e);
		} finally {
			closeDbConnection(sessionBase);
		}
		return response;
	}

	/**
	 * Process individual action.
	 *
	 * @param request the request
	 * @param existsSubscriber the exists subscriber
	 * @param response the response
	 * @param subscriberId the subscriber id
	 * @param subscriberAclId the subscriber acl id
	 * @param subscriberACL the subscriber acl
	 * @throws PersistenceException the persistence exception
	 */
	private void processIndividualAction(final SubscriberACLRequest request,
			Boolean existsSubscriber, SubscriberACLResponse response,
			long subscriberId, long subscriberAclId,
			final SubscriberACLListEntity subscriberACL)
			throws PersistenceException {
		if (request.getAction().equals(Actions.GET)) {
			//SE RESPONDE SI EL CLIENTE EXISTE O NO EN LA LISTA INDICADA
			response.setExists(existsSubscriber);
		}else if (request.getAction().equals(Actions.ADD) && !existsSubscriber ) {
			//SE INGRESA EL SUSCRIPTOR EN LA LISTA INDICADA
			final Object[] params = subscriberACL.createSQLParameters(subscriberAclId);
			subscriberACL.executeInsertStatement(SubscriberACLListEntity.INSERT_SUBSCRIBER_QUERY, params);
			LOGGER.info(String.format(ADD_LIST_MESSAGE, subscriberId));
		} else if (request.getAction().equals(Actions.REMOVE) && existsSubscriber) {
			//SE ELIMINA EL SUSCRIPTOR DE LA LISTA INDICADA
			subscriberACL.executeDeleteStatement(SubscriberACLListEntity.DELETE_SUBSCRIBER_QUERY, subscriberId, subscriberAclId);
			LOGGER.info(String.format(DELETE_LIST_MESSAGE, subscriberId));
		}
	}

	/**
	 * Close db connection.
	 *
	 * @param sessionBase the session base
	 */
	private void closeDbConnection(SessionBase sessionBase) {
		try {
			if (sessionBase != null) {
				sessionBase.close();
			}
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(),e);
		}
	}

	/**
	 * Responsible for validating method if there is access control list in the database.
	 *
	 * @param subscriberACLid the subscriber acl id
	 * @param sessionBase the session base
	 * @return true, if successful
	 * @throws PersistenceException the persistence exception
	 */
	private boolean validateList(final long subscriberACLid, final SessionBase sessionBase) throws PersistenceException {
		final SubscriberACLEntity subscriberEntity = new SubscriberACLEntity(sessionBase);
		List<SubscriberACLEntity> subscriberList = subscriberEntity.executeSelectStatement(SubscriberACLEntity.SUBSCRIBER_ACL_BY_ID, subscriberACLid);
		return subscriberList.isEmpty();
	}

	/**
	 * Method responsible for validating whether the subscriber exists in the database.
	 *
	 * @param entity the entity
	 * @return true, if successful
	 * @throws PersistenceException the persistence exception
	 */
	private boolean validateSubscriberExists(final SubscriberACLListEntity entity) throws PersistenceException {
		List<SubscriberACLListEntity> entityList = entity.executeSelectStatement(SubscriberACLListEntity.SELECT_SUBSCRIBER_QUERY,
				entity.getSubscriberId(), entity.getSubscriberACLId());
		return !entityList.isEmpty();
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
