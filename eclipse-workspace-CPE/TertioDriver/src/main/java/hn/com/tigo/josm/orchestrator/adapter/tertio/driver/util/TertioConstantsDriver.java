package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util;

/**
 * TertioConstantsDriver this class has the necessary constants that the Tertio Driver needs.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:31:14 PM 2019
 */
public class TertioConstantsDriver {

	/** Attribute that determine a Constant of URL. */
	public static final String URL = "http://192.168.118.38:21990/ServiceRequest";

	/** Attribute that determine a Constant of HTTP. */
	public static final String HTTP = "http://";

	/** Attribute that determine a Constant of HEADER_REQUEST. */
	public static final String HEADER_REQUEST = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:inp=\"http://InputMessageNamespace\" xmlns:typ=\"http://www.evolving.com/wsdl/sa/v1/types\"><soap:Header/>\r\n";

	/** Attribute that determine a Constant of BODY_REQUEST. */
	public static final String BODY_REQUEST = "<soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys>%s</ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request %s><ApplicationKeyValues>%s</ApplicationKeyValues><ServiceChangeRequest %s>%s</ServiceChangeRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of BODY_REQUEST_ACTION. */
	public static final String BODY_REQUEST_ACTION = "<soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys>%s</ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request %s><ApplicationKeyValues>%s</ApplicationKeyValues><ActionRequest>%s</ActionRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of REQUIRED_SERVICES. */
	public static final String REQUIRED_SERVICES = "RequiredServices";

	/** Attribute that determine a Constant of MODIFIED_SERVICES. */
	public static final String MODIFIED_SERVICES = "ModifiedServices";

	/** Attribute that determine a Constant of CODE_START_TAG. */
	public static final String CODE_START_TAG = "<typ:SOResult xmlns:typ=\"http://www.evolving.com/wsdl/sa/v1/types\">";

	/** Attribute that determine a Constant of CODE_END_TAG. */
	public static final String CODE_END_TAG = "</typ:SOResult>";

	/** Attribute that determine a Constant of OPERATION_SUCCESSFULLY. */
	public static final String OPERATION_SUCCESSFULLY = "Operation successfully";

	/** Attribute that determine a Constant of RESPONSE_START_TAG. */
	public static final String RESPONSE_START_TAG = "<typ:SOResponseData";

	/** Attribute that determine a Constant of RESPONSE_END_TAG. */
	public static final String RESPONSE_END_TAG = "/typ:SOResponseData";

	/** Attribute that determine a Constant of PARAMETER_RESPONSE. */
	public static final String PARAMETER_RESPONSE = "RESPONSE";

	/** Attribute that determine a Constant of PARAMETER_INFO. */
	public static final String PARAMETER_INFO = "INFO";

	/** Attribute that determine a Constant of ERROR_START_TAG. */
	public static final String ERROR_START_TAG = "&lt;Response";

	/** Attribute that determine a Constant of ERROR_END_TAG. */
	public static final String ERROR_END_TAG = "&lt;/ServiceOrderResponses";

	/** Attribute that determine a Constant of ERROR_MESSAGE. */
	public static final String ERROR_MESSAGE = "ERROR: %s";

	/** Attribute that determine a Constant of INFO_START_TAG. */
	public static final String INFO_START_TAG = "Info=\"";

	/** Attribute that determine a Constant of INFO_END_TAG. */
	public static final String INFO_END_TAG = "\"/";

	/** Attribute that determine a Constant of ERROR_CODE. */
	public static final int ERROR_CODE = -1;

	/** Attribute that determine a Constant of CODE_SUCCESS. */
	public static final int CODE_SUCCESS = 0;

	/** Attribute that determine a Constant of OPERATION_FAILED. */
	public static final String OPERATION_FAILED = "Operation Failed";
	
	/** Attribute that determine a Constant of CODE_FAILED. */
	public static final int CODE_FAILED = -2;

	/** Attribute that determine a Constant of FAULT. */
	public static final CharSequence FAULT = "<soapenv:Fault>";

	/**
	 * Instantiates a new tertio constants driver.
	 */
	private TertioConstantsDriver() {

	}
}
