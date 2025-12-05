/**
 * SellProductRest.java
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
 * SellProductRest. This rest service class, accessible as /sellproduct,
 * publishes the execute method that validates a json request using a regex
 * expression and, if the validation is fulfilled, it passes a sellproduct order
 * through gateway's executeOrder method.
 * 
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version
 * @see
 * @since 10/10/2014 10:40:13 2014
 */
@Path("/sellproduct")
public class SellProductRest extends AbstractOrderRest {

	/**
	 * Instantiates a new sell product rest.
	 */
	public SellProductRest() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gatewayservices.rest.AbstractOrderRest#execute(java.
	 * lang.String)
	 */
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Override
	public String execute(@Context final HttpServletRequest request, final String gSonProduct) {

		_gSonProduct = gSonProduct;
		_request = request;
		return executeGateway(EnumOrderType.SELL);
	}

}
