package hn.com.tigo.josm.orchestrator.adapter.rnp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.driver.AbstractDriver;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.http.HttpUrlConnection;
import hn.com.tigo.josm.common.interfaces.Closeable;
import hn.com.tigo.josm.orchestrator.adapter.rnp.dto.RnpInformation;
import hn.com.tigo.josm.orchestrator.adapter.rnp.utils.RnpDriverConstants;
import hn.com.tigo.josm.orchestrator.adapter.rnp.utils.RnpDriverUtils;

/**
 * The Class RNPDriver is a Driver Project which contains objects based on
 * Webservices objects and is used to create an object to invoke the RNP platform.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 21/05/2019 05:28:46 PM 2015
 */
public class RNPDriver extends AbstractDriver implements Closeable {

	/**
	 * Attribute that determine the value of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(RNPDriver.class);
	
	/**
	 * Attribute that determine the value of httpUrlConnection.
	 */
	private HttpUrlConnection httpUrlConnection;
	
	/**
	 * Attribute that determine a instance objectFactoryCache singleton.
	 */
	private ObjectFactoryCache objectFactoryCache;
	

	/**
	 * Construct method responsible to create the RNPDriver.java object.
	 * 
	 * @param endpoint
	 * @throws AdapterException
	 */
	public RNPDriver(final String endpoint, final int connectTimeOut, final int readTimeOut) throws AdapterException {
		super();
		setEndpoint(endpoint);
		objectFactoryCache = ObjectFactoryCache.getInstance();
		
		try {
			httpUrlConnection = new HttpUrlConnection(_endpoint);
			httpUrlConnection.setConnectTimeOut(connectTimeOut);
			httpUrlConnection.setReadTimeOut(readTimeOut);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, AdapterErrorCode.COMMUNICATION_ERROR.getMessage(), e);
		} 
		LOGGER.debug("RPNDriver has been created");
	}
	
	/**
	 * Method responsible to gets information from RPN platform.
	 * 
	 * @param numberId
	 * @return RnpInformation
	 * @throws AdapterException
	 */
	public RnpInformation getRnpInformation(final String numberId) throws AdapterException {
		RnpInformation rnpInformation = null;
		try {
			final String response = httpUrlConnection.sendPost(createSoapRequest(numberId), true);
			final SOAPMessage soapMessage  = getSoapMessageFromString(response);
			rnpInformation = RnpDriverUtils.generateOutputObject(soapMessage.getSOAPBody());
			LOGGER.info("RNP Information for" + numberId + "has been obtained");
		} catch (IOException | SOAPException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, AdapterErrorCode.COMMUNICATION_ERROR.getMessage(), e);
		} finally {
			closeConnection();
		}
		return rnpInformation;
	}
	
	
	/**
	 * Method responsible to close http connection.
	 */
	@Override
	public boolean closeConnection() {
		httpUrlConnection.disconnect();
		return true;
	}
	
	/**
	 * Method responsible to create the service request as XML String.
	 * 
	 * @param numberId
	 * @return Request formated
	 */
	private String createSoapRequest(final String numberId) {
		return String.format(RnpDriverConstants.REQUEST_TEMPLATE, RnpDriverConstants.ID_APP_VALUE, numberId);
	}
	
	/**
	 * Gets the soap message from string.
	 *
	 * @param xml the xml
	 * @return the soap message from string
	 * @throws SOAPException the SOAP exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	private SOAPMessage getSoapMessageFromString(final String xml) throws SOAPException, IOException {
		final MessageFactory messageFactory = objectFactoryCache.getMessageFactory();
	    return messageFactory.createMessage(new MimeHeaders(), new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
	}
	
	/**
	 * Method responsible to get the ObjectFactoryCache singleton.
	 * 
	 * @return ObjectFactoryCache instance
	 */
	public ObjectFactoryCache getObjectFactoryCache() {
		return objectFactoryCache;
	}
	
	
}
