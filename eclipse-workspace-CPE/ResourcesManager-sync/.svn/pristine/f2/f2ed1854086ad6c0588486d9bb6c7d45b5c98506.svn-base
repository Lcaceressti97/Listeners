package com.millicom.rm.sync.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;

import org.apache.commons.lang.time.DateFormatUtils;
import org.w3c.dom.Document;

import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;


/**
 * @author gquinones
 *
 */
public class SyncUtils {
	
	/**
	 * 
	 */
	private static final String ENCONDING = "UTF-8";
	
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(SyncUtils.class);
	
	/**
	 * Gets a SOAP message from a XML string
	 * 
	 * @param xml
	 * @return
	 * @throws SOAPException
	 * @throws IOException
	 */
	public static SOAPMessage getSoapMessageFromString(String xml) throws SOAPException, IOException {
		MessageFactory factory = MessageFactory.newInstance();
		SOAPMessage message = factory.createMessage(new MimeHeaders(),
				new ByteArrayInputStream(xml.getBytes(Charset.forName(ENCONDING))));
		return message;
	}

	/**
	 * Gets a XML document from a SOAP message
	 * 
	 * @param soapMsg
	 * @return
	 * @throws TransformerConfigurationException
	 * @throws TransformerException
	 * @throws SOAPException
	 * @throws IOException
	 */
	public static Document getDocument(SOAPMessage soapMsg) throws TransformerConfigurationException, TransformerException,
			SOAPException, IOException {
		Source src = soapMsg.getSOAPPart().getContent();
		TransformerFactory tf = TransformerFactory.newInstance();
		Transformer transformer = tf.newTransformer();
		DOMResult result = new DOMResult();
		transformer.transform(src, result);
		return (Document) result.getNode();
	}

	/**
	 * Gets a parameter value according to its key
	 * 
	 * @param parameters
	 * @param key
	 * @return
	 * @throws UnexpectedException 
	 */
	public static Object getParameterValue(Map<String, Object> parameters, String key) throws UnexpectedException {
		Object parameterValue = parameters.get(key);

		if (parameterValue == null) {
			throw new UnexpectedException("The value of the parameter "+key+" is null");
		}

		return parameterValue;
	}
	
	/**
	 * Validates if a parameter is empty or null
	 * @param parameter
	 * @param parameterName
	 * @throws SyncActionException
	 */
	public static void validateNotNullOrEmptyParameter(String parameter, String parameterName) throws SyncActionException{
		if(null == parameter|| parameter.isEmpty()){			
			throw new SyncActionException("Error. The parameter " +parameterName+" is null or empty");				
		}
	}
	
	/**
	 * Gets the current date in click format.
	 *
	 * @return the current date in click format
	 */
	public static String getCurrentDateInClickFormat(){
		return DateFormatUtils.format(new Date(), "yyyy-MM-dd'T'HH:mm:ss");
	}
	
	/**
	 * Generate new external ref id.
	 *
	 * @return the string
	 */
	public static String generateNewExternalRefId(){
		StringBuilder externalRefID = new StringBuilder();
		
		externalRefID.append(UUID.randomUUID().toString());
		externalRefID.append("-");
		externalRefID.append(Calendar.getInstance().getTimeInMillis());
		
		return externalRefID.toString();
	}
	
	/**
	 * To string.
	 *
	 * @param msg
	 *            the msg
	 * @return the string
	 */
	public static String toString(SOAPMessage msg){
		
		try {
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			msg.writeTo(out);
			return new String(out.toByteArray());
		} catch (SOAPException e) {
			LOGGER.error("Error... ", e);
			return null;
		} catch (IOException e) {
			LOGGER.error("Error...", e);
			return null;
		}
	}

}
