
package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core;

import java.util.Map;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.ConstantsDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;
import hn.com.tigo.josm.common.http.GetMethod;

import javax.ws.rs.core.Response;


/**
 * HttpConnectorGet. This class provides the bridge for Http connection methods necessary
 * to execute the operations with get methods.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018 09:26:24 PM
 */
public class HttpConnectorGet  extends GetMethod<String>{

	/** Property that exposes the methods for obtaining the specifically configuration and of the HTTP builders instances. */
	private static Buildable buildable = PoolingBuilder.getInstance(Parameter.CONFIG_JSON.getValue());

	/**
	 * Method that instantiates a new HttpConnector.
	 * 
	 * @param url
	 *            The URL that contains web services used by the CkgDriver.
	 * @param properties
	 *            Properties needed for the Http connection.
	 */
	public HttpConnectorGet(final String url, final Map<String, String> properties) {
		super(ConstantsDriver.STATIC_URL, url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	@Override
	public String getResponse(final String response, final int responseCode, final String responseMessage) {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;

		} else if (responseCode == Response.Status.NOT_FOUND.getStatusCode()) {
			return response;

		} else if (responseCode == Response.Status.INTERNAL_SERVER_ERROR.getStatusCode()) {
			return response;
		}
		throw new HttpClientException(response);
	}
}
