package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util;

import java.io.Serializable;
import java.util.List;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.Personalisation;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.RequiredServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ServiceDescription;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;

/**
 * RequiredServiceUtil this class has the methods for generating different Activation request and delete request from the object.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:29:57 PM 2019
 */
public class RequiredServiceUtil implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Gets the required service.
	 *
	 * @param request the request
	 * @return the required service
	 */
	public static String getRequiredService(final ServiceChangeOperationRequest request) {
		final StringBuilder xmlCommand = new StringBuilder(TertioConstantsDriver.HEADER_REQUEST);
		String xServices = null;
		xmlCommand.append(TertioConstantsDriver.BODY_REQUEST);
		xServices = "<RequiredServices>"
				+ getServiceDescription(request.getServiceRequestResponse().getServiceRequest().getsOData()
						.getServiceOrderRequests().getRequest().getServiceChangeRequest().getRequiredServices())
				+ "</RequiredServices>";

		return String.format(xmlCommand.toString(),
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
				ModifiedServicesUtil.getRequest(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest()),
				ActionRequestUtil.getApplicationKeyValuesList(request.getServiceRequestResponse().getServiceRequest()
						.getsOData().getServiceOrderRequests().getRequest().getApplicationKeyValues().getkey()),	
				ModifiedServicesUtil.getServiceChangeRequest(request.getServiceRequestResponse().getServiceRequest().getsOData()
								.getServiceOrderRequests().getRequest().getServiceChangeRequest()),
				xServices);
	}

	/**
	 * Gets the service description.
	 *
	 * @param requiredServices the required services
	 * @return the service description
	 */
	public static StringBuilder getServiceDescription(final RequiredServices requiredServices) {

		StringBuilder parameters = new StringBuilder();
		for (int i = 0; i < requiredServices.getServiceDescription().size(); i++) {
			parameters.append(" <ServiceDescription ServiceTag=\""
					+ requiredServices.getServiceDescription().get(i).getServiceTag() + "\"" + ">"
					+ getParameterDesc(requiredServices.getServiceDescription(), i) + ""
					+ getPersonalisation(requiredServices.getServiceDescription(), i) + " </ServiceDescription>");
		}

		return parameters;

	}

	/**
	 * Gets the parameter desc.
	 *
	 * @param serviceDescription the service description
	 * @param i the i
	 * @return the parameter desc
	 */
	public static StringBuilder getParameterDesc(final List<ServiceDescription> serviceDescription, int i) {

		StringBuilder parameters = new StringBuilder();
		for (int a = 0; a < serviceDescription.get(i).getParameterDesc().size(); a++) {
			parameters.append(" <ParameterDesc ParameterTag=\""
					+ serviceDescription.get(i).getParameterDesc().get(a).getParameterTag() + "\""
					+ " ParameterValue=\"" + serviceDescription.get(i).getParameterDesc().get(a).getParameterValue()
					+ "\"" + "/>");
		}

		return parameters;

	}

	/**
	 * Gets the personalisation.
	 *
	 * @param serviceDescription the service description
	 * @param i the i
	 * @return the personalisation
	 */
	public static StringBuilder getPersonalisation(final List<ServiceDescription> serviceDescription, int i) {

		StringBuilder parameters = new StringBuilder();
		for (int b = 0; b < serviceDescription.get(i).getPersonalisation().size(); b++) {
			parameters.append(" <Personalisation PersonalisationTag=\""
					+ serviceDescription.get(i).getPersonalisation().get(b).getPersonalisationTag() + "\"" + ">"
					+ getParameterPersonalisation(serviceDescription.get(i).getPersonalisation(), b)
					+ " </Personalisation>");
		}

		return parameters;

	}

	/**
	 * Gets the parameter personalisation.
	 *
	 * @param list the list
	 * @param i the i
	 * @return the parameter personalisation
	 */
	public static StringBuilder getParameterPersonalisation(final List<Personalisation> list, int i) {

		StringBuilder parameters = new StringBuilder();
		if (!list.isEmpty()) {
			for (int c = 0; c < list.get(i).getParameterDesc().size(); c++) {
				parameters.append(" <ParameterDesc ParameterTag=\""
						+ list.get(i).getParameterDesc().get(c).getParameterTag() + "\"" + " ParameterValue=\""
						+ list.get(i).getParameterDesc().get(c).getParameterValue() + "\"" + "/>");

			}
			return parameters;
		}
		return parameters.append("");
	}

}
