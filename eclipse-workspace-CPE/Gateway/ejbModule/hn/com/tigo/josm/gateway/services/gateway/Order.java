/**
 * Order.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

/**
 * Order.
 * 
 * Interface for SOAP services that execute the requests of simples orders.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 9/10/2014 9:30:15
 */
@WebService(name = "Order", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1")
public interface Order {

	/**
	 * Method that allow execute a activate order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "activateProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse activateProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

	/**
	 * Method that allow execute a deactivate order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "deactivateProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse deactivateProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

	/**
	 * Method that allow execute a loan order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "loanProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse loanProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

	/**
	 * Method that allow execute a purchase order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "purchaseProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse purchaseProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

	/**
	 * Method that allow execute a sell order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "sellProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse sellProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

	/**
	 * Method that allow execute a transfer order through your wsdl exposed.
	 * 
	 * @param simpleOrderRequest
	 *            Simple order request of type {@link SimpleOrderRequest}
	 * @return The result of the request made, encapsulated in an object of type
	 *         {@link OrderResponse}
	 */
	@WebMethod(operationName = "transferProduct")
	@WebResult(name = "simpleOrderResponse", partName = "parameters")
	OrderResponse transferProduct(
			@WebParam(name = "simpleOrderRequest", targetNamespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", partName = "parameters") SimpleOrderRequest simpleOrderRequest);

}
