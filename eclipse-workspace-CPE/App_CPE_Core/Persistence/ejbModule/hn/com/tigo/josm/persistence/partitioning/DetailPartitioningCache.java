/**
 * DetailPartitioningCache.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.partitioning;

import hn.com.tigo.josm.common.configuration.dto.Partitioning;

import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

/**
 * DetailPartitioningCache.
 * 
 * Class that allows to encapsulate information of the partition of the
 * connection.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 7/05/2015 16:48:16
 */
public class DetailPartitioningCache {

	/** Attribute that determine partitioning object. */
	private Partitioning partitioning;
	
	/** Attribute that determine the information partition map. */
	private Map<Long, String> partitionMap;

	/** Attribute that determine date init cache. */
	private Date dateInitCache;
	
	/**
	 * Instantiates a new detail partitioning cache.
	 */
	public DetailPartitioningCache() {
		partitionMap = new Hashtable<Long, String>();
	}

	/**
	 * Gets the date init cache.
	 *
	 * @return the date init cache
	 */
	public Date getDateInitCache() {
		return dateInitCache;
	}

	/**
	 * Sets the date init cache.
	 *
	 * @param dateInitCache
	 *            the new date init cache
	 */
	public void setDateInitCache(final Date dateInitCache) {
		this.dateInitCache = dateInitCache;
	}

	/**
	 * Gets the partitioning.
	 *
	 * @return the partitioning
	 */
	public Partitioning getPartitioning() {
		return partitioning;
	}

	/**
	 * Sets the partitioning.
	 *
	 * @param partitioning
	 *            the new partitioning
	 */
	public void setPartitioning(final Partitioning partitioning) {
		this.partitioning = partitioning;
	}

	/**
	 * @return the partitionMap
	 */
	public Map<Long, String> getPartitionMap() {
		return partitionMap;
	}
	
}
