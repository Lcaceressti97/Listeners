package com.millicom.rm.api.webservices.util;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Set;

import javax.xml.namespace.QName;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPHandler;
import javax.xml.ws.handler.soap.SOAPMessageContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * SoapLoggingHandler.
 * 
 * @author Alexis Berrio
 * @version 1.0
 * @since 15/05/2015 09:49:26 AM 2015
 */
public class SoapLoggingHandler implements SOAPHandler<SOAPMessageContext> {

	/**
	 * The Constant _2.
	 */
	private static final String _2 = "2";

	/**
	 * The Constant XSLT_INDENT_AMOUNT.
	 */
	private static final String XSLT_INDENT_AMOUNT = "{http://xml.apache.org/xslt}indent-amount";

	/**
	 * The Constant YES.
	 */
	private static final String YES = "yes";

	/**
	 * The Constant OUTBOUND_MESSAGE.
	 */
	private static final String OUTBOUND_MESSAGE = "Outbound message: ";

	/**
	 * The Constant INBOUND_MESSAGE.
	 */
	private static final String INBOUND_MESSAGE = "Inbound message: ";
	
	/**
	 * The logger.
	 */
	private static final RMLogger logger = RMLoggerFactory.getLogger(SoapLoggingHandler.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.xml.ws.handler.soap.SOAPHandler#getHeaders()
	 */
	@Override
	public Set<QName> getHeaders() {
		return Collections.emptySet();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.xml.ws.handler.Handler#handleMessage(javax.xml.ws.handler.
	 * MessageContext)
	 */
	@Override
	public boolean handleMessage(SOAPMessageContext smc) {
		logToSystemOut(smc);
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.xml.ws.handler.Handler#handleFault(javax.xml.ws.handler.MessageContext
	 * )
	 */
	@Override
	public boolean handleFault(SOAPMessageContext smc) {
		logToSystemOut(smc);
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.xml.ws.handler.Handler#close(javax.xml.ws.handler.MessageContext)
	 */
	@Override
	public void close(MessageContext messageContext) {
	}

	/**
	 * Check the MESSAGE_OUTBOUND_PROPERTY in the context to see if this is an
	 * outgoing or incoming message. Write a brief message to the print stream
	 * and output the message. The writeTo() method can throw SOAPException or
	 * IOException
	 * 
	 * @param smc
	 *            the smc
	 */
	private void logToSystemOut(SOAPMessageContext smc) {

		Boolean outboundProperty = (Boolean) smc.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

		String type = INBOUND_MESSAGE;

		if (outboundProperty.booleanValue()) {
			type = OUTBOUND_MESSAGE;
		}

		SOAPMessage message = smc.getMessage();

		final StringWriter sw = new StringWriter();

		try {

			Transformer transformer = TransformerFactory.newInstance().newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, YES);
			transformer.setOutputProperty(XSLT_INDENT_AMOUNT, _2);

			transformer.transform(new DOMSource(message.getSOAPPart()), new StreamResult(sw));

		} catch (TransformerException e) {
			logger.error("Error...", e);
		} finally {
			close(sw);
		}

		logger.debug(SoapLoggingHandler.class.getName(), type + "\n" + sw.toString());
	}

	private void close(final StringWriter sw) {
		try {
			sw.close();
		} catch (IOException e) {
			logger.error("Error ", e);
		}
	}
}