package hn.com.tigo.ne.utils;

import java.io.Serializable;

/**
 * This class AgentStatusChangeConstants contains the necessary constants for
 * the agent.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see
 */
public class AgentStatusChangeConstants implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of MESSAGE_START. */
	public static final String MESSAGE_START = "<ns3:responseDescription>";

	/** Attribute that determine a Constant of MESSAGE_END. */
	public static final String MESSAGE_END = "</ns3:responseDescription>";

	/** Attribute that determine a Constant of CODE_START. */
	public static final String CODE_START = "<ns3:responseCode>";

	/** Attribute that determine a Constant of CODE_END. */
	public static final String CODE_END = "</ns3:responseCode>";

	/** Attribute that determine a Constant of CODE_FAIL_START. */
	public static final String CODE_FAIL_START = "<code>";

	/** Attribute that determine a Constant of CODE_FAIL_END. */
	public static final String CODE_FAIL_END = "</code>";

	/** Attribute that determine a Constant of MESSAGE_FAIL_START. */
	public static final String MESSAGE_FAIL_START = "<message>";

	/** Attribute that determine a Constant of MESSAGE_FAIL_END. */
	public static final String MESSAGE_FAIL_END = "</message>";

	/** Attribute that determine a Constant of CONTENT_TYPE. */
	public static final String CONTENT_TYPE = "Content-Type";

	/** Attribute that determine a Constant of TEXT_XML. */
	public static final String TEXT_XML = "text/xml";

	/** Attribute that determine a Constant of CONTENT_LANGUAGE. */
	public static final String CONTENT_LANGUAGE = "Content-Language";

	/** Attribute that determine a Constant of EN_US. */
	public static final String EN_US = "en-US";

	/** Attribute that determine a Constant of EVENT. */
	public static final String EVENT = "CBSOCEPEVENT";

	/** Attribute that determine a Constant of TRANSACTION_ID. */
	public static final String TRANSACTION_ID = "transactionId";

	/** Attribute that determine a Constant of RESPONSE_DESCRIPTION. */
	public static final String RESPONSE_DESCRIPTION = "ns3:responseDescription";

	/** Attribute that determine a Constant of EXECUTE_COMPLEX_ORDER. */
	public static final String EXECUTE_COMPLEX_ORDER = "ExecuteComplexOrder";

	/** Attribute that determine a Constant of OLD_STATUS_DETAIL. */
	public static final String OLD_STATUS_DETAIL = "oldStatusDetail";

	/** Attribute that determine a Constant of OPTYPE. */
	public static final String OPTYPE = "OpType";
	
	/** Attribute that determine a Constant of ACCESS_CODE. */
	public static final String ACCESS_CODE = "ACCESS_CODE";

	/** Attribute that determine a Constant of XML_HEADER. */
	public static final String XML_HEADER_SIMPLE = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:v1=\"http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1\"><soapenv:Header/>";

	/** Attribute that determine a Constant of XML_BODY_SIMPLE. */
	public static final String XML_BODY_SIMPLE = "<soapenv:Body><v1:activateProduct><v1:simpleOrderRequest><channelId>%s</channelId><subscriberId>%s</subscriberId><productId>%s</productId><quantity>%s</quantity><externalTransacionId>%s</externalTransacionId><comment>%s</comment><additionalParameters>%s</additionalParameters></v1:simpleOrderRequest></v1:activateProduct></soapenv:Body></soapenv:Envelope>";

	/** Attribute that determine a Constant of XML_HEADER_COMPLEX. */
	public static final String XML_HEADER_COMPLEX = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:v1=\"http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1\"><soapenv:Header/>";

	/** Attribute that determine a Constant of XML_BODY_COMPLEX. */
	public static final String XML_BODY_COMPLEX = " <soapenv:Body><v1:complexOrderRequestInstance><channelId>%s</channelId><externalTransacionId>%s</externalTransacionId><comment>%s</comment><allOrNothing>false</allOrNothing><orderRequestDetail><subscriberId>%s</subscriberId><productId>%s</productId><quantity>%s</quantity><orderType>ACTIVATE</orderType><additionalParameters>%s</additionalParameters></orderRequestDetail></v1:complexOrderRequestInstance></soapenv:Body></soapenv:Envelope>";

	/**
	 * Instantiates a new agent status change constants.
	 */
	private AgentStatusChangeConstants() {
	}

}
