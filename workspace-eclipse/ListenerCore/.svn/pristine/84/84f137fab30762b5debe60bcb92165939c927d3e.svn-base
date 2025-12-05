/**
 * HttpBuilder.java
 * AbstractBuilder
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.core.http;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;

public abstract class AbstractBuilder implements Buildable {

	/** The httpclient. */
	protected CloseableHttpClient httpclient;

	/** The request config. */
	protected RequestConfig requestConfig;

	/**
	 * Instantiates a new abstract builder.
	 *
	 * @param httpConfigName
	 *            the http config name
	 */
	protected AbstractBuilder() {
		this.createHttpClient();
	}

	/**
	 * Creates the http client.
	 */
	protected abstract void createHttpClient();

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.http.Buildable#getHttpclient()
	 */
	public CloseableHttpClient getHttpclient() {
		return httpclient;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.http.Buildable#getRequestConfig()
	 */
	public RequestConfig getRequestConfig() {
		return requestConfig;
	}

}
