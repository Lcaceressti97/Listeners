package hn.com.tigo.ne.cpe.controller;

import java.util.Map;

import javax.ws.rs.core.Response;

import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.http.Buildable;
import hn.com.tigo.ne.common.http.PoolingBuilder;
import hn.com.tigo.ne.common.http.PostMethod;

/**
 * HttpConnector.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 10:29:36 AM 2018
 */
public class HttpConnector extends PostMethod<String> {

	/** The instance of a {@link Buildable} object. */
	private static Buildable buildable = PoolingBuilder.getInstance("cpe");

	/**
	 * Instantiates a new http connector.
	 *
	 * @param url
	 *            the url
	 */
	public HttpConnector(final String url) {
		super(url, buildable);
	}
	
	/**
	 * Instantiates a new http connector.
	 *
	 * @param url the url
	 * @param properties the properties
	 */
	public HttpConnector(final String url, final Map<String, String> properties) {
		super(url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.ne.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	@Override
	protected String getResponse(final String response, final int responseCode, final String responseMessage)
			throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		} 

		String messageError =  responseCode+"|"+responseMessage;
		throw new HttpClientException(messageError);
	}

}
