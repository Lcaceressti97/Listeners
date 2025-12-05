package hn.com.tigo.josm.orchestrator.ckg.driver.operations;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tigo.resource.ckg.v1.schema.GetCKGReqType;
import com.tigo.resource.ckg.v1.schema.GetCKGResType;
import com.tigo.resource.ckg.v1.schema.ObjectFactory;
import com.tigo.resource.ckg.v1.schema.OrderField;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver;

/**
 * CkgGetOperation This class defines the operation needed for CkgGetTask that
 * uses request Get from the web service.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
public class CkgGetOperation extends AbstractDriver {

	/** Attribute for the operation´s request */
	private final JAXBElement<GetCKGReqType> request;

	/**
	 * Instantiates CkgGetOperation.
	 *
	 * @param request
	 *            The request to use in the web service (Get).
	 */
	public CkgGetOperation(final GetCKGReqType request) {
		ObjectFactory objectFactory = new ObjectFactory();
		this.request = objectFactory.createGetCKGRequest(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.ckg.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		
		TaskResponseType response = null;
		final ParameterArray arrayParam = new ParameterArray();
		final String requestStr = createRequestHttp2(request);
		LOGGER.info(CkgConstantsDriverResponse.GET_METHOD + CkgConstantsDriverResponse.REQUEST_TOKEN + requestStr);
		final String soapBody = super.invoke(requestStr);
		LOGGER.info(CkgConstantsDriverResponse.GET_METHOD + CkgConstantsDriverResponse.RESPONSE_TOKEN + soapBody);
		final GetCKGResType result = getResult(soapBody);
		
		if (result == null) {
			response = createResponse(CkgConstantsDriverResponse.CODE_ERROR, CkgConstantsDriverResponse.ERROR_MESSAGE,
					arrayParam);
		} else {
			final String uti = result.getGeneralResponse().getUti().getValue();
			final String status = result.getGeneralResponse().getStatus().getValue();
			final String code = result.getGeneralResponse().getCode().getValue();
			final String message = result.getGeneralResponse().getMessage().getValue();

			if (CkgConstantsDriverResponse.CODE_EXITO_1.equals(code)) {
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_UTIL, uti));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_CODE, code));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_MESSAGE, message));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_STATUS, status));
				response = createResponse(CkgConstantsDriverResponse.CODE_SUCCESSFUL,
						CkgConstantsDriverResponse.TITLE_SUCCESSFUL, arrayParam);

				final OrderField orderFields = result.getOrderFields();
				if(orderFields != null && !orderFields.getOrderField().isEmpty()) {
					try {
						final String json = objectFactoryCache.getObjectMapper().writeValueAsString(orderFields.getOrderField());
						arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.JSON, json));
					} catch (JsonProcessingException e) {
						throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
					}
				}
			} else {
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_UTIL, uti));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_CODE, code));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_MESSAGE, message));
				arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.PARAM_STATUS, status));
				response = createResponse(CkgConstantsDriverResponse.CODE_SUCCESSFUL,
						CkgConstantsDriverResponse.TITLE_SUCCESSFUL, arrayParam);

				final OrderField orderFields = result.getOrderFields();
				if(orderFields != null && !orderFields.getOrderField().isEmpty()) {
					try {
						final String json = objectFactoryCache.getObjectMapper().writeValueAsString(orderFields.getOrderField());
						arrayParam.getParameter().add(buildParameterArray(CkgConstantsDriverResponse.JSON, json));
					} catch (JsonProcessingException e) {
						throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
					}
				}
				
			}
		}
		return response;
	}
	
	/**
	 * Method that allows to obtain the {@link GetCKGResType} object
	 * 
	 * @param response
	 *            service value
	 * @return a GetCKGResType instance object
	 * @throws AdapterException
	 *             if there are some i/o error
	 */
	private GetCKGResType getResult(final String response) throws AdapterException {

		JAXBElement<GetCKGResType> responseService = null;
		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final SOAPMessage message = objectFactoryCache.getMessageFactory(SOAPConstants.SOAP_1_2_PROTOCOL)
					.createMessage(null, byteArrayInputStream);
			final Unmarshaller unmarshaller = context.createUnmarshaller();
			responseService = unmarshaller.unmarshal(message.getSOAPBody().getFirstChild(), GetCKGResType.class);
		} catch (JAXBException | IOException | SOAPException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		return responseService.getValue();
	}

}
