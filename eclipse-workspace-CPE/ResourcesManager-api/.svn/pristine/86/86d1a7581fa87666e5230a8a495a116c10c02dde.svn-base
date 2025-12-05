/*
 * Classname: LoggerUtil
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Properties;

import javax.xml.parsers.FactoryConfigurationError;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

/**
 * The Class LoggerUtil.
 * 
 * @author gquinones
 */
public class RMLoggerFactory {
	
	/**
	 * Log4j
	 */
	private static final Logger log = Logger.getLogger(RMLoggerFactory.class);
	
	/**
	 * The url.
	 */
	private java.net.URL url;
	
	/**
	 * The properties.
	 */
	private static Properties properties;
	
	/**
	 * The Constant LOG4J_FILE.
	 */
	private static final String LOG4J_FILE = "LOG4J_FILE";
	
	/**
	 * The is configured.
	 */
	private Boolean isConfigured = Boolean.FALSE;
	

    /**
     * The logger.
     */
    private RMLogger logger;
    
    /**
	 * The logger time.
	 */
    private RMTimeLogger loggerTime;
    
    /**
     * Instantiates a new logger util.
     *
     * @param loggerClass the logger class
     */
    private RMLoggerFactory(Class<?> loggerClass){
    	this(loggerClass, false);
    }
    
    /**
	 * Instantiates a new RM logger factory.
	 *
	 * @param loggerClass
	 *            the logger class
	 * @param buildTimeLog
	 *            the build time log
	 */
    private RMLoggerFactory(Class<?> loggerClass, boolean buildTimeLog){
    	initDomConfigurator();
        logger = new RMLogger(loggerClass);
        
        if(buildTimeLog){
        	loggerTime = new RMTimeLogger(loggerClass);
        }
    }

	/**
	 * Inits the dom configurator.
	 *
	 * @throws FactoryConfigurationError
	 *             the factory configuration error
	 */
	private void initDomConfigurator() throws FactoryConfigurationError {
		if (!isConfigured) {
			try {
				loadProperties();
				url = new File(properties.getProperty(LOG4J_FILE)).toURI()
						.toURL();
				DOMConfigurator.configure(url);
			} catch (MalformedURLException e) {
				log.error(e.getMessage(), e);
			}
		}
	}

    /**
     * Gets the logger.
     *
     * @param loggerClass the logger class
     * @return the logger
     */
    public static RMLogger getLogger(Class<?> loggerClass){
        return new RMLoggerFactory(loggerClass).getRMLogger();
    }
    
    /**
	 * Gets the time logger.
	 *
	 * @param loggerClass
	 *            the logger class
	 * @return the time logger
	 */
    public static RMTimeLogger getTimeLogger(Class<?> loggerClass){
    	return new RMLoggerFactory(loggerClass, true).getRMLoggerTime();
    }
    
    /**
     * Gets the RM logger.
     *
     * @return the RM logger
     */
    private RMLogger getRMLogger(){
    	return logger;
    }
    
    
    
	/**
	 * Gets the RM logger time.
	 *
	 * @return the RM logger time
	 */
	public RMTimeLogger getRMLoggerTime() {
		return loggerTime;
	}

	/**
	 * Load properties.
	 */
	private synchronized static void loadProperties() {
		try {

			if (properties == null) {
				properties = new Properties();
				properties.load(Thread.currentThread().getContextClassLoader()
						.getResourceAsStream("config.properties"));
			}

		} catch (IOException e) {
			log.error("Error loading file properties "+LOG4J_FILE, e);
		}
	}

}
