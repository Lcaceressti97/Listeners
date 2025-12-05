package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ApplicationKeyValues implements Serializable{

	private static final long serialVersionUID = 1L;

	private List<Key> Key;

	public ApplicationKeyValues() {
	}
	
	public List<Key> getkey() {
		if (Key == null) {
			Key = new ArrayList<>();
		}
		return Key;
	}

	public void setkey(List<Key> key) {
		this.Key = key;
	}
}
