/*
 * Classname: TimerLogLatch.java
 * @version 22/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import java.io.Serializable;

/**
 * The Class TimerLogLatch.
 */
public class TimerLogLatch implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -5249291295237821373L;
	
	/**
	 * The method.
	 */
	private String method;
	
	/**
	 * The class name.
	 */
	private Class<?> className;
	
	/**
	 * The start time.
	 */
	private Long startTime;
	

	/**
	 * Instantiates a new timer log latch.
	 *
	 * @param method
	 *            the method
	 * @param className
	 *            the class name
	 */
	public TimerLogLatch(Class<?> className, String method) {
		super();
		this.method = method;
		this.className = className;
	}

	/**
	 * Start.
	 */
	public void start() {
		startTime = System.currentTimeMillis();
	}

	/**
	 * Stop.
	 *
	 * @return the long
	 */
	public Long stop() {
		return System.currentTimeMillis() - startTime;
	}

	/**
	 * Gets the method.
	 *
	 * @return the method
	 */
	public String getMethod() {
		return method;
	}

	/**
	 * Gets the class name.
	 *
	 * @return the class name
	 */
	public Class<?> getClassName() {
		return className;
	}
	
}
