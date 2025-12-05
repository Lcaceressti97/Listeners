/**
 * DeactivateProductRest.java
 * GatewayRest
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import hn.com.tigo.josm.common.order.EnumOrderType;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;

/**
 * DeactivateProductRest. This REST service class, accessible as
 * /deactivateproduct, publishes the execute method that validates a json
 * request using a regex expression, if the validation is fulfilled, it passes a
 * deactivation order through gateway's executeOrder method.
 * 
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version
 * @see
 * @since 10/10/2014 10:38:16 2014
 */
@Path("/deactivateproduct")
public class DeactivateProductRest extends AbstractOrderRest {

	
	
	/**
	 * Instantiates a new deactivate product rest.
	 */
	public DeactivateProductRest() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.tigo.josm.gateway.services.rest.AbstractOrderRest#execute(java.lang
	 * .String)
	 */
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Override
	public String execute(@Context final HttpServletRequest request, final String gSonProduct) {

		_gSonProduct = gSonProduct;
		_request = request;
		return executeGateway(EnumOrderType.DEACTIVATE);
		
	}

}
