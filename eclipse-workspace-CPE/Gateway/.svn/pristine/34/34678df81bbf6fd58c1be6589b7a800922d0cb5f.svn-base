package hn.com.tigo.josm.gateway.test;

import java.io.Closeable;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.BasicConfigurator;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * The class EjbContainerContext contains the <Usage of this class> for
 * PromotionEngine project.

 */
public final class EjbContainerContext implements Closeable {

	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** The Constant RESOURCE. */
	private static final String RESOURCE = "new://Resource?type=DataSource";

	/** The Constant JDBCURL. */
	private static final String JDBCURL = "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net";

	/** The Constant DRIVER. */
	private static final String DRIVER = "oracle.jdbc.OracleDriver";

	/** The Constant PASS. */
	private static final String PASS = "j0sM";

	/** The Constant JUNIT. */
	private static final boolean JUNIT = true;

	/** The container. */
	private static EJBContainer container;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

		final Properties properties = new Properties();
		properties.put("ConfigurationDS", RESOURCE);
		properties.put("ConfigurationDS.JtaManaged", true);
		properties.put("ConfigurationDS.UserName", "CONFIGURATION_USER");
		properties.put("ConfigurationDS.Password", PASS);
		properties.put("ConfigurationDS.JdbcUrl", JDBCURL);
		properties.put("ConfigurationDS.JdbcDriver", DRIVER);

		properties.put("JOSM", RESOURCE);
		properties.put("JOSM.JdbcDriver", DRIVER);
		properties.put("JOSM.JdbcUrl", JDBCURL);
		properties.put("JOSM.UserName", "JOSM");
		properties.put("JOSM.Password", PASS);
		properties.put("JOSM.JtaManaged", true);

		container = EJBContainer.createEJBContainer(properties);

		this.loadExternalJdni();

		BasicConfigurator.configure();
	}

	/**
	 * Load external jdni.
	 */
	private void loadExternalJdni() {
		if (JUNIT) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration/ConfigurationJosm";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal";
		} else {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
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
	 * Checks if is junit.
	 *
	 * @return true, if is junit
	 */
	public boolean isJunit() {
		return JUNIT;
	}

}
