/**
 * BPMNCompilerImpl.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.gateway;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.interfaces.GatewayRemote;
import hn.com.tigo.josm.component.dto.JOSMResponse;

/**
 * BPMNCompilerImpl.java
 *
 * @author Kenneth Vittetoe
 * @version 1.0
 * @since Mar 16, 2016 
 */

@Stateless
@WebService(portName = "ComplileBpmnServicePort", serviceName = "ComplileBpmnService", endpointInterface = "hn.com.tigo.josm.gateway.services.gateway.IBPMNCompiler")
public class BPMNCompilerImpl implements IBPMNCompiler{

	/**
	 * Attribute that determine the session bean for a {@link GatewayRemote}
	 * interface.
	 */
	@EJB
	private GatewayRemote gateway;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.gateway.services.gateway.IBPMNCompiler#compileBPMN(java.lang.String)
	 */
	@Override
	public JOSMResponse compileBPMN(final Long productFamilyId, final String orderType) throws GatewayException {
		return gateway.compileBpmn(productFamilyId, orderType);
	}

}
