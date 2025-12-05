package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core;

import java.util.Map;

import javax.ws.rs.core.Response;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.ConstantsDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * HttpConnectorPost. This class provides the bridge for Http connection methods necessary
 * to execute the operations with post methods.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018 09:26:24 PM
 */
public class HttpConnectorPost extends PostMethod<String> {

	/** Property that exposes the methods for obtaining the specifically configuration and of the HTTP builders instances. */
	private static Buildable buildable = PoolingBuilder.getInstance(Parameter.CONFIG_JSON.getValue());

	/**
	 * Method that instantiates a new HttpConnector.
	 * 
	 * @param url
	 *            The URL that contains web services used by the ZeroBalance.
	 * @param properties
	 *            Properties needed for the Http connection.
	 */
	public HttpConnectorPost(final String url, final Map<String, String> properties) {
		super(ConstantsDriver.STATIC_URL, url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigConstantsDriver.STATIC_URLo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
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
