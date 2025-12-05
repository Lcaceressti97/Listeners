/**
 * PartitioningCache.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.partitioning;

import java.util.Hashtable;
import java.util.Map;

/**
 * PartitioningCache.
 * 
 * Class that allows to manage the cache of the database partitions.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 7/05/2015 15:31:41
 */
public final class PartitioningCache {

	/** Attribute that determine a map of {@link DetailPartitioningCache}. */
	private static Map<String, DetailPartitioningCache> detailPartitioningCacheMap;

	/** Attribute that determine a object of {@link PartitioningCache}. */
	private static PartitioningCache partitioningCache;

	/**
	 * Instantiates a new partitioning cache.
	 */
	private PartitioningCache() {

	}

	/**
	 * Gets the single instance of PartitioningCache.
	 *
	 * @return single instance of PartitioningCache
	 */
	public static synchronized PartitioningCache getInstance() {

		if (partitioningCache == null) {
			partitioningCache = new PartitioningCache();
			detailPartitioningCacheMap = new Hashtable<String, DetailPartitioningCache>();
		}

		return partitioningCache;
	}

	/**
	 * Gets the detail partitioning cache map.
	 *
	 * @return the detail partitioning cache map
	 */
	public Map<String, DetailPartitioningCache> getDetailPartitioningCacheMap() {
		return detailPartitioningCacheMap;
	}

}
