/**
 * IBPMCompiler.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.component.dto.JOSMResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.ParameterStyle;

/**
 * Class that defines a web service interface for a bpmn compiler.
 *
 * @author Kenneth Vittetoe
 * @version 1.0
 * @since Mar 16, 2016 
 */
@WebService(name = "IBPMNCompiler", targetNamespace = "http://tigo.com/josm/gateway/services/order/IBPMNCompiler/V1")
@SOAPBinding(parameterStyle = ParameterStyle.WRAPPED)
public interface IBPMNCompiler {
	
	/**
	 * Compiles an xml that represents a bpmn.
	 *
	 * @param xmlBpm the xml bpm
	 * @return the JOSM response
	 */
	@WebMethod(operationName = "compileBPMN") 
	JOSMResponse compileBPMN(
			@WebParam(name = "productFamilyId") final Long productFamilyId,
			@WebParam(name = "orderType") String orderType)
			throws GatewayException;

}
