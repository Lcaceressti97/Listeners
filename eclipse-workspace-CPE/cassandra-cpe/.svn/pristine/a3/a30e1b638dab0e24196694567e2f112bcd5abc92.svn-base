/*
 * Copyright 2017 (C) ${company}
 */
package hn.com.tigo.cpe.cassandra.jmx;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import hn.com.tigo.cpe.cassandra.common.Configuration;

/**
 * The Class ConfigurationBean, it's responsible of exposes the methods for each
 * MBean created.
 *
 * @author harold.castillo
 * @since 03-16-2017 09:35:54 AM
 */
public class ConfigurationBean extends Metadata implements ConfigurationMXBean {

	/** The execution block count. */
	private AtomicLong executionBlockCount;

	/** The core pool size. */
	private AtomicLong corePoolSize;

	/** The maximum pool size. */
	private AtomicLong maximumPoolSize;

	/** The keep alive time. */
	private AtomicLong keepAliveTime;

	/** The thread sleep. */
	private AtomicLong threadSleep;

	/** The connections per host local minimum. */
	private AtomicInteger connectionsPerHostLocalMin;

	/** The connections per host local maximum. */
	private AtomicInteger connectionsPerHostLocalMax;

	/** The connections per host remote minimum. */
	private AtomicInteger connectionsPerHostRemoteMin;

	/** The connections per host remote maximum. */
	private AtomicInteger connectionsPerHostRemoteMax;

	/** The max requests per connection local. */
	private AtomicInteger maxRequestsPerConnectionLocal;

	/** The max requests per connection remote. */
	private AtomicInteger maxRequestsPerConnectionRemote;

	/** The host names. */
	private String[] hostnames;

	/** The user name. */
	private String username;

	/** The password. */
	private String password;

	/** The port. */
	private AtomicInteger port;

	/** The local data center. */
	private String localDc;

	/** The used hosts per remote data center. */
	private AtomicInteger usedHostsPerRemoteDc;
	
	/** The keyspaces. */
	private String[] keyspaces;

