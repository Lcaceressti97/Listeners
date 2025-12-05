package hn.com.tigo.ne.provisioning.utils;

import javax.ws.rs.core.Response;

import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.http.Buildable;
import hn.com.tigo.ne.common.http.PoolingBuilder;
import hn.com.tigo.ne.common.http.PostMethod;


public class HttpConnector extends PostMethod<String> {

	
	private static Buildable buildable = PoolingBuilder.getInstance("cpe");

	public HttpConnector(final String url) {
		super(url, buildable);
	}

	
	protected String getResponse(final String response, final int responseCode, final String responseMessage)
			throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		} 

		throw new HttpClientException(responseMessage);
	}

}
