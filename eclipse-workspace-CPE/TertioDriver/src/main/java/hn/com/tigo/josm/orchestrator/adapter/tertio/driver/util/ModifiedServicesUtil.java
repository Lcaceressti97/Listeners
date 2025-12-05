package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ModifiedServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.Request;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ServiceChangeRequest;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;

/**
 * ModifiedServicesUtil this class has the methods for generating Activation request from the object.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:28:29 PM 2019
 */
public class ModifiedServicesUtil implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Gets the modified services.
	 *
	 * @param request the request
	 * @return the modified services
	 */
	public static String getModifiedServices(final ServiceChangeOperationRequest request) {
		final StringBuilder xmlCommand = new StringBuilder(TertioConstantsDriver.HEADER_REQUEST);
		xmlCommand.append(TertioConstantsDriver.BODY_REQUEST);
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

	/**
	 * Gets the service description modified.
	 *
	 * @param modifiedServices the modified services
	 * @return the service description modified
	 */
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
						+ modifiedServices.getServiceDescription().get(i).getServiceTag() + "\"" + ">"
						+ RequiredServiceUtil.getParameterDesc(modifiedServices.getServiceDescription(), i) + ""
						+ RequiredServiceUtil.getPersonalisation(modifiedServices.getServiceDescription(), i)
						+ " </ServiceDescription>");
			}
		}

		return parameters;

	}
	
	/**
	 * Gets the service change request.
	 *
	 * @param serviceChangeRequest the service change request
	 * @return the service change request
	 */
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
	
	/**
	 * Gets the list service change request.
	 *
	 * @param serviceChangeRequest the service change request
	 * @return the list service change request
	 */
	private static List<AdittionalParams> getListServiceChangeRequest(final ServiceChangeRequest serviceChangeRequest) {

		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
		additionalsParams.add(getAddParams("AlternateSubscriberKey", serviceChangeRequest.getAlternateSubscriberKey()));
		additionalsParams.add(getAddParams("Operation", serviceChangeRequest.getOperation()));
		additionalsParams.add(getAddParams("SubscriberKey", serviceChangeRequest.getSubscriberKey()));
		additionalsParams
				.add(getAddParams("NewAlternateSubscriberKey", serviceChangeRequest.getNewAlternateSubscriberKey()));
		additionalsParams.add(getAddParams("Refresh", serviceChangeRequest.getRefresh()));
		additionalsParams.add(getAddParams("NewSubscriberKey", serviceChangeRequest.getNewSubscriberKey()));

		return additionalsParams;

	}

	/**
	 * Gets the request.
	 *
	 * @param request the request
	 * @return the request
	 */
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
	
	/**
	 * Gets the list request.
	 *
	 * @param request the request
	 * @return the list request
	 */
	private static List<AdittionalParams> getListRequest(final Request request) {

		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();

		additionalsParams.add(getAddParams("OrderType", request.getOrderType()));
		additionalsParams.add(getAddParams("TransactionId", request.getTransactionId()));
		additionalsParams.add(getAddParams("SequenceNumber", request.getSequenceNumber()));

		return additionalsParams;

	}

	/**
	 * Gets the adds the params.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the adds the params
	 */
	private static AdittionalParams getAddParams(final String name, final String value) {

		AdittionalParams params = new AdittionalParams();
		params.setName(name);
		params.setValue(value);

		return params;

	}
}
