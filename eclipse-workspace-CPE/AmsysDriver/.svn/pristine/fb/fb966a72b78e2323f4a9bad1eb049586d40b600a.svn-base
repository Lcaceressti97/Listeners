package hn.com.tigo.amsys.core;

import java.util.Map;

import javax.ws.rs.core.Response;
import javax.xml.soap.SOAPException;

import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;

/**
 * Class that verifies the value of the Http response and sends exception to the
 * operation class.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 10:47:57 AM 2018
 */
public class HttpAmsys extends PostMethod<String> {

	/** The Constant HTTP_RESPONSE_CODE_OK. */
	private static final String CONFIG_JSON = "Amsys";

	/** Attribute that determine buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance(CONFIG_JSON);

	/**
	 * Instantiates a new http amsys.
	 *
	 * @param url
	 *            the url
	 * @param properties
	 *            the properties
	 * @throws SOAPException
	 *             the SOAP exception
	 */
	public HttpAmsys(final String url, final Map<String, String> properties) throws SOAPException {
		super(url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	public String getResponse(final String response, final int responseCode, final String responseMessage)
			throws HttpClientException {

		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		}
		
		throw new HttpClientException(response);
	}

}
