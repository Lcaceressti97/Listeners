package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core;

import java.util.Map;

import javax.ws.rs.core.Response;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.TertioConstantsDriver;

/**
 * This HttpTertio class is connection, type of POST and 3 parameters are obtained:
 *url, buildable, properties.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 01:32:20 PM 2019
 */
public class HttpTertio extends PostMethod<String> {

	/** Attribute that determine buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance("Tertio");

	/**
	 * Instantiates a new http tertio.
	 *
	 * @param url the url
	 * @param properties the properties
	 */
	public HttpTertio(final String url, final Map<String, String> properties) {
		super(TertioConstantsDriver.URL, url, buildable, properties);
	}

	/**
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String,
	 * int, java.lang.String)
	 */
	@Override
	protected String getResponse(String response, int responseCode, String responseMessage) throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		}
		throw new HttpClientException(responseMessage);
	}

}
