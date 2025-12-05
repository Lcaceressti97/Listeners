package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util;

import java.io.Serializable;
import java.util.List;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ActionDescription;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ApplicationKey;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.Key;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.Request;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;

/**
 * ActionRequestUtil this class has the methods for generating Action request from the object.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:23:58 PM 2019
 */
public class ActionRequestUtil implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Gets the action request.
	 *
	 * @param request the request
	 * @return the action request
	 */
	public static String getActionRequest(final ServiceChangeOperationRequest request) {
		final StringBuilder xmlCommand = new StringBuilder(TertioConstantsDriver.HEADER_REQUEST);
		xmlCommand.append(TertioConstantsDriver.BODY_REQUEST_ACTION);
		return String
				.format(xmlCommand.toString(),
						request.getServiceRequestResponse().getServiceRequest().getServiceOrderType(),
						request.getServiceRequestResponse().getServiceRequest().getTransactionId(),getApplicationKeyList(request.getServiceRequestResponse().getServiceRequest().getApplicationKeys().getApplicationKey()),
						request.getServiceRequestResponse().getServiceRequest().getPriority(),
						request.getServiceRequestResponse().getServiceRequest().getSuspendSeq(),
						request.getServiceRequestResponse().getServiceRequest().getRecovery(),
						request.getServiceRequestResponse().getServiceRequest().getRegionName(),
						request.getServiceRequestResponse().getServiceRequest().getReceivedTimestamp(),
						request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
								.getNumberOfRecords(),
						ModifiedServicesUtil.getRequest(request.getServiceRequestResponse().getServiceRequest().getsOData()
										.getServiceOrderRequests().getRequest()),
						getApplicationKeyValuesList(request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
										.getRequest().getApplicationKeyValues().getkey()),
						getActionDescription(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest()));

	}

	/**
	 * Gets the action description.
	 *
	 * @param request the request
	 * @return the action description
	 */
	private static StringBuilder getActionDescription(final Request request) {

		StringBuilder parameters = new StringBuilder();
		for (int i = 0; i < request.getActionRequest().getActionDescription().size(); i++) {
			parameters.append(" <ActionDescription ActionTag=\""
					+ request.getActionRequest().getActionDescription().get(i).getActionTag() + "\"" + " Operation=\""
					+ request.getActionRequest().getActionDescription().get(i).getOperation() + "\""
					+ " SequenceNumber=\""
					+ request.getActionRequest().getActionDescription().get(i).getSequenceNumber() + "\"" + " >"
					+ getParameterAction(request.getActionRequest().getActionDescription(), i)
					+ " </ActionDescription>");
		}

		return parameters;

	}

	/**
	 * Gets the parameter action.
	 *
	 * @param actionDescription the action description
	 * @param i the i
	 * @return the parameter action
	 */
	private static StringBuilder getParameterAction(final List<ActionDescription> actionDescription, int i) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a < actionDescription.get(i).getParameterDesc().size(); a++) {
			parameters.append(" <ParameterDesc ParameterTag=\""
					+ actionDescription.get(i).getParameterDesc().get(a).getParameterTag() + "\"" + " ParameterValue=\""
					+ actionDescription.get(i).getParameterDesc().get(a).getParameterValue() + "\"" + "/>");
		}

		return parameters;

	}
	
	/**
	 * Gets the application key list.
	 *
	 * @param applicationKey the application key
	 * @return the application key list
	 */
	public static StringBuilder getApplicationKeyList(final List<ApplicationKey> applicationKey) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a <applicationKey.size(); a++) {
			parameters.append(" <ApplicationKey> <Name>"
					+ applicationKey.get(a).getName() +"</Name>"+"<Value>"
					+ applicationKey.get(a).getValue() +"</Value> </ApplicationKey>");
		}

		return parameters;

	}
	
	/**
	 * Gets the application key values list.
	 *
	 * @param key the key
	 * @return the application key values list
	 */
	public static StringBuilder getApplicationKeyValuesList(final List<Key> key) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a <key.size(); a++) {
			parameters.append(" <Key KeyName=\""
					+ key.get(a).getKeyName() + "\"" + " KeyValue=\""
					+ key.get(a).getKeyValue() + "\"" + "/>");
		}

		return parameters;

	}
}
