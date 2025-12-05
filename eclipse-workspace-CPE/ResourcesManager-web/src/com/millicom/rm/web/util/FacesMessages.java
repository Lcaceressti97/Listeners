package com.millicom.rm.web.util;

import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.context.FacesContext;

import com.millicom.rm.api.lang.MessagesProperties;

/**
 * @author gquinones
 *
 */
public final class FacesMessages {
	
	
	/**
	 * 
	 */
	private FacesMessages(){}
	
	/**
	 * @param idComponent
	 * @param message
	 * @param severity
	 */
	public static void printMessage(String idComponent, String message,
			Severity severity) {

		FacesContext facesContext = getFacesContext();
		FacesMessage facesMessage = new FacesMessage(message);
		facesMessage.setSeverity(severity);
		facesContext.addMessage(idComponent, facesMessage);
	}

	/**
	 * @param idComponent
	 * @param message
	 * @param severity
	 */
	public static void printMessageBundle(String idComponent, String codeMessage,
			Severity severity, Object... params) {
		
		String message = MessagesProperties.getProperty(codeMessage, params);

		FacesContext facesContext = getFacesContext();
		FacesMessage facesMessage = new FacesMessage(message);
		facesMessage.setSeverity(severity);
		facesContext.addMessage(idComponent, facesMessage);
	}
	
	/**
	 * @return
	 */
	private static FacesContext getFacesContext() {
		return FacesContext.getCurrentInstance();
	}

}
