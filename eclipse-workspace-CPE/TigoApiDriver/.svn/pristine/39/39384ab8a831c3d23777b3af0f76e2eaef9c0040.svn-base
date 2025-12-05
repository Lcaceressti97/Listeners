package hn.com.tigo.josm.http;

import java.util.Map;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;

/**
 * The Class TTHttpConnector, it's used for create HTTP connections and execute
 * it in a specific endpoint.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 02/10/2018
 */
public class HttpConnector extends PostMethod<String> {

	/** The buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance(TigoApiDriverConstants.TIGOAPI_INVOKE);

	/**
	 * Instantiates a new http connector.
	 *
	 * @param url the url
	 * @param properties the properties
	 */
	public HttpConnector(final String staticUrl, final String url, final Map<String, String> properties) {
		super(staticUrl, url, buildable, properties);
	}

	/**
	 * Gets the response of a execution service.
	 *
	 * @param response the response
	 * @param responseCode the response code
	 * @param responseMessage the response message
	 * @return the response
	 * @throws HttpClientException the http client exception
	 */
	@Override
	protected String getResponse(String response, int responseCode, String responseMessage) throws HttpClientException {
		return response;
	}

}
