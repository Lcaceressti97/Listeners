/**
 * GeneralActionProduct.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayLocal;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.rest.util.GatewayConstant;
import hn.com.tigo.josm.gateway.services.rest.util.Json;
import hn.com.tigo.josm.gateway.services.rest.util.ValidateJSON;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

/**
 * GeneralActionProduct. This class is commonly used by
 * LoanProductRequest,PurchaseProductRequest,SellProductRequest and
 * TransferProductRequest allows to execute a complex order using
 * executeGeneralAction method.
 * 
 * @author Juan Pablo Gomez<mailto:jgomezg@stefaninicolombia.com />
 * @version
 * @since 24/11/2014 11:01:09 AM 2014
 */
public class GeneralActionProduct extends  AbstractComplexOrderRest {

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

		String jsonResponse = ATTRIBUTE_CODE + "\":0,\"" + ATTRIBUTE_MESSAGE
				+ "\":\"Gateway has not been initialized\"}";

		if (ValidateJSON.validateRequest(gSonProduct)) {
			try {
				final MetaOrderRequest gatewayRequest = createRequest(gSonProduct, request, enumAction);
				if (_gatewayLocal != null) {
					final OrderResponse orderResponse = _gatewayLocal.executeOrder(gatewayRequest);
					jsonResponse = Json.toJson(orderResponse);
				}
			} catch (GatewayException e) {
				LOGGER.info("context", e);
				jsonResponse = ATTRIBUTE_CODE + "\":" + e.getErrorCode() + ",\"" + ATTRIBUTE_MESSAGE + "\":\""
						+ e.getMessage() + "\"}";

			}
		} else {
			jsonResponse = ATTRIBUTE_CODE + "\":1,\"" + ATTRIBUTE_MESSAGE + "\":\"Input Request Invalid\"}";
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

		final String userPrincipal = request != null ? request.getUserPrincipal().getName()
				: GatewayConstant.ANONYMOUS;

		gatewayRequest.setUserPrincipal(userPrincipal);
		gatewayRequest.setIpAddress(ipAddress);

		return gatewayRequest;
	}
	
	/**
	 * Gets the _gateway local.
	 *
	 * @return the _gateway local
	 */
	public static GatewayLocal getGatewayLocal() {
		return _gatewayLocal;
	}

	@Override
	public String execute(HttpServletRequest request, String gSonComplexProduct) {
		return null;
	}


}
