package hn.com.tigo.josm.service.consumer.ejb.test;

import java.io.Closeable;
import java.io.IOException;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.BasicConfigurator;

/**
 * The class EjbContainerContext contains the logic for JOSM project
 *
 * @author Gary Gonzalez Zepeda <ggzepeda@latam.stefanini.com/>
 * @version 1.0.0
 * @since Feb 11, 2017
 */
public final class EjbContainerContext implements Closeable {

	/** The Constant INSTANCE. */
	public static final EjbContainerContext INSTANCE = new EjbContainerContext();

	/** The container. */
	private static EJBContainer container;

	/**
	 * Instantiates a new ejb container context.
	 */
	private EjbContainerContext() {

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
