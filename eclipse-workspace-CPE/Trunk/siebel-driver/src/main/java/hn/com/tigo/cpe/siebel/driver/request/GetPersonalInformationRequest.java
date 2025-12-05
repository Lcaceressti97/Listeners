package hn.com.tigo.cpe.siebel.driver.request;

import java.io.Serializable;

/**
 * GetPersonalInformationRequest this class has the entity to generate the json object for SiebelGetPersonalInformationTask.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-10-2019 11:56:00 AM 2019
 */
public class GetPersonalInformationRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine idApp. */
	private String idApp;

	/** Attribute that determine identidad. */
	private String identidad;

	/**
	 * Instantiates a new recuperacion.
	 */
	public GetPersonalInformationRequest() {
	}

	/**
	 * Gets the id app.
	 *
	 * @return the id app
	 */
	public String getIdApp() {
		return idApp;
	}

	/**
	 * Sets the id app.
	 *
	 * @param idApp the new id app
	 */
	public void setIdApp(String idApp) {
		this.idApp = idApp;
	}

	/**
	 * Gets the identidad.
	 *
	 * @return the identidad
	 */
	public String getIdentidad() {
		return identidad;
	}

	/**
	 * Sets the identidad.
	 *
	 * @param identidad the new identidad
	 */
	public void setIdentidad(String identidad) {
		this.identidad = identidad;
	}

}
