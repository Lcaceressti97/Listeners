/**
 * ConstantSystemParameter.java
 * Common
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.dataservices.systemparameter;

import hn.com.tigo.josm.common.interfaces.SystemParameterBeanLocal;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.EJB;

/**
 * <p>
 * <strong>ConstantSystemParameter</strong>
 * </p>
 * Utility class that stores in the cache memory all the constants of the system
 * that are in the database.
 *
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version
 * @see
 * @since 27/10/2014 10:51:43 AM 2014
 */
public final class ConstantSystemParameter {


	/** Attribute that determine a Constant of MAP_SYSTEM_PARAMETER. */
	public static final Map<String, String> MAP_SYSTEM_PARAMETER;
	
	/** The Constant CACHE_TIME_ORDERS. */
	public static final String CACHE_TIME_ORDERS = "CACHE_TIME_ORDERS";

	/** The Constant CACHE_TIME_AGENTS. */
	public static final String CACHE_TIME_AGENTS = "CACHE_TIME_AGENTS";

	/** Attribute that determine systemParameterBeanRemote. */
	@EJB
	public static SystemParameterBeanLocal systemParameterBeanLocal;
	
	/** Attribute that determine _flagTest. */
	public static boolean _flagTest;


	static {
		MAP_SYSTEM_PARAMETER = systemParameterBeanLocal == null ? new HashMap<String, String>()
				: systemParameterBeanLocal.getSystemParameters();
	}

	/**
	 * Instantiates a new constant system parameter.
	 */
	private ConstantSystemParameter() {

	}

}
