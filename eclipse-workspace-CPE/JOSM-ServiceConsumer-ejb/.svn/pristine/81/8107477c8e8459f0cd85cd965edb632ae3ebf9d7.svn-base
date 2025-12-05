/**
 * AbstractConsumerEjb.java
 * hn.com.tigo.josm.ejb
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.service.consumer.ejb;

import java.io.Serializable;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;

/**
 * Abstract class that has the common attributes of the EJBs that consume the
 * services.
 *
 * @author Gary Gonzalez
 * @version 1.0
 * @since 24/06/2016 09:39:01
 *
 */
public abstract class AbstractConsumerEjb<T> implements Serializable{

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new abstract consumer ejb.
	 */
	public AbstractConsumerEjb() {
	}
	
	/**
	 * Gets the port.
	 *
	 * @param <T>
	 *            the generic type
	 * @return the port
	 */
	public abstract T getPort() throws CacheException;

}
