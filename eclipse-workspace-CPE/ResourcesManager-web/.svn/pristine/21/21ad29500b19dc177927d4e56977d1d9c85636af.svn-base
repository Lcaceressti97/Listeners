/*
 * Classname: FacesUtil.java
 * @version 29/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.util;

import java.io.IOException;
import java.util.Iterator;

import javax.el.ELContext;
import javax.el.ExpressionFactory;
import javax.el.MethodExpression;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 *
 */
public final class FacesUtil {

	/**
	 * The logger.
	 */
	 private static RMLogger logger = RMLoggerFactory.getLogger(FacesUtil.class);

	/**
	 * 
	 */
	private static HttpSession session;

	/**
	 * Constructor
	 */
	private FacesUtil() {
	}

	/**
	 * @return
	 */
	public static HttpSession getSession(Boolean flag) {
		ExternalContext externalContext = getExternalContext();
		
		if (session == null && externalContext != null) {
			session = (HttpSession) (externalContext.getSession(flag));
		}
		return session;

	}

	/**
	 * @return
	 */
	public static ExternalContext getExternalContext() {
		
		FacesContext context = getFacesContext();
		
		if(context == null){
			return null;	
		}
		return getFacesContext().getExternalContext();
		
	}

	/**
	 * @return
	 */
	public static FacesContext getFacesContext() {		
		if(FacesContext.getCurrentInstance() == null){
			return null;	
		}		
		return FacesContext.getCurrentInstance();
	}

	/**
	 * @param attribute
	 * @return
	 */
	public static Object getSessionVariable(String attribute) {
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){
			
			HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();	
			HttpSession session = request.getSession(false);
			
			boolean sessionInvalidate = request.getRequestedSessionId() != null && !request.isRequestedSessionIdValid();
			
			if(session == null || sessionInvalidate){
				session = request.getSession();
			}
			return session.getAttribute(attribute);
		}
		
		return null;
		
		
	}

	/**
	 * @param attribute
	 * @param value
	 */
	public static void setVariableSesion(String attribute, Object value) {	
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){		
			
			HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();		
			HttpSession session = request.getSession(false);
			
			boolean sessionInvalidate = request.getRequestedSessionId() != null && !request.isRequestedSessionIdValid();
			
			if(session == null || sessionInvalidate){
				session = request.getSession();
			}
			session.setAttribute(attribute, value);
		}
	}
	
	/**
	 * Invalidate sesion and new.
	 */
	public static void invalidateSesionAndNew(){
		invalidateSession();
		
		ExternalContext externalContext = getExternalContext();
		externalContext.getSession(Boolean.TRUE);
	}
	
	/**
	 * @param attribute
	 * @param value
	 */
	public static void invalidateSession() {
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){	
			externalContext.invalidateSession();			
		}		
	}

	/**
	 * 
	 */
	public static void removeAllVariableSession() {		
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){	
			externalContext.getSessionMap().clear();			
		}
	}
	
	/**
	 * 
	 */
	public static void removeVariableSession(String key) {		
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){		
			
			HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();		
			HttpSession session = request.getSession(false);
			
			boolean sessionInvalidate = request.getRequestedSessionId() != null && !request.isRequestedSessionIdValid();
			
			if(session == null || sessionInvalidate){
				session = request.getSession();
			}
			session.removeAttribute(key);
		}
	}

	/**
	 * Checks for errors.
	 *
	 * @return true, if successful
	 */
	public static boolean hasErrors() {
		Iterator<FacesMessage> it = getFacesContext()
				.getMessages();
		while (it.hasNext()) {
			FacesMessage msg = it.next();
			if (msg.getSeverity().equals(FacesMessage.SEVERITY_FATAL)
					|| msg.getSeverity().equals(FacesMessage.SEVERITY_ERROR)) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * @param beanName
	 * @return
	 */
	public static Object getBean(Class<?> className, String beanName){
		return getFacesContext().getApplication().evaluateExpressionGet(getFacesContext(), "#{"+beanName+"}", className);
	}
	
	/**
	 * @param className
	 * @param beanName
	 * @return
	 */
	public static Object getSessionBean(String beanName){
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){	
			return getExternalContext().getSessionMap().get(beanName);		
		}
		
		return null;
	}
	
	/**
	 * @param page
	 */
	public static void redirect(String page){
		try {
			getExternalContext().redirect(page);
		} catch (IOException e) {
			logger.error("Error redirecting page "+page, e);
		}
	}
	
	/**
	 * @return
	 */
	public static String getRequestContextPath(){
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){	
			return externalContext.getRequestContextPath();			
		}
		
		return null;
	}
	
	/**
	 * @param beanName
	 */
	public static void removeBean(String beanName) {
		
		ExternalContext externalContext = getExternalContext();
		
		if(externalContext != null){
			externalContext.getSessionMap().remove(beanName);
		}
	}
	
	/**
	 * @param expression
	 * @param returnType
	 * @param parameterTypes
	 * @return
	 */
	public MethodExpression createMethodExpression(String expression, Class<?> returnType, Class<?>... parameterTypes){
		ELContext elCtx = getFacesContext().getELContext();
		ExpressionFactory expFact = getFacesContext().getApplication().getExpressionFactory();		
		return expFact.createMethodExpression(elCtx, expression, returnType, parameterTypes);
	}
	
	
	/**
	 * @return
	 */
	public static Object getResponse() {
		ExternalContext externalContext = getExternalContext();
		
		if (externalContext != null) {
			return externalContext.getResponse();
		}
		return null;
	}
}
