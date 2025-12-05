/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.exception;

/**
 * The Class CacheException.
 *
 * @author Leonardo Vijil
 * @since 16-12-2021 04:26:14 PM
 */
public class CassandraException extends Exception {

	private static final long serialVersionUID = 1L;

	public CassandraException(String message, Throwable cause) {
		super(message, cause);
	}

}
