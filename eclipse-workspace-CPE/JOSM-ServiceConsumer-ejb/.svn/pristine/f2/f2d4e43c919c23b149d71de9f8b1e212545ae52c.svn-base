package hn.com.tigo.josm.service.consumer.ejb.cache;

import java.io.IOException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;

/**
 * The class CacheManager contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 23, 2017
 */
public class CacheManager extends Cache<CacheLoader, CacheException> {

	/**
	 * The logger of the class.
	 */
	private static final Logger LOGGER = Logger.getLogger(CacheManager.class);

	/**
	 * The class used to load files from the file system.
	 */
	protected CacheLoader properties;

	/**
	 * Instantiates a new cache manager.
	 */
	public CacheManager() {
		super();
		this.path = ServiceConsumerConstants.PROPERTIES_PATH;
		this.properties = new CacheLoader();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.cache.Cache#loadData()
	 */
	@Override
	protected CacheLoader loadData() throws CacheException {
		try {
			this.properties.load(this.path);
			this.expiration = ServiceConsumerConstants.CACHE_EXPIRATION;
		} catch (IOException e) {
			LOGGER.error(e);
			throw new CacheException(e.getMessage(), e);
		}

		return this.properties;
	}

	/**
	 * Gets the properties.
	 *
	 * @return the properties
	 */
	public CacheLoader getProperties() {
		return properties;
	}

	/**
	 * Sets the properties.
	 *
	 * @param properties
	 *            the new properties
	 */
	public void setProperties(final CacheLoader properties) {
		this.properties = properties;
	}

}
