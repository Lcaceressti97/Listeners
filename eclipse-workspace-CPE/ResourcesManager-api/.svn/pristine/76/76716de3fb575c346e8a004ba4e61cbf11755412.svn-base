/*
 * Classname: RMTimeLogger.java
 * @version 22/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import java.io.Serializable;

import javax.faces.event.PhaseId;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

/**
 * The Class RMTimeLogger.
 */
public class RMTimeLogger implements Serializable {

	/**
	 * The Constant MS.
	 */
	private static final String MS = " ms ";

	/**
	 * The Constant TOTAL_TIME.
	 */
	private static final String TOTAL_TIME = "] Total Time ";

	/**
	 * The Constant SEPARATOR.
	 */
	private static final String SEPARATOR = "]-[";

	/**
	 * The Constant START_STRING.
	 */
	private static final String START_STRING = "[";
	
	/**
	 * The Constant serialVersionUID.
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
	 * Instantiates a new RM time logger.
	 *
	 * @param className
	 *            the class name
	 */
	public RMTimeLogger(Class<?> className) {
		super();
		logger = Logger.getLogger(RMTimeLogger.class);
		this.className = className;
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
	 * Start time log.
	 *
	 * @param methodName
	 *            the method name
	 * @return the timer log latch
	 */
	public TimerLogLatch startTimeLog(String methodName) {
		final TimerLogLatch timer = new TimerLogLatch(className, methodName);
		timer.start();
		
		return timer;
	}

	/**
	 * Stopt time log.
	 *
	 * @param latch
	 *            the latch
	 */
	public void stoptTimeLog(TimerLogLatch latch) {
		Long time = latch.stop();

		if (isDebugEnabled())
			debug(START_STRING + latch.getClassName().getName()
					+ SEPARATOR + latch.getMethod() + TOTAL_TIME + time + MS);
	}
	
	public void stopPhaseTimeLog(TimerLogLatch latch, String page, PhaseId phase){
		Long time = latch.stop();

		if (isDebugEnabled())
			debug(START_STRING + page + SEPARATOR + phase + TOTAL_TIME + time + MS);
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

}
