package hn.com.tigo.josm.tigomoneyreversetransactionutil;

import java.util.Map;

import javax.xml.soap.SOAPException;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;
import hn.com.tigo.josm.mobiquity.util.MobiquityConstants;

/**
 * The class HttpMobiquity contains the Invoker Service Logic for MobiquityDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 18-oct-2016
 */
public class HttpMobiquity extends PostMethod<String> {

	/** The buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance(MobiquityConstants.PARTITION_NAME);

	/**
	 * Instantiates a new http mobiquity.
	 *
	 * @param url the url
	 * @param properties the properties
	 * @throws SOAPException the SOAP exception
	 */
	public HttpMobiquity(final String url, final Map<String, String> properties) throws SOAPException {
		super(url, buildable, properties);
	}

	/**
	 * Gets the String response from the service.
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	@Override
	protected String getResponse(String response, int responseCode, String responseMessage) throws HttpClientException {
		return response;
	}
}