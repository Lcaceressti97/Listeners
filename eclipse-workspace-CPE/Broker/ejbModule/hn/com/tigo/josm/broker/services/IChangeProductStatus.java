/**
 * IBPMCompiler.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.broker.services;

import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.component.dto.JOSMResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.ParameterStyle;


/**
 * The IDeactivateProduct is an interface that exposes change status product method.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 19/10/2016 11:37:54 AM
 */
@WebService(name = "IChangeProductStatus", targetNamespace = "http://tigo.com/josm/broker/services/IChangeProductStatus/V1")
@SOAPBinding(parameterStyle = ParameterStyle.WRAPPED)
public interface IChangeProductStatus {
	
	
	
	/**
	 * Method responsible to changes the product satus.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 * @param enable the enable
	 * @return the JOSM response
	 * @throws BrokerException the broker exception
	 */
	@WebMethod(operationName = "changeProductStatus") 
	JOSMResponse changeProductStatus(
			@WebParam(name = "productId") final Long productId,
			@WebParam(name = "orderType") final EnumOrderType orderType,
			@WebParam(name = "enable") final Boolean enable) throws BrokerException;

}
