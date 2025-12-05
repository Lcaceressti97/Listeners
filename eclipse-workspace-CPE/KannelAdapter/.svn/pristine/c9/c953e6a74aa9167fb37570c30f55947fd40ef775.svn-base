package hn.com.tigo.josm.orchestrator.adapter.kannel.util;

import java.util.Map;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.GetMethod;
import hn.com.tigo.josm.common.http.PoolingBuilder;

/**
 * HttpConnector.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 2/03/2018 09:19:22 AM 2018
 */
public class HttpConnector extends GetMethod<String> {

	/** The instance of a {@link Buildable} object. */
	private static Buildable buildable = PoolingBuilder.getInstance("kannel");

	/**
	 * Instantiates a new http connector.
	 *
	 * @param url
	 *            the url
	 * @param buildable
	 *            the buildable
	 */
	public HttpConnector(final String url, final Map<String, String> properties) {
		super(url, buildable, properties);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String,
	 * int, java.lang.String)
	 */
	@Override
	protected String getResponse(String response, int responseCode, String responseMessage) throws HttpClientException {
		return response;
	}

}
