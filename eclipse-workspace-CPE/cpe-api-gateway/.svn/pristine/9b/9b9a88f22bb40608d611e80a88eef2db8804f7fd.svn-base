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

	
	/** The _g son product. */
	protected String _gSonProduct ;
	
	/** The _request. */
	protected HttpServletRequest _request;
	
	/**
	 * Execute gateway.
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
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.gatewayservices.rest.OrderRest#execute(java.lang.String)
	 */
	@Override
	public abstract String execute(HttpServletRequest request, String gSonProduct);

	/**
	 * Gets the _g son product.
	 *
	 * @return the _g son product
	 */
	public String getGSonProduct() {
		return _gSonProduct;
	}

	/**
	 * Sets the _g son product.
	 *
	 * @param _gSonProduct the new _g son product
	 */
	public void setGSonProduct(String gSonProduct) {
		this._gSonProduct = gSonProduct;
	}

	/**
	 * Gets the _request.
	 *
	 * @return the _request
	 */
	public HttpServletRequest getRequest() {
		return _request;
	}

	/**
	 * Sets the _request.
	 *
	 * @param _request the new _request
	 */
	public void setRequest(HttpServletRequest request) {
		this._request = request;
	}

}
