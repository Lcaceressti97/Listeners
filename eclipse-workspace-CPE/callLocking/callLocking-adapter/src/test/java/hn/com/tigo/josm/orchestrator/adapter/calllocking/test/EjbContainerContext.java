package hn.com.tigo.josm.orchestrator.adapter.calllocking.test;

import java.io.Closeable;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.BasicConfigurator;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.orchestrator.adapter.calllocking.CallLockingAdapter;

public class EjbContainerContext implements Closeable {

	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** The Constant SONAR. */
	private static final boolean SONAR = false;

	/** The Constant COMMON_JDNI. */
	private static final String COMMON_JDNI = "java:global/Common-Configuration-2.0.1/ConfigurationJosm";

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

	/** The callLocking adapter. */
	private static CallLockingAdapter callLockingAdapter;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

		final Properties properties = new Properties();
		properties.put("ConfigurationDS", RESOURCE);
		properties.put("ConfigurationDS.JtaManaged", true);
		properties.put("ConfigurationDS.UserName", "CONFIGURATION");
		properties.put("ConfigurationDS.Password", "jsm_0101");
		properties.put("ConfigurationDS.JdbcUrl", JDBCURL);
		properties.put("ConfigurationDS.JdbcDriver", DRIVER);

		properties.put("ConfigurationDS2", RESOURCE);
		properties.put("ConfigurationDS2.JtaManaged", true);
		properties.put("ConfigurationDS2.UserName", "CONFIGURATION2");
		properties.put("ConfigurationDS2.Password", PASS);
		properties.put("ConfigurationDS2.JdbcUrl", JDBCURL);
		properties.put("ConfigurationDS2.JdbcDriver", DRIVER);

		this.getExternalJdnis();

		container = EJBContainer.createEJBContainer(properties);

		try {
			callLockingAdapter = (CallLockingAdapter) container.getContext()
					.lookup("java:global/callLocking-adapter/CallLockingAdapter");
		} catch (NamingException e) {
			e.printStackTrace();
		}

		BasicConfigurator.configure();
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
		if (SONAR) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_JDNI;
			InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_JDNI;

		} else {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_JDNI_TEST;
			InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_JDNI_TEST;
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
