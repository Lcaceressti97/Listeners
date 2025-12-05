/**
 * AbstractOrderRest.java
 * GatewayRest
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import hn.com.tigo.josm.common.order.EnumOrderType;

import javax.servlet.http.HttpServletRequest;

/**
 * AbstractOrderRest.
 * This abstract class is being extended by 
 * ActivateProductRest, DeactivateProductRest, LoanProductRest, PurchaseProductRest, SellProductRest and TransferProductRest
 *
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version 1.0
 * @see hn.com.tigo.josm.gateway.services.rest.OrderRest
 * @since 10/10/2014 10:34:10 2014
 */
public abstract class AbstractOrderRest implements OrderRest{

	
	/**
	 * Attribute that determine the value of _gSonProduct.
	 */
	protected String _gSonProduct ;
	
	
	/**
	 * Attribute that determine the value of _request.
	 */
	protected HttpServletRequest _request;
	
	/**
	 * Method responsible to execute order to gateway.
	 *
	 * @param enumType the enum type
	 * @return the string
	 */
	public String executeGateway(final EnumOrderType enumType){
		
		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();
		final String message = enumType.toString()  +  " Product";
		return generalActionProduct.executeGeneralAction(_gSonProduct, message, _request,
				enumType);
	}

}
