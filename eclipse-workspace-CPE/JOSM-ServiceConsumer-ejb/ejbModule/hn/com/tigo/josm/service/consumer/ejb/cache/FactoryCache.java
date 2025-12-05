package hn.com.tigo.josm.service.consumer.ejb.cache;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;

import hn.com.tigo.josm.service.consumer.ejb.utils.JsonLoader;

/**
 * Class responsible of getting all the properties from the cache.
 *
 * @author Gary Gonzalez
 * @version 1.0.0
 * @since 07-26-2016 03:57:19 PM 2016
 */
public class FactoryCache {

	/**
	 * Singleton reference to the factory cache.
	 */
	private static FactoryCache factoryCache = new FactoryCache();

	/**
	 * The data type factory single instance.
	 */
	private final DatatypeFactory datatypeFactory;

	/**
	 * The instance of the configuration cache.
	 */
	private final CacheManager cacheManager;

	/** The json loader partitions. */
	private final JsonLoader jsonLoaderPartitions;

	/** The json loader partitions. */
	private final JsonLoader jsonLoaderRisks;

	/** The is new reset. */
	private boolean isNewReset;

	/**
	 * Default constructor. Instantiates the DataTypeFactory and gets the
	 * configuration file for the first time.
	 */
	public FactoryCache() {
		try {
			this.datatypeFactory = DatatypeFactory.newInstance();
			this.cacheManager = new CacheManager();
			jsonLoaderPartitions = new JsonLoader(84000000, "./properties/josm/service/consumer/josmRolls.json");
			jsonLoaderRisks = new JsonLoader(84000000, "./properties/josm/service/consumer/partitionRisk.json");
			isNewReset = true;
		} catch (DatatypeConfigurationException e) {
			throw new IllegalStateException(e);
		}
	}

	/**
	 * Method responsible of getting the single instance of the FactoryCache.
	 * 
	 * @return the factory cache instance.
	 */
	public static FactoryCache getInstance() {
		return FactoryCache.factoryCache;
	}

	/**
	 * Gets the data type factory instance.
	 * 
	 * @return the data type factory.
	 */
	public DatatypeFactory getDatatypeFactory() {
		return this.datatypeFactory;
	}

	/**
	 * Gets the cache manager.
	 *
	 * @return the cache manager
	 */
	public CacheManager getCacheManager() {
		return cacheManager;
	}

	/**
	 * Gets the json loader partitions.
	 *
	 * @return the json loader partitions
	 */
	public JsonLoader getJsonLoaderPartitions() {
		return jsonLoaderPartitions;
	}

	/**
	 * Gets the json loader risks.
	 *
	 * @return the json loader risks
	 */
	public JsonLoader getJsonLoaderRisks() {
		return jsonLoaderRisks;
	}

	/**
	 * Checks if is new reset.
	 *
	 * @return true, if is new reset
	 */
	public boolean isNewReset() {
		return isNewReset;
	}

	/**
	 * Sets the new reset.
	 *
	 * @param isNewReset
	 *            the new new reset
	 */
	public void setNewReset(final boolean isNewReset) {
		this.isNewReset = isNewReset;
	}

}
