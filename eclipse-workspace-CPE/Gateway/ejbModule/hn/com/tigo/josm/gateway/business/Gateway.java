/**
 * Gateway.java
 * Gateway
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.gateway.business;

import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.interfaces.BrokerRemote;
import hn.com.tigo.josm.common.interfaces.GatewayLocal;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.component.dto.JOSMResponse;
import hn.com.tigo.josm.gateway.business.interceptor.GatewayInterceptorBinding;

import javax.ejb.EJB;
import javax.ejb.Stateless;

import org.apache.log4j.Logger;

/**
 * Session Bean implementation class Gateway that provides validations
 * configured at the process.
 * 
 * @author Harold Castillo
 * @version 2.0
 * @since 21/10/2014 11:04:24 AM
 */
@Stateless(mappedName = "Gateway")
public class Gateway implements GatewayRemote, GatewayLocal {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(Gateway.class);

	/** Attribute that determine pluginLoader. */
	@EJB
	private PluginLoader _pluginLoader;
	
	/** This attribute stores a broker local instance. */
	@EJB
	private BrokerRemote _broker;
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.business.GatewayRemote#executeOrder(hn.tigo.josm
	 * .common.dto.OrderRequest)
	 */
	@GatewayInterceptorBinding
	@Override
	public OrderResponse executeOrder(final MetaOrderRequest metaOrderRequest) throws GatewayException {
		
		OrderResponse orderResponse = null;
		
		try {

			if (_pluginLoader.load(metaOrderRequest)) {
				LOGGER.info("Broker::executeOrder  Init.");
				orderResponse = _broker.executeOrder(metaOrderRequest);
			}

		} catch (BrokerException e) {
			LOGGER.error(e.getMessage(), e);
			orderResponse = buildOrderResponse(e.getErrorCode(), e.getMessage(),metaOrderRequest.getTransactionID());
		} catch (GatewayPolicyException e) {
			LOGGER.error(e.getMessage(), e);
			orderResponse = buildOrderResponse(e.getCode(), e.getMessage(),metaOrderRequest.getTransactionID());
		}
		LOGGER.info("OrderResponse::executeOrder  end.");

		return orderResponse;

	}
	
	
	/**
	 * Builds the order response.
	 *
	 * @param errorCode the error code
	 * @param message the message
	 * @param transactionid the transactionid
	 * @return the order response
	 */
	private OrderResponse buildOrderResponse(final int errorCode,final String message,final String transactionid){
		
		final OrderResponse productResponseOrder = new OrderResponse();
		productResponseOrder.setCode(errorCode);
		productResponseOrder.setMessage(message);
		productResponseOrder.setTransactionID(transactionid);
		return productResponseOrder;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.GatewayRemote#compileBpmn(java.lang.String)
	 */
	@Override
	public JOSMResponse compileBpmn(final Long productFamilyId, final String orderType) throws GatewayException {
		 try {
			return _broker.compileBpmn(productFamilyId, orderType);
		} catch (BrokerException e) {
			LOGGER.error(e);
			throw new GatewayException(e.getErrorCode(), e.getMessage(), e);
		}
	}
	

}
