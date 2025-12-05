package com.millicom.rm.api.util;

import java.util.HashMap;
import java.util.Map;

/**
 * @author gquinones
 *
 */
public final class ContextVariable {
	
	/**
	 * 
	 */
	private Map<String, Object> variables = null;
	
	
	/**
	 * 
	 */
	private static ContextVariable instance;

	/**
	 * 
	 */
	private ContextVariable() {
		variables = new HashMap<String, Object>();
	}

	/**
	 * Gets the instance
	 * 
	 * @return
	 */
	public static ContextVariable getInstance() {
		if (instance == null) {
			instance = new ContextVariable();
		}
		return instance;
	}
	
	/**
	 * @return
	 */
	public Map<String, Object> getVariables() {
		return variables;
	}

	/**
	 * 
	 */
	public final static String CURRENT_JOB = "CURRENT_JOB_CONTEXT";
	
	/**
	 * 
	 */
	public final static String CURRENT_ACTION_CONTEXT = "CURRENT_ACTION_CONTEXT";
	
	/**
	 * 
	 */
	public final static String CURRENT_USER = "CURRENT_USER_CONTEXT";

}
