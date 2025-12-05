/**
 * ComplexOrderRest.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest;

import javax.servlet.http.HttpServletRequest;

/**
 * ComplexOrderRest.
 * This class is the REST interface for execute a complex order request 
 * @author Juan Pablo Gomez <mailto:jgomezg@stefaninicolombia.com />
 * @version 1.0.0
 * @since 13/11/2014 09:02:19 AM 2014
 */
public interface ComplexOrderRest {

	/**
	 * Responsible method of process complex order requests.
	 * this method will validate the rest format of the complex order request @see ValidateComplexProductJSON
	 * if the validation pass then a call to  gateway's executeOrder method will be realized
	 *
	 * @param request Http Servlet of rest request 
	 * @param gsonComplexProduct Request's json body 
	 * @return the string Return the response from service
	 */
	String execute(HttpServletRequest request, String gsonComplexProduct);

}
