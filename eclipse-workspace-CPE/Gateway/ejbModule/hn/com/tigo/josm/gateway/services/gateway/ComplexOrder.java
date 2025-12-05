/**
 * ComplexOrder.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.OrderResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

/**
 * ComplexOrder.
 * 
 * Interface for SOAP services that execute a request of complex orders.
 * 
 * @author Juan Pablo Gomez
 * @version 1.0
 * @since 10/11/2014 12:07:42 PM
 */
@WebService(name = "ComplexOrder", targetNamespace = "http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1")
@SOAPBinding(parameterStyle = SOAPBinding.ParameterStyle.BARE)
public interface ComplexOrder {

	/**
	 * This method executes a request with multiple orders.
	 * 
	 * @param complexOrderRequest
	 *            the complex order request type {@link ComplexOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod
	@WebResult(name = "complexProductResponseOrder", targetNamespace = "http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1", partName = "parameters")
	OrderResponse execute(
			@WebParam(name = "complexOrderRequestInstance", targetNamespace = "http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1", partName = "parameters") ComplexOrderRequest complexOrderRequest);

}
