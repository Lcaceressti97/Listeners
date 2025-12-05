package hn.com.tigo.amsys.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.json.XML;
import org.w3c.dom.Document;

import hn.com.tigo.amsys.common.AmsysParameters;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * Abstract class required for https service drivers, and attribute entry.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @param <T>
 *            the generic type
 * @see
 * @since 8/05/2018 11:13:29 AM 2018
 */
public abstract class AbstractHttpDriver<T> {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractHttpDriver.class);

	/** The Constant contextResponse. */
	private static JAXBContext context;

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/**
	 * The {@link MessageFactory} instance, it's used for create the soap envelope.
	 */
	protected static MessageFactory messageFactory = ObjectFactoryCache.getInstance()
			.getMessageFactory(SOAPConstants.SOAP_1_2_PROTOCOL);

	/** Attribute that determine httpActive. */
	protected HttpAmsys amsysLowProcess;

	/** Attribute that determine httpInactive. */
	protected HttpAmsys activationsServices;

	/** Attribute that determine connections. */
	protected Map<String, ConnectionConfig> connections;

	static {
		try {
			context = objectFactoryCache.getJaxbContext("com.tigo.commons.basicrequest.v1.schema:"
					+ "com.tigo.commons.generalresponse.v1.schema:" + "com.tigo.commons.resources.additional.v1.schema:"
					+ "com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema:"
					+ "com.tigo.enterprise.businessentity.client.basic.v1.schema:"
					+ "com.tigo.enterprise.businessentity.client.collection.schema:"
					+ "com.tigo.enterprise.resources.parameters.simple.v1.schema:"
					+ "com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema:"
					+ "com.tigo.platform.activationsservices.getinactivenumberbymsisdnresponse.v1.schema:"
					+ "hn.tigo.commons.resources.generalresponse:" + "hn.tigo.commons.resources.parameters");
		} catch (JAXBException e) {
			LOGGER.error(AmsysConstantsDriver.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Instantiates a new abstract driver.
	 */
	public AbstractHttpDriver() {
	}

	/**
	 * Crear request http.
	 *
	 * @param jaxbClass
	 *            the object containing the request data.
	 * @param clazz
	 *            the clazz
	 * @param nameSpaceUri
	 *            the name space uri
	 * @param localPart
	 *            the local part
	 * @return the String containing the request xml.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String createHttpRequest(final T jaxbClass, final Class<T> clazz, final String nameSpaceUri,
			final String localPart) throws AdapterException {
		String response = null;

		try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final Marshaller marshaller = context.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			final Document document = objectFactoryCache.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			final JAXBElement<T> jaxbElement = new JAXBElement<T>(new QName(nameSpaceUri, localPart), clazz, null,
					jaxbClass);
			marshaller.marshal(jaxbElement, document);
			final SOAPMessage soapMessage = messageFactory.createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.writeTo(outputStream);
			response = new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
		} catch (JAXBException | SOAPException | IOException | ParserConfigurationException e) {
			LOGGER.error(
					AmsysConstantsDriver.CREATE_REQUEST_METHOD + AmsysConstantsDriver.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return response;
	}

	/**
	 * Gets the json response.
	 *
	 * @param response
	 *            the response
	 * @return the json response
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected JSONObject getJsonResponse(final String response) throws AdapterException {

		JSONObject xmlJSONObj = null;

		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final SOAPMessage message = messageFactory.createMessage(null, byteArrayInputStream);
			final Document responseDoc = message.getSOAPBody().extractContentAsDocument();
			xmlJSONObj = XML.toJSONObject(toString(responseDoc));
		} catch (IOException | SOAPException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return xmlJSONObj;
	}

	/**
	 * Validate response.
	 *
	 * @param responseDriver
	 *            the response driver
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void validateResponse(final TaskResponseType responseDriver) throws AdapterException {
		if (responseDriver.getResponseCode() != 0) {
			LOGGER.error(responseDriver.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseDriver.getResponseDescription(),
					String.valueOf(responseDriver.getResponseCode()), null);
		}
	}

	/**
	 * Creates the response.
	 *
	 * @param responseCode
	 *            the response code
	 * @param responseDescription
	 *            the response description
	 * @param param
	 *            the param
	 * @return the task response type
	 */
	protected TaskResponseType createResponse(final String responseCode, final String responseDescription,
			final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(responseCode));
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	/**
	 * Builds the new parameter for the ParameterArray class.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected ParameterType buildNewParameter(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}
	
	/**
	 * Gets the fault message.
	 *
	 * @param response the response
	 * @return the fault message
	 * @throws AdapterException the adapter exception
	 */
	protected String getFaultMessage(final String response) throws AdapterException {
		try {
			final JSONObject jsonObject = this.getJsonResponse(response);
			if (jsonObject.has(AmsysParameters.FAULT.getValue())) {
				final JSONObject fault = jsonObject.getJSONObject(AmsysParameters.FAULT.getValue());
				if (fault.has(AmsysParameters.FAULT_DETAIL.getValue())) {
					final JSONObject detail = fault.getJSONObject(AmsysParameters.FAULT_DETAIL.getValue());
					final JSONObject generalResponse = detail.getJSONObject(AmsysParameters.GENERAL_RESPONSE_INACTIVE_NUMBER.getValue());
					final String message = generalResponse.getString(AmsysParameters.MESSAGE.getValue());
					return message;
				}
			}
		} catch (AdapterException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		
		return null;
		
	}

	/**
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Replace header.
	 *
	 * @param requestJax
	 *            the request jax
	 * @return the string
	 */
	protected abstract String replaceHeader(String requestJax);

	/**
	 * To string.
	 *
	 * @param doc
	 *            the doc
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private String toString(final Document doc) throws AdapterException {

		String output = null;

		try {
			final StringWriter writer = new StringWriter();
			final Transformer transformer = objectFactoryCache.getTransformerFactory().newTransformer();
			transformer.transform(new DOMSource(doc), new StreamResult(writer));
			transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
			transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
			output = writer.getBuffer().toString();
		} catch (TransformerException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return output;
	}

	/**
	 * Sets the amsys low process.
	 *
	 * @param amsysLowProcess
	 *            the new amsys low process
	 */
	public void setAmsysLowProcess(HttpAmsys amsysLowProcess) {
		this.amsysLowProcess = amsysLowProcess;
	}

	/**
	 * Sets the activations services.
	 *
	 * @param activationsServices
	 *            the new activations services
	 */
	public void setActivationsServices(HttpAmsys activationsServices) {
		this.activationsServices = activationsServices;
	}

	/**
	 * Sets the connections.
	 *
	 * @param connections
	 *            the connections
	 */
	public void setConnections(Map<String, ConnectionConfig> connections) {
		this.connections = connections;
	}

}
