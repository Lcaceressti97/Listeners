package hn.com.tigo.josm.monitor.test;

import java.io.Closeable;
import java.io.IOException;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.BasicConfigurator;

import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * The class EjbContainerContext contains the <Usage of this class> for
 * PromotionEngine project.
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public final class EjbContainerContext implements Closeable {

	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** The Constant JUNIT. */
	private static final boolean JUNIT = true;

	/** The container. */
	private static EJBContainer container;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

		container = EJBContainer.createEJBContainer();

		this.loadExternalJdni();

		BasicConfigurator.configure();
	}

	/**
	 * Load external jdni.
	 */
	private void loadExternalJdni() {
		if (JUNIT) {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			
		} else {
			InterfaceFactory.COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
			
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
