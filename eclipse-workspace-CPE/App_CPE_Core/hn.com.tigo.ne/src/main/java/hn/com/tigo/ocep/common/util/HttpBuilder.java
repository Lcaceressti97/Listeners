/**
 * HttpBuilder.java
 * SchedulerThread
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.ocep.common.util;

import hn.com.tigo.ocep.cache.FileConfigurationLoader;

import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.config.RequestConfig.Builder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

public class HttpBuilder implements Building {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(HttpBuilder.class);
	
	private static final String  DEFAULT_MAX_PER_ROUTE = "defaultMaxPerRoute";
	
	private static final String  SOCKET_TIMEOUT = "socketTimeout";
	
	private static final String  CONNECT_TIMEOUT = "connectTimeout";
	
	private static final String  MAX_TOTAL = "maxTotal";
	
	private static final String PATH = "properties/ne.httpConfig.properties";
	
	private static HttpBuilder httpBuilder = new HttpBuilder();

	private CloseableHttpClient _httpclient;
		
	private RequestConfig requestConfig;
	
	private FileConfigurationLoader _properties;
	
	private int _maxTotal;
	
	private int _defaultMaxPerRoute;
	
	private int _connectTimeOut;
	
	private int _socketTimeout;

	private HttpBuilder() {
		loadProperties();
		createHttpClient();
	}
	
	private void loadProperties(){
		_properties = new FileConfigurationLoader();
		try {
			_properties.load(PATH);
			_maxTotal = Integer.valueOf(_properties.getProperty(MAX_TOTAL));
			_defaultMaxPerRoute = Integer.valueOf(_properties.getProperty(DEFAULT_MAX_PER_ROUTE));
			_connectTimeOut = Integer.valueOf(_properties.getProperty(CONNECT_TIMEOUT));
			_socketTimeout = Integer.valueOf(_properties.getProperty(SOCKET_TIMEOUT));
		} catch (IOException e) {
			LOGGER.error(e);
			_maxTotal = 10;
			_defaultMaxPerRoute = 10  ;
			_connectTimeOut = 5000;
			_socketTimeout = 5000;
			
		}
	}
	
	private void createHttpClient() {
		final PoolingHttpClientConnectionManager connManager = new PoolingHttpClientConnectionManager();
		connManager.setMaxTotal(_maxTotal);
		connManager.setDefaultMaxPerRoute(_defaultMaxPerRoute);
		final Builder builder = RequestConfig.custom();
		builder.setConnectTimeout(_connectTimeOut);
		builder.setSocketTimeout(_socketTimeout);
		requestConfig = builder.build();
		final HttpClientBuilder httpClientBuilder = HttpClients.custom();
		httpClientBuilder.setConnectionManager(connManager);
		_httpclient = httpClientBuilder.build();
	}

	public static HttpBuilder getInstance() {
		return httpBuilder;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.Building#getHttpclient()
	 */
	public CloseableHttpClient getHttpclient() {
		return _httpclient;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.Building#getRequestConfig()
	 */
	public RequestConfig getRequestConfig() {
		return requestConfig;
	}

}
