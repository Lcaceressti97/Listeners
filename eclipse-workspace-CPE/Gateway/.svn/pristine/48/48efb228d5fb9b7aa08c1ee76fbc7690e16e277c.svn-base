/**
 * ExecuteOrder.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.common.util.RemoteRequest;
import hn.com.tigo.josm.gateway.services.gateway.handler.ValidationConstants;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.HandlerChain;
import javax.jws.WebService;
import javax.xml.ws.WebServiceContext;

import org.apache.log4j.Logger;

/**
 * ExecuteOrder.
 * 
 * This class is the implementation of the interface {@link Order} and runs the
 * different orders types.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 24/02/2015 14:39:27
 */
@Stateless
@WebService(serviceName = "ExecuteOrderService", endpointInterface = "hn.com.tigo.josm.gateway.services.gateway.Order")
@HandlerChain(file = "simpleorder-soap-handler.xml")
public class ExecuteOrder implements Order {

	/** This attribute will store an instance of log4j for BrokerTest class. */
	private static final Logger LOGGER = Logger.getLogger(ExecuteOrder.class);

	/** Attribute that determine the context of the web services. */
	@Resource
	private WebServiceContext wsContext;

	/**
	 * Attribute that determine the session bean for a general product
	 * execution.
	 */
	@EJB
	private GeneralProduct generalProduct;

	/**
	 * Instantiates a new activate product.
	 */
	public ExecuteOrder() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#activateProduct
	 * (hn.com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse activateProduct(final SimpleOrderRequest simpleOrderRequest) {

		return executeProduct(simpleOrderRequest, EnumOrderType.ACTIVATE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#deactivateProduct
	 * (hn.com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse deactivateProduct(final SimpleOrderRequest simpleOrderRequest) {

		return executeProduct(simpleOrderRequest, EnumOrderType.DEACTIVATE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#loanProduct(hn
	 * .com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse loanProduct(final SimpleOrderRequest simpleOrderRequest) {

		return executeProduct(simpleOrderRequest, EnumOrderType.LOAN);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#purchaseProduct
	 * (hn.com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse purchaseProduct(final SimpleOrderRequest simpleOrderRequest) {

		return executeProduct(simpleOrderRequest, EnumOrderType.PURCHASE);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#sellProduct(hn
	 * .com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse sellProduct(final SimpleOrderRequest simpleOrderRequest) {

		return executeProduct(simpleOrderRequest, EnumOrderType.SELL);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.AbstractOrder#transferProduct
	 * (hn.com.tigo.josm.common.order.SimpleOrderRequest)
	 */
	@Override
	public OrderResponse transferProduct(final SimpleOrderRequest simpleOrderRequest) {
		return executeProduct(simpleOrderRequest, EnumOrderType.TRANSFER);
	}

	/**
	 * Execute product.
	 */
	public OrderResponse executeProduct(final SimpleOrderRequest simpleOrderRequest, final EnumOrderType enumType) {

		LOGGER.info("Executing " + enumType.value() + " product service");

		final OrderResponse orderResponse = ValidationConstants.getTokenValidationHeader(wsContext.getMessageContext());
		if (orderResponse != null) {
			return orderResponse;
		}

		final RemoteRequest remoteRequest = new RemoteRequest();

		return generalProduct.execute(simpleOrderRequest, enumType, remoteRequest.getHttpServletRequest(wsContext)
				.getRemoteAddr(), remoteRequest.getRemoteUser(wsContext));

	}

}
