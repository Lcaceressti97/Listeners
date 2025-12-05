package hn.com.tigo.josm.cbs.driver.common;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.ws.rs.core.Response;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPFault;
import javax.xml.soap.SOAPMessage;

import org.apache.http.HttpStatus;

import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.http.Buildable;
import hn.com.tigo.josm.common.http.PoolingBuilder;
import hn.com.tigo.josm.common.http.PostMethod;

/**
 * HttpCBS.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 11/04/2018 08:11:22 AM 2018
 */
public class HttpCBS extends PostMethod<String> {

	/** The Constant HTTP_RESPONSE_CODE_OK. */
	private static final String CONFIG_JSON = "Cbs";

	/** Attribute that determine buildable. */
	private static Buildable buildable = PoolingBuilder.getInstance(CONFIG_JSON);

	/**
	 * Instantiates a new HTTP implementation for CBS services.
	 *
	 * @param url
	 *            the end point CBS
	 * @param properties
	 *            the HTTP header properties
	 * @throws SOAPException
	 *             the SOAP exception
	 */
	public HttpCBS(final String url, final Map<String, String> properties) throws SOAPException {
		super(url, buildable, properties);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String, int, java.lang.String)
	 */
	public String getResponse(final String response, final int responseCode, final String responseMessage)
			throws HttpClientException {

		if (responseCode == Response.Status.OK.getStatusCode()) {
			return response;
		} else if (response != null && !response.isEmpty()) {
			try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
					response.getBytes(StandardCharsets.UTF_8))) {
				final SOAPMessage message = ObjectFactoryCache.getInstance().getMessageFactory().createMessage(null,
						byteArrayInputStream);
				final SOAPBody body = message.getSOAPBody();
				if (body.hasFault()) {
					final SOAPFault fault = body.getFault();
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, fault.getFaultString(),
							String.valueOf(HttpStatus.SC_INTERNAL_SERVER_ERROR), null);
				}
			} catch (SOAPException | IOException | AdapterException e) {
				throw new HttpClientException(e.getMessage(), e);
			}
		}

		throw new HttpClientException(responseMessage);
	}
	
}
