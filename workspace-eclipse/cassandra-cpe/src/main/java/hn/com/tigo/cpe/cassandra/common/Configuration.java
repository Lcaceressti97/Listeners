/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.common;

import java.io.Serializable;

/**
 * The Class Configuration encapsulates the connection information.
 *
 * @author harold.castillo
 * @since 03-03-2017 04:28:51 PM
 */
public class Configuration implements Serializable {
	
	private static final long serialVersionUID = 951791739453554089L;

	/** The name of the connection. */
	private String name;

	/** The execution block count. */
	private long executionBlockCount;

	/** The core pool size. */
	private long corePoolSize;

	/** The maximum pool size. */
	private long maximumPoolSize;

	/** The keep alive time. */
	private long keepAliveTime;

	/** The thread sleep. */
	private long threadSleep;

	/** The connections per host local minimum. */
	private int connectionsPerHostLocalMin;

	/** The connections per host local maximum. */
	private int connectionsPerHostLocalMax;

	/** The connections per host remote minimum. */
	private int connectionsPerHostRemoteMin;

	/** The connections per host remote maximum. */
	private int connectionsPerHostRemoteMax;

	/** The max requests per connection local. */
	private int maxRequestsPerConnectionLocal;

	/** The max requests per connection remote. */
	private int maxRequestsPerConnectionRemote;

	/** The host names to connect. */
	private String[] hostnames;

	/** The connection user name. */
	private String username;

	/** The connection password. */
	private String password;

	/** The port. */
	private int port;

	/** The local data center. */
	private String localDc;

	/** The used hosts per remote data center. */
	private int usedHostsPerRemoteDc;

	/** The keyspaces array. */
	private String[] keyspaces;
	
	/**
	 * Instantiates a new configuration.
	 */
	public Configuration() {
		super();
	}

