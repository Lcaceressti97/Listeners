/*
 * Classname: InvalidationSessionView.java
 * @version 29/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.security.auth;

import java.io.Serializable;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ComponentSystemEvent;

import com.millicom.rm.web.util.FacesUtil;

/**
 * The Class InvalidationSessionView.
 */
@ManagedBean(name = "invalidationSessionView")
@SessionScoped
public class InvalidationSessionView implements Serializable {
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 2257816659357096547L;

	/**
	 * Invalidate session and new.
	 *
	 * @param event
	 *            the event
	 */
	public void invalidateSessionAndNew(ComponentSystemEvent event){
		
        final FacesContext facesContext = FacesUtil.getFacesContext();
        
		if (facesContext.getPartialViewContext().isAjaxRequest()) { 
            return; // Skip ajax requests.
        }
		
        if (facesContext.isPostback()) { 
            return; // Skip postback requests.
        }
		
		FacesUtil.invalidateSesionAndNew();
	}
}
