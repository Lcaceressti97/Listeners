/**
 * GeneralActionProduct.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.rest.constants.GatewayConstant;
import hn.com.tigo.josm.gateway.services.rest.util.Json;
import hn.com.tigo.josm.gateway.services.rest.util.JsonValidatorUtils;

/**
 * GeneralActionProduct. This class is commonly used by
 * LoanProductRequest,PurchaseProductRequest,SellProductRequest and
 * TransferProductRequest allows to execute a complex order using
 * executeGeneralAction method.
 * 
 * @author Juan Pablo Gomez<mailto:jgomezg@stefaninicolombia.com />
 * @version 1.0.0
 * @since 24/11/2014 11:01:09 AM 2014
 */
public class GeneralActionProduct implements ComplexOrderRest {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GeneralActionProduct.class);

	/**
	 * Instantiates a new general action product.
	 */
	public GeneralActionProduct() {
		super();
	}

	/**
	 * Execute general action. Common method that executes a complex order
	 * calling gateway's executeOrder method.
	 * 
	 * @param gSonProduct
	 *            JSON string with product information
	 * @param messageProduct
	 *            User for logging purposes
	 * @param request
	 *            Http Servlet of request
	 * @param enumAction
	 *            Control variable used to specify the order to be executed
	 * @return the string Return from the services
	 */
	public String executeGeneralAction(final String gSonProduct, final String messageProduct,
			final HttpServletRequest request, final EnumOrderType enumAction) {

		LOGGER.info(new StringBuilder(messageProduct + " Request Rest ").append(gSonProduct));
		
		final InterfaceFactory interfaceFactory = new InterfaceFactory();
		final GatewayRemote gatewayRemote = interfaceFactory.getGatewayRemote();

		String jsonResponse = GatewayConstant.ATTRIBUTE_CODE + "\":0,\"" + GatewayConstant.ATTRIBUTE_MESSAGE
				+ "\":\"Gateway has not been initialized\"}";
		try {
			JsonValidatorUtils.validateJsonInput(gSonProduct, Boolean.FALSE);
			final MetaOrderRequest gatewayRequest = createRequest(gSonProduct, request, enumAction);
			if (gatewayRemote != null) {
				final OrderResponse orderResponse = gatewayRemote.executeOrder(gatewayRequest);
				jsonResponse = Json.toJson(orderResponse);
			}
		} catch (GatewayException e) {
			LOGGER.info("context", e);
			jsonResponse = GatewayConstant.ATTRIBUTE_CODE + "\":" + e.getErrorCode() + ",\""
					+ GatewayConstant.ATTRIBUTE_MESSAGE + "\":\"" + e.getMessage() + "\"}";

		}

		return jsonResponse;
	}

	/**
	 * Creates the request.
	 * 
	 * @param gSonProduct
	 *            the g son product
	 * @param request
	 *            the request
	 * @param enumAction
	 *            the enum action
	 * @return the meta order request
	 */
	public MetaOrderRequest createRequest(final String gSonProduct, final HttpServletRequest request,
			final EnumOrderType enumAction) {
		final SimpleOrderRequest simpleOrderRequest = (SimpleOrderRequest) Json.toObject(
				SimpleOrderRequest.class, gSonProduct);

		final MetaOrderRequest gatewayRequest = new MetaOrderRequest();

		final ComplexOrderRequest complexOrderRequest = new ComplexOrderRequest();
		complexOrderRequest.setChannelId(simpleOrderRequest.getChannelId());
		complexOrderRequest.setComment(simpleOrderRequest.getComment());
		complexOrderRequest.setExternalTransacionId(simpleOrderRequest.getExternalTransacionId());
		complexOrderRequest.getOrderRequestDetail();

		final OrderRequestDetail simpleProductRequestOrder = new OrderRequestDetail();
		simpleProductRequestOrder.setSubscriberId(simpleOrderRequest.getSubscriberId());
		simpleProductRequestOrder.setOrderType(enumAction);
		simpleProductRequestOrder.setProductId(simpleOrderRequest.getProductId());
		simpleProductRequestOrder.setQuantity(simpleOrderRequest.getQuantity());

		complexOrderRequest.getOrderRequestDetail().add(simpleProductRequestOrder);
		gatewayRequest.setComplexOrderRequest(complexOrderRequest);

		final String ipAddress = request != null ? request.getRemoteAddr() : "";

		gatewayRequest.setUserPrincipal(GatewayConstant.ANONYMOUS);
		
		if(request != null && request.getUserPrincipal() != null) {
			gatewayRequest.setUserPrincipal(request.getUserPrincipal().getName());
		}
		
		gatewayRequest.setIpAddress(ipAddress);

		return gatewayRequest;
	}
	
	@Override
	public String execute(HttpServletRequest request, String gSonComplexProduct) {
		return null;
	}


}
