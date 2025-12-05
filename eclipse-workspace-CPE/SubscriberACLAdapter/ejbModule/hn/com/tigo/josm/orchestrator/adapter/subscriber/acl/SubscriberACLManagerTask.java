package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest.Actions;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLListEntity;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLResponse;
import static hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.SubscriberACLAdapterConstants.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

/**
 * The SubscriberACLManagerTask class is a component responsible to add and
 * remove subscriber to the access control list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.1
 * @since 21/07/2015 04:54:58 PM
 */
@WebService
@Stateless(mappedName = "SubscriberACLManagerTask")
public class SubscriberACLManagerTask extends AbstractTask<SubscriberACLRequest, SubscriberACLDriver> implements Task {
	/**
	 * Attribute that determine a Constant of LOGGER.
	 */
	private static final transient Logger LOGGER = Logger.getLogger(SubscriberACLManagerTask.class);

	/**
	 * Attribute that determine adapter.
	 */
	@EJB
	private SubscriberACLAdapter adapter;

	/* (non-Javadoc)
     * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
     */
	@Override
	protected AbstractAdapter<SubscriberACLDriver> getSingletonAdapter() {
		return adapter;
	}

	/**
	 * Generate option list.
	 *
	 * @return the list
	 */
	private List<Actions> generateOptionList() {
		final List<Actions> actionList = new ArrayList<>();
		Collections.addAll(actionList, Actions.values());
		return actionList;
	}

	/**
	 * Creates the request for subscriber ACL method.
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected SubscriberACLRequest createRequest(final TaskRequestType taskType) throws AdapterException {
		final SubscriberACLRequest request = new SubscriberACLRequest();
		final SubscriberACLListEntity subscriberACLEntity = new SubscriberACLListEntity();
		final String action = SubscriberACLAdapter.getParameterValue(P_ACTION, taskType);
		printParameterValue(P_ACTION, action);
		validateParameter(P_ACTION, action, AdapterValidationType.ALFANUMERIC, Boolean.TRUE);
		final List<Actions> actionList = generateOptionList();
		Actions actionValue;
		try{
			actionValue = Actions.valueOf(action);
		}catch(IllegalArgumentException e){
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, ERROR_ACTION_UNKNOWN);
		}

		if (!actionList.contains(actionValue)) {
			//SI LA ACCIÓN NO ESTÁ EN LA LISTA PARAMETRIZADA SE GENERA UN ERROR
			LOGGER.error(ERROR_ACTION_UNKNOWN);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, ERROR_ACTION_UNKNOWN);
		}

		final String subscriberId = SubscriberACLAdapter.getParameterValue(P_SUBSCRIBER_ID, taskType);
		printParameterValue(P_SUBSCRIBER_ID, subscriberId);
		validateParameter(P_SUBSCRIBER_ID, subscriberId, AdapterValidationType.NUMERIC, Boolean.TRUE);
		subscriberACLEntity.setSubscriberId(subscriberId);

		if (actionValue.equals(Actions.REMOVE_ALL) || actionValue.equals(Actions.GET_ALL)) {
			//NO SE NECESITA PARÁMETRO SUBSCRIBER_ACL_ID
			subscriberACLEntity.setSubscriberACLId(0);
		} else {
			//SE NECESITA PARÁMETRO SUBSCRIBER_ACL_ID
			final String subscriberAclId = SubscriberACLAdapter.getParameterValue(P_SUBSCRIBER_ACL_ID, taskType);
			printParameterValue(P_SUBSCRIBER_ACL_ID, subscriberAclId);
			validateParameter(P_SUBSCRIBER_ACL_ID, subscriberAclId, AdapterValidationType.NUMERIC, Boolean.TRUE);
			subscriberACLEntity.setSubscriberACLId(Long.parseLong(subscriberAclId));
		}

		request.setEntity(subscriberACLEntity);
		request.setAction(actionValue);
		return request;
	}

	/**
	 * Executes the method executeSQLSubscriberACL from driver class.
	 *
	 * @param driver the driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SubscriberACLDriver driver) throws AdapterException {
		final SubscriberACLResponse response = driver.executeSQLSubscriberACL(_request);
		return createResponse(response, _request.getAction());
	}

	/**
	 * Method responsible to creates the success response.
	 *
	 * @param responseAcl the response object.
	 * @param actions the action processed.
	 * @return the task response type
	 */
	private TaskResponseType createResponse(final SubscriberACLResponse responseAcl, final Actions actions) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(0);
		response.setResponseDescription(RESPONSE_DESCRIPTION_SUCCESS);
		if (actions.equals(Actions.GET)) {
			final ParameterArray parr = createParameterResponse(PARAMETER_EXISTS, responseAcl.getExists().toString());
			response.setParameters(parr);
		}else if (actions.equals(Actions.GET_ALL)){
			final ParameterArray parr = createParameterResponse(PARAMETER_ACL_IDS, generateListString(responseAcl.getEntity()));
			response.setParameters(parr);
		}
		return response;
	}

	/**
	 * Generate list string.
	 *
	 * @param entity the entity
	 * @return the string
	 */
	private String generateListString(List<SubscriberACLListEntity> entity) {
		StringBuffer list = new StringBuffer();
		String listValue = EMPTY_STRING;
		if(!entity.isEmpty()){
			for (SubscriberACLListEntity subscriberACLList : entity) {
				list.append(subscriberACLList.getSubscriberACLId()).append(LISTS_SEPARATOR);
			}
			listValue = list.substring(LIST_START_INDEX, list.length()- LIST_END_INDEX);
		}
		return listValue;
	}

	/**
	 * Creates the parameter response.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the parameter array
	 */
	private ParameterArray createParameterResponse(final String name, final String value) {
		final ParameterArray parr = new ParameterArray();
		final ParameterType param = new ParameterType();
		param.setName(name);
		param.setValue(value);
		parr.getParameter().add(param);
		return parr;
	}
}
