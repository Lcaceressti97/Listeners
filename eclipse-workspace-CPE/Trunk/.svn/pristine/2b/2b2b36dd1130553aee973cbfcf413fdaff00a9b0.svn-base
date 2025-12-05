/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.cpe.siebel.driver.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPFactory;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.json.XML;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import hn.com.tigo.cpe.siebel.driver.common.HttpConnector;
import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * The Class AbstractDriver, defines the drivers operations instance.
 *
 * @author David Diaz
 * @version 1.0
 * @param <T>            the generic driver type.
 * @since 11/05/2018 2:37 P.M.
 */
public abstract class AbstractDriver<T> extends AbstractDriverParameter {

	/**  The {@link Logger} constant instance. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/**  The {@link ObjectFactoryCache} instance. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** The {@link MessageFactory} instance, it's used for create the soap envelope. */
	protected static MessageFactory messageFactory = ObjectFactoryCache.getInstance().getMessageFactory();

	/** The {@link JAXBContext} instance, it's used for unmarshalling and marshalling. */
	protected JAXBContext jaxbContext;

	/**
	 * The {@link DocumentBuilderFactory} instance, it's used for create a
	 * {@link Document} objects from a specific XML string.
	 */
	protected DocumentBuilderFactory documentBuilderFactory;

	/**  The {@link HttpConnector} instance. */
	protected HttpConnector httpConnector;

	/**  The {@link HttpConnector} instance. */
	protected HttpConnector httpConnectorUSN;
	
	/** Attribute that determine httpConnectorGSCI. */
	protected HttpConnector httpConnectorGSCI;
	
	/** Attribute that determine httpConnectorGPI. */
	protected HttpConnector httpConnectorGPI;
	
	/** Attribute that determine httpConnectorGS. */
	protected HttpConnector httpConnectorGS;
	
	/** Attribute that determine httpConnectorAMQ. */
	protected HttpConnector httpConnectorAMQ;
	
	/** Attribute that determine httpConnectorAMU. */
	protected HttpConnector httpConnectorAMU;
	
	/** Attribute that determine httpConnectorUSR. */
	protected HttpConnector httpConnectorUSR;
	
	/** Attribute that determine userName. */
	protected String userName;
	
	/** Attribute that determine password. */
	protected String password;

	/**  The {@link TaskRequestType} instance. */
	protected TaskRequestType taskType;

