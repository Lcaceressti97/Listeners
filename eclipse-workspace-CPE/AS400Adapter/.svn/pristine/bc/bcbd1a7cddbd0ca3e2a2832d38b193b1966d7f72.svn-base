package hn.com.tigo.josm.orchestrator.adapter.as400.test;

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

	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	private static final boolean JUNIT_TEST = true;

	private static final String RESOURCE = "new://Resource?type=DataSource";

	private static final String JDBC_URL = "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net";

	private static final String DRIVER = "oracle.jdbc.OracleDriver";

	private static final String PASS = "j0sM";

	private static EJBContainer container;

	private EjbContainerContext() {

		final Properties properties = new Properties();
		properties.put("AS400", RESOURCE);
		properties.put("AS400.JtaManaged", true);
		properties.put("AS400.UserName", "USRCPE");
		properties.put("AS400.Password", "SRCP2015");
		properties.put("AS400.JdbcUrl", "jdbc:as400://192.168.0.7:446/s107eff5");
		properties.put("AS400.JdbcDriver", "com.ibm.as400.access.AS400JDBCDriver");

		properties.put("ConfigurationDS", RESOURCE);
		properties.put("ConfigurationDS.JtaManaged", true);
		properties.put("ConfigurationDS.UserName", "CONFIGURATION");
		properties.put("ConfigurationDS.Password", "jsm_0101");
		properties.put("ConfigurationDS.JdbcUrl", JDBC_URL);
		properties.put("ConfigurationDS.JdbcDriver", DRIVER);

		properties.put("ConfigurationDS2", RESOURCE);
		properties.put("ConfigurationDS2.JtaManaged", true);
		properties.put("ConfigurationDS2.UserName", "CONFIGURATION2");
		properties.put("ConfigurationDS2.Password", PASS);
		properties.put("ConfigurationDS2.JdbcUrl", JDBC_URL);
		properties.put("ConfigurationDS2.JdbcDriver", DRIVER);

		if (JUNIT_TEST) {
			InterfaceFactory.AS400_ADAPTER_PERSISTENCE_REMOTE = "java:global/Persistence/ServiceSession";
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		} else {
			InterfaceFactory.AS400_ADAPTER_PERSISTENCE_REMOTE = "java:global/Persistence-1.1.3/ServiceSession";
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		}

		container = EJBContainer.createEJBContainer(properties);
	}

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
