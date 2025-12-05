/**
 * AbstractComplexOrderRest.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import hn.com.tigo.josm.common.interfaces.GatewayLocal;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

/**
 * AbstractComplexOrderRest.
 * This implementation is used by ExecuteComplexProductOrder as an abstract class.
 * 
 * @author Juan Pablo Gomez <mailto:jgomezg@stefaninicolombia.com />
 * @version 
 * @since 13/11/2014 09:02:09 AM 2014
 */
public abstract class AbstractComplexOrderRest implements ComplexOrderRest{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ExecuteComplexProductOrderRest.class);

	/** The Constant ATTRIBUTE_CODE. */
	protected static final String ATTRIBUTE_CODE = "{\"code";

	/** The Constant ATTRIBUTE_MESSAGE. */
	protected static final String ATTRIBUTE_MESSAGE = "message";
	
	/** Attribute that determine a Constant of the jndi of validate bean. */
	protected static final String JNDI_GATEWAY_ACTION_PRODUCT = "java:global.JOSM-1.0-SNAPSHOT.Gateway-1.0.Gateway!hn.com.tigo.josm.common.interfaces.GatewayLocal";

	/**
	 * Attribute that stores the interface of the implementation of
	 * GatewayLocal.
	 */
	protected  static    GatewayLocal _gatewayLocal;
	
	/** This block initialize a implementation of GatewayLocal. **/
	static {
		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			_gatewayLocal = serviceLocator.getService(JNDI_GATEWAY_ACTION_PRODUCT);
		} catch (ServiceLocatorException ex) {
			LOGGER.error("Failed to initialize the ejb jndi Gateway ", ex);
		}
		
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.gatewayservices.rest.OrderRest#execute(java.lang.String)
	 */
	@Override
	public abstract String execute(HttpServletRequest request, String gSonComplexProduct);

}
