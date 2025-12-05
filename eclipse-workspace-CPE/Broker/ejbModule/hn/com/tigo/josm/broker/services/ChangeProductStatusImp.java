package hn.com.tigo.josm.broker.services;

import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.interfaces.BrokerLocal;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.component.dto.JOSMResponse;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The DeactivateProductImp is a class that expose the deactivate product method.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 19/10/2016 12:11:01 PM
 */
@Stateless
@WebService(portName = "ChangeProductStatusServicePort", serviceName = "ChangeProductStatusService", endpointInterface = "hn.com.tigo.josm.broker.services.IChangeProductStatus")
public class ChangeProductStatusImp implements IChangeProductStatus {

	
	/** Attribute that determine broker injection. */
	@EJB
	private BrokerLocal broker;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.gateway.services.gateway.IChangeProductStatus#changeProductStatus(java.lang.Long, java.lang.String, java.lang.Boolean)
	 */
	@Override
	public JOSMResponse changeProductStatus(final Long productId, final EnumOrderType orderType, final Boolean enable) throws BrokerException {
		return broker.changeStatusProduct(productId, orderType, enable);
	}
	
	

}
