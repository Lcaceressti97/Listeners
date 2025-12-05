package hn.com.tigo.josm.orchestrator.driver.home.operation;

import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import org.json.JSONObject;
import org.json.XML;

import com.google.gson.Gson;
import com.tigo.commons.basicrequest.v1.schema.BasicRequestType;
import com.tigo.commons.resources.additional.v1.schema.AdditionalType;
import com.tigo.commons.resources.additional.v1.schema.AdditionalsType;
import com.tigo.commons.resources.servicehome.GeneralResponseMessage;
import com.tigo.commons.resources.servicehome.ServiceHomePort;
import com.tigo.commons.resources.servicehome.ServiceHomeWsSOAPQSService;
import com.tigo.commons.resources.servicehome.v1.schema.CancelOrderRequestType;
import com.tigo.commons.resources.servicehome.v1.schema.CancelOrderResponse;
import com.tigo.commons.resources.servicehome.v1.schema.CloseOrderRequestType;
import com.tigo.commons.resources.servicehome.v1.schema.CloseOrderResponse;
import com.tigo.commons.resources.servicehome.v1.schema.CreateOrderRequestType;
import com.tigo.commons.resources.servicehome.v1.schema.CreateOrderResponse;
import com.tigo.commons.resources.servicehome.v1.schema.UninstallOrderRequestType;
import com.tigo.commons.resources.servicehome.v1.schema.UninstallOrderResponse;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

import hn.com.tigo.josm.orchestrator.driver.home.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.driver.home.model.JsonRequest;
import hn.com.tigo.josm.orchestrator.driver.home.utils.HomeConstantsDriver;

/**
 * The Class OTHomeProvisioningTaskOperations.
 * 
 * @author Laurent G. Cáceres
 * @version 1.0.0
 * @since 15/08/2022
 */
public class OTHomeProvisioningTaskOperations extends AbstractDriver<String> {

	/** Attribute that determine request. */
	private final String request;

