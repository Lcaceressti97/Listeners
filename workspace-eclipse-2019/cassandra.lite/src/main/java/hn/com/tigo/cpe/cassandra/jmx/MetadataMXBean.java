/*
 * Copyright 2017 (C) ${company}
 */
package hn.com.tigo.cpe.cassandra.jmx;

/**
 * The interface MetadataMXBean allows to expose the MBean attributes for
 * metadata information.
 *
 * @author Leonardo Vijil
 * @since 16-12-2021 04:26:14 PM
 */
public interface MetadataMXBean {

	/**
	 * Gets the metadata.
	 *
	 * @return the metadata
	 */
	String getMetadata();

}
