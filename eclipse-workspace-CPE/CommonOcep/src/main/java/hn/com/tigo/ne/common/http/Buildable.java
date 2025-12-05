package hn.com.tigo.ne.common.http;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;

import hn.com.tigo.ne.common.cache.HttpClientConfigurationCache;

/**
 * Buildable.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 09:48:23 AM 2018
 */
public interface Buildable {

	/**
	 * Gets the HTTP client.
	 *
	 * @return {@link CloseableHttpClient} instance
	 */
	CloseableHttpClient getHttpclient();

	/**
	 * Gets the request configuration.
	 *
	 * @return {@link RequestConfig} instance
	 */
	RequestConfig getRequestConfig();

	/**
	 * Gets the HTTP client configuration cache.
	 *
	 * @return {@link HttpClientConfigurationCache} instance
	 */
	HttpClientConfigurationCache getHttpClientConfigurationCache();

}
