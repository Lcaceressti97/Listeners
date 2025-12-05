/**
 * ExecuteComplexProductOrder.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.gateway.services.gateway.handler.ValidationConstants;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.HandlerChain;
import javax.jws.WebService;
import javax.servlet.http.HttpServletRequest;
import javax.xml.ws.WebServiceContext;
import javax.xml.ws.handler.MessageContext;

import org.apache.log4j.Logger;

/**
 * ExecuteComplexProductOrder.
 * 
 * This class is the implementation of the interface {@link Complex Order} and
 * runs the different orders types complex.
 *
 * @author Juan Pablo Gomez
 * @version 1.0
 * @since 10/11/2014 12:38:50 PM
 */
@Stateless
@WebService(portName = "ExecuteComplexOrderPort", serviceName = "ExecuteComplexOrderService", endpointInterface = "hn.com.tigo.josm.gateway.services.gateway.ComplexOrder")
@HandlerChain(file = "complexorder-soap-handler.xml")
public class ExecuteComplexOrder implements ComplexOrder {

	/**
	 * This attribute will store an instance of log4j for GatewaySoapHandler
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ExecuteComplexOrder.class);

	/**
	 * Attribute that determine the session bean for a {@link GatewayRemote}
	 * interface.
	 */
	@EJB
	private GatewayRemote gateway;

	/** Attribute that determine the context of the web services. */
	@Resource(name = "wsContext")
	private WebServiceContext wsContext;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.ComplexOrder#execute(hn.com
	 * .tigo.josm.common.order.ComplexOrderRequest)
	 */
	@Override
	public OrderResponse execute(final ComplexOrderRequest complexOrder) {
		
		LOGGER.info(new StringBuilder("Initializing Execute Complex Product Request Order "));
		
		final OrderResponse orderResponse = ValidationConstants.getTokenValidationHeader(wsContext.getMessageContext());
		if(orderResponse != null){
			return orderResponse;
		}
		
		final MetaOrderRequest gatewayRequest = new MetaOrderRequest();
		gatewayRequest.setComplexOrderRequest(complexOrder);
		gatewayRequest.setIpAddress(getHttpServletRequest().getRemoteAddr());
		gatewayRequest.setUserPrincipal(this.getRemoteUser());
		OrderResponse productResponseOrder;
		try {
			productResponseOrder = gateway.executeOrder(gatewayRequest);
		} catch (GatewayException gex) {
			LOGGER.error("Failed Complex Product Request Order execution ", gex);
			productResponseOrder = new OrderResponse();
			productResponseOrder.setCode(gex.getErrorCode());
			productResponseOrder.setMessage(gex.getMessage());
		}

		LOGGER.info(new StringBuilder("Ending Execute Complex Product Request Order "));
		return productResponseOrder;
	}

	/**
	 * Gets the http servlet request.
	 *
	 * @return the http servlet request
	 */
	private HttpServletRequest getHttpServletRequest() {
		final MessageContext messageContext = wsContext.getMessageContext();
		return (HttpServletRequest) messageContext.get(MessageContext.SERVLET_REQUEST);
	}

	/**
	 * Gets the remote user.
	 *
	 * @return the remote user
	 */
	private String getRemoteUser() {
		
		if (wsContext != null && wsContext.getUserPrincipal() != null) {
			return wsContext.getUserPrincipal().getName();
		}

		return "unknown-user";
	}

}
