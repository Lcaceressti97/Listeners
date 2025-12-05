package hn.com.tigo.josm.service.consumer.ejb.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.service.consumer.ejb.cache.Cache;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;

/**
 * The class JsonLoader contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jul 14, 2017
 */
public class JsonLoader extends Cache<JsonObject, CacheException> {

	/** This attribute will store an instance of log4j for Scheduler class. */
	private static final Logger LOGGER = Logger.getLogger(JsonLoader.class);

	/**
	 * Instantiates a new json loader.
	 */
	public JsonLoader() {
		super();
	}

	/**
	 * Instantiates a new json loader.
	 *
	 * @param path
	 *            the path
	 */
	public JsonLoader(String path) {
		super(path);
	}

	/**
	 * Instantiates a new json loader.
	 *
	 * @param expiration
	 *            the expiration
	 * @param path
	 *            the path
	 */
	public JsonLoader(int expiration, String path) {
		super(expiration, path);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.cache.Cache#loadData()
	 */
	public JsonObject loadData() throws CacheException {

		JsonObject parameter = null;
		try {
			final byte[] a = this.getFileFromSystem(this.path);
			parameter = deserialize(a);
			LOGGER.info("JsonObject loadData :::::::: " + parameter);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException("Load configuration error", "Failed to load the configuration for the path ".concat(this.path));
		}

		return parameter;
	}

	/**
	 * Load data.
	 *
	 * @param path
	 *            the path
	 * @return the json object
	 * @throws ConfigurationException
	 *             the configuration exception
	 */
	public JsonObject loadData(final String path) throws CacheException {
		this.path = path;
		return loadData();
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
		try (ByteArrayInputStream bais = new ByteArrayInputStream(content); JsonReader reader = Json.createReader(bais)) {
			return reader.readObject();
		}
	}

	/**
	 * Gets the file from the server and sends the byte array.
	 *
	 * @param path
	 *            the path from server
	 * @return the byte array from system
	 * @throws CacheException 
	 */
	public byte[] getFileFromSystem(final String path) throws CacheException {
		final ByteArrayOutputStream out = new ByteArrayOutputStream();
		final byte[] buffer = new byte[1024];
		FileInputStream stream = null;

		try {

			stream = new FileInputStream(path);

			int index = 0;
			while ((index = stream.read(buffer)) != -1) {
				out.write(buffer, 0, index);
			}

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException("Load configuration error",
					"Failed to load the configuration for the path ".concat(this.path));
		} finally {
			try {
				if (stream != null) {
					stream.close();
				}
			} catch (IOException e) {
				LOGGER.error(e.getMessage(), e);
				throw new CacheException("Load configuration error",
						"Failed to load the configuration for the path ".concat(this.path));
			}
		}

		return out.toByteArray();
	}

}
