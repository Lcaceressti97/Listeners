package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class ParameterDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ParameterTag;

	private String ParameterValue;

	public ParameterDesc() {
	}

	public String getParameterTag() {
		return ParameterTag;
	}

	public void setParameterTag(String parameterTag) {
		ParameterTag = parameterTag;
	}

	public String getParameterValue() {
		return ParameterValue;
	}

	public void setParameterValue(String parameterValue) {
		ParameterValue = parameterValue;
	}

}
