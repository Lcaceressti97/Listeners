/*
 * Classname: ServiceLocator
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.lookup;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.millicom.rm.api.exceptions.ServiceLocatorException;

/**
 * The Class ServiceLocator.
 * @author gquinones
 */
public class ServiceLocator {

    /**
     * The initial context factory.
     */
    private static final String INITIAL_CONTEXT_FACTORY = "weblogic.jndi.WLInitialContextFactory";

    /**
     * The context.
     */
    private Context context;

    /**
     * The cache.
     */
    private Map<String, Object> cache;

    /**
     * The me.
     */
    private static ServiceLocator me;

    /**
     * Instantiates a new service locator.
     *
     * @throws ServiceLocatorException the service locator exception
     */
    private ServiceLocator() throws ServiceLocatorException {
		try {
		    Properties prop = new Properties();
		    prop.put(Context.INITIAL_CONTEXT_FACTORY, INITIAL_CONTEXT_FACTORY);
		    context = new InitialContext(prop);
		    cache = Collections.synchronizedMap(new HashMap<String, Object>());
		} catch (NamingException ne) {
		    throw new ServiceLocatorException("No se creo el contexto inicial. " + ne.getMessage(), ne);
		} catch (Exception e) {
		    throw new ServiceLocatorException("Error no esperado. " + e.getMessage(), e);
		}
    }

    /**
     * Creates the instance.
     *
     * @throws ServiceLocatorException the service locator exception
     */
    private static synchronized void createInstance() throws ServiceLocatorException {
		if (me == null) {
		    me = new ServiceLocator();
		}
    }

    /**
     * Gets the single instance of ServiceLocator.
     *
     * @return single instance of ServiceLocator
     * @throws ServiceLocatorException the service locator exception
     */
    public static ServiceLocator getInstance() throws ServiceLocatorException {
		if (me == null) {
		    createInstance();
		}
		return me;
    }

    /**
     * Gets the service.
     *
     * @param <T> the generic type
     * @param serviceJndi the service jndi
     * @return the service
     * @throws ServiceLocatorException the service locator exception
     */
    @SuppressWarnings("unchecked")
    public <T> T getService(String serviceJndi) throws ServiceLocatorException {
		try {
		    if (!cache.containsKey(serviceJndi)) {
		    	T service = (T) context.lookup(serviceJndi);
		    	cache.put(serviceJndi, service);
		    }
		    return (T) cache.get(serviceJndi);
		} catch (NamingException ne) {
		    throw new ServiceLocatorException("No se encontro el JNDI: " + serviceJndi + " msg: " + ne.getMessage(), ne);
		} catch (Exception e) {
		    throw new ServiceLocatorException("Error no esperado. " + e.getMessage(), e);
		}
    }

    /**
     * Gets the service local.
     *
     * @param <T> the generic type
     * @param serviceJndi the service jndi
     * @return the service local
     * @throws ServiceLocatorException the service locator exception
     */
    @SuppressWarnings("unchecked")
    public <T> T getServiceLocal(String serviceJndi) throws ServiceLocatorException {
	try {
	    if (!cache.containsKey(serviceJndi)) {
			T service = (T) context.lookup(serviceJndi);
			cache.put(serviceJndi, service);
	    }
	    return (T) cache.get(serviceJndi);
	} catch (NamingException ne) {
	    throw new ServiceLocatorException("No se encontro el JNDI: " + serviceJndi + " msg: " + ne.getMessage(), ne);
	} catch (Exception e) {
	    throw new ServiceLocatorException("Error no esperado. " + e.getMessage(), e);
	}
    }

}
