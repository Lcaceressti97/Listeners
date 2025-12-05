package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Personalisation implements Serializable {

	private static final long serialVersionUID = 1L;

	private String PersonalisationTag;
	private List<ParameterDesc> ParameterDesc;
	
	public Personalisation() {
	}
	
	public String getPersonalisationTag() {
		return PersonalisationTag;
	}

	public void setPersonalisationTag(String personalisationTag) {
		this.PersonalisationTag = personalisationTag;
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
}
