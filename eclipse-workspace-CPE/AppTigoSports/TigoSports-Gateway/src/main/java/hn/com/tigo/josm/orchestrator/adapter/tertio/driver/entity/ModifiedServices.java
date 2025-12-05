package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object ModifiedServices.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:08:19 PM 2019
 */
public class ModifiedServices implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine serviceDescription. */
	private List<ServiceDescription> serviceDescription;

	/**
	 * Instantiates a new modified services.
	 */
	public ModifiedServices() {
	}

	/**
	 * Gets the service description.
	 *
	 * @return the service description
	 */
	public List<ServiceDescription> getServiceDescription() {
		if (serviceDescription == null) {
			serviceDescription = new ArrayList<>();
		}
		return serviceDescription;
	}

	/**
	 * Sets the service description.
	 *
	 * @param ServiceDescription the new service description
	 */
	public void setServiceDescription(List<ServiceDescription> ServiceDescription) {
		this.serviceDescription = ServiceDescription;
	}

}
