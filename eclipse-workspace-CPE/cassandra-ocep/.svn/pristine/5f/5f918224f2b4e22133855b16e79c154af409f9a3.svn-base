/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.common;

/**
 * The Enumerator Security store the security information for the password of a
 * one connection.
 *
 * @author harold.castillo
 * @since 03-03-2017 04:26:28 PM
 */
public enum Security {

	AES("AES"),

	CIPHER_AES("AES/CBC/PKCS5PADDING"),

	RANDOM_INIT_VECTOR("RandomInitVector"),

	KEY("dde1ac64-1c1f-4c");

	private String value;

	Security(final String value) {
		this.setValue(value);
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

}
