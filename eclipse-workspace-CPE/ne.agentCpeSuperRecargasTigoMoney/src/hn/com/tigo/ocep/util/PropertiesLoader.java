package hn.com.tigo.ocep.util;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ocep.cache.AgentConfigurationCache;
import hn.com.tigo.ocep.exception.CacheException;

/**
 * The Class PropertiesLoader.
 *
 * @author jonie.miralda
 * @version 1.0.0
 * @since May 14, 2018
 */
public class PropertiesLoader extends AgentConfigurationCache {
	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(PropertiesLoader.class);
	
    /** The Constant AGENT_ID. */
    public static final int AGENT_ID = 79;

    /** The Constant EXPIRATION_TIME. */
    private static final int EXPIRATION_TIME = 60000;
    
    /** The Constant EXECUTE_ORDER. */
    public static final String EXECUTE_ORDER = "executeOrder.ws.url";
    
    public static final String TT_SERVICE = "tagAndTrigger.ws.url";
    
    /** The Constant PRODUCT_ID. */
    public static final String PRODUCT_ID = "product.id.cpe";
    
    /** The Constant PRODUCT_EVENT_ID. */
    public static final String PRODUCT_EVENT_ID = "product.event.id.cpe";
  
    /** The Constant LIST_EVENT_TYPE. */
    public static final String LIST_EVENT_TYPE = "list.event.type";
    
    /** The Constant READ_TIMEOUT. */
    public static final String READ_TIMEOUT = "readTimeOut.ws";
    
    /** The Constant CONNECTION_TIMEOUT. */
    public static final String CONNECTION_TIMEOUT = "connectionTimeOut.ws";
        
    /** The Constant PROPERTIES_RESOURCE. */
    public static final String PROPERTIES_RESOURCE = "properties/ne.agent.CpeSuperRecargasTM.properties";
    
    public static final String KEY_EVENT_TYPE = "key.event.type";
    
    public static final String KEY_CHANNEL_ID = "key.channel.id";
    
    public static final String KEY_ORDER_TYPE = "key.order.type";
    
    public static final String KEY_PRODUCT_ID = "key.product.id";
    
	/** Attribute that determine a Constant of XML_HEADER. */
	public static final String XML_HEADER = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"http://service.trigger.tag.money.tigo.hn/\" xmlns:sch=\"http://www.tigo.com/TigoMoney/TagAndTrigger/RequestType/V1/schema\" xmlns:sch1=\"http://tigo.com/enterprise/resources/parameters/simple/v1/schema\"> <soapenv:Header/>";

	public static String getBody(final String amount) {
		return " <soapenv:Body>\r\n<ser:execute>\r\n<arg0>\r\n<sch:transactionID>%s</sch:transactionID>\r\n<sch:channelID>%s</sch:channelID>\r\n<sch:subscriberID>%s</sch:subscriberID>\r\n<sch:productID>%s</sch:productID>\r\n<sch:amount>"+amount+"</sch:amount>\r\n<sch:serviceType>%s</sch:serviceType>\r\n<sch1:parameters>%s</sch1:parameters>\r\n</arg0>\r\n </ser:execute>\r\n </soapenv:Body>\r\n</soapenv:Envelope>";
	}
	    
    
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