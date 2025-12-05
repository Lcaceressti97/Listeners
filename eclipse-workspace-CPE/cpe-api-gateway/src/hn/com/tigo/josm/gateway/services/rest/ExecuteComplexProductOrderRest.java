/**
 * ExecuteComplexProductOrderRest.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.gateway.services.rest.util.GatewayConstant;
import hn.com.tigo.josm.gateway.services.rest.util.Json;
import hn.com.tigo.josm.gateway.services.rest.util.ValidateComplexProductJSON;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;

import org.apache.log4j.Logger;

/**
 * ExecuteComplexProductOrderRest. This rest service class, accessible as
 * /complexproduct, publishes an execute method that validates a json request
 * using a regex expression and, if the validation is fulfilled, it pass an
 * complex order through gateway's executeOrder method.
 * 
 * This class implements Complex Order Rest interface, its execute method
 * factorize an order request and pass it to the gateway.
 * 
 * @author Juan Pablo Gomez<mailto:jgomezg@stefaninicolombia.com />
 * @version
 * @since 13/11/2014 09:05:25 AM 2014
 */
@Path("/complexproduct")
public class ExecuteComplexProductOrderRest extends AbstractComplexOrderRest {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ExecuteComplexProductOrderRest.class);

	/**
	 * Instantiates a new execute complex product order rest.
	 */
	public ExecuteComplexProductOrderRest() {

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
	public String execute(@Context final HttpServletRequest request, final String gsonComplexProduct) {

		LOGGER.info(new StringBuilder("Activate Complex Product Request Rest ").append(gsonComplexProduct));

		String jsonResponse = ATTRIBUTE_CODE + "\":0,\"" + ATTRIBUTE_MESSAGE
				+ "\":\"Gateway has not been initialized\"}";

		final InterfaceFactory interfaceFactory = new InterfaceFactory();
		final GatewayRemote gatewayRemote = interfaceFactory.getGatewayRemote();

		if (ValidateComplexProductJSON.validateRequest(gsonComplexProduct)) {
			try {
				final ComplexOrderRequest complexProductRequestOrder = (ComplexOrderRequest) Json.toObject(
						ComplexOrderRequest.class, gsonComplexProduct);

				final MetaOrderRequest metaOrderrequest = new MetaOrderRequest();
				metaOrderrequest.setComplexOrderRequest(complexProductRequestOrder);
				metaOrderrequest.setIpAddress(request != null ? request.getRemoteAddr() : "");
				metaOrderrequest.setUserPrincipal(request.getUserPrincipal() != null ? request.getUserPrincipal()
						.getName() : GatewayConstant.ANONYMOUS);

				final OrderResponse orderResponse = gatewayRemote.executeOrder(metaOrderrequest);
				jsonResponse = Json.toJson(orderResponse);

			} catch (GatewayException e) {
				LOGGER.info("context", e);
				jsonResponse = ATTRIBUTE_CODE + "\":" + e.getErrorCode() + ",\"" + ATTRIBUTE_MESSAGE + "\":\""
						+ e.getMessage() + "\"}";
			}

		} else {
			jsonResponse = ATTRIBUTE_CODE + "\":1,\"" + ATTRIBUTE_MESSAGE + "\":\"Input Request Invalid\"}";
		}
		LOGGER.info(new StringBuilder("Activate Complex Product Response Rest ").append(jsonResponse));

		return jsonResponse;
	}

}
