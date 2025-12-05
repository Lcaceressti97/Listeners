/*
 * Classname: LoggerRM
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import java.io.Serializable;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;



/**
 * The Class Logger.
 * 
 * @author gquinones
 */
public class RMLogger implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private Logger logger;
	
	/**
	 * The class name.
	 */
	private Class<?> className;
	
	/**
	 * Instantiates a new logger RM.
	 *
	 * @param className the class name
	 */
	protected RMLogger(Class<?> className) {
		this.className=className;
		logger=Logger.getLogger(className);
	}
	
	/**
	 * Checks if is debug enabled.
	 *
	 * @return true, if is debug enabled
	 */
	public boolean isDebugEnabled() {
		return logger.isDebugEnabled();
	}
	
	/**
	 * Debug.
	 *
	 * @param message the message
	 */
	public void debug(Object message) {
		debug(message, null);
	}
	
	/**
	 * Debug.
	 *
	 * @param message the message
	 * @param customerID the customer id
	 */
	public void debug(Object message, String customerID) {
		debug(message, customerID, null);
	}

	/**
	 * Debug.
	 *
	 * @param message the message
	 * @param e the e
	 */
	public void debug(String message, Throwable e) {
		logger.debug("["+className.getName()+"]"+message, e);
	}
	
	/**
	 * Debug.
	 *
	 * @param message the message
	 * @param customerID the customer id
	 * @param e the e
	 */
	public void debug(Object message, String customerID, Throwable e){
		logger.debug("["+className.getName()+"]" + (!StringUtils.isBlank(customerID) ? "["+customerID+"]" : "") + message, e);
	}

	/**
	 * Error.
	 *
	 * @param message the message
	 * @param e the e
	 */
	public void error(String message, Throwable e) {
		logger.error("["+className.getName()+"]"+message, e);
	}
	
	/**
	 * Error.
	 *
	 * @param message the message
	 * @param e the e
	 */
	public void error(String message) {
		logger.error("["+className.getName()+"]"+message);
	}
	
	/**
	 * Error.
	 *
	 * @param message the message
	 * @param customerID the customer id
	 * @param e the e
	 */
	public void error(String message, String customerID, Throwable e){
		logger.error("["+className.getName()+"]"+(!StringUtils.isBlank(customerID) ? "["+customerID+"]" : "")+message, e);
	}

	/**
	 * Info.
	 *
	 * @param message the message
	 */
	public void info(String message) {
		logger.info("["+className.getName()+"]"+message);
	}
	
	/**
	 * Warn.
	 *
	 * @param message the message
	 */
	public void warn(String message) {
		logger.warn("["+className.getName()+"]"+message);
		
	}
	
	/**
	 * Warn.
	 *
	 * @param message the message
	 * @param e the e
	 */
	public void warn(String message, Throwable e) {
		logger.warn("["+className.getName()+"]"+message, e);
	}
	
	/**
	 * Warn.
	 *
	 * @param message the message
	 * @param customerID the customer id
	 * @param e the e
	 */
	public void warn(String message, String customerID, Throwable e){
		logger.warn("["+className.getName()+"]"+(!StringUtils.isBlank(customerID) ? "["+customerID+"]" : "")+message, e);
	}

}
