package hn.com.tigo.josm.orchestrator.driver.ms.test;

import java.io.Closeable;
import java.io.IOException;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.BasicConfigurator;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * The class EjbContainerContext contains the <Usage of this class> for MS
 * project.
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public final class EjbContainerContext implements Closeable {

	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** The Constant JUNIT. */
	private static final boolean JUNIT = false;

	/** The container. */
	public static EJBContainer container;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

		if (JUNIT) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		} else {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-2.0.1/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			InterfaceFactory.MONITORING_MANAGER_REMOTE = "java:global/MonitoringManager-1.0.4/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
		}

		container = EJBContainer.createEJBContainer();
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
