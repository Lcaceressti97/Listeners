/**
 * OrderRest.java
 * GatewayRest
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import javax.servlet.http.HttpServletRequest;

/**
 * OrderRest.
 * This class is a  REST interface for execute  simple order requests
 * it publishes an execute method that process the orders
 *
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version 1.0
 * @since 10/10/2014 10:20:34 2014
 */
public interface OrderRest {

	/**
	 * Responsible method of process simple order requests.
	 * This method will validate the rest format of the simple order request @see ValidateJSON
	 * if the validation pass then a call to  gateway's executeOrder method will be realized
	 *
	 * @param request Http Servlet of rest request 
	 * @param gSonProduct Request's json body 
	 * @return the string Return the response from service
	 */
	String execute(HttpServletRequest request, String gSonProduct);

}