	/**
	 * Instantiates a new configuration.
	 *
	 * @param name
	 *            the name
	 * @param executionBlockcount
	 *            the execution block count
	 * @param corePoolSize
	 *            the core pool size
	 * @param maximumPoolSize
	 *            the maximum pool size
	 * @param keepAliveTime
	 *            the keep alive time
	 * @param threadSleep
	 *            the thread sleep
	 * @param connectionsPerHostLocalMin
	 *            the connections per host local minimum
	 * @param connectionsPerHostLocalMax
	 *            the connections per host local maximum
	 * @param connectionsPerHostRemoteMin
	 *            the connections per host remote minimum
	 * @param connectionsPerHostRemoteMax
	 *            the connections per host remote maximum
	 * @param maxRequestsPerConnectionLocal
	 *            the max requests per connection local
	 * @param maxRequestsPerConnectionRemote
	 *            the max requests per connection remote
	 * @param hostnames
	 *            the host names
	 * @param username
	 *            the user name
	 * @param password
	 *            the password of the connection
	 * @param port
	 *            the port of the connection
	 * @param localDc
	 *            the local data center name
	 * @param usedHostsPerRemoteDc
	 *            the used hosts per remote data center name
	 * @param keyspaces
	 *            the keyspaces array allows to create the session for the
	 *            specific application.
	 */
	public Configuration(final String name, final long executionBlockcount, final int corePoolSize,
			final int maximumPoolSize, final int keepAliveTime, final int threadSleep,
			final int connectionsPerHostLocalMin, final int connectionsPerHostLocalMax,
			final int connectionsPerHostRemoteMin, final int connectionsPerHostRemoteMax,
			final int maxRequestsPerConnectionLocal, final int maxRequestsPerConnectionRemote, final String[] hostnames,
			final String username, final String password, final int port, final String localDc,
			final int usedHostsPerRemoteDc, final String[] keyspaces) {
		this.name = name;
		this.executionBlockCount = executionBlockcount;
		this.corePoolSize = corePoolSize;
		this.maximumPoolSize = maximumPoolSize;
		this.keepAliveTime = keepAliveTime;
		this.threadSleep = threadSleep;
		this.connectionsPerHostLocalMin = connectionsPerHostLocalMin;
		this.connectionsPerHostLocalMax = connectionsPerHostRemoteMax;
		this.connectionsPerHostRemoteMin = connectionsPerHostRemoteMin;
		this.connectionsPerHostRemoteMax = connectionsPerHostRemoteMax;
		this.maxRequestsPerConnectionLocal = maxRequestsPerConnectionLocal;
		this.maxRequestsPerConnectionRemote = maxRequestsPerConnectionRemote;
		this.hostnames = hostnames;
		this.username = username;
		this.password = password;
		this.port = port;
		this.localDc = localDc;
		this.usedHostsPerRemoteDc = usedHostsPerRemoteDc;
		this.keyspaces = keyspaces;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Gets the execution block count.
	 *
	 * @return the execution block count
	 */
	public long getExecutionBlockCount() {
		return executionBlockCount;
	}

	/**
	 * Gets the core pool size.
	 *
	 * @return the core pool size
	 */
	public long getCorePoolSize() {
		return corePoolSize;
	}

	/**
	 * Gets the maximum pool size.
	 *
	 * @return the maximum pool size
	 */
	public long getMaximumPoolSize() {
		return maximumPoolSize;
	}

	/**
	 * Gets the keep alive time.
	 *
	 * @return the keep alive time
	 */
	public long getKeepAliveTime() {
		return keepAliveTime;
	}

	/**
	 * Gets the thread sleep.
	 *
	 * @return the thread sleep
	 */
	public long getThreadSleep() {
		return threadSleep;
	}

	/**
	 * Gets the connections per host local min.
	 *
	 * @return the connections per host local min
	 */
	public int getConnectionsPerHostLocalMin() {
		return connectionsPerHostLocalMin;
	}

	/**
	 * Gets the connections per host local max.
	 *
	 * @return the connections per host local max
	 */
	public int getConnectionsPerHostLocalMax() {
		return connectionsPerHostLocalMax;
	}

	/**
	 * Gets the connections per host remote min.
	 *
	 * @return the connections per host remote min
	 */
	public int getConnectionsPerHostRemoteMin() {
		return connectionsPerHostRemoteMin;
	}

	/**
	 * Gets the connections per host remote max.
	 *
	 * @return the connections per host remote max
	 */
	public int getConnectionsPerHostRemoteMax() {
		return connectionsPerHostRemoteMax;
	}

	/**
	 * Gets the max requests per connection local.
	 *
	 * @return the max requests per connection local
	 */
	public int getMaxRequestsPerConnectionLocal() {
		return maxRequestsPerConnectionLocal;
	}

	/**
	 * Gets the max requests per connection remote.
	 *
	 * @return the max requests per connection remote
	 */
	public int getMaxRequestsPerConnectionRemote() {
		return maxRequestsPerConnectionRemote;
	}

	/**
	 * Gets the hostnames.
	 *
	 * @return the hostnames
	 */
	public String[] getHostnames() {
		return hostnames;
	}

	/**
	 * Gets the keyspaces.
	 *
	 * @return the keyspaces
	 */
	public String[] getKeyspaces() {
		return keyspaces;
	}

	/**
	 * Gets the username.
	 *
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Gets the password.
	 *
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Gets the port.
	 *
	 * @return the port
	 */
	public int getPort() {
		return port;
	}

	/**
	 * Gets the policy local dc.
	 *
	 * @return the policy local dc
	 */
	public String getPolicyLocalDc() {
		return localDc;
	}

	/**
	 * Gets the policy used hosts per remote dc.
	 *
	 * @return the policy used hosts per remote dc
	 */
	public int getPolicyUsedHostsPerRemoteDc() {
		return usedHostsPerRemoteDc;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Sets the execution blockcount.
	 *
	 * @param value
	 *            the new execution blockcount
	 */
	public void setExecutionBlockCount(final long value) {
		this.executionBlockCount = value;
	}

	/**
	 * Sets the core pool size.
	 *
	 * @param value
	 *            the new core pool size
	 */
	public void setCorePoolSize(final long value) {
		this.corePoolSize = value;
	}

	/**
	 * Sets the maximum pool size.
	 *
	 * @param value
	 *            the new maximum pool size
	 */
	public void setMaximumPoolSize(final long value) {
		this.maximumPoolSize = value;
	}

	/**
	 * Sets the keep alive time.
	 *
	 * @param value
	 *            the new keep alive time
	 */
	public void setKeepAliveTime(final long value) {
		this.keepAliveTime = value;
	}

	/**
	 * Sets the thread sleep.
	 *
	 * @param value
	 *            the new thread sleep
	 */
	public void setThreadSleep(final long value) {
		this.threadSleep = value;
	}

	/**
	 * Sets the connections per host local min.
	 *
	 * @param value
	 *            the new connections per host local min
	 */
	public void setConnectionsPerHostLocalMin(final int value) {
		this.connectionsPerHostLocalMin = value;
	}

	/**
	 * Sets the connections per host local max.
	 *
	 * @param value
	 *            the new connections per host local max
	 */
	public void setConnectionsPerHostLocalMax(final int value) {
		this.connectionsPerHostLocalMax = value;
	}

	/**
	 * Sets the connections per host remote min.
	 *
	 * @param value
	 *            the new connections per host remote min
	 */
	public void setConnectionsPerHostRemoteMin(final int value) {
		this.connectionsPerHostRemoteMin = value;
	}

	/**
	 * Sets the connections per host remote max.
	 *
	 * @param value
	 *            the new connections per host remote max
	 */
	public void setConnectionsPerHostRemoteMax(final int value) {
		this.connectionsPerHostRemoteMax = value;
	}

	/**
	 * Sets the max requests per connection local.
	 *
	 * @param value
	 *            the new max requests per connection local
	 */
	public void setMaxRequestsPerConnectionLocal(final int value) {
		this.maxRequestsPerConnectionLocal = value;
	}

	/**
	 * Sets the max requests per connectio remote.
	 *
	 * @param value
	 *            the new max requests per connectio remote
	 */
	public void setMaxRequestsPerConnectioRemote(final int value) {
		this.maxRequestsPerConnectionLocal = value;
	}

	/**
	 * Sets the hostnames.
	 *
	 * @param value
	 *            the new hostnames
	 */
	public void setHostnames(final String[] value) {
		this.hostnames = value;
	}

	/**
	 * Sets the keyspaces.
	 *
	 * @param value
	 *            the new keyspaces
	 */
	public void setKeyspaces(final String[] value) {
		this.keyspaces = value;
	}

	/**
	 * Sets the username.
	 *
	 * @param value
	 *            the new username
	 */
	public void setUsername(final String value) {
		this.username = value;
	}

	/**
	 * Sets the password.
	 *
	 * @param value
	 *            the new password
	 */
	public void setPassword(final String value) {
		this.password = value;
	}

	/**
	 * Sets the port.
	 *
	 * @param value
	 *            the new port
	 */
	public void setPort(final int value) {
		this.port = value;
	}

	/**
	 * Sets the policy local dc.
	 *
	 * @param value
	 *            the new policy local dc
	 */
	public void setPolicyLocalDc(final String value) {
		this.localDc = value;
	}

	/**
	 * Sets the policy used hosts per remote dc.
	 *
	 * @param value
	 *            the new policy used hosts per remote dc
	 */
	public void setPolicyUsedHostsPerRemoteDc(final int value) {
		this.usedHostsPerRemoteDc = value;
	}

}
