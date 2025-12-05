package hn.com.tigo.josm.mobiquity.driver;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.EMPTY_STRING;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_FAULT_TOKEN;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_FAULT_TOKEN_2;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_HEADER_SCHEMA_URL;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_OK_RESPONSE_HEADER_END;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_OK_RESPONSE_HEADER_START;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_OK_START_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_PARAMETER_SCHEMA_URL;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_REQUEST_SCHEMA_URL;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_RESPONSE_HEADER_END;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_RESPONSE_HEADER_START;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_START_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_V2_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MERCHANT_V3_TAG;

import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;

import org.apache.log4j.Logger;

import com.tigo.xmlns.mfs.merchantpaymentresponse.v1.schema.MerchantPaymentResponse;
import com.tigo.xmlns.mfs.merchantpaymentresponse.v1.schema.MerchantPaymentResponse.ResponseBody;
import com.tigo.xmlns.mfs.merchantpaymentresponse.v1.schema.MerchantPaymentResponse.ResponseBody.AdditionalResults;
import com.tigo.xmlns.responseheader.v3.GeneralResponseType;
import com.tigo.xmlns.responseheader.v3.ObjectFactory;
import com.tigo.xmlns.responseheader.v3.ResponseHeader;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.util.MerchantGeneralResponse;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.HttpMobiquity;

/**
 * Class responsible for initializing the components needed to execute the MerchantPayment method and handling the service response.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @param <T> the generic type
 * @since Sep 8, 2017
 */
public abstract class MerchantPaymentAbstractDriver<T> extends AbstractDriverBase {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(MerchantPaymentAbstractDriver.class);
	/** The request. */
	protected T request;
	/** The http service. */
	protected HttpMobiquity httpService;