	/**
	 * Instantiates a new configuration bean.
	 *
	 * @param configuration the configuration
	 */
	public ConfigurationBean(final Configuration configuration) {
		super(configuration.getName());
		this.executionBlockCount = new AtomicLong(configuration.getExecutionBlockCount());
		this.corePoolSize = new AtomicLong(configuration.getCorePoolSize());
		this.maximumPoolSize = new AtomicLong(configuration.getMaximumPoolSize());
		this.keepAliveTime = new AtomicLong(configuration.getKeepAliveTime());
		this.threadSleep = new AtomicLong(configuration.getThreadSleep());
		this.connectionsPerHostLocalMin = new AtomicInteger(configuration.getConnectionsPerHostLocalMin());
		this.connectionsPerHostLocalMax = new AtomicInteger(configuration.getConnectionsPerHostRemoteMax());
		this.connectionsPerHostRemoteMin = new AtomicInteger(configuration.getConnectionsPerHostRemoteMin());
		this.connectionsPerHostRemoteMax = new AtomicInteger(configuration.getConnectionsPerHostRemoteMax());
		this.maxRequestsPerConnectionLocal = new AtomicInteger(configuration.getMaxRequestsPerConnectionLocal());
		this.maxRequestsPerConnectionRemote = new AtomicInteger(configuration.getMaxRequestsPerConnectionRemote());
		this.hostnames = configuration.getHostnames();
		this.username = configuration.getUsername();
		this.password = configuration.getPassword();
		this.port = new AtomicInteger(configuration.getPort());
		this.localDc = configuration.getPolicyLocalDc();
		this.usedHostsPerRemoteDc = new AtomicInteger(configuration.getPolicyUsedHostsPerRemoteDc());
		this.keyspaces = configuration.getKeyspaces();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getExecutionBlockcount()
	 */
	@Override
	public long getExecutionBlockCount() {
		return executionBlockCount.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getCorePoolSize()
	 */
	@Override
	public long getCorePoolSize() {
		return corePoolSize.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getMaximumPoolSize()
	 */
	@Override
	public long getMaximumPoolSize() {
		return maximumPoolSize.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getKeepAliveTime()
	 */
	@Override
	public long getKeepAliveTime() {
		return keepAliveTime.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getThreadSleep()
	 */
	@Override
	public long getThreadSleep() {
		return threadSleep.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getConnectionsPerHostLocalMin()
	 */
	@Override
	public int getConnectionsPerHostLocalMin() {
		return connectionsPerHostLocalMin.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getConnectionsPerHostLocalMax()
	 */
	@Override
	public int getConnectionsPerHostLocalMax() {
		return connectionsPerHostLocalMax.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getConnectionsPerHostRemoteMin()
	 */
	@Override
	public int getConnectionsPerHostRemoteMin() {
		return connectionsPerHostRemoteMin.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getConnectionsPerHostRemoteMax()
	 */
	@Override
	public int getConnectionsPerHostRemoteMax() {
		return connectionsPerHostRemoteMax.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getMaxRequestsPerConnectionLocal()
	 */
	@Override
	public int getMaxRequestsPerConnectionLocal() {
		return maxRequestsPerConnectionLocal.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getMaxRequestsPerConnectioRemote()
	 */
	@Override
	public int getMaxRequestsPerConnectioRemote() {
		return maxRequestsPerConnectionRemote.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getHostnames()
	 */
	@Override
	public String[] getHostnames() {
		return hostnames;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getKeyspaces()
	 */
	@Override
	public String[] getKeyspaces() {
		return keyspaces;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getUsername()
	 */
	@Override
	public String getUsername() {
		return username;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getPassword()
	 */
	@Override
	public String getPassword() {
		return password;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getPort()
	 */
	@Override
	public int getPort() {
		return port.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getPolicyLocalDc()
	 */
	@Override
	public String getPolicyLocalDc() {
		return localDc;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#getPolicyUsedHostsPerRemoteDc()
	 */
	@Override
	public int getPolicyUsedHostsPerRemoteDc() {
		return usedHostsPerRemoteDc.get();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setExecutionBlockcount(long)
	 */
	@Override
	public void setExecutionBlockcount(final long value) {
		this.executionBlockCount.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setCorePoolSize(long)
	 */
	@Override
	public void setCorePoolSize(final long value) {
		this.corePoolSize.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setMaximumPoolSize(long)
	 */
	@Override
	public void setMaximumPoolSize(final long value) {
		this.maximumPoolSize.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setKeepAliveTime(long)
	 */
	@Override
	public void setKeepAliveTime(final long value) {
		this.keepAliveTime.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setThreadSleep(long)
	 */
	@Override
	public void setThreadSleep(final long value) {
		this.threadSleep.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setConnectionsPerHostLocalMin(int)
	 */
	@Override
	public void setConnectionsPerHostLocalMin(final int value) {
		this.connectionsPerHostLocalMin.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setConnectionsPerHostLocalMax(int)
	 */
	@Override
	public void setConnectionsPerHostLocalMax(final int value) {
		this.connectionsPerHostLocalMax.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setConnectionsPerHostRemoteMin(int)
	 */
	@Override
	public void setConnectionsPerHostRemoteMin(final int value) {
		this.connectionsPerHostRemoteMin.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setConnectionsPerHostRemoteMax(int)
	 */
	@Override
	public void setConnectionsPerHostRemoteMax(final int value) {
		this.connectionsPerHostRemoteMax.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setMaxRequestsPerConnectionLocal(int)
	 */
	@Override
	public void setMaxRequestsPerConnectionLocal(final int value) {
		this.maxRequestsPerConnectionLocal.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setMaxRequestsPerConnectioRemote(int)
	 */
	@Override
	public void setMaxRequestsPerConnectioRemote(final int value) {
		this.maxRequestsPerConnectionLocal.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setHostnames(java.lang.String[])
	 */
	@Override
	public void setHostnames(final String[] value) {
		this.hostnames = value;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setKeyspaces(java.lang.String[])
	 */
	@Override
	public void setKeyspaces(final String[] value) {
		this.keyspaces = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setUsername(java.lang.String)
	 */
	@Override
	public void setUsername(final String value) {
		this.username = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setPassword(java.lang.String)
	 */
	@Override
	public void setPassword(final String value) {
		this.password = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setPort(int)
	 */
	@Override
	public void setPort(final int value) {
		this.port.set(value);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setPolicyLocalDc(java.lang.String)
	 */
	@Override
	public void setPolicyLocalDc(final String value) {
		this.localDc = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.cassandra.jmx.ConfigurationMXBean#setPolicyUsedHostsPerRemoteDc(int)
	 */
	@Override
	public void setPolicyUsedHostsPerRemoteDc(final int value) {
		this.usedHostsPerRemoteDc.set(value);
	}

}
