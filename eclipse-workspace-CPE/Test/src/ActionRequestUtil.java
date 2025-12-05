import java.io.Serializable;
import java.util.List;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ActionDescription;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ApplicationKey;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ApplicationKeys;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Key;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Request;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Testeo;

public class ActionRequestUtil implements Serializable {

	private static final long serialVersionUID = 1L;

	public static String getActionRequest(final Testeo request) {
		final StringBuilder xmlCommand = new StringBuilder(Testing.HEADER_REQUEST);
		xmlCommand.append(Testing.BODY_REQUEST_ACTION);
		return String
				.format(xmlCommand.toString(),
						request.getServiceRequestResponse().getServiceRequest().getServiceOrderType(),
						request.getServiceRequestResponse().getServiceRequest().getTransactionId(),
						getApplicationKeyList(request.getServiceRequestResponse().getServiceRequest()
								.getApplicationKeys().getApplicationKey()),
						request.getServiceRequestResponse().getServiceRequest().getPriority(),
						request.getServiceRequestResponse().getServiceRequest().getSuspendSeq(),
						request.getServiceRequestResponse().getServiceRequest().getRecovery(),
						request.getServiceRequestResponse().getServiceRequest().getRegionName(),
						request.getServiceRequestResponse().getServiceRequest().getReceivedTimestamp(),
						request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
								.getNumberOfRecords(),
						ModifiedServicesUtil.getRequest(request.getServiceRequestResponse().getServiceRequest()
								.getsOData().getServiceOrderRequests().getRequest()),
						getApplicationKeyValuesList(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest().getApplicationKeyValues().getkey()),
						getActionDescription(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest()));
	}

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

	private static StringBuilder getParameterAction(final List<ActionDescription> actionDescription, int i) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a < actionDescription.get(i).getParameterDesc().size(); a++) {
			parameters.append(" <ParameterDesc ParameterTag=\""
					+ actionDescription.get(i).getParameterDesc().get(a).getParameterTag() + "\"" + " ParameterValue=\""
					+ actionDescription.get(i).getParameterDesc().get(a).getParameterValue() + "\"" + "/>");
		}

		return parameters;

	}
	
	
	public static StringBuilder getApplicationKeyList(final List<ApplicationKey> applicationKey) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a <applicationKey.size(); a++) {
			parameters.append(" <ApplicationKey> <Name>"
					+ applicationKey.get(a).getName() +"</Name>"+"<Value>"
					+ applicationKey.get(a).getValue() +"</Value> </ApplicationKey>");
		}

		return parameters;

	}
	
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