	/**
	 * Instantiates a new merchant payment abstract driver.
	 *
	 * @param request the request
	 */
	public MerchantPaymentAbstractDriver(final T request) {
		this.request = request;
		try {
			messageFactory = MessageFactory.newInstance();
			documentFac = DocumentBuilderFactory.newInstance();
		} catch (SOAPException ex) {
			LOGGER.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Creates the http service and properties necessary for invoking the service.
	 *
	 * @param endpoint the endpoint
	 * @param connectionTimeout the connection timeout
	 * @param requestTimeout the request timeout
	 */
	protected void createHttpService(final String endpoint, final int connectionTimeout, final int requestTimeout) {
		try {
			final Map<String, String> httpProperties = new HashMap<String, String>();
			httpProperties.put("Content-Type", "text/xml; charset=utf-8");
			httpProperties.put("com.sun.xml.ws.connect.timeout", String.valueOf(connectionTimeout));
			httpProperties.put("com.sun.xml.ws.request.timeout", String.valueOf(requestTimeout));
			httpProperties.put("Connection", "Keep-Alive");
			httpService = new HttpMobiquity(endpoint, httpProperties);
		} catch (SOAPException ex) {
			LOGGER.error("Error al crear MerchantPaymentHttpService: " + ex.getMessage(), ex);
		}
	}

	/**
	 * Method responsible for parsing the response of the invocation of MerchantPayment.
	 *
	 * @param resultStr the result string
	 * @return the service response
	 * @throws AdapterException the adapter exception
	 */
	protected MerchantPaymentResponse getServiceResponse(final String resultStr) throws AdapterException {
		MerchantPaymentResponse respuesta = new MerchantPaymentResponse();
		if(resultStr.contains(MERCHANT_FAULT_TOKEN) || resultStr.contains(MERCHANT_FAULT_TOKEN_2)){
			//ES UN FAULT
			String faultStr = resultStr.substring(resultStr.indexOf(
					MERCHANT_RESPONSE_HEADER_START)+MERCHANT_RESPONSE_HEADER_START.length(), 
					resultStr.indexOf(MERCHANT_RESPONSE_HEADER_END));
			faultStr = faultStr.replace(MERCHANT_START_TAG, EMPTY_STRING);
			MerchantGeneralResponse responseHeaderMerchant = (MerchantGeneralResponse)obtenerFaultHttp(faultStr);
			respuesta = obtainResponseFault(responseHeaderMerchant);
		}else{
			//ES UNA RESPUESTA EXITOSA
			String responseTag = resultStr.substring(resultStr.indexOf(
					MERCHANT_OK_RESPONSE_HEADER_START), 
					resultStr.indexOf(MERCHANT_OK_RESPONSE_HEADER_END)+MERCHANT_OK_RESPONSE_HEADER_END.length());
			responseTag = responseTag.replace(MERCHANT_OK_START_TAG, EMPTY_STRING)
					.replace(MERCHANT_REQUEST_SCHEMA_URL, EMPTY_STRING)
					.replace(MERCHANT_HEADER_SCHEMA_URL, EMPTY_STRING)
					.replace(MERCHANT_PARAMETER_SCHEMA_URL, EMPTY_STRING)
					.replace(MERCHANT_V3_TAG, EMPTY_STRING).
					replace(MERCHANT_V2_TAG, EMPTY_STRING);
			hn.com.tigo.josm.mobiquity.util.MerchantPaymentResponse response = (hn.com.tigo.josm.mobiquity.util.MerchantPaymentResponse)obtenerRespuestaHttp(responseTag);
			respuesta = obtainResponseOk(response);
		}
		return respuesta;
	}

	/**
	 * Obtain response fault.
	 *
	 * @param responseHeaderMerchant the response header merchant
	 * @return the merchant payment response
	 */
	private MerchantPaymentResponse obtainResponseFault(final MerchantGeneralResponse responseHeaderMerchant){
		MerchantPaymentResponse respuesta = new MerchantPaymentResponse();
		GeneralResponseType responseHeader = new GeneralResponseType();
		ObjectFactory factory = new ObjectFactory();
		responseHeader.setCode(factory.createGeneralResponseTypeCode(responseHeaderMerchant.getCode()));
		responseHeader.setCodeType(factory.createGeneralResponseTypeCodeType(responseHeaderMerchant.getCodeType()));
		responseHeader.setCorrelationID(factory.createGeneralResponseTypeCorrelationID(responseHeaderMerchant.getCorrelationID()));
		responseHeader.setDescription(factory.createGeneralResponseTypeDescription(responseHeaderMerchant.getDescription()));
		responseHeader.setStatus(factory.createGeneralResponseTypeStatus(responseHeaderMerchant.getStatus()));
		ResponseHeader header = new ResponseHeader();
		header.setGeneralResponse(responseHeader);
		respuesta.setResponseHeader(header);
		return respuesta;
	}

	/**
	 * Obtener fault http.
	 *
	 * @param responseBody the response body
	 * @return the object
	 * @throws AdapterException the adapter exception
	 */
	private Object obtenerFaultHttp(final String responseBody) throws AdapterException{
		Object respuesta = null;
		try{
			Unmarshaller unmarshaller = contextFault.createUnmarshaller();
			StringReader reader = new StringReader(responseBody);
			respuesta = unmarshaller.unmarshal(reader);
		} catch (JAXBException e) {
			LOGGER.error("crearResponseHttp Error: " + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		return respuesta;
	}

	/**
	 * Obtain response ok.
	 *
	 * @param response the response
	 * @return the merchant payment response
	 */
	private MerchantPaymentResponse obtainResponseOk(final hn.com.tigo.josm.mobiquity.util.MerchantPaymentResponse response){
		MerchantPaymentResponse respuesta = new MerchantPaymentResponse();
		GeneralResponseType responseHeader = new GeneralResponseType();
		ResponseBody body = new ResponseBody();
		ObjectFactory factory = new ObjectFactory();
		hn.com.tigo.josm.mobiquity.util.GeneralResponseType responseHeaderMerchant = response.getResponseHeader().getGeneralResponse();
		hn.com.tigo.josm.mobiquity.util.ResponseBody responseBodyMerchant = response.getResponseBody();
		responseHeader.setCode(factory.createGeneralResponseTypeCode(responseHeaderMerchant.getCode()));
		responseHeader.setCodeType(factory.createGeneralResponseTypeCodeType(responseHeaderMerchant.getCodeType()));
		responseHeader.setCorrelationID(factory.createGeneralResponseTypeCorrelationID(responseHeaderMerchant.getCorrelationID()));
		responseHeader.setDescription(factory.createGeneralResponseTypeDescription(responseHeaderMerchant.getDescription()));
		responseHeader.setStatus(factory.createGeneralResponseTypeStatus(responseHeaderMerchant.getStatus()));
		ResponseHeader header = new ResponseHeader();
		header.setGeneralResponse(responseHeader);
		respuesta.setResponseHeader(header);
		body.setTxnId(responseBodyMerchant.getTxnId());
		body.setMessage(responseBodyMerchant.getMessage());
		AdditionalResults additionals = new AdditionalResults();
		for (com.tigo.xmlns.parametertype.v2.ParameterType parameter : responseBodyMerchant.getAdditionalResults().getParameterType()) {
			additionals.getParameterType().add(parameter);
		}
		body.setAdditionalResults(additionals);
		respuesta.setResponseBody(body);
		return respuesta;
	}

	/**
	 * Obtener respuesta http.
	 *
	 * @param responseBody the response body
	 * @return the object
	 * @throws AdapterException the adapter exception
	 */
	private Object obtenerRespuestaHttp(final String responseBody) throws AdapterException{
		Object respuesta = null;
		try{
			Unmarshaller unmarshaller = contextResponse.createUnmarshaller();
			StringReader reader = new StringReader(responseBody);
			respuesta = unmarshaller.unmarshal(reader);
		} catch (JAXBException e) {
			LOGGER.error("crearResponseHttp Error: " + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		return respuesta;
	}

	/**
	 * Gets the driver request object.
	 *
	 * @return the request
	 */
	public T getRequest() {
		return request;
	}
}
