package hn.com.tigo.josm.orchestrator.adapter.test;

import java.io.Closeable;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * EjbContainerContext.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 10/05/2018 03:32:49 PM 2018
 */
public final class EjbContainerContext implements Closeable {

	/** Attribute that determine a Constant of INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** Attribute that determine a Constant of JUNIT_TEST. */
	private static final boolean JUNIT_TEST = true;

	/** The Constant RESOURCE. */
	private static final String RESOURCE = "new://Resource?type=DataSource";

	/** The Constant JDBCURL. */
	private static final String JDBCURL = "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net";

	/** The Constant DRIVER. */
	private static final String DRIVER = "oracle.jdbc.OracleDriver";

	/** The Constant PASS. */
	private static final String PASS = "j0sM";

	/** Attribute that determine container. */
	private static EJBContainer container;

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

		properties.put("AMSYS_DS", RESOURCE);
		properties.put("AMSYS_DS.JtaManaged", true);
		properties.put("AMSYS_DS.UserName", "test4");
		properties.put("AMSYS_DS.Password", "test*test");
		properties.put("AMSYS_DS.JdbcUrl", "jdbc:oracle:thin:@//192.168.1.219:1521/adb01");
		properties.put("AMSYS_DS.JdbcDriver", DRIVER);
		
		properties.put("NOTIFICATION_DS", RESOURCE);
		properties.put("NOTIFICATION_DS.JtaManaged", true);
		properties.put("NOTIFICATION_DS.UserName", "TEAM");
		properties.put("NOTIFICATION_DS.Password", "Team_01");
		properties.put("NOTIFICATION_DS.JdbcUrl", "jdbc:oracle:thin:@//192.168.1.219:1521/adb01");
		properties.put("NOTIFICATION_DS.JdbcDriver", DRIVER);

		if (JUNIT_TEST) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		} else {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		}
		container = EJBContainer.createEJBContainer(properties);
	}

	/**
	 * Gets the container.
	 *
	 * @return the container
	 */
	public EJBContainer getContainer() {
		return container;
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
