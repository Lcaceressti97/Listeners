package hn.com.tigo.ocep.common;


import hn.com.tigo.ocep.exception.NotificationEngineException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;


public class ContextCache {
	
    private SOAPConnectionFactory _soapConnectionFactory;
    private MessageFactory _messageFactory;
    private InitialContext _initialContext;
    
    private static ContextCache _contextCache;
    
    private ContextCache() {
    		
    }
    
    public static ContextCache getInstance() {
    	if(_contextCache == null){
    		_contextCache = new ContextCache();
    	}
    	return _contextCache;
    }
    
	public SOAPConnectionFactory getSoapConnectionFactory() throws SOAPException {
		if(_soapConnectionFactory == null){
			_soapConnectionFactory = SOAPConnectionFactory.newInstance();
		}
		return _soapConnectionFactory;
	}

	public MessageFactory getMessageFactory() throws SOAPException {
		if(_messageFactory == null){
			_messageFactory = MessageFactory.newInstance();
		}
		return _messageFactory;
	}
	
	public InitialContext getInitialContext() throws NotificationEngineException, NamingException{
		if(_initialContext == null){
			_initialContext = new InitialContext();
		}
		return _initialContext;
	}

    
    

}
