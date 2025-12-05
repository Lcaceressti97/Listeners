package hn.com.tigo.amsys.util;

import java.io.Serializable;

/**
 * This class that maps the configuration attributes of ClientInactive.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 04:03:21 PM 2018
 */
public class ClientInactive implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine cliente. */
	private String cliente;

	/** Attribute that determine counter. */
	private int counter;

	/**
	 * Instantiates a new client inactive.
	 */
	public ClientInactive() {
	}

	/**
	 * Gets the cliente.
	 *
	 * @return the cliente
	 */
	public final String getCliente() {
		return cliente;
	}

	/**
	 * Sets the cliente.
	 *
	 * @param cliente
	 *            the new cliente
	 */
	public final void setCliente(String cliente) {
		this.cliente = cliente;
	}

	/**
	 * Gets the counter.
	 *
	 * @return the counter
	 */
	public final int getCounter() {
		return counter;
	}

	/**
	 * Sets the counter.
	 *
	 * @param counter
	 *            the new counter
	 */
	public final void setCounter(int counter) {
		this.counter = counter;
	}

}
