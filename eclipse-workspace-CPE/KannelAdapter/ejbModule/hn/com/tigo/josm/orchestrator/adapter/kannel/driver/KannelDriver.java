package hn.com.tigo.josm.orchestrator.adapter.kannel.driver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.kannel.util.HttpConnector;

/**
 * KannelDriver contains all process to task the KannelAdapter.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 */
public class KannelDriver {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(KannelDriver.class);

	/** The Constant PATH. */
	private static final String PATH = "./properties/config-adapter-json/kannel/kannel.json";

	/** The Constant CONFIG_JSON. */
	private static final String CONFIG_JSON = "kannel";

	/** The {@link HttpConnector} instance. */
	private HttpConnector httpConnector;

	/** The properties. */
	private Map<String, String> properties;

	/**
	 * Instantiates a new kannel driver.
	 *
	 * @param instances
	 *            the instances
	 */
	public KannelDriver() {
		super();

		this.properties = new HashMap<>();
		this.properties.put("Connection", "close");

	}

	/**
	 * Send sms all product.
	 *
	 * @param request
	 *            the request
	 * @return the kannel response
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public KannelResponse sendSMS(final KannelRequest request) throws IOException {
		KannelResponse res = null;
		final String url = request.getEndPoint().concat(KannelAdapterConstants.QUERY_STRING_URL);

		final String requestUrl = String.format(url, request.getUser(), request.getPassword(), request.getFrom(),
				request.getTo(), request.getMessage());

		this.httpConnector = new HttpConnector(requestUrl, this.properties);

		LOGGER.info("executing HTTP GET to " + request.getEndPoint());
		String response = httpConnector.invoke(requestUrl, StandardCharsets.UTF_8);

		response = response.contains(":") ? response.substring(response.indexOf(":") + 2, response.length() - 1)
				: response;

		res = new KannelResponse(this.httpConnector.getStatusCode(), response);

		return res;
	}

	/**
	 * Send sms Prestamito.
	 *
	 * @param request
	 *            the request
	 * @return the kannel response
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public KannelResponse sendSMSPrestamito(KannelRequest request) throws IOException, AdapterException {

		final CloseableHttpClient httpclient = HttpClients.createDefault();
		CloseableHttpResponse response = null;
		KannelResponse res = null;

		try {
			openFileConfigurationPrestamito();
			String url = KannelConfigurationPrestamito.getBaseUrl() + KannelAdapterConstants.QUERY_STRING_URL;
			final String requestUrl = String.format(url, KannelConfigurationPrestamito.getUser(),
					KannelConfigurationPrestamito.getPass(), request.getFrom(), request.getTo(), request.getMessage());
			final HttpGet httpget = new HttpGet(requestUrl);
			httpget.setHeader("Connection", "close");

			LOGGER.info("executing HTTP GET to " + request.getEndPoint());
			response = httpclient.execute(httpget);
			final StatusLine statusLine = response.getStatusLine();
			res = new KannelResponse(statusLine.getStatusCode(), statusLine.getReasonPhrase());
		} finally {
			if (response != null) {
				response.close();
			}
			httpclient.close();
		}

		return res;
	}

	/**
	 * the openFileConfigurationPrestamito for new kannel.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public void openFileConfigurationPrestamito() throws AdapterException {
		try {
			if (KannelConfigurationPrestamito.getTimeExpiration() == 0) {
				final ServiceLocator serviceLocator = ServiceLocator.getInstance();
				final ConfigurationJosmRemote configurationJosm = serviceLocator
						.getService(AdapterConstants.CONFIGURATION_JDNI);
				setConfig(deserialize(configurationJosm.getFileFromSystem(PATH)));
				KannelConfigurationPrestamito.setUltimaFechaEjecucion(Calendar.getInstance());
			} else {
				Calendar nuevaFecha = Calendar.getInstance();
				nuevaFecha.add(Calendar.MILLISECOND, KannelConfigurationPrestamito.getTimeExpiration());
				if (nuevaFecha.after(Calendar.getInstance())) {
					final ServiceLocator serviceLocator = ServiceLocator.getInstance();
					final ConfigurationJosmRemote configurationJosm = serviceLocator
							.getService(AdapterConstants.CONFIGURATION_JDNI);
					setConfig(deserialize(configurationJosm.getFileFromSystem(PATH)));
					KannelConfigurationPrestamito.setUltimaFechaEjecucion(Calendar.getInstance());
				}
			}
		} catch (IOException e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} catch (Exception e) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
	}

	/**
	 * Sets the config.
	 *
	 * @param jsonObj
	 *            the new config
	 */
	private void setConfig(final JsonObject jsonObj) {
		KannelConfigurationPrestamito.setBaseUrl(jsonObj.getJsonObject(CONFIG_JSON).getString("baseUrl"));
		KannelConfigurationPrestamito.setUser(jsonObj.getJsonObject(CONFIG_JSON).getString("user"));
		KannelConfigurationPrestamito.setPass(jsonObj.getJsonObject(CONFIG_JSON).getString("pass"));
		KannelConfigurationPrestamito.setTimeExpiration(jsonObj.getJsonObject(CONFIG_JSON).getInt("timeExpiration"));
	}

	/**
	 * Return the object for Json.
	 *
	 * @param content
	 *            the content
	 * @return JsonObject
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private JsonObject deserialize(final byte[] content) throws IOException {
		try (ByteArrayInputStream bais = new ByteArrayInputStream(content);
				JsonReader reader = Json.createReader(bais)) {
			return reader.readObject();
		}
	}

}
