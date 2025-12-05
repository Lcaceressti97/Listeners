/*
 * Classname: MessagesProperties
 * @version 3.4.1 2/09/2014
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.lang;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * The Class MessagesProperties.
 * @author stefanini
 */
public class MessagesProperties {
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(MessagesProperties.class);
	
	/**
	 * The Constant CONFIG_PROPERTIES.
	 */
	private static final String CONFIG_PROPERTIES = "config.properties";

	/**
	 * The Constant DEFAULT_LOCALE.
	 */
	private static final String DEFAULT_LOCALE = "default_locale";

	/**
	 * The Constant KEY_ARG_ZERO.
	 */
	private static final String KEY_ARG_ZERO = "{0}";
	
	/**
	 * The Constant BUNDLE_BASE_NAME.
	 */
	private final static String BUNDLE_BASE_NAME = "message";
	
	/**
	 * The properties.
	 */
	private static Properties properties;
	
	/**
	 * Instantiates a new messages properties.
	 */
	private MessagesProperties(){		
	}	

	/**
	 * Gets the property.
	 *
	 * @param property the property
	 * @return the property
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static String getProperty(String property){
		Locale locale = null;
		
		try {
			Class facesClass = Class.forName("javax.faces.context.FacesContext",true,Thread.currentThread().getContextClassLoader());
			
			Method instance = facesClass.getMethod("getCurrentInstance");
			Object facesContext = instance.invoke(null);
			
			if(facesContext!=null){
				
				facesClass = facesContext.getClass();
				instance = facesClass.getMethod("getViewRoot");
				
				Object viewRoot = instance.invoke(facesContext);
				
				facesClass = viewRoot.getClass();
				instance = facesClass.getMethod("getLocale");
				
				locale = (Locale)instance.invoke(viewRoot);
			}
		} catch (Exception e) {
			logger.debug("Not FacesContext ", "MessagesProperties", e);
		} 
		
		if( locale == null && loadProperties().getProperty(DEFAULT_LOCALE) != null){
			
			locale = new Locale(loadProperties().getProperty(DEFAULT_LOCALE));
			
		}else if(locale == null) {
			//If faces context is null, locale is obtained from local machine
			locale = Locale.getDefault();
		}
		
		ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);

		try{
		    return bundle.getString(property);
		}catch(MissingResourceException ex){
		    logger.error("Ha ocurrido un error obteniendo el valor para la etiqueta ="+property, ex);
			return "???NONE";
		}
	}

	/**
	 * Gets the property.
	 *
	 * @param key the key
	 * @param args the args
	 * @return the property
	 */
	public static String getProperty(String key, String...args){
		return getProperty(key, (Object[])args);
	}
	
	
	
	/**
	 * Gets the property.
	 *
	 * @param key the key
	 * @param args the args
	 * @return the property
	 */
	public static String getProperty(String key, Object...args){
		return interpolate(getProperty(key), args);
	}
	

	/**
	 * Interpolate.
	 *
	 * @param msg the msg
	 * @param args the args
	 * @return the string
	 */
	public static String interpolate(final String msg, Object... args) {
	
		if(args == null || StringUtils.isEmpty(msg) || !StringUtils.contains(msg, KEY_ARG_ZERO)){
			return msg;
		}

		String aux = msg;

		for (int i = 0; i < args.length; i++) {
			aux = StringUtils.replace(aux, "{"+i+"}", String.valueOf(args[i]));
		}

		return aux;
	}
	
	/**
	 * Interpolate.
	 *
	 * @param msg the msg
	 * @param args the args
	 * @return the string
	 */
	public static String interpolate(String msg, String... args){
		
		return interpolate(msg, (Object[]) args);
	}
	
	/**
	 * Load properties.
	 *
	 * @return the properties
	 */
	private synchronized static Properties loadProperties() {
		try {

			if (properties == null) {
				properties = new Properties();
				properties.load(Thread.currentThread().getContextClassLoader()
						.getResourceAsStream(CONFIG_PROPERTIES));
			}

		} catch (IOException e) {
			logger.error("Ha ocurrido un error obteniendo los archivos de mensajes", e);
		}

		return properties;
	}

}
