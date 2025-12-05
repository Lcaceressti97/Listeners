package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ServiceDescription implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String ServiceTag;

	private String Delete;
	
	private List<ParameterDesc> ParameterDesc;

	private List<Personalisation> Personalisation;

	public ServiceDescription() {
	}

	public String getServiceTag() {
		return ServiceTag;
	}

	public void setServiceTag(String serviceTag) {
		this.ServiceTag = serviceTag;
	}

	public List<ParameterDesc> getParameterDesc() {
		if (ParameterDesc == null) {
			ParameterDesc = new ArrayList<>();
		}
		return ParameterDesc;
	}

	public void setParameterDesc(List<ParameterDesc> ParameterDesc) {
		this.ParameterDesc = ParameterDesc;
	}

	public List<Personalisation> getPersonalisation() {
		if (Personalisation == null) {
			Personalisation = new ArrayList<>();
		}
		return Personalisation;
	}

	public void setPersonalisationDTO(List<Personalisation> personalisation) {
		this.Personalisation = personalisation;
	}

	public String getDelete() {
		return Delete;
	}

	public void setDelete(String delete) {
		Delete = delete;
	}

}