	/**
	 * Instantiates a new AbstractDriver.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public AbstractDriver() throws AdapterException {
		documentBuilderFactory = objectFactoryCache.getDocumentBuilderFactory();

		try {
			jaxbContext = objectFactoryCache.getJaxbContext("com.tigo.bpel.process.siebel.activation.schema.v1");
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
	}

	/**
	 * Gets the JSON response from a string.
	 *
	 * @param response
	 *            the message response
	 * @return a {@link JSONObject} instance
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected JSONObject getJsonResponse(final String response) throws AdapterException {

		JSONObject xmlJSONObj = null;

		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final DocumentBuilderFactory factory = objectFactoryCache.getDocumentBuilderFactory();
			final DocumentBuilder builder = factory.newDocumentBuilder();
			final Document document = builder.parse(byteArrayInputStream);
			xmlJSONObj = XML.toJSONObject(toString(document));
		} catch (IOException | ParserConfigurationException | SAXException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return xmlJSONObj;
	}

	/**
	 * Validate the response.
	 *
	 * @param responseDriver
	 *            the instance of {@link TaskRequestType} with the output parameters
	 *            to be validated
	 * @return the instance of {@link TaskResponseType} with the valid parameters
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
	 * Return a {@link ParameterType} with the name and value.
	 *
	 * @param name
	 *            the parameter name
	 * @param value
	 *            the parameter value
	 * @return a instance of {@link ParameterType}
	 */
	protected ParameterType getParemeter(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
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
	 * Convert a document to {@link String} object.
	 *
	 * @param doc            the document to convert
	 * @return the string result
	 * @throws AdapterException             the adapter exception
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
	 * Gets a document from a driver type and operation specific.
	 *
	 * @param <A> the generic type
	 * @param genericType            the driver type instance
	 * @param operationClass            the operation class type
	 * @return the document
	 * @throws AdapterException             the adapter exception
	 */
	private <A> Document getDocument(final A genericType, Class<A> operationClass) throws AdapterException {

		Document document = null;

		try {
			document = documentBuilderFactory.newDocumentBuilder().newDocument();
			final Marshaller marshaller = jaxbContext.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			final JAXBElement<A> jaxbElement = new JAXBElement<A>(new QName("ActivationRequest"), operationClass,
					genericType);
			marshaller.marshal(jaxbElement, document);
		} catch (JAXBException | ParserConfigurationException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return document;
	}

	/**
	 * Gets the request from a driver type and operation specific.
	 *
	 * @param genericType
	 *            the generic type
	 * @param operationClass
	 *            the operation class
	 * @param transactionId
	 *            the id of transaction
	 * @return the request
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String getRequest(final T genericType, Class<T> operationClass, String transactionId)
			throws AdapterException {

		String result = null;

		try (final ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

			final SOAPMessage soapMessage = messageFactory.createMessage();
			final SOAPEnvelope soapEnvelope = soapMessage.getSOAPPart().getEnvelope();
			soapEnvelope.addAttribute(SOAPFactory.newInstance().createName("xmlns:v1"),
					"http://tigo.com/bpel/process/siebel/activation/schema/v1");
			soapEnvelope.addAttribute(SOAPFactory.newInstance().createName("xmlns:v11"),
					"http://tigo.com/entity/client/v1");
			soapEnvelope.addAttribute(SOAPFactory.newInstance().createName("xmlns:v12"),
					"http://tigo.com/common/parameter/v1");
			soapEnvelope.addAttribute(SOAPFactory.newInstance().createName("xmlns:v13"),
					"http://tigo.com/common/parameter/v1");
			soapEnvelope.addAttribute(SOAPFactory.newInstance().createName("xmlns:v2"),
					"http://tigo.com/common/header/transaction/v1");
			final SOAPHeader soapHeader = soapEnvelope.getHeader();
			SOAPHeaderElement soapHeaderElement = soapHeader.addHeaderElement(
					new QName("http://tigo.com/common/header/transaction/v1", "TransactionHeader", "v2"));
			Element utiElement = soapHeaderElement.addChildElement(new QName("UTI"));
			utiElement.setTextContent(String.valueOf(Calendar.getInstance().getTimeInMillis()));
			Element clientAppIdElement = soapHeaderElement.addChildElement(new QName("ClientApplicationId"));
			clientAppIdElement.setTextContent("CPE");
			Element clientTIdElement = soapHeaderElement.addChildElement(new QName("ClientTransactionId"));
			clientTIdElement.setTextContent(transactionId);
			final SOAPBody soapBody = soapEnvelope.getBody();
			final Document requestDoc = this.<T>getDocument(genericType, operationClass);
			final NodeList nodelist = requestDoc.getChildNodes();

			for (int i = 0; i < nodelist.getLength(); i++) {
				final Node node = soapBody.getOwnerDocument().importNode(nodelist.item(i), true);
				soapBody.appendChild(node);
			}

			soapMessage.writeTo(baos);
			result = new String(baos.toByteArray(), StandardCharsets.UTF_8);
			result = result.replaceAll("SOAP-ENV", "soap");
			result = result.replace("http://schemas.xmlsoap.org/soap/envelope/",
					"http://www.w3.org/2003/05/soap-envelope");
			result = result.replace(
					" xmlns:ns2=\"http://tigo.com/entity/client/v1\" xmlns:ns3=\"http://tigo.com/common/parameter/v1\" xmlns:ns4=\"http://tigo.com/common/result/v1\" xmlns:ns5=\"http://tigo.com/bpel/process/siebel/activation/schema/v1\"",
					"");
			result = result.replace(" xmlns=\"http://tigo.com/common/header/transaction/v1\"", "");
			result = result.replace("ActivationRequest", "v1:ActivationRequest");
			result = result.replace("ns2", "v11");
			result = result.replace("ns3", "v13");
		} catch (DOMException | SOAPException | IOException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return result;
	}

	/**
	 * Generate a response for a CPE's adapter compliance.
	 *
	 * @param serviceResponse
	 *            the service response
	 * @param responseOperation
	 *            the response operation
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected TaskResponseType generateResponse(final String serviceResponse, final String responseOperation)
			throws AdapterException {

		final TaskResponseType taskResponseType = new TaskResponseType();
		final ParameterArray parameterArray = new ParameterArray();
		final JSONObject jsonResponse = getJsonResponse(serviceResponse);
		if (jsonResponse != null && jsonResponse.has(SiebelDriverConstants.ROOT_RESPONSE)) {
			final JSONObject generalResponse = jsonResponse.getJSONObject(SiebelDriverConstants.ROOT_RESPONSE);
			if (generalResponse != null && generalResponse.has(SiebelDriverConstants.ROOT_RESPONSE_BODY)) {
				final JSONObject generalResponseBody = generalResponse
						.getJSONObject(SiebelDriverConstants.ROOT_RESPONSE_BODY);
				final JSONObject generalResponseOperation = generalResponseBody.getJSONObject(responseOperation);
				final JSONObject resultData = generalResponseOperation
						.getJSONObject(SiebelDriverConstants.ROOT_RESULT_DATA);
				final String status = resultData.getString(SiebelDriverConstants.ROOT_STATUS);
				final String uti = resultData.getString(SiebelDriverConstants.ROOT_UTI);
				final String message = resultData.getString(SiebelDriverConstants.ROOT_MESSAGE);
				final String code = resultData.getString(SiebelDriverConstants.ROOT_CODE);
				parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.CODE, code));
				parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.MESSAGE, message));
				parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.STATUS, status));
				parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.UTI, uti));
			}
		}

		taskResponseType.setResponseCode(SiebelResponse.SUCCES.getCode());
		taskResponseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
		taskResponseType.setParameters(parameterArray);

		return validateResponse(taskResponseType);
	}
	

	/**
	 * Gets the chain.
	 *
	 * @param result the result
	 * @param start the start
	 * @param end the end
	 * @return the chain
	 */
	protected String getChain(final String result, final String start, final String end) {

		int chainStart = result.indexOf(start);
		chainStart = chainStart + start.length();
		int chainEnd = result.indexOf(end);
		return result.substring(chainStart, chainEnd);
	}
	
	/**
	 * Sets the created instance from driver of {@link HttpConnector} for activation
	 * service.
	 *
	 * @param httpConnector            the new {@link HttpConnector} instance
	 */
	public void setHttpConnector(final HttpConnector httpConnector) {
		this.httpConnector = httpConnector;
	}

	/**
	 * Sets the created instance from driver of {@link HttpConnector} for update
	 * status notification service.
	 *
	 * @param httpConnectorUSN            the new {@link HttpConnector} instance
	 */
	public void setHttpConnectorUSN(final HttpConnector httpConnectorUSN) {
		this.httpConnectorUSN = httpConnectorUSN;
	}

	
	/**
	 * Sets the http connector GSCI.
	 *
	 * @param httpConnectorGSCI the new http connector GSCI
	 */
	public void setHttpConnectorGSCI(HttpConnector httpConnectorGSCI) {
		this.httpConnectorGSCI = httpConnectorGSCI;
	}

	
	/**
	 * Sets the http connector GPI.
	 *
	 * @param httpConnectorGPI the new http connector GPI
	 */
	public void setHttpConnectorGPI(HttpConnector httpConnectorGPI) {
		this.httpConnectorGPI = httpConnectorGPI;
	}


	/**
	 * Sets the http connector GS.
	 *
	 * @param httpConnectorGS the new http connector GS
	 */
	public void setHttpConnectorGS(HttpConnector httpConnectorGS) {
		this.httpConnectorGS = httpConnectorGS;
	}

	/**
	 * Sets the http connector AMQ.
	 *
	 * @param httpConnectorAMQ the new http connector AMQ
	 */
	public void setHttpConnectorAMQ(HttpConnector httpConnectorAMQ) {
		this.httpConnectorAMQ = httpConnectorAMQ;
	}

	/**
	 * Sets the http connector AMU.
	 *
	 * @param httpConnectorAMU the new http connector AMU
	 */
	public void setHttpConnectorAMU(HttpConnector httpConnectorAMU) {
		this.httpConnectorAMU = httpConnectorAMU;
	}
	
	/**
	 * Sets the http connector USR.
	 *
	 * @param httpConnectorUSR the new http connector USR
	 */
	public void setHttpConnectorUSR(HttpConnector httpConnectorUSR) {
		this.httpConnectorUSR = httpConnectorUSR;
	}
	/**
	 * Sets the user name.
	 *
	 * @param userName the new user name
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * Sets the password.
	 *
	 * @param password the new password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	
	

}
