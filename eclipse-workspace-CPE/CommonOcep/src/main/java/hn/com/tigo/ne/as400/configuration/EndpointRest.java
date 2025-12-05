package hn.com.tigo.ne.as400.configuration;

import java.io.Serializable;
import java.util.List;

/**
 * EndpointRest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version
 * @see
 * @since 03-14-2019 09:40:26 AM 2019
 */
public class EndpointRest implements Serializable {
	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine endpoints. */
	private List<TypeEndpoint> endpoints;

	/**
	 * Instantiates a new endpoint rest.
	 */
	public EndpointRest() {
	}

	/**
	 * Gets the endpoints.
	 *
	 * @return the endpoints
	 */
	public List<TypeEndpoint> getEndpoints() {
		return endpoints;
	}

	/**
	 * Sets the endpoints.
	 *
	 * @param endpoints the new endpoints
	 */
	public void setEndpoints(List<TypeEndpoint> endpoints) {
		this.endpoints = endpoints;
	}

}
