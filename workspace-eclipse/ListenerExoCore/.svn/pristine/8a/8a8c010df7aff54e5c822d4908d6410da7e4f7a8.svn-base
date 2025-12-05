package hn.com.tigo.core.http;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.config.RequestConfig.Builder;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

/**
 * PoolingBuilder.
 *
 * @author harold.castillo
 * @version 1.0
 * @since 09-27-2016 04:49:57 PM
 */
public class PoolingBuilder extends AbstractBuilder {

	/** The pooling builder. */
	private static PoolingBuilder poolingBuilder;

	/**
	 * Instantiates a new pooling builder.
	 *
	 * @param httpConfigName
	 *            the http config name
	 */
	private PoolingBuilder() {
		super();
	}

	/**
	 * Gets the single instance of PoolingBuilder.
	 *
	 * @param httpConfigName
	 *            the HTTP configuration name
	 * @return single instance of PoolingBuilder
	 */
	public static PoolingBuilder getInstance() {

		if (poolingBuilder == null) {
			poolingBuilder = new PoolingBuilder();
		}

		return PoolingBuilder.poolingBuilder;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.http.AbstractBuilder#createHttpClient()
	 */
	protected void createHttpClient() {

		final PoolingHttpClientConnectionManager connManager = new PoolingHttpClientConnectionManager();
		connManager.setMaxTotal(100);
		connManager.setDefaultMaxPerRoute(20);
		final Builder builder = RequestConfig.custom();
		builder.setConnectTimeout(15000);
		builder.setConnectionRequestTimeout(15000);
		builder.setSocketTimeout(30000);
		requestConfig = builder.build();
		final HttpClientBuilder httpClientBuilder = HttpClients.custom();
		httpClientBuilder.setConnectionManager(connManager);
		httpclient = httpClientBuilder.build();

	}

}
