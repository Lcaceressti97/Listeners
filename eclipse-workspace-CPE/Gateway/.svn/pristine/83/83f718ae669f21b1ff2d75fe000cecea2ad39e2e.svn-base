/**
 * AbstractOrder.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.OrderResponse;

import javax.jws.WebService;

/**
 * AbstractComplexOrder
 * 
 * Abstract class that allow inherentce the execute method for the differents
 * complex orders types and is it the generalization for interface
 * {@link ComplexOrder}.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 9/10/2014 9:32:46
 */
@WebService(endpointInterface = "hn.com.tigo.josm.gateway.services.gateway.ComplexOrder")
public abstract class AbstractComplexOrder implements ComplexOrder {

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.gateway.services.gateway.ComplexOrder#execute(hn.com
	 * .tigo.josm.common.order.ComplexOrderRequest)
	 */
	@Override
	public abstract OrderResponse execute(final ComplexOrderRequest complexOrderRequest);

}
