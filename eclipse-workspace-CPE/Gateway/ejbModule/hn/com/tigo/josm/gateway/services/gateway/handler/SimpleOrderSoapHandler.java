package hn.com.tigo.josm.gateway.services.gateway.handler;

import java.io.IOException;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.xml.XMLConstants;
import javax.xml.namespace.QName;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPBodyElement;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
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
 * SimpleOrderSoapHandler.
 * 
 * Class that implements all methods of the interface SOAPHandler, This handler
 * intercepts all messages passing through the web services gateway and validate
 * your structure.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 12/05/2015 03:15:23 PM 2015
 */
public class SimpleOrderSoapHandler implements SOAPHandler<SOAPMessageContext> {

	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(SimpleOrderSoapHandler.class);
	
	/** Attribute that determine a Constant of SCHEMA_FILE. */
	private static final String SCHEMA_FILE = "/hn/com/tigo/josm/common/order/xsd/SimpleOrderRequest.xsd";
	
	/** Attribute that determine a Constant of VALIDATOR. */
	private static  Schema _schema;
	
	static{
		try {
			
			final SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
			URL src = SimpleOrderSoapHandler.class.getClassLoader().getResource(SCHEMA_FILE);
			if(src != null){
				_schema = factory.newSchema(src);
			}
			
		} catch (SAXException e) {
			LOGGER.error(e);
		}
		
	}
	
	/* (non-Javadoc)
	 * @see javax.xml.ws.handler.Handler#close(javax.xml.ws.handler.MessageContext)
	 */
	@Override
	public void close(MessageContext arg0) {
		LOGGER.info("");
	}

	/* (non-Javadoc)
	 * @see javax.xml.ws.handler.Handler#handleFault(javax.xml.ws.handler.MessageContext)
	 */
	@Override
	public boolean handleFault(SOAPMessageContext arg0) {
		return false;
	}

	/* (non-Javadoc)
	 * @see javax.xml.ws.handler.Handler#handleMessage(javax.xml.ws.handler.MessageContext)
	 */
	@Override
	public boolean handleMessage(SOAPMessageContext context) {
		
		
		final Boolean outbound  = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

		if(!outbound){
			LOGGER.info(new StringBuilder("Gateway executing SOAP Handler simpleOrder "));
			final SOAPMessage message = context.getMessage();
			SOAPBody body = null;
			try{
				body = message.getSOAPBody();
				final SOAPBodyElement root = (SOAPBodyElement)getChildElement(body);
				final Node request =  getChildElement(root);
				DOMSource source = new DOMSource(request);
				Validator validator = _schema.newValidator();

				if(validator !=null){
					validator.validate(source);	
				}
			} catch (SAXException | IOException | SOAPException e) {
				LOGGER.error(e.getMessage().toString(), e);
				ValidationConstants.addTokenValidationHeader(context, e.getMessage());
			} 

			
		}
		return true;
				
	}
	
	/**
	 * Gets the child element.
	 *
	 * @param root the root
	 * @return the child element
	 */
	@SuppressWarnings("unchecked")
	private Node getChildElement(SOAPElement root){
		
		final Iterator<Node> iter = root.getChildElements();
		Node node = null;
		Node elementNode = null;
		while(iter.hasNext()){
			node = iter.next();
			if(node.getNodeType() == Node.ELEMENT_NODE){
				elementNode = node;
				break;
			}
		}
		
		return elementNode;
	}
	
	
	/* (non-Javadoc)
	 * @see javax.xml.ws.handler.soap.SOAPHandler#getHeaders()
	 */
	@Override
	public Set<QName> getHeaders() {
		return new HashSet<QName>();
	}

}
