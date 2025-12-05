package hn.com.tigo.ne.http;

import javax.ws.rs.core.Response;

import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.http.Buildable;
import hn.com.tigo.ne.common.http.PoolingBuilder;
import hn.com.tigo.ne.common.http.PostMethod;

public class HttpScratchCards extends PostMethod<String> {

	/** The instance of a {@link Buildable} object. */
	private static Buildable buildable = PoolingBuilder.getInstance("Pretups");

	/**
	 * Instantiates a new http connector.
	 *
	 * @param url
	 *            the url
	 */
	public HttpScratchCards(final String url) {
		super(url, buildable);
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
