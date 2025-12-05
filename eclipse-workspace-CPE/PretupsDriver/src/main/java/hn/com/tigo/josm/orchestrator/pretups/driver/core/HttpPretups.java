package hn.com.tigo.josm.orchestrator.pretups.driver.core;

import java.util.Map;

import javax.ws.rs.core.Response;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;
import hn.com.tigo.josm.orchestrator.pretups.driver.constants.PretupsConstantsDriver;

/**
 *This HttpPretups class is connection, type of POST and 3 parameters are obtained:
 *url, buildable, properties.
 * 
 *
 * @author erick.rapalo
 * @version 2.0.0
 * @see 
 * @since 08-09-2018 02:34:02 PM 2018
 */
public class HttpPretups extends PostMethod<String> {
	
	/** Attribute that determine buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance("Pretups");

	/**
	 * Instantiates a new http pretups.
	 *
	 * @param url the url
	 * @param properties the properties
	 */
	public HttpPretups(final String url, final Map<String, String> properties) {
		super(PretupsConstantsDriver.URL, url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	@Override
	protected String getResponse(String response, int responseCode, String responseMessage) throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		}
		throw new HttpClientException(responseMessage);
	}

}
