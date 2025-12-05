/*
 * Classname: ServiceLocatorException
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.exceptions;


/**
 * The Class ServiceLocatorException.
 * @author stefanini
 */
public class ServiceLocatorException extends BaseException { 

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = -313797869086220544L;

    /**
     * Instantiates a new service locator exception.
     *
     * @param message the message
     */
    public ServiceLocatorException(String message) {
	super(message);
    }

    /**
     * Instantiates a new service locator exception.
     *
     * @param message the message
     * @param cause the cause
     */
    public ServiceLocatorException(String message, Throwable cause) {
	super(message, cause);
    }
}
