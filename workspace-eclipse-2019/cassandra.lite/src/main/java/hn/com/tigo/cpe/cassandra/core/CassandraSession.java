/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.core;

import java.io.File;
import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;

import com.datastax.driver.core.Cluster;
import com.datastax.driver.core.Cluster.Builder;
import com.datastax.driver.core.CodecRegistry;
import com.datastax.driver.core.Host;
import com.datastax.driver.core.HostDistance;
import com.datastax.driver.core.Metadata;
import com.datastax.driver.core.PoolingOptions;
import com.datastax.driver.core.ProtocolVersion;
import com.datastax.driver.core.TypeCodec;
import com.datastax.driver.core.exceptions.CodecNotFoundException;
import com.datastax.driver.core.policies.ConstantReconnectionPolicy;
import com.datastax.driver.core.policies.DCAwareRoundRobinPolicy;

import hn.com.tigo.cpe.cassandra.codec.JsonCodec;
import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.common.SecurityManager;
import hn.com.tigo.cpe.cassandra.exception.CassandraException;
import hn.com.tigo.cpe.cassandra.jmx.ConfigurationBean;

/**
 * The Class CassandraSession, allows to create multiple sessions for a one
 * connection, this class manages the the pool of connection and his
 * configuration.
 *
 * @author Leonardo Vijil
 * @since 16-12-2021 04:26:14 PM
 */
public final class CassandraSession {

	/**
	 * This attribute will store an instance of log4j for CassandraSession
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(CassandraSession.class);

	/** The cassandra session. */
	private static CassandraSession cassandraSession = new CassandraSession();

	/** The configuration map. */
	private static Map<String, Configuration> configurationMap;

	/** The cluster map. */
	private static Map<String, Cluster> clusterMap;

	/** The connection manager map. */
	private static Map<String, ConnectionManager> connectionManagerMap;

	/**
	 * Instantiates a new cassandra session.
	 */
	private CassandraSession() {
		configurationMap = new Hashtable<>();
		clusterMap = new Hashtable<>();
		connectionManagerMap = new Hashtable<>();
	}

	/**
	 * Gets the single instance of CassandraSession.
	 *
	 * @return single instance of CassandraSession
	 */
	public static CassandraSession getInstance() {
		return cassandraSession;
	}

	/**
	 * Gets the cluster instance from a specific configuration, this is a
	 * convenience method for new Cluster.Builder().
	 *
	 * @param configuration
	 *            the configuration
	 * @return the cluster
	 * @throws CassandraException 
	 */
	private Cluster getCluster(final Configuration configuration) throws CassandraException {

		LOGGER.info("Creating cluster " + configuration.getName());

		// Configuring the connection pool
		final PoolingOptions poolingOptions = new PoolingOptions();
		poolingOptions.setConnectionsPerHost(HostDistance.LOCAL, configuration.getConnectionsPerHostLocalMin(),
				configuration.getConnectionsPerHostLocalMax());
		poolingOptions.setConnectionsPerHost(HostDistance.REMOTE, configuration.getConnectionsPerHostRemoteMin(),
				configuration.getConnectionsPerHostRemoteMax());
		poolingOptions.setMaxRequestsPerConnection(HostDistance.LOCAL,
				configuration.getMaxRequestsPerConnectionLocal());
		poolingOptions.setMaxRequestsPerConnection(HostDistance.REMOTE,
				configuration.getMaxRequestsPerConnectionRemote());

		// Datacenter aware round robin policy
		final DCAwareRoundRobinPolicy dcAwareRoundRobinPolicy = DCAwareRoundRobinPolicy.builder()
				.withLocalDc(configuration.getPolicyLocalDc())
				.withUsedHostsPerRemoteDc(configuration.getPolicyUsedHostsPerRemoteDc())
				.allowRemoteDCsForLocalConsistencyLevel().build();

		// Configuring the cluster
		final Builder clusterBuilder = Cluster.builder();
		clusterBuilder.addContactPoints(configuration.getHostnames());
		clusterBuilder.withPort(configuration.getPort());
		String pass = SecurityManager.encrypt("cassandra");
		clusterBuilder.withCredentials(SecurityManager.decrypt(configuration.getUsername().getBytes()),
				SecurityManager.decrypt(configuration.getPassword().getBytes()));
		clusterBuilder.withReconnectionPolicy(new ConstantReconnectionPolicy(100L));
		clusterBuilder.withLoadBalancingPolicy(dcAwareRoundRobinPolicy);

		final Cluster cluster = clusterBuilder.build();
		final CodecRegistry registry = cluster.getConfiguration().getCodecRegistry();
		registerCodecIfNotFound(registry, new JsonCodec());

		// Register metadata information
		this.registerMBean(configuration, cluster);

		return cluster;
	}

