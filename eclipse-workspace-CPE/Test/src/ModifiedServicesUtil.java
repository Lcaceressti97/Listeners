import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ModifiedServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Request;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.RequiredServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeRequest;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceOrderRequests;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Testeo;

public class ModifiedServicesUtil implements Serializable {

	private static final long serialVersionUID = 1L;

	public static String getModifiedServices(final Testeo request) {
		final StringBuilder xmlCommand = new StringBuilder(Testing.HEADER_REQUEST);
		xmlCommand.append(Testing.BODY_REQUEST);
		String xServices = null;
		
		if(request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
				.getRequest().getServiceChangeRequest().getModifiedServices() != null) {
		xServices = "<ModifiedServices>"
				+ getServiceDescriptionModified(request.getServiceRequestResponse().getServiceRequest().getsOData()
						.getServiceOrderRequests().getRequest().getServiceChangeRequest().getModifiedServices())
				+ "</ModifiedServices>";
		}
		return String
				.format(xmlCommand.toString(),
						request.getServiceRequestResponse().getServiceRequest().getServiceOrderType(),
						request.getServiceRequestResponse().getServiceRequest().getTransactionId(),
						ActionRequestUtil.getApplicationKeyList(request.getServiceRequestResponse().getServiceRequest()
								.getApplicationKeys().getApplicationKey()),
						request.getServiceRequestResponse().getServiceRequest().getPriority(),
						request.getServiceRequestResponse().getServiceRequest().getSuspendSeq(),
						request.getServiceRequestResponse().getServiceRequest().getRecovery(),
						request.getServiceRequestResponse().getServiceRequest().getRegionName(),
						request.getServiceRequestResponse().getServiceRequest().getReceivedTimestamp(),
						request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
								.getNumberOfRecords(),
						getRequest(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest()),
						ActionRequestUtil.getApplicationKeyValuesList(
								request.getServiceRequestResponse().getServiceRequest().getsOData()
										.getServiceOrderRequests().getRequest().getApplicationKeyValues().getkey()),
						getServiceChangeRequest(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest().getServiceChangeRequest()),
						xServices);
	}

	public static StringBuilder getServiceDescriptionModified(final ModifiedServices modifiedServices) {

		StringBuilder parameters = new StringBuilder();
		for (int i = 0; i < modifiedServices.getServiceDescription().size(); i++) {
			if(modifiedServices.getServiceDescription().get(i).getDelete()!=null) {
			parameters.append(" <ServiceDescription ServiceTag=\""
					+ modifiedServices.getServiceDescription().get(i).getServiceTag() + "\"" +" Delete=\""
					+ modifiedServices.getServiceDescription().get(i).getDelete()+ "\"" + ">"
					+ RequiredServiceUtil.getParameterDesc(modifiedServices.getServiceDescription(), i) + ""
					+ RequiredServiceUtil.getPersonalisation(modifiedServices.getServiceDescription(), i)
					+ " </ServiceDescription>");
			}else {
				parameters.append(" <ServiceDescription ServiceTag=\""
						+ modifiedServices.getServiceDescription().get(i).getServiceTag() + "\"" +">"
						+ RequiredServiceUtil.getParameterDesc(modifiedServices.getServiceDescription(), i) + ""
						+ RequiredServiceUtil.getPersonalisation(modifiedServices.getServiceDescription(), i)
						+ " </ServiceDescription>");
			}
		}

		return parameters;

	}
	
	public static StringBuilder getServiceChangeRequest(final ServiceChangeRequest serviceChangeRequest) {

		StringBuilder parameters = new StringBuilder();
			
			for (int i = 0; i < getListServiceChangeRequest(serviceChangeRequest).size(); i++) {
				if(getListServiceChangeRequest(serviceChangeRequest).get(i).getValue()!=null) {
				parameters.append(" "+getListServiceChangeRequest(serviceChangeRequest).get(i).getName()+"=\"" 
						+ getListServiceChangeRequest(serviceChangeRequest).get(i).getValue()+ "\"");
						
			    }
			}

		return parameters;

	}
	
	private static List<AdittionalParams> getListServiceChangeRequest(final ServiceChangeRequest serviceChangeRequest) {
		
			List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
				
additionalsParams.add(getAddParams("AlternateSubscriberKey",serviceChangeRequest.getAlternateSubscriberKey()));
			
			
			additionalsParams.add(getAddParams("Operation",serviceChangeRequest.getOperation()));
			
		
			additionalsParams.add(getAddParams("SubscriberKey",serviceChangeRequest.getSubscriberKey()));
			
		
			additionalsParams.add(getAddParams("NewAlternateSubscriberKey",serviceChangeRequest.getNewAlternateSubscriberKey()));
			
			additionalsParams.add(getAddParams("Refresh",serviceChangeRequest.getRefresh()));
			
			
			additionalsParams.add(getAddParams("NewSubscriberKey",serviceChangeRequest.getNewSubscriberKey()));
			
			return additionalsParams;
	


	}
	
	public static StringBuilder getRequest(final Request request) {

		StringBuilder parameters = new StringBuilder();
			
			for (int i = 0; i < getListRequest(request).size(); i++) {
				if(getListRequest(request).get(i).getValue()!=null) {
				parameters.append(" "+getListRequest(request).get(i).getName()+"=\"" 
						+ getListRequest(request).get(i).getValue()+ "\"");
						
			    }
			}

		return parameters;

	}
	
	private static List<AdittionalParams> getListRequest(final Request request) {
		
		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
			
		
		additionalsParams.add(getAddParams("OrderType",request.getOrderType()));
		
		
		additionalsParams.add(getAddParams("TransactionId",request.getTransactionId()));
		
		
		additionalsParams.add(getAddParams("SequenceNumber",request.getSequenceNumber()));
		
		
		return additionalsParams;



}
	
	private static AdittionalParams getAddParams(final String name, final String value) {

		AdittionalParams params = new AdittionalParams();
		params.setName(name);
		params.setValue(value);

		return params;

	}
}
