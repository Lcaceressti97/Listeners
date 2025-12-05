package com.millicom.rm.api.webservices.util;

import java.util.List;

import javax.xml.ws.Binding;
import javax.xml.ws.BindingProvider;
import javax.xml.ws.handler.Handler;

/**
 * SoapLoggingHandlerFacade.
 * 
 * @author Alexis Berrio
 * @version 1.0
 * @since 15/05/2015 09:49:34 AM 2015
 */
public class SoapLoggingHandlerFacade {

	/**
	 * Sets the loggin handler. Warning: can register multiple handlers for the
	 * same service, invoked once for each instance of the service
	 * 
	 * @param provider
	 *            the new loggin handler
	 */
	@SuppressWarnings("rawtypes")
	public static void setLogginHandler(BindingProvider provider) {

		Binding binding = provider.getBinding();
		List<Handler> handlerChain = binding.getHandlerChain();
		handlerChain.add(new SoapLoggingHandler());
		binding.setHandlerChain(handlerChain);
	}

}
