package com.millicom.rm.web.filter;

import java.security.Principal;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

/**
 * Clase usada como wrapper de HttpServletRequestWrapper para agregarle el soporte de Principals.
 * @author Heinsohn Software House S.A. 
 */
public class CustomHttpServletRequest extends HttpServletRequestWrapper {
	/**Representa la informacion del usuario*/
	private Principal principal;

	/**Constructor de la clase
	 * @param request
	 */
	public CustomHttpServletRequest(HttpServletRequest request) {
		super(request);
	}


	/**
    * Cambia el objeto Principal que representa al usuario
    * @param principal Nuevo valor para el atributo principal
	 */
	public void setUserPrincipal(Principal principal) {
		this.principal = principal;
	}


	/**
	 * Obtiene el nombre del objeto Principal que representa al usuario actual,
	 * @return String cadena que representa el nombre del objeto Principal representando al usuario
	 */
	public String getRemoteUser() {
		if (principal != null){
			return principal.getName();
		}
		return null;
	}


	/**
	 * Obtiene un objeto Principal que representa al usuario actual
	 * @return Principal objeto que representa un usuario
	 */

	public Principal getUserPrincipal() {
		return principal;
	}
}
