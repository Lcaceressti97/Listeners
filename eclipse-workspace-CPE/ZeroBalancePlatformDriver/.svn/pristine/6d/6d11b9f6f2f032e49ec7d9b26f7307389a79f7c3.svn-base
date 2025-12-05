/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import javax.ws.rs.core.Response;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.DeleteMethod;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.ConstantsDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Parameter;

/**
 * The Class HttpConnectorDelete, This class provides the bridge for HTTP connection methods necessary
 * to execute the operations with DELETE methods.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 29/05/2018 09:32:59 AM
 */
public class HttpConnectorDelete extends DeleteMethod<String> {
	
	/** Attribute that determine buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance(Parameter.CONFIG_JSON.getValue());

	/**
	 * Instantiates a new HTTP connector delete.
	 *
	 * @param url the URL or end-point to execute operation HTTP
	 * @param properties the properties
	 */
	public HttpConnectorDelete(final String url, final Map<String, String> properties) {
		super(ConstantsDriver.STATIC_URL, url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	@Override
	protected String getResponse(final String response, final int responseCode, final String responseMessage) throws HttpClientException {
		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;

		} else if (responseCode == Response.Status.NOT_FOUND.getStatusCode()) {
			return response;

		} else if (responseCode == Response.Status.INTERNAL_SERVER_ERROR.getStatusCode()) {
			return response;
		}
		throw new HttpClientException(response);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#loadEntity(java.lang.String, java.lang.String)
	 */
	@Override
	protected void loadEntity(final String request, final String charset) throws UnsupportedEncodingException {
		return;
	}

}
