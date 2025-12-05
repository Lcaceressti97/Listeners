package hn.com.tigo.amsys.test;

import java.io.Closeable;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * EjbContainerContext.
 *
 * @author ggzepeda
 * @since 10/04/2018 03:35:29 PM 2018
 */
public class EjbContainerContext implements Closeable {

	/** Attribute that determine a Constant of INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** Attribute that determine a Constant of JUNIT_TEST. */
	private static final boolean JUNIT_TEST = true;

	/** The Constant RESOURCE. */
	private static final String RESOURCE = "new://Resource?type=DataSource";

	/** The Constant DRIVER. */
	private static final String DRIVER = "oracle.jdbc.OracleDriver";

	/** Attribute that determine container. */
	private static EJBContainer container;

	/** Attribute that determine persistenceJdni. */
	private String persistenceJdni;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

		final Properties properties = new Properties();		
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
			this.persistenceJdni = "java:global/Persistence/ServiceSession";
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		} else {
			this.persistenceJdni = "java:global/Persistence-1.1.3/ServiceSession";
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

	/**
	 * Close.
	 *
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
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

	/**
	 * Gets the persistence jdni.
	 *
	 * @return the persistence jdni
	 */
	public String getPersistenceJdni() {
		return persistenceJdni;
	}

}
