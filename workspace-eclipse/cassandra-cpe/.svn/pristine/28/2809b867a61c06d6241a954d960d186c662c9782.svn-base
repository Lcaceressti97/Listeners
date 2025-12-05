/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.test;

import hn.com.tigo.cpe.cassandra.common.Configuration;

/**
 * Contains the cassandra unit configuration.
 * 
 * @author harold.castillo
 * @since 03-03-2017 04:26:23 PM
 */
public class ConfigurationTest {

	public static final long EXECUTIONBLOCKCOUNT = 2000;

	public static final int COREPOOLSIZE = 100;

	public static final int MAXIMUMPOOLSIZE = 200;

	public static final int KEEPALIVETIME = 200;

	public static final int THREADSLEEP = 1000;

	public static final int CONNECTIONSPERHOSTLOCALMIN = 4;

	public static final int CONNECTIONSPERHOSTLOCALMAX = 10;

	public static final int CONNECTIONSPERHOSTREMOTEMIN = 2;

	public static final int CONNECTIONSPERHOSTREMOTEMAX = 4;

	public static final int MAXREQUESTSPERCONNECTIONLOCAL = 32768;

	public static final int MAXREQUESTSPERCONNECTIONREMOTE = 2000;

	public static final String[] HOSTNAMES = { "localhost" };

	public static final String USERNAME = "";

	public static final String PASSWORD = "";

	public static final int PORT = 9042;

	public static final String LOCALDC = "dc1";

	public static final int USEDHOSTSPERREMOTEDC = 2;

	public static final ConfigurationTest CONFIGURATION_TEST = new ConfigurationTest();

	private ConfigurationTest() {

	}

	public Configuration getConfiguration(final String name, final String[] keyspaces) {

		final Configuration configuration = new Configuration(name, EXECUTIONBLOCKCOUNT, COREPOOLSIZE, MAXIMUMPOOLSIZE,
				KEEPALIVETIME, THREADSLEEP, CONNECTIONSPERHOSTLOCALMIN, CONNECTIONSPERHOSTLOCALMAX,
				CONNECTIONSPERHOSTREMOTEMIN, CONNECTIONSPERHOSTREMOTEMAX, MAXREQUESTSPERCONNECTIONLOCAL,
				MAXREQUESTSPERCONNECTIONREMOTE, HOSTNAMES, USERNAME, PASSWORD, PORT, LOCALDC, USEDHOSTSPERREMOTEDC,
				keyspaces);

		return configuration;
	}

}
