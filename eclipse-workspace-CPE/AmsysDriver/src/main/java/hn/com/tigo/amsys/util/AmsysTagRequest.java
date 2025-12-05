package hn.com.tigo.amsys.util;

import java.io.Serializable;

/**
 * This class that maps the configuration attributes of AmsysTagRequest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 04:02:28 PM 2018
 */
public class AmsysTagRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine cliente. */
	private String cliente;

	/** Attribute that determine pais. */
	private String pais;

	/**
	 * Instantiates a new amsys tag request.
	 */
	public AmsysTagRequest() {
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
	 * Gets the pais.
	 *
	 * @return the pais
	 */
	public final String getPais() {
		return pais;
	}

	/**
	 * Sets the pais.
	 *
	 * @param pais
	 *            the new pais
	 */
	public final void setPais(String pais) {
		this.pais = pais;
	}

}
