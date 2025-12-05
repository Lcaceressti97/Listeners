package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ModifiedServices implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ServiceDescription> ServiceDescription;

	public ModifiedServices() {
	}

	public List<ServiceDescription> getServiceDescription() {
		if (ServiceDescription == null) {
			ServiceDescription = new ArrayList<>();
		}
		return ServiceDescription;
	}

	public void setServiceDescription(List<ServiceDescription> ServiceDescription) {
		this.ServiceDescription = ServiceDescription;
	}

}
