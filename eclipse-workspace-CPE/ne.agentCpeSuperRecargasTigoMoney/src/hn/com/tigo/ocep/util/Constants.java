package hn.com.tigo.ocep.util;

/**
 * The Class Constants.
 *
 * @author jonie.miralda
 * @version 1.0.0
 * @since May 14, 2018
 */
public class Constants {
	/** The Constant EMPTY. */
	public static final String EMPTY = "";
	
    /** The Constant SOCKET_TIMEOUT_PROPERTY. */
    public final static String SOCKET_TIMEOUT_PROPERTY = "http.socket.timeout";
    
    /** The Constant CONNECTION_TIMEOUT_PROPERTY. */
    public final static String CONNECTION_TIMEOUT_PROPERTY = "http.connection.timeout";
    
    /** The Constant CONTENT_TYPE_PROPERTY. */
    public final static String CONTENT_TYPE_PROPERTY = "Content-Type";
    
    /** The Constant CONTENT_TYPE_PROPERTY_VALUE. */
    public final static String CONTENT_TYPE_PROPERTY_VALUE = "text/xml; charset=utf-8";
    
    /** The Constant CONNECTION_PROPERTY. */
    public final static String CONNECTION_PROPERTY = "Connection";
    
    /** The Constant CONNECTION_PROPERTY_VALUE. */
    public final static String CONNECTION_PROPERTY_VALUE = "close";

	/** The Constant CHANNEL_ID. */
	public static final int CHANNEL_ID = 1;
	
	public static final int CHANNEL_ID_OCEP = 31;

	/** The Constant QUANTITY. */
	public static final int QUANTITY = 1;

	/** The Constant COMMENT_CPE. */
	public static final String COMMENT_CPE = "Eventos Super Recargas";

	/** The Constant PRODUCT_EVENT_ID_TOKEN. */
	public static final String PRODUCT_EVENT_ID_TOKEN = "PRODUCT_EVENT_ID";
	
	/** Attribute that determine a Constant of EVENTTYPE. */
	public static final String EVENTTYPE = "eventType";
	
	/** Attribute that determine a Constant of CHANNELID. */
	public static final String CHANNELID = "channelId";
	
	/** Attribute that determine a Constant of ORDERTYPE. */
	public static final String ORDERTYPE = "orderType";
	
	/** Attribute that determine a Constant of PRODUCTID. */
	public static final String PRODUCTID = "productId";
	
	/** Attribute that determine a Constant of SUBSCRIBERID. */
	public static final String SUBSCRIBERID = "subscriberId";
	
	/** Attribute that determine a Constant of DATE. */
	public static final String DATE = "date";
	
	/** Attribute that determine a Constant of TRANSACTIONID. */
	public static final String TRANSACTIONID = "transactionId";
}