	/**
	 * A registry for TypeCodecs. When the driver needs to serialize or
	 * deserialize a Java type to/from CQL, it will lookup in the registry for a
	 * suitable codec. The registry is initialized with default codecs that
	 * handle basic conversions (e.g. CQL text to java.lang.String), and users
	 * can add their own. Complex codecs can also be generated on-the-fly from
	 * simpler ones (more details below).
	 * 
	 * @see {@docRoot CodecRegistry}
	 *
	 * @param registry
	 *            the {@link CodecRegistry} instance
	 * @param codec
	 *            the codec instance type
	 */
	private void registerCodecIfNotFound(CodecRegistry registry, TypeCodec<?> codec) {
		try {
			registry.codecFor(codec.getCqlType(), codec.getJavaType());
		} catch (CodecNotFoundException e) {
			registry.register(codec);
		}
	}

	/**
	 * Method that allows register the Mbean information about a cluster
	 * configuration.
	 *
	 * @param configuration
	 *            the configuration
	 * @param cluster
	 *            the cluster
	 */
	private void registerMBean(final Configuration configuration, final Cluster cluster) {

		final Metadata metadata = cluster.getMetadata();
		final StringBuilder metadataStr = new StringBuilder();

		metadataStr.append(String.format("Cluster: %s\n", metadata.getClusterName()));
		for (Host host : metadata.getAllHosts()) {
			metadataStr.append(String.format("Datatacenter: [%s] Host: [%s] Rack: [%s]\n", host.getDatacenter(),
					host.getAddress(), host.getRack()));
		}

		final ProtocolVersion protocolVersion = cluster.getConfiguration().getProtocolOptions().getProtocolVersion();
		metadataStr.append(String.format("Protocol version: [%s]", protocolVersion));

		final ConfigurationBean configurationBean = new ConfigurationBean(configuration);
		configurationBean.setMetadata(metadataStr.toString());
	}

	/**
	 * Gets the session from a specific configuration and keyspace.
	 *
	 * @param configuration
	 *            the {@link Configuration} instance
	 * @param keyspace
	 *            the keyspace name
	 * @return the session for a specific keyspace.
	 * 
	 *         <pre>
	 * 		null: when there isn't any keyspace in the {@link Configuration} instance.
	 *         </pre>
	 * @throws CassandraException 
	 */
	public ConnectionManager getConnectionManager(final Configuration configuration, final String keyspace) throws CassandraException {

		final String keyName = keyGenerator(configuration.getName(), keyspace);

		if (!connectionManagerMap.containsKey(keyName)
				|| connectionManagerMap.get(keyName).getSession().isClosed()) {

			if (!configurationMap.containsKey(configuration.getName())) {
				configurationMap.put(configuration.getName(), configuration);
			}

			if (!clusterMap.containsKey(configuration.getName())
					|| clusterMap.get(configuration.getName()).isClosed()) {
				final Cluster cluster = getCluster(configurationMap.get(configuration.getName()));
				clusterMap.put(configuration.getName(), cluster);
			}

			for (int i = 0; i < configuration.getKeyspaces().length; i++) {
				// If other session exist but there is a new session in the
				// keyspaces array or is closed the current, validates for not
				// create
				// another of the same type again.
				if (!connectionManagerMap.containsKey(keyName.toString())
						|| connectionManagerMap.get(keyName.toString()).getSession().isClosed()) {
					final ConnectionManager connectionManager = new ConnectionManager(
							clusterMap.get(configuration.getName()).connect(configuration.getKeyspaces()[i]));
					connectionManagerMap.put(keyName.toString(), connectionManager);
				}
			}
		}

		return connectionManagerMap.get(keyName.toString());
	}

	/**
	 * Key generator.
	 *
	 * @param configurationName the configuration name
	 * @param keyspace the keyspace name
	 * @return the key
	 */
	private String keyGenerator(final String configurationName, final String keyspace) {

		final StringBuilder keyName = new StringBuilder();
		keyName.append(configurationName);
		keyName.append(File.pathSeparatorChar);
		keyName.append(keyspace);

		return keyName.toString();
	}

	/**
	 * Method that allow to reset the keyspace's session configuration.
	 *
	 * @param configurationName
	 *            the configuration name
	 * @param keyspace
	 *            the keyspace name
	 * @return true, if successful
	 */
	public void reset(final Configuration configuration, final String keyspace) {

		final String keyName = keyGenerator(configuration.getName(), keyspace);
		connectionManagerMap.remove(keyName);
		configurationMap.remove(configuration.getName());
		clusterMap.remove(configuration.getName());
		
		LOGGER.info("Reseting " + configuration.getName());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#finalize()
	 */
	@Override
	protected void finalize() throws Throwable {

		// Finalize the sessions that has been opened in the JVM.
		for (Entry<String, ConnectionManager> conn : connectionManagerMap.entrySet()) {
			final ConnectionManager connectionManager = conn.getValue();
			if (!connectionManager.getSession().isClosed()) {
				connectionManager.getSession().close();
			}
		}

		super.finalize();
	}

}
