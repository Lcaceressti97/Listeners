package com.millicom.rm.api.webservices.util;

import javax.xml.ws.BindingProvider;

import com.millicom.rm.ws.reexecute.service.ReexecuteOutgoingMessagesWS;
import com.millicom.rm.ws.reexecute.service.ReexecuteOutgoingMessagesWS_Service;

/**
 * A factory for creating WebService objects.
 */
public class WebServiceFactory {

	/** Attribute that determine a Constant of REEXCUTE_OM_PROXY. */
	private final static ReexecuteOutgoingMessagesWS_Service REEXCUTE_OM_PROXY;

	/** Attribute that determine REEXCUTE_OM_PORT. */
	private static ReexecuteOutgoingMessagesWS REEXCUTE_OM_PORT;

	static {
		REEXCUTE_OM_PROXY = new ReexecuteOutgoingMessagesWS_Service(WebServiceFactory.class.getClassLoader()
				.getResource("ReexecuteOutgoingMessagesWS.wsdl"));
		REEXCUTE_OM_PORT = REEXCUTE_OM_PROXY.getReexecuteOutgoingMessagesWSPort();
	}

	/**
	 * Instantiates a new web service factory.
	 */
	public WebServiceFactory() {
	}

	/**
	 * Gets the port rom.
	 *
	 * @param url
	 *            the url
	 * @return the port rom
	 */
	public static ReexecuteOutgoingMessagesWS getPortRom(String url) {
		((BindingProvider) REEXCUTE_OM_PORT).getRequestContext().put(
				BindingProvider.ENDPOINT_ADDRESS_PROPERTY, url);
		return REEXCUTE_OM_PORT;
	}

}
