package hn.com.tigo.ne.common.http;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;

import hn.com.tigo.ne.common.cache.HttpClientConfigurationCache;

/**
 * AbstractBuilder.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 10:26:57 AM 2018
 */
public abstract class AbstractBuilder implements Buildable {

	/** The httpclient. */
	protected CloseableHttpClient httpclient;

	/** The http client configuration. */
	protected HttpClientConfiguration httpClientConfiguration;

	/** The http client configuration cache. */
	protected HttpClientConfigurationCache httpClientConfigurationCache;

	/** The request config. */
	protected RequestConfig requestConfig;

	/**
	 * Instantiates a new abstract builder.
	 *
	 * @param httpConfigName
	 *            the http config name
	 */
	protected AbstractBuilder(final String httpConfigName) {
		httpClientConfigurationCache = new HttpClientConfigurationCache(httpConfigName);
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.http.Buildable#getHttpClientConfigurationCache()
	 */
	public HttpClientConfigurationCache getHttpClientConfigurationCache() {
		return httpClientConfigurationCache;
	}
}
