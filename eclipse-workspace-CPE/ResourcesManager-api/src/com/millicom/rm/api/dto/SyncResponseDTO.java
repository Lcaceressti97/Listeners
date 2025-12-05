package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 
 * @author stefanini
 *
 */
public class SyncResponseDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Map<String, Object> params;

	/**
	 * @return the parameters
	 */
	public Map<String, Object> getParams() {
		if(params == null){
			params = new HashMap<String, Object>();
		}
		return params;
	}

	/**
	 * @param parameters the parameters to set
	 */
	public void setParams(Map<String, Object> parameters) {
		this.params = parameters;
	}	

}
