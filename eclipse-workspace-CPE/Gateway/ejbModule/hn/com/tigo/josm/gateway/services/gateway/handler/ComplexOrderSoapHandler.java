/**
 * GatewaySoapHandler.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway.handler;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import javax.xml.XMLConstants;
import javax.xml.namespace.QName;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import javax.xml.transform.dom.DOMSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPHandler;
import javax.xml.ws.handler.soap.SOAPMessageContext;

import org.apache.log4j.Logger;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

/**
 * GatewaySoapHandler class.
 * 
 * Class that implements all methods of the interface SOAPHandler, This handler
 * intercepts all messages passing through the web services gateway and validate
 * your structure.
 * 
 * @author Juan Pablo
 * @version 1.0
 * @see {@linkplain SOAPHandler}
 * @since 17/12/2014 14:00:59 2014
 */
public class ComplexOrderSoapHandler implements SOAPHandler<SOAPMessageContext> {

	/**
	 * This attribute will store an instance of log4j for GatewaySoapHandler
	 * class.
	 */
	private static final Logger LOGGER = Logger
			.getLogger(ComplexOrderSoapHandler.class);

	/**
	 * Attribute that determine a constant with the path of schema file for
	 * compare the service structure.
	 */
	private static final String SCHEMA_FILE = "/hn/com/tigo/josm/common/order/xsd/ComplexOrderRequest.xsd";

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.xml.ws.handler.Handler#handleMessage(javax.xml.ws.handler.
	 * MessageContext)
	 */
	@Override
	public boolean handleMessage(final SOAPMessageContext context) {

		final Boolean outbound = (Boolean) context
				.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

		if (!outbound) {
			LOGGER.info(new StringBuilder("Gateway executing SOAP Handler "));

			final SOAPMessage messageContext = context.getMessage();
			final SOAPPart soap = messageContext.getSOAPPart();
			SOAPBody body = null;

			try {
				final SOAPEnvelope envelope = soap.getEnvelope();
				body = envelope.getBody();
				final Node complexRequestOrder = body.getElementsByTagNameNS(
						"*", "complexOrderRequestInstance").item(0);
				final DOMSource source = new DOMSource(complexRequestOrder);
				final Schema schema = SchemaFactory.newInstance(
						XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(
						this.getClass().getResource(SCHEMA_FILE));
				final Validator validator = schema.newValidator();
				validator.validate(source);
			} catch (SAXException | IOException | SOAPException e) {
				LOGGER.error(e.getMessage().toString(), e);
				ValidationConstants.addTokenValidationHeader(context, e.getMessage());
			}
		}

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
	public boolean handleFault(final SOAPMessageContext context) {
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.xml.ws.handler.Handler#close(javax.xml.ws.handler.MessageContext)
	 */
	@Override
	public void close(final MessageContext context) {
		return;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.xml.ws.handler.soap.SOAPHandler#getHeaders()
	 */
	@Override
	public Set<QName> getHeaders() {
		return new HashSet<QName>();
	}

}