	/**
	 * Instantiates a new String.
	 *
	 * @param request
	 *            the request
	 */
	public OTHomeProvisioningTaskOperations(final String request) {
		this.request = request;
	}

	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType responseDriver = null;
		final ParameterArray parameterArray = new ParameterArray();
		try {
			URL url = new URL(this.endpoint);

			final Gson gson = new Gson();
			final JsonRequest jsonRequest = gson.fromJson(request, JsonRequest.class);

			ServiceHomePort serviceHomeWsSOAPQSService = new ServiceHomeWsSOAPQSService(url)
					.getServiceHomeWsSOAPQSPort();

			BasicRequestType basicRequestType = new BasicRequestType();
			AdditionalsType additionalsType = new AdditionalsType();

			if (jsonRequest.getCreateOrderRequest() != null) {

				CreateOrderRequestType createOrderRequestType = new CreateOrderRequestType();

				for (int i = 0; i < jsonRequest.getCreateOrderRequest().getAdditionals().getAdditional().size(); i++) {
					AdditionalType additionalType = new AdditionalType();
					additionalType.setName(
							jsonRequest.getCreateOrderRequest().getAdditionals().getAdditional().get(i).getName());
					additionalType.setValue(
							jsonRequest.getCreateOrderRequest().getAdditionals().getAdditional().get(i).getValue());
					additionalsType.getAdditional().add(additionalType);
				}

				basicRequestType.setExternalApplicationID(
						jsonRequest.getCreateOrderRequest().getBasicRequest().getExternalApplicationID());
				basicRequestType.setExternalTransactionID(
						jsonRequest.getCreateOrderRequest().getBasicRequest().getExternalTransactionID());
				basicRequestType
						.setUtiReference(jsonRequest.getCreateOrderRequest().getBasicRequest().getUtiReference());

				createOrderRequestType.setAdditionals(additionalsType);
				createOrderRequestType.setBasicRequest(basicRequestType);

				CreateOrderResponse result = serviceHomeWsSOAPQSService.createOrder(createOrderRequestType);

				JAXBContext context = JAXBContext.newInstance(CreateOrderResponse.class);

				responseDriver = responseFinal(parameterArray, result, context,
						result.getGeneralResponse().getCode().getValue());

			} else if (jsonRequest.getCancelOrderRequest() != null) {

				CancelOrderRequestType cancelOrderRequestType = new CancelOrderRequestType();

				for (int i = 0; i < jsonRequest.getCancelOrderRequest().getAdditionals().getAdditional().size(); i++) {
					AdditionalType additionalType = new AdditionalType();
					additionalType.setName(
							jsonRequest.getCancelOrderRequest().getAdditionals().getAdditional().get(i).getName());
					additionalType.setValue(
							jsonRequest.getCancelOrderRequest().getAdditionals().getAdditional().get(i).getValue());
					additionalsType.getAdditional().add(additionalType);
				}

				basicRequestType.setExternalApplicationID(
						jsonRequest.getCancelOrderRequest().getBasicRequest().getExternalApplicationID());
				basicRequestType.setExternalTransactionID(
						jsonRequest.getCancelOrderRequest().getBasicRequest().getExternalTransactionID());
				basicRequestType
						.setUtiReference(jsonRequest.getCancelOrderRequest().getBasicRequest().getUtiReference());

				cancelOrderRequestType.setAdditionals(additionalsType);
				cancelOrderRequestType.setBasicRequest(basicRequestType);

				CancelOrderResponse result = serviceHomeWsSOAPQSService.cancelOrder(cancelOrderRequestType);

				JAXBContext context = JAXBContext.newInstance(CancelOrderResponse.class);

				responseDriver = responseFinal(parameterArray, result, context,
						result.getGeneralResponse().getCode().getValue());

			} else if (jsonRequest.getCloseOrderRequest() != null) {

				CloseOrderRequestType closeOrderRequestType = new CloseOrderRequestType();

				for (int i = 0; i < jsonRequest.getCloseOrderRequest().getAdditionals().getAdditional().size(); i++) {
					AdditionalType additionalType = new AdditionalType();
					additionalType.setName(
							jsonRequest.getCloseOrderRequest().getAdditionals().getAdditional().get(i).getName());
					additionalType.setValue(
							jsonRequest.getCloseOrderRequest().getAdditionals().getAdditional().get(i).getValue());
					additionalsType.getAdditional().add(additionalType);
				}

				basicRequestType.setExternalApplicationID(
						jsonRequest.getCloseOrderRequest().getBasicRequest().getExternalApplicationID());
				basicRequestType.setExternalTransactionID(
						jsonRequest.getCloseOrderRequest().getBasicRequest().getExternalTransactionID());
				basicRequestType
						.setUtiReference(jsonRequest.getCloseOrderRequest().getBasicRequest().getUtiReference());

				closeOrderRequestType.setAdditionals(additionalsType);
				closeOrderRequestType.setBasicRequest(basicRequestType);

				CloseOrderResponse result = serviceHomeWsSOAPQSService.closeOrder(closeOrderRequestType);

				JAXBContext context = JAXBContext.newInstance(CloseOrderResponse.class);

				JSONObject xmlJSONObj = XML.toJSONObject(jaxbObjectToXML(result, context));
				String jsonfinal = xmlJSONObj.toString(4);
				System.out.println(jsonfinal);

				responseDriver = responseFinal(parameterArray, result, context,
						result.getGeneralResponse().getCode().getValue());

			} else if (jsonRequest.getUninstallOrderRequest() != null) {

				UninstallOrderRequestType uninstallOrderRequestType = new UninstallOrderRequestType();

				for (int i = 0; i < jsonRequest.getUninstallOrderRequest().getAdditionals().getAdditional()
						.size(); i++) {
					AdditionalType additionalType = new AdditionalType();
					additionalType.setName(
							jsonRequest.getUninstallOrderRequest().getAdditionals().getAdditional().get(i).getName());
					additionalType.setValue(
							jsonRequest.getUninstallOrderRequest().getAdditionals().getAdditional().get(i).getValue());
					additionalsType.getAdditional().add(additionalType);
				}

				basicRequestType.setExternalApplicationID(
						jsonRequest.getUninstallOrderRequest().getBasicRequest().getExternalApplicationID());
				basicRequestType.setExternalTransactionID(
						jsonRequest.getUninstallOrderRequest().getBasicRequest().getExternalTransactionID());
				basicRequestType
						.setUtiReference(jsonRequest.getUninstallOrderRequest().getBasicRequest().getUtiReference());

				uninstallOrderRequestType.setAdditionals(additionalsType);
				uninstallOrderRequestType.setBasicRequest(basicRequestType);

				UninstallOrderResponse result = serviceHomeWsSOAPQSService.uninstallOrder(uninstallOrderRequestType);

				JAXBContext context = JAXBContext.newInstance(UninstallOrderResponse.class);

				JSONObject xmlJSONObj = XML.toJSONObject(jaxbObjectToXML(result, context));
				String jsonfinal = xmlJSONObj.toString(4);
				System.out.println(jsonfinal);

				responseDriver = responseFinal(parameterArray, result, context,
						result.getGeneralResponse().getCode().getValue());
			}

		} catch (GeneralResponseMessage | MalformedURLException | JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, HomeConstantsDriver.ERROR_MESSAGE);

		}
		validateResponse(responseDriver);
		return responseDriver;
	}

	private TaskResponseType responseFinal(final ParameterArray parameterArray, Object result, JAXBContext context,
			String codigo) {

		TaskResponseType responseDriver;
		JSONObject xmlJSONObj = XML.toJSONObject(jaxbObjectToXML(result, context));
		String jsonfinal = xmlJSONObj.toString(4);

		parameterArray.getParameter().add(buildNewParameter(HomeConstantsDriver.HTTP_CODE, codigo));
		parameterArray.getParameter().add(buildNewParameter(HomeConstantsDriver.JSON_RESPONSE, jsonfinal));

		responseDriver = createDriverToAdapterResponse(String.valueOf(HomeConstantsDriver.CODE_SUCCESSFUL),
				HomeConstantsDriver.TITLE_SUCCESSFUL, parameterArray);
		return responseDriver;
	}

	private static String jaxbObjectToXML(Object customer, JAXBContext context) {
		String xmlString = "";
		try {
			Marshaller m = context.createMarshaller();
			m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

			StringWriter sw = new StringWriter();
			m.marshal(customer, sw);
			xmlString = sw.toString();

		} catch (JAXBException e) {
			e.printStackTrace();
		}
		xmlString = xmlString.replaceAll("\\<\\?xml(.+?)\\?\\>", "").trim();
		xmlString = xmlString.replaceAll("ns1:", "").trim();
		return xmlString;
	}
}
