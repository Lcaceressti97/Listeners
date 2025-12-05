package hn.com.tigo.ocep.client.simpleordercontroller;

import hn.com.tigo.ocep.exception.NotificationEngineException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;

import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.AdditionalParameters;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.ActivateProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.ActivateProductResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.DeactivateProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.DeactivateProductResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.LoanProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.LoanProductResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.PurchaseProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.PurchaseProductResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SellProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SellProductResponse;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProductResponse;

/**
 * The Class ContextCache.
 *
 * @author Joseph Cooper
 * @version 1.0.0
 * @since Jun 28, 2016
 */
public class ContextCache {
	
    /** The _jaxb context. */
    private JAXBContext _jaxbContext;
    
    /** The _soap connection factory. */
    private SOAPConnectionFactory _soapConnectionFactory;
    
    /** The _message factory. */
    private MessageFactory _messageFactory;
    
    /** The _initial context. */
    private InitialContext _initialContext;
    
    /** The _context cache. */
    private static ContextCache _contextCache;
    
    /**
     * Instantiates a new context cache.
     */
    private ContextCache() {}
    
    /**
     * Gets the single instance of ContextCache.
     *
     * @return single instance of ContextCache
     */
    public static ContextCache getInstance() {
    	if(_contextCache == null){
    		_contextCache = new ContextCache();
    	}
    	return _contextCache;
    }
    
    /**
     * Inits the jaxb context.
     *
     * @throws JAXBException the JAXB exception
     */
    private void initJaxbContext() throws JAXBException {
    	  _jaxbContext = JAXBContext.newInstance(
                         DeactivateProduct.class,
                         SellProduct.class, 
                         LoanProduct.class, 
                         ActivateProduct.class,
                         PurchaseProduct.class, 
                         TransferProduct.class, 
                         AdditionalParameters.class,
                         OrderResponse.class,
                         TransferProductResponse.class,
                         ActivateProductResponse.class,
                         DeactivateProductResponse.class,
                         LoanProductResponse.class,
                         PurchaseProductResponse.class,
                         SellProductResponse.class);
        
    }
 
    /**
     * Gets the JAXB context.
     *
     * @return the JAXB context
     * @throws JAXBException the JAXB exception
     */
    public JAXBContext getJAXBContext() throws JAXBException {
    	if(_jaxbContext == null){
    		initJaxbContext();
    	}
        return _jaxbContext;
    }
    
	/**
	 * Gets the soap connection factory.
	 *
	 * @return the soap connection factory
	 * @throws SOAPException the SOAP exception
	 */
	public SOAPConnectionFactory getSoapConnectionFactory() throws SOAPException {
		if(_soapConnectionFactory == null){
			_soapConnectionFactory = SOAPConnectionFactory.newInstance();
		}
		return _soapConnectionFactory;
	}

	/**
	 * Gets the message factory.
	 *
	 * @return the message factory
	 * @throws SOAPException the SOAP exception
	 */
	public MessageFactory getMessageFactory() throws SOAPException {
		if(_messageFactory == null){
			_messageFactory = MessageFactory.newInstance();
		}
		return _messageFactory;
	}
	
	/**
	 * Gets the initial context.
	 *
	 * @return the initial context
	 * @throws NotificationEngineException the notification engine exception
	 * @throws NamingException the naming exception
	 */
	public InitialContext getInitialContext() throws NotificationEngineException, NamingException{
		if(_initialContext == null){
			_initialContext = new InitialContext();
		}
		return _initialContext;
	}
}