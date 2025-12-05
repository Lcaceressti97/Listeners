package hn.com.tigo.amsys.util;

import java.io.Serializable;

/**
 * This class that maps the configuration attributes of AmsysContractRequest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 04:00:25 PM 2018
 */
public class AmsysContractRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine servicio. */
	private String servicio;

	/** Attribute that determine idProducto. */
	private String idProducto;

	/** Attribute that determine cliente. */
	private Long cliente;

	/**
	 * Instantiates a new amsys contract request.
	 */
	public AmsysContractRequest() {
	}

	/**
	 * Gets the servicio.
	 *
	 * @return the servicio
	 */
	public final String getServicio() {
		return servicio;
	}

	/**
	 * Sets the servicio.
	 *
	 * @param servicio
	 *            the new servicio
	 */
	public final void setServicio(String servicio) {
		this.servicio = servicio;
	}

	/**
	 * Gets the id producto.
	 *
	 * @return the id producto
	 */
	public final String getIdProducto() {
		return idProducto;
	}

	/**
	 * Sets the id producto.
	 *
	 * @param idProducto
	 *            the new id producto
	 */
	public final void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
	}

	/**
	 * Gets the cliente.
	 *
	 * @return the cliente
	 */
	public final Long getCliente() {
		return cliente;
	}

	/**
	 * Sets the cliente.
	 *
	 * @param cliente
	 *            the new cliente
	 */
	public final void setCliente(Long cliente) {
		this.cliente = cliente;
	}

}
