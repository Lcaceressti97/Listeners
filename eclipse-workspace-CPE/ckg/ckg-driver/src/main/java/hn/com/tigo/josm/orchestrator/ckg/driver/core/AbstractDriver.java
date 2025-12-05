package hn.com.tigo.josm.orchestrator.ckg.driver.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.Detail;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPFault;
import javax.xml.soap.SOAPMessage;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;

/**
 * AbstractDriver. 
 * This class provides the necessary context and methods to execute the tasks for the CkgDriver. 
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
public abstract class AbstractDriver {

	/** The constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** The constant for Jaxb context. */
	protected static JAXBContext context;

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Bridge for http connection methods.*/
	protected HttpCkg ckgHttp;

	/** Attribute that determine the task type.*/
	protected TaskRequestType taskType;

	/** Static block that initializes Jaxb context.
	 * 	 	@throws JAXBException if there is a problem when the context is initializing.
	 */
	static {
		try {
			context = objectFactoryCache.getJaxbContext(
					"com.tigo.enterprise.resources.parameters.simple.v1.schema:"
					+ "com.tigo.resource.ckg.v1.schema:"
					+ "hn.tigo.commons.resources.generalresponse:"
					+ "hn.tigo.commons.resources.parameters");
		} catch (JAXBException e) {
			LOGGER.error(CkgConstantsDriverResponse.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Instantiates a new abstract driver.
	 */
	public AbstractDriver() {
		
	}

	/**
	 * Method that creates Http request.
	 *
	 * @param jaxbClass
	 *            Object containing the request data.
	 * @return String containing the xml request.
	 * @throws AdapterException
	 *             Creates an adapter exception in one of the following cases:
	 *             <ul>
	 *             <li>JAXBException: If any unexpected problem occurs during the marshalling of the Jaxb object.</li>
	 *             <li>SOAPException: If the SOAP Body does not exist or cannot be retrieved.</li>
	 *             <li>IOException: If an I/O error occurs.</li>
	 *             <li>ParserConfigurationException:  If a DocumentBuilder cannot be created which satisfies the configuration requested.</li>
	 *             </ul>
	 */
	protected String createRequestHttp2(final Object jaxbClass) throws AdapterException {
		String response = null;

		try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final Marshaller marshaller = context.createMarshaller();
			final Document document = objectFactoryCache.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			marshaller.marshal(jaxbClass, document);
			final SOAPMessage soapMessage = objectFactoryCache.getMessageFactory(SOAPConstants.SOAP_1_2_PROTOCOL)
					.createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.writeTo(outputStream);
			response = new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
		} catch (JAXBException | SOAPException | IOException | ParserConfigurationException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return response;
	}

	/**
	 * Method that creates the response.
	 * 
	 * @param responseCode  
	 * 			Code for the response status.
	 * @param responseDescription    
	 * 			Description for the response status.
	 * @param param
	 * 			Parameters in the response body.
	 * @return TaskResponseType	
	 * 			The response.
	 */
	protected TaskResponseType createResponse(final int responseCode, final String responseDescription,final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}
	

	/**
	 * Method that builds a parameter for the ParameterArray class.
	 *
	 * @param name
	 *          Name for the new parameter.
	 * @param value
	 *          Value for the new parameter.
	 * @return ParameterType
	 * 			Parameter with the properties received in the method.
	 */
	protected ParameterType buildParameterArray(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}
	
	/**
	 * Method that finds a string depending on a given matcher.
	 *
	 * @param matcher
	 *            Matcher that contains the pattern to search.
	 * @return String founded that matches the pattern.
	 */
	protected String findValue(Matcher matcher) {
		while (matcher.find()) {
			return  matcher.group(2);	        
	    }
		return null;
	}
	
	/**
	 * Method that executes the Http invoke method and returns response.
	 *
	 * @param requestStr
	 *            Request to use in the http operations.
	 * @return response
	 * 			  Response obtained from the executed operation.
	 * @throws AdapterException 
	 */
	protected String invoke(final String requestStr) throws AdapterException {
		String response = null;
		try {
			response = ckgHttp.invoke(requestStr, StandardCharsets.UTF_8);
		} catch (HttpClientException e) {
			this.validateFault(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), String.valueOf(ckgHttp.getStatusCode()), null);
		}
		
		return response;
	}

	/**
	 * Method that throws AdapterException when method invoke catches a HttpClientException.
	 *
	 * @param response
	 *            Response obtained from the http operation.
	 * @throws AdapterException 
	 */
	private void validateFault(final String response) throws AdapterException {
		if(response!= null && !response.isEmpty()) {
			try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
					response.getBytes(StandardCharsets.UTF_8))) {
				final SOAPMessage message = ObjectFactoryCache.getInstance().getMessageFactory(SOAPConstants.SOAP_1_2_PROTOCOL).createMessage(null,
						byteArrayInputStream);
				final SOAPBody body = message.getSOAPBody();
				if (body.hasFault()) {
					final SOAPFault fault = body.getFault();
					final Detail detail = fault.getDetail();
					final Node responseDetail = detail.getChildNodes().item(0);
					if(responseDetail != null && responseDetail.hasChildNodes()) {
						final Node generalResponse = responseDetail.getChildNodes().item(0);
						final Node messageNode = getNode(generalResponse.getChildNodes(), "message");
						final Node codeNode = getNode(generalResponse.getChildNodes(), "code");
						throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, messageNode.getTextContent(), codeNode.getTextContent(), null);
					}
				}
			} catch (SOAPException | IOException e) {
				throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
			}
		}
	}
	
	/**
	 * Method that gets a node from a SOAPElement by its name.
	 *
	 * @param elementName
	 *            Name of the node to search.
	 * @return Node
	 * 			  Node that matches elementName.
	 */
	public Node getNode(final NodeList nodes, final String elementName) {
		for (int i = 0; i < nodes.getLength(); i++) {
			final Node node = nodes.item(i);
			if(node.getNodeName().contains(elementName)) {
				return node;
			}
		}
		return null;
	}
	

	/**
	 * Method that allows to execute an operation for the CkgDriver.
	 *
	 * @return TaskResponseType.
	 * 				The response given by the executed operation.
	 * @throws AdapterException
	 *              Thrown if a problem occurs during the operation.
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	
	/**
	 * Method that sets the ckghttp.
	 *
	 * @param ckgHttp
	 *            The Http connection.
	 */
	public void setHttpCkg(HttpCkg ckgHttp) {
		this.ckgHttp = ckgHttp;
	}


}
