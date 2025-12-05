package hn.com.tigo.ne.common.cache;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.http.HttpClientConfiguration;
import hn.com.tigo.ne.common.utils.ConfigurationService;

/**
 * HttpClientConfigurationCache.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 09:48:02 AM 2018
 */
public class HttpClientConfigurationCache extends Cache<HttpClientConfiguration, HttpClientException> {

	/** The http config name. */
	private final String httpConfigName;

	/**
	 * Instantiates a new http client configuration cache.
	 *
	 * @param httpConfigName
	 *            the http config name
	 */
	public HttpClientConfigurationCache(final String httpConfigName) {
		super("./properties/invoker/configuration.json");
		this.httpConfigName = httpConfigName;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.cache.Cache#loadData()
	 */
	@Override
	public HttpClientConfiguration loadData() throws HttpClientException {

		final HttpClientConfiguration httpClientConfiguration = new HttpClientConfiguration();

		final byte[] file = ConfigurationService.getFileFromSystem(this.path);

		// Loading the configuration
		try {
			final JsonObject jsonObj = this.deserialize(file);
			httpClientConfiguration.setConnectionRequestTimeout(
					jsonObj.getJsonObject(httpConfigName).getInt("connectionRequestTimeout"));
			httpClientConfiguration.setConnectTimeout(jsonObj.getJsonObject(httpConfigName).getInt("connectTimeout"));
			httpClientConfiguration
					.setDefaultMaxPerRoute(jsonObj.getJsonObject(httpConfigName).getInt("defaultMaxPerRoute"));
			httpClientConfiguration.setMaxTotal(jsonObj.getJsonObject(httpConfigName).getInt("maxTotal"));
			httpClientConfiguration.setSocketTimeout(jsonObj.getJsonObject(httpConfigName).getInt("socketTimeout"));
			super.expiration = jsonObj.getJsonObject(httpConfigName).getInt("expirationTimeCache");

		} catch (IOException e) {
			throw new HttpClientException(e.getCause().getMessage(), e);
		}

		return httpClientConfiguration;
	}

	/**
	 * Deserialize.
	 *
	 * @param content
	 *            the content
	 * @return the json object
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
