/*
 * Classname: LocaleBean
 * @version 3.4.1 01-abr-2014
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.handler;

import java.io.Serializable;
import java.util.Locale;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * The Class LocaleBean.
 */
@ManagedBean(name="handlerLocale")
@SessionScoped
public class HandlerLocale implements Serializable{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The Constant MAX_AGE_COOKIE.
	 */
	private final static int MAX_AGE_COOKIE = 86400;
	
	/**
	 * The Constant LOCALE_CODE.
	 */
	private final static String LOCALE_CODE = "localeCode";
	   
	/**
	 * The locale.
	 */
	private Locale locale = new Locale("es");

	/**
	 * The locale code.
	 */
	private String localeCode;
	 
	/**
	 * The locales.
	 */
	private Map<String,Object> locales;
 
	/**
	 * Gets the locales.
	 *
	 * @return the locales
	 */
	public Map<String, Object> getLocales() {
		return locales;
	} 
	
	/**
	 * Set the locales
	 * @param locales
	 */
	public void setLocales(Map<String, Object> locales) {
		this.locales = locales;
	}
 
	/**
	 * Gets the locale code.
	 *
	 * @return the locale code
	 */
	public String getLocaleCode() {
		return localeCode;
	} 
 
	/**
	 * Sets the locale code.
	 *
	 * @param localeCode the new locale code
	 */
	public void setLocaleCode(String localeCode) {
		this.localeCode = localeCode;
	}
 
	/**
	 * Gets the locale.
	 *
	 * @return the locale
	 */
	public Locale getLocale() {
		return locale;
	}

	/**
	 * Sets the locale.
	 *
	 * @param locale the new locale
	 */
	public void setLocale(Locale locale) {
		this.locale = locale;
	}
	
	/**
	 * Inits the bean.
	 */
	@PostConstruct
	public void init(){
		
		FacesContext facesContext = FacesContext.getCurrentInstance();  
		HttpServletRequest httpServletRequest = (HttpServletRequest) facesContext.getExternalContext().getRequest();
    	
    	Cookie[] cookies = httpServletRequest.getCookies();
    	
    	if (cookies != null) {
            for (Cookie c : cookies) {
                if (LOCALE_CODE.equals(c.getName()) && (!c.getValue().isEmpty())) {
                	setLocale(new Locale(c.getValue()));     
                	FacesContext.getCurrentInstance().getViewRoot().setLocale(getLocale()); 
                	break;
                }
            }
        }		
    	addCookie();
		setLocaleCode(getLocale().toString());	
	}	

	/**
	 * Change locale.
	 *
	 * @param e the e
	 */
	public void changeLocale(ValueChangeEvent e){       		
        setLocale(new Locale(e.getNewValue().toString()));
        FacesContext.getCurrentInstance().getViewRoot().setLocale(getLocale()); 
		setLocaleCode(getLocale().toString());	
		addCookie();
	}
	
	/**
	 * Adds the cookie.
	 */
	public void addCookie(){
		
		FacesContext facesContext = FacesContext.getCurrentInstance();   
    	
    	if(getLocale() == null){
    		setLocale(facesContext.getViewRoot().getLocale());
    	}
	
    	HttpServletResponse httpServletResponse = (HttpServletResponse)facesContext.getExternalContext().getResponse();  		
		Cookie cookie  = new Cookie(LOCALE_CODE, getLocale().toString());
		cookie.setPath("/");
		cookie.setMaxAge(MAX_AGE_COOKIE);
		httpServletResponse.addCookie(cookie);   
		
	}	
}
