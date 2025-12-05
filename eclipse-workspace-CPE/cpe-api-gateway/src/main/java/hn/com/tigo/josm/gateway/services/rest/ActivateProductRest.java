/**
 * ActivateProductRest.java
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
 * ActivateProductRest. This rest service class, accessible as /activateproduct,
 * publishes the execute method that validates a json request using a regex
 * expression, if the validation is fulfilled, it passes an activation order
 * through gateway's executeOrder method.
 * 
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version 1.0.0
 * @since 10/10/2014 10:36:44 2014
 */
@Path("/activateproduct")
public class ActivateProductRest extends AbstractOrderRest {

	/**
	 * Instantiates a new activate product rest.
	 */
	public ActivateProductRest() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gatewayservices.rest.AbstractOrderRest#execute(java.lang
	 * .String)
	 */
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Override
	public String execute(@Context final HttpServletRequest request, final String gSonProduct) {

		_gSonProduct = gSonProduct;
		_request = request;
		return executeGateway(EnumOrderType.ACTIVATE);

	}

}
