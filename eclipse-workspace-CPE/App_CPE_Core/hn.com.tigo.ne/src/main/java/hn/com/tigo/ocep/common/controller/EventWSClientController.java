package hn.com.tigo.ocep.common.controller;


import hn.com.tigo.ocep.common.util.HttpConsumer;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.interfaces.NEController;
import hn.com.tigo.ocep.interfaces.NEModule;

import java.io.IOException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;

import javax.xml.ws.Service;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public abstract class EventWSClientController<I, O> implements NEController<String, String>, NEModule<I, O> {
	
	private static final Log LOGGER = LogFactory.getFactory().getInstance(EventWSClientController.class);
    
	protected Service service;
	
    protected String endPointService;
	
	private static HttpConsumer consumer;

	protected Map<String, String> _httpProperties;
    
    public EventWSClientController() {
    	
    }

    protected URL getURL() {

        URL url = null;
        try {
            url = new URL(endPointService);
        } catch (MalformedURLException e) {
            LOGGER.error("MalformedURLException :: " + e.getMessage(), e);
            LOGGER.error("URL :: " + getEndPointService());
        }
        return url;
    }
   
    @Override
    public abstract String invoke(final String xmlRequest) throws NotificationEngineException;


	public String invokeService(final String xmlRequest, final String keyXmlResponse) throws NotificationEngineException {
		String responseService = null;
		
		setHttpProperties();
		consumer = new HttpConsumer(endPointService, _httpProperties);
		
		try {
			consumer.invokeService(xmlRequest);
		} catch (IOException e) {
			LOGGER.error(e);
			throw new NotificationEngineException(e.getMessage(), e);
		}

		if(keyXmlResponse == null || keyXmlResponse.isEmpty()){
			responseService = consumer.getResultMessage();
		} else {
			responseService = consumer.getNodeElement(keyXmlResponse);
		}
	    
		return responseService;
	}
	
	public String getHost(){
	   String host = "UnknownHostException";
       try {
           host = InetAddress.getLocalHost().getHostAddress();
       } catch (UnknownHostException e) {
           LOGGER.error("UnknownHostException :: " +e.getMessage(), e);
       }
       return host;
   }
   
   public String getEndPointService() {
       return endPointService;
   }

   public void setEndPointService(String endPointService) {
       this.endPointService = endPointService;
   }
   
   public abstract void setHttpProperties();
   
   
}
