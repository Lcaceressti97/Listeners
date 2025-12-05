package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class Key implements Serializable{

	private static final long serialVersionUID = 1L;

	private String KeyName;
	private String KeyValue;
	
	public Key() {
	}

	public String getKeyName() {
		return KeyName;
	}

	public void setKeyName(String keyName) {
		this.KeyName = keyName;
	}

	public String getKeyValue() {
		return KeyValue;
	}

	public void setKeyValue(String keyValue) {
		this.KeyValue = keyValue;
	}
	
	
}
