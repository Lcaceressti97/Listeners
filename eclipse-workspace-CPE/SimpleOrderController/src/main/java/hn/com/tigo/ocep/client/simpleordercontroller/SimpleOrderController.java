package hn.com.tigo.ocep.client.simpleordercontroller;

import hn.com.tigo.ocep.common.controller.EventWSClientController;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

/**
 * The Class SimpleOrderController.
 *
 * @author Oscar Sevilla, Joseph Cooper
 * @version 1.0.0
 * @param <I> the generic type
 * @param <O> the generic type
 * @since Jun 28, 2016
 */
public abstract class SimpleOrderController<I,O> extends EventWSClientController<I, O> {
	
	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(SimpleOrderController.class);
	
	/** The _context cache. */
	private ContextCache _contextCache;
	
	/** The key xml response. */
	private String keyXMLResponse;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.ne.inteface.NEModule#createGeneralRequest(java.lang.Object)
	 */
	@Override
	public String createGeneralRequest(final I requestObject){
        String result = null;
        _contextCache = ContextCache.getInstance();
		try {
			JAXBContext context = _contextCache.getJAXBContext();
	    	final Marshaller marshaller = context.createMarshaller();
	    	Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
	    	marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
	        marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
	        marshaller.marshal(requestObject, document);
	        SOAPMessage soapMessage = MessageFactory.newInstance().createMessage();
	        soapMessage.getSOAPBody().addDocument(document);
	        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			soapMessage.writeTo(outputStream);
			result = new String(outputStream.toByteArray());
		} catch (JAXBException | SOAPException | ParserConfigurationException | IOException e) {
			result = e.getMessage();
			LOGGER.error(String.format("CreateGeneralRequestError :: %s", e.getMessage()), e);
		}
        return result;
    }
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.ne.inteface.NEModule#createGeneralResponse(java.lang.String)
	 */
	@Override
	public O createGeneralResponse(final String responseString){
		O response = null;
        try {
             JAXBContext context = _contextCache.getJAXBContext();
             final Unmarshaller marshaller = context.createUnmarshaller();
             String node = getNodeElement(responseString, keyXMLResponse);
             if(node == null){
            	 node = responseString;
             }
             final StringReader reader = new StringReader(node);
             final StreamSource source = new StreamSource(reader);
             Class<O> outputClass = null;
             JAXBElement<O> jaxbElement = marshaller.unmarshal(source, outputClass);
             response = jaxbElement.getValue();
        } catch (JAXBException | NotificationEngineException e) {
        	LOGGER.error(String.format("CreateGeneralResponseError :: %s", e.getMessage()), e);
        }
        return response;
	}
	
	/**
	 * Gets the node element.
	 *
	 * @param xmlResponse the xml response
	 * @param elementName the element name
	 * @return the node element
	 * @throws NotificationEngineException the notification engine exception
	 */
	private String getNodeElement(final String xmlResponse, final String elementName) throws NotificationEngineException{
		String nodeElement = null;
		SOAPBody soapBody;
		try {
			soapBody = convertToSoapBody(xmlResponse);
			final NodeList resHeader = soapBody.getElementsByTagName(elementName);
			if (resHeader!= null && resHeader.getLength() > 0) {
				nodeElement = resHeader.item(0).toString();
			}
		} catch (IOException | SOAPException e) {
			throw new NotificationEngineException(e.getMessage(), e);
		}
		
		return nodeElement;
	}
	
	/**
	 * Convert to soap body.
	 *
	 * @param xmlResponse the xml response
	 * @return the SOAP body
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws SOAPException the SOAP exception
	 */
	private SOAPBody convertToSoapBody(final String xmlResponse) throws IOException, SOAPException {
		final InputStream is = new ByteArrayInputStream(xmlResponse.getBytes(StandardCharsets.UTF_8));
		final SOAPMessage message = _contextCache.getMessageFactory().createMessage(null, is);
		SOAPBody body = message.getSOAPBody();
	    return body;
	}
	
	/** The message factory. */
	private static MessageFactory messageFactory;
    
    /**
     * Gets the new instance message factory.
     *
     * @return the new instance message factory
     */
    public static MessageFactory getNewInstanceMessageFactory() {
        if(messageFactory == null) {
            try{
                messageFactory = MessageFactory.newInstance();
            } catch (SOAPException e) {
            	LOGGER.error(String.format("CreateMessageFactoryError :: %s", e.getMessage()), e);
            }
        }
        return messageFactory;
    }
    
    /** The _doc factory. */
    private static DocumentBuilderFactory _docFactory;
    
    /**
     * Gets the new instance document builder factory.
     *
     * @return the new instance document builder factory
     */
    public static DocumentBuilderFactory getNewInstanceDocumentBuilderFactory() {
        if(_docFactory == null) {
            _docFactory =DocumentBuilderFactory.newInstance();
        }
        return _docFactory;
    }

	/**
	 * @return the keyXMLResponse
	 */
	public String getKeyXMLResponse() {
		return keyXMLResponse;
	}

	/**
	 * @param keyXMLResponse the keyXMLResponse to set
	 */
	public void setKeyXMLResponse(String keyXMLResponse) {
		this.keyXMLResponse = keyXMLResponse;
	}
}