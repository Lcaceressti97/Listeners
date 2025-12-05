package hn.com.tigo.josm.orchestrator.driver.home.core;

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
import hn.com.tigo.josm.orchestrator.driver.home.utils.HomeConstantsDriver;

/**
 * The Class HttpApiHome.
 * 
 * @author Laurent G. Cáceres
 * @version 1.0.0
 * @since 10/08/2022
 */
public class HttpHome extends PostMethod<String> {


	/**
	 * Property that exposes the methods for obtaining the specifically
	 * configuration and of the HTTP builders instances.
	 */
	private static Buildable buildable = PoolingBuilder.getInstance(HomeConstantsDriver.CONFIG_NAME);

	private int responseCode;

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
	/**public HttpHome(final String url, final Map<String, String> properties) throws SOAPException {
		super(url, url, buildable, properties);
	}*/
	public HttpHome(String url, Map<String, String> properties) {
		super(url, buildable, properties);
		// TODO Auto-generated constructor stub
	}

	

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.http.ServiceInvoker#getResponse(java.lang.String,
	 * int, java.lang.String)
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

	public int getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(int responseCode) {
		this.responseCode = responseCode;
	}

}
