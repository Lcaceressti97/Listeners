/**
 * GeneralProduct.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import org.apache.log4j.Logger;

/**
 * GeneralProduct.
 * 
 * Session local bean that allow execute any orders type exposed in the web
 * services of the gateway.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 17/02/2015 05:32:44 PM
 */
@Stateless
@LocalBean
public class GeneralProduct {

	/**
	 * This attribute will store an instance of log4j for GatewaySoapHandler
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(GeneralProduct.class);

	/**
	 * Attribute that determine the session bean for a {@link GatewayRemote} interface.
	 */
	@EJB
	private GatewayRemote gatewayRemote;

	/**
	 * Method to execute all types of orders that are exposed in the services
	 * Gateway.
	 *
	 * @param simpleOrderRequest
	 *            {@link SimpleOrderRequest}, the simple order request
	 * @param enumOrderType
	 *            {@link EnumOrderType}, the enum order type
	 * @param ipAddress
	 *            the ip address
	 * @param remoteUser
	 *            the name of the remote user
	 * @return the order response
	 */
	public OrderResponse execute(final SimpleOrderRequest simpleOrderRequest,
			final EnumOrderType enumOrderType, final String ipAddress, final String remoteUser) {

		final MetaOrderRequest metaOrderRequest = new MetaOrderRequest();
		metaOrderRequest.setIpAddress(ipAddress);
		metaOrderRequest.setUserPrincipal(remoteUser);

		final ComplexOrderRequest complexOrderRequest = new ComplexOrderRequest();
		complexOrderRequest.setChannelId(simpleOrderRequest.getChannelId());
		complexOrderRequest.setComment(simpleOrderRequest.getComment());
		complexOrderRequest.setExternalTransacionId(simpleOrderRequest.getExternalTransacionId());
		complexOrderRequest.getOrderRequestDetail();
		complexOrderRequest.setAllOrNothing(true);

		final OrderRequestDetail orderRequestDetail = new OrderRequestDetail();
		orderRequestDetail.setSubscriberId(simpleOrderRequest.getSubscriberId());
		orderRequestDetail.setOrderType(enumOrderType);
		orderRequestDetail.setProductId(simpleOrderRequest.getProductId());
		orderRequestDetail.setQuantity(simpleOrderRequest.getQuantity());
		orderRequestDetail.setAdditionalParameters(simpleOrderRequest.getAdditionalParameters());

		complexOrderRequest.getOrderRequestDetail().add(orderRequestDetail);
		
		metaOrderRequest.setComplexOrderRequest(complexOrderRequest);

		OrderResponse orderResponse;

		try {
			orderResponse = gatewayRemote.executeOrder(metaOrderRequest);
		} catch (GatewayException gex) {
			LOGGER.error(gex.getMessage().toString(), gex);
			orderResponse = new OrderResponse();
			orderResponse.setCode(gex.getErrorCode());
			orderResponse.setMessage(gex.getMessage());
		} 
		return orderResponse;

	}

}
