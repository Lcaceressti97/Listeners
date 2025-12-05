package hn.com.tigo.josm.cbs.driver.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.ParserConfigurationException;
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

import hn.com.tigo.josm.cbs.driver.common.HttpCBS;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * AbstractDriver.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @param <T>
 *            the generic type
 * @see
 * @since 11/04/2018 11:01:10 AM 2018
 */
public abstract class AbstractDriver<T> {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** The Constant contextResponse. */
	private static JAXBContext context;

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** The cbs bc. */
	protected HttpCBS cbsBc;

	/** The cbs bb. */
	protected HttpCBS cbsBb;

	/** The cbs ar. */
	protected HttpCBS cbsAr;

	/** Attribute that determine taskType. */
	protected TaskRequestType taskType;

	static {
		try {
			context = objectFactoryCache.getJaxbContext(CbsDriverConstants.JAXBCONTEXT);
		} catch (JAXBException e) {
			LOGGER.error(CbsDriverConstants.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Instantiates a new abstract driver.
	 */
	public AbstractDriver() {
	}

	/**
	 * Crear request http.
	 *
	 * @param jaxbClass
	 *            the object containing the request data.
	 * @return the String containing the request xml.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String crearRequestHttp(final Object jaxbClass) throws AdapterException {
		String response = null;

		try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final Marshaller marshaller = context.createMarshaller();
			final Document document = objectFactoryCache.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			marshaller.marshal(jaxbClass, document);
			final SOAPMessage soapMessage = objectFactoryCache.getMessageFactory().createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.writeTo(outputStream);
			response = new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
		} catch (JAXBException | SOAPException | IOException | ParserConfigurationException e) {
			LOGGER.error(CbsDriverConstants.CREATE_REQUEST_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return response;
	}

	/**
	 * Gets the result.
	 *
	 * @param response
	 *            the response
	 * @param clazz
	 *            the clazz
	 * @return the result
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected T getResult(final String response, final Class<T> clazz) throws AdapterException {

		T responseService = null;
		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final SOAPMessage message = objectFactoryCache.getMessageFactory().createMessage(null,
					byteArrayInputStream);
			final Unmarshaller unmarshaller = context.createUnmarshaller();
			responseService = clazz.cast(unmarshaller.unmarshal(message.getSOAPBody().extractContentAsDocument()));

		} catch (JAXBException | IOException | SOAPException e) {
			LOGGER.error(CbsDriverConstants.CREATE_RESPONSE_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		return responseService;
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
			final SOAPMessage message = objectFactoryCache.getMessageFactory().createMessage(null,
					byteArrayInputStream);
			final Document responseDoc = message.getSOAPBody().extractContentAsDocument();
			xmlJSONObj = XML.toJSONObject(toString(responseDoc));
		} catch (IOException | SOAPException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return xmlJSONObj;
	}

	/**
	 * Validate service response.
	 *
	 * @param responseDriver
	 *            the response driver
	 * @return 
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected TaskResponseType validateResponse(final TaskResponseType responseDriver) throws AdapterException {
		if (responseDriver.getResponseCode() != 0) {
			LOGGER.error(responseDriver.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseDriver.getResponseDescription(),
					String.valueOf(responseDriver.getResponseCode()), null);
		}

		return responseDriver;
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
	protected TaskResponseType createDriverToAdapterResponse(final String responseCode,
			final String responseDescription, final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(responseCode));
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	/**
	 * Concatenates a list of values.
	 *
	 * @param args
	 *            the Objects args list separated by commas.
	 * @return the String with all concatenated values.
	 */
	protected String concatParam(final Object... args) {
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < args.length; i++) {
			buffer.append(String.valueOf(args[i]));
		}
		return buffer.toString();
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
	 * Obtener offerings validos.
	 *
	 * @param listaOfferings
	 *            the list of offerings separated by comma.
	 * @return the map
	 */
	protected Map<String, String> obtenerOfferingsValidos(final String listaOfferings) {
		Map<String, String> validos = new HashMap<String, String>();
		String[] offerigsValidos = listaOfferings.split(CbsDriverConstants.OFFERINGS_SEPARATOR);
		for (String offering : offerigsValidos) {
			validos.put(offering, offering);
		}
		return validos;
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
	 * Sets the cbs bc.
	 *
	 * @param cbsBc
	 *            the new cbs bc
	 */
	public void setCbsBc(HttpCBS cbsBc) {
		this.cbsBc = cbsBc;
	}

	/**
	 * Sets the cbs bb.
	 *
	 * @param cbsBb
	 *            the new cbs bb
	 */
	public void setCbsBb(HttpCBS cbsBb) {
		this.cbsBb = cbsBb;
	}

	/**
	 * Sets the cbs ar.
	 *
	 * @param cbsAr
	 *            the new cbs ar
	 */
	public void setCbsAr(HttpCBS cbsAr) {
		this.cbsAr = cbsAr;
	}

	/**
	 * Gets the task type.
	 *
	 * @return the task type
	 */
	public TaskRequestType getTaskType() {
		return taskType;
	}

	/**
	 * Sets the task type.
	 *
	 * @param taskType
	 *            the new task type
	 */
	public void setTaskType(TaskRequestType taskType) {
		this.taskType = taskType;
	}

}
