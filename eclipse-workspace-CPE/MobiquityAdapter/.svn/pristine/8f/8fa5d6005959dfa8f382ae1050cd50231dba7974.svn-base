package hn.com.tigo.josm.orchestrator.adapter.mobiquity.test;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

import java.io.Closeable;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;

/**
 * The Class EjbContainerContext.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 11, 2017
 */
public final class EjbContainerContext implements Closeable {
	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(EjbContainerContext.class.getName());
	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();
	/** The Constant SONAR. */
	private static final boolean SONAR = true;
	/** The Constant CONTEXT_FACTORY. */
	private static final String CONTEXT_FACTORY = "org.apache.openejb.client.LocalInitialContextFactory";
	/** The Constant COMMON_JDNI. */
	private static final String COMMON_JDNI = "java:global/Common-Configuration-2.0.0/ConfigurationJosm";
	/** The Constant COMMON_JDNI. */
	private static final String COMMON_JDNI_TEST = "java:global/Common-Configuration/ConfigurationJosm";
	/** The Constant MONITORING_JDNI. */
	private static final String MONITORING_JDNI = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
	/** The Constant MONITORING_JDNI. */
	private static final String MONITORING_JDNI_TEST = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
	/** The Constant RESOURCE. */
	private static final String RESOURCE = "new://Resource?type=DataSource";
	/** The Constant JDBCURL. */
	private static final String JDBCURL = "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net";
	/** The Constant DRIVER. */
	private static final String DRIVER = "oracle.jdbc.OracleDriver";
	/** The Constant PASS. */
	private static final String PASS = "j0sM";
	/** The container. */
	public static EJBContainer container;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {
		try {
			final Properties properties = new Properties();
			properties.put("ConfigurationDS", RESOURCE);
			properties.put("ConfigurationDS.JtaManaged", Boolean.TRUE);
			properties.put("ConfigurationDS.UserName", "CONFIGURATION_USER");
			properties.put("ConfigurationDS.Password", PASS);
			properties.put("ConfigurationDS.JdbcUrl", JDBCURL);
			properties.put("ConfigurationDS.JdbcDriver", DRIVER);

			properties.put("ConfigurationDS2", RESOURCE);
			properties.put("ConfigurationDS2.JtaManaged", Boolean.TRUE);
			properties.put("ConfigurationDS2.UserName", "CONFIGURATION_USER2");
			properties.put("ConfigurationDS2.Password", PASS);
			properties.put("ConfigurationDS2.JdbcUrl", JDBCURL);
			properties.put("ConfigurationDS2.JdbcDriver", DRIVER);

			properties.put("jdbc/tigomoney", RESOURCE);
			properties.put("jdbc/tigomoney.JtaManaged", Boolean.TRUE);
			properties.put("jdbc/tigomoney.UserName", "TIGO_MONEY");
			properties.put("jdbc/tigomoney.Password", "T1g0Mon3y");
			properties.put("jdbc/tigomoney.JdbcUrl", "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net");
			properties.put("jdbc/tigomoney.JdbcDriver", DRIVER);
			properties.put("openejb.localcopy", "false");
			properties.put("openejb.embedded.remotable", Boolean.TRUE);
			properties.put("java.naming.factory.initial", CONTEXT_FACTORY);
			properties.put("ProtectedDatasource.JtaManaged", Boolean.TRUE);

			this.getExternalJdnis();
			container = EJBContainer.createEJBContainer(properties);
			BasicConfigurator.configure();
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Gets the container.
	 *
	 * @return the container
	 */
	public EJBContainer getContainer() {
		return container;
	}

	/**
	 * Gets the external jdnis.
	 *
	 * @return the external jdnis
	 */
	private void getExternalJdnis() {
		try {
			if (SONAR) {
				InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_JDNI;
				InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_JDNI;
			} else {
				InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_JDNI_TEST;
				InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_JDNI_TEST;
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.io.Closeable#close()
	 */
	@Override
	public void close() throws IOException {
		if (container != null) {
			container.close();
		}
	}
}
