/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.siebel.driver.common;

import javax.ws.rs.core.Response;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;

/**
 * The Class HttpConnector, it's used for create HTTP connections and execute
 * it in a specific endpoint.
 *
 * @author David Diaz
 * @since 02-17-2017 03:29:44 PM
 */
public class HttpConnector extends PostMethod<String> {

	/** The instance of a {@link Buildable} object. */
	private static Buildable buildable = PoolingBuilder.getInstance("siebel");
	
	private static final String HTTP_ERROR_MESSAGE = "%s %s";

	/**
	 * Instantiates a new http connector.
	 *
	 * @param url the url
	 */
	public HttpConnector(final String url) {
		super(url, buildable);
	}

	/**
	 * Method that returns a string with the response.
	 * 	 @param response
	 *            The response body.
	 *   @param responseCode
	 *   		  Code of the response status.
	 *   @param responseMessage
	 *            Message of the response status.
	 *   @return String containing the response body.
	 */
	protected String getResponse(final String response, final int responseCode, final String responseMessage)
			throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		}

		throw new HttpClientException(String.format(HTTP_ERROR_MESSAGE, responseCode, responseMessage));
	}

}
