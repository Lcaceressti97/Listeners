package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ApplicationKeys implements Serializable{

	private static final long serialVersionUID = 1L;

	private List<ApplicationKey> ApplicationKey;

	public ApplicationKeys() {
	}
	
	public List<ApplicationKey> getApplicationKey() {
		if (ApplicationKey == null) {
			ApplicationKey = new ArrayList<>();
		}
		return ApplicationKey;
	}

	public void setApplicationKey(List<ApplicationKey> applicationKey) {
		this.ApplicationKey = applicationKey;
	}
}
