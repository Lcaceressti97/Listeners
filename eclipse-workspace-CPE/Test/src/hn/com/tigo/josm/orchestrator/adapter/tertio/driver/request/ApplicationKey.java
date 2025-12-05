package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class ApplicationKey implements Serializable{

	private static final long serialVersionUID = 1L;

	private String Name;
	private String Value;
	public ApplicationKey() {
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		this.Name = name;
	}
	public String getValue() {
		return Value;
	}
	public void setValue(String value) {
		this.Value = value;
	}
	
	
}
