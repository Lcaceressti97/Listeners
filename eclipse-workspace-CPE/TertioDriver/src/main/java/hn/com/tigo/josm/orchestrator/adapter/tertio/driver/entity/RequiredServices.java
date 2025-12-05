package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object RequiredServices.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 06:04:17 PM 2019
 */
public class RequiredServices implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine ServiceDescription. */
	private List<ServiceDescription> ServiceDescription;

	/**
	 * Instantiates a new required services.
	 */
	public RequiredServices() {
	}

	/**
	 * Gets the service description.
	 *
	 * @return the service description
	 */
	public List<ServiceDescription> getServiceDescription() {
		if (ServiceDescription == null) {
			ServiceDescription = new ArrayList<>();
		}
		return ServiceDescription;
	}

	/**
	 * Sets the service description.
	 *
	 * @param ServiceDescription the new service description
	 */
	public void setServiceDescription(List<ServiceDescription> ServiceDescription) {
		this.ServiceDescription = ServiceDescription;
	}
}
