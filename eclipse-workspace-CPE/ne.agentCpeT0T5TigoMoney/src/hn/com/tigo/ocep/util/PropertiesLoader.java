package hn.com.tigo.ocep.util;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ocep.cache.AgentConfigurationCache;
import hn.com.tigo.ocep.exception.CacheException;

/**
 * The Class PropertiesLoader.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since Mar 03, 2018
 */
public class PropertiesLoader extends AgentConfigurationCache {
	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(PropertiesLoader.class);
	
    /** The Constant AGENT_ID. */
    public static final int AGENT_ID = 78;

    /** The Constant EXPIRATION_TIME. */
    private static final int EXPIRATION_TIME = 60000;
    
    /** The Constant EXECUTE_ORDER. */
    public static final String EXECUTE_ORDER = "executeOrder.ws.url";
    
    /** The Constant PRODUCT_ID. */
    public static final String PRODUCT_ID = "product.id.cpe";
  
    /** The Constant LIST_EVENT_TYPE. */
    public static final String LIST_EVENT_TYPE = "list.event.type";
    
    /** The Constant READ_TIMEOUT. */
    public static final String READ_TIMEOUT = "readTimeOut.ws";
    
    /** The Constant CONNECTION_TIMEOUT. */
    public static final String CONNECTION_TIMEOUT = "connectionTimeOut.ws";
        
    /** The Constant PROPERTIES_RESOURCE. */
    public static final String PROPERTIES_RESOURCE = "properties/ne.agent.CpeT0T5TigoMoney.properties";
    
    /** The loader. */
    private static PropertiesLoader loader = new PropertiesLoader(EXPIRATION_TIME, PROPERTIES_RESOURCE);
    
    /**
     * Instantiates a new properties loader.
     *
     * @param expirationTime the expiration time
     * @param path the path
     */
    public PropertiesLoader(final int expirationTime, final String path) {
		super(expirationTime, path);
		loadProperties();
	}
    
    /**
     * Gets the single instance of PropertiesLoader.
     *
     * @return single instance of PropertiesLoader
     */
    public static PropertiesLoader getInstance(){
        return loader;
    }
    
    /**
     * Load properties.
     */
    private void loadProperties(){
    	try {
			this.loadData();
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
		}
    }
    
    /**
     * Gets the property.
     *
     * @param key the key
     * @return the property
     */
    public String getProperty(final String key){
    	String propertyValue = Constants.EMPTY;
    	try {
    		propertyValue = this.retrieve().getProperty(key);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
		}
    	return propertyValue;
    }
    
    /**
     * Gets the property int.
     *
     * @param key the key
     * @return the property int
     */
    public int getPropertyInt(final String key){
    	final String property = getProperty(key);
    	if (property != null) {
            return Integer.valueOf(property);
        } else{
            return -1;
        }
    }
}