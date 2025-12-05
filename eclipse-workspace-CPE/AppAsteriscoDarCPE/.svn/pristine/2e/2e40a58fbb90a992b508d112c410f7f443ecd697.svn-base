package hn.com.tigo.ne.utils;

import java.io.Serializable;

/**
 *  This class AgentAsteriscoDarCPEConstants contains the necessary constants for the agent.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see 
 */
public class AgentAsteriscoDarCPEConstants implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of XML_HEADER. */
	public static final String XML_HEADER = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"http://service.trigger.tag.money.tigo.hn/\" xmlns:sch=\"http://www.tigo.com/TigoMoney/TagAndTrigger/RequestType/V1/schema\" xmlns:sch1=\"http://tigo.com/enterprise/resources/parameters/simple/v1/schema\"> <soapenv:Header/>";

	/** Attribute that determine a Constant of XML_BODY. */
	public static final String XML_BODY = " <soapenv:Body>\r\n<ser:execute>\r\n <arg0>	\r\n<sch:transactionID>%s</sch:transactionID>\r\n<sch:channelID>%s</sch:channelID>\r\n<sch:subscriberID>%s</sch:subscriberID>\r\n<sch:productID>%s</sch:productID>\r\n<sch:amount></sch:amount>\r\n<sch:serviceType>%s</sch:serviceType>\r\n<sch1:parameters>%s</sch1:parameters>\r\n</arg0>\r\n </ser:execute>\r\n</soapenv:Body>\r\n</soapenv:Envelope>\r\n";

	/** Attribute that determine a Constant of MESSAGE_START. */
	public static final String MESSAGE_START = "<ns3:message>";

	/** Attribute that determine a Constant of MESSAGE_END. */
	public static final String MESSAGE_END = "</ns3:message>";

	/** Attribute that determine a Constant of CODE_START. */
	public static final String CODE_START = "<ns3:code>";

	/** Attribute that determine a Constant of CODE_END. */
	public static final String CODE_END = "</ns3:code>";
	
	/** Attribute that determine a Constant of EVENT. */
	public static final String EVENT = "ASTERISCO_DAR";
	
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
	
	public static String getBody(final String amount) {
		return " <soapenv:Body>\r\n<ser:execute>\r\n<arg0>\r\n<sch:transactionID>%s</sch:transactionID>\r\n<sch:channelID>%s</sch:channelID>\r\n<sch:subscriberID>%s</sch:subscriberID>\r\n<sch:productID>%s</sch:productID>\r\n<sch:amount>"+amount+"</sch:amount>\r\n<sch:serviceType>%s</sch:serviceType>\r\n<sch1:parameters>%s</sch1:parameters>\r\n</arg0>\r\n </ser:execute>\r\n </soapenv:Body>\r\n</soapenv:Envelope>";
	}
	

	/**
	 * Instantiates a new super recarga constants.
	 */
	private AgentAsteriscoDarCPEConstants() {
	}

}
