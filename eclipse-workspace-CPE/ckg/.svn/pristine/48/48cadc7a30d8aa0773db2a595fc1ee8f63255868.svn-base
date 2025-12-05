package hn.com.tigo.josm.orchestrator.ckg.driver.core;

import java.util.Map;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;

import javax.ws.rs.core.Response;

/**
 * HttpCkg. This class provides the bridge for Http connection methods necessary
 * to execute the operations.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
public class HttpCkg extends PostMethod<String> {

	/** The Constant for HTTP configuration name. */
	private static final String CONFIG_JSON = "Ckg";

	/**
	 * Property that exposes the methods for obtaining the specifically
	 * configuration and of the HTTP builders instances
	 */
	private static Buildable buildable = PoolingBuilder.getInstance(CONFIG_JSON);

	/**
	 * Method that instantiates a new HttpCkg.
	 * 
	 * @param url
	 *            The URL that contains web services used by the CkgDriver.
	 * @param properties
	 *            Properties needed for the Http connection.
	 */
	public HttpCkg(final String url, final Map<String, String> properties) {
		super(url, buildable, properties);
	}

	/**
	 * Method that returns a string with the response.
	 * 
	 * @param response
	 *            The response body.
	 * @param responseCode
	 *            Code of the response status.
	 * @param responseMessage
	 *            Message of the response status.
	 * @return String containing the response body.
	 */
	@Override
	public String getResponse(final String response, final int responseCode, final String responseMessage) {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		}
		throw new HttpClientException(response);
	}
}
