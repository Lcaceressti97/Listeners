package hn.com.tigo.josm.mobiquity.driver;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CREATE_REQUEST_METHOD;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.ERROR_GENERATE_JAXCONTEXT_CLASS;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;

import com.comviva.mfs.eig.sample.webservices.CashIN;
import com.comviva.mfs.eig.sample.webservices.CustREG;
import com.comviva.mfs.eig.sample.webservices.ReverseTransaction;
import com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema.MerchantPaymentRequest;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.util.MerchantGeneralResponse;

/**
 * Base class used to share functionality between the different drivers of the Mobiquity adapter.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 13, 2017
 */
public abstract class AbstractDriverBase {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(AbstractDriverBase.class);

	/** The Constant contextRequest. */
	protected static final JAXBContext contextRequest = initContextRequest();
	/** The Constant contextResponse. */
	protected static final JAXBContext contextResponse = initContextResponse();
	/** The Constant contextFault. */
	protected static final JAXBContext contextFault = initContextFault();
	/** The document fac. */
	protected DocumentBuilderFactory documentFac = null;
	/** The message factory. */
	protected MessageFactory messageFactory = null;

	/**
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Initialize the context request.
	 *
	 * @return the JAXB context
	 */
	private static JAXBContext initContextRequest() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(MerchantPaymentRequest.class, CashIN.class, CustREG.class, ReverseTransaction.class);
		} catch (JAXBException e) {
			LOGGER.error(ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
		}
		return context;
	}

	/**
	 * Initialize the context response.
	 *
	 * @return the JAXB context
	 */
	private static JAXBContext initContextResponse() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(hn.com.tigo.josm.mobiquity.util.MerchantPaymentResponse.class);
		} catch (JAXBException e) {
			LOGGER.error(ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
		}
		return context;
	}

	/**
	 * Initialize the context fault.
	 *
	 * @return the JAXB context
	 */
	private static JAXBContext initContextFault() {
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(MerchantGeneralResponse.class);
		} catch (JAXBException e) {
			LOGGER.error(ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
		}
		return context;
	}

	/**
	 * Parses the status code.
	 *
	 * @param status the status
	 * @return the int
	 */
	protected int parseStatusCode(String status) {
		int statusCode = -1;
		try{
			if(status != null && !"".equals(status)){
				statusCode = Integer.parseInt(status);
			}
		}catch(NumberFormatException e){
			LOGGER.error("Error al parsear status: " + e.getMessage(), e);
		}
		return statusCode;
	}

	/**
	 * Match pattern.
	 *
	 * @param data the data
	 * @param pattern the pattern
	 * @return the string
	 */
	protected String matchPattern(final String data, Pattern pattern) {
		Matcher matcher = pattern.matcher(data);
		return findValue(matcher);
	}

	/**
	 * Find value.
	 *
	 * @param matcher the matcher
	 * @return the string
	 */
	private String findValue(Matcher matcher) {
		while (matcher.find()) {
			return  matcher.group(2);
	    }
		return null;
	}

	/**
	 * Method responsible to Builds the new parameter for the ParameterArray class.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the parameter type
	 */
	protected ParameterType buildNewParameter(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Crear request http.
	 *
	 * @param claseJaxB the object containing the request data.
	 * @return the String containing the request xml.
	 * @throws AdapterException the adapter exception
	 */
	protected String crearRequestHttp(final Object claseJaxB) throws AdapterException{
		String respuesta = null;
		try{
			final Marshaller marshaller = contextRequest.createMarshaller();
			final Document document = documentFac.newDocumentBuilder().newDocument();
			marshaller.marshal(claseJaxB, document);
			final SOAPMessage soapMessage = messageFactory.createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			soapMessage.writeTo(outputStream);
			respuesta = new String(outputStream.toByteArray());
		} catch (JAXBException e) {
			LOGGER.error(CREATE_REQUEST_METHOD + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} catch (SOAPException e) {
			LOGGER.error(CREATE_REQUEST_METHOD + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} catch (IOException e) {
			LOGGER.error(CREATE_REQUEST_METHOD + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} catch (ParserConfigurationException e) {
			LOGGER.error(CREATE_REQUEST_METHOD + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		return respuesta;
	}

	/**
	 * Method responsible to Creates the response.
	 *
	 * @param responseCode the response code
	 * @param responseDescription the response description
	 * @param param the param
	 * @return the task response type
	 */
	protected TaskResponseType createDriverToAdapterResponse(final String responseCode, final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.valueOf(responseCode));
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	/**
	 * Method responsible to Creates the response.
	 *
	 * @param responseCode the response code
	 * @param responseDescription the response description
	 * @param param the param
	 * @return the task response type
	 */
	protected TaskResponseType createResponse(final int responseCode, final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription((responseDescription==null || "".equals(responseDescription)) ? "NO RESPONSE FOUND ON XML" : responseDescription);
		response.setParameters(param);
		return response;
	}
}
