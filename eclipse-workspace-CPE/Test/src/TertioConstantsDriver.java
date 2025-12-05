


public class TertioConstantsDriver {

	public static final String URL = "http://192.168.118.38:21990/ServiceRequest";

	public static final String HTTP = "http://";

	public static final String HEADER_REQUEST = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:inp=\"http://InputMessageNamespace\" xmlns:typ=\"http://www.evolving.com/wsdl/sa/v1/types\"><soap:Header/>\r\n";

	public static final String BODY_REQUEST = "<soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys><ApplicationKey><Name>%s</Name><Value>%s</Value></ApplicationKey><ApplicationKey><Name>%s</Name><Value>%s</Value></ApplicationKey></ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request OrderType=\"%s\" TransactionId=\"%s\" SequenceNumber=\"%s\"><ApplicationKeyValues><Key KeyName=\"%s\" KeyValue=\"%s\"/><Key KeyName=\"%s\" KeyValue=\"%s\"/></ApplicationKeyValues><ServiceChangeRequest AlternateSubscriberKey=\"%s\" Operation=\"%s\" SubscriberKey=\"%s\" Refresh=\"%s\">%s</ServiceChangeRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	public static final String BODY_REQUEST_ACTION = "<soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys><ApplicationKey><Name>%s</Name><Value>%s</Value></ApplicationKey><ApplicationKey><Name>%s</Name><Value>%s</Value></ApplicationKey></ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request OrderType=\"%s\" TransactionId=\"%s\" SequenceNumber=\"%s\"><ApplicationKeyValues><Key KeyName=\"%s\" KeyValue=\"%s\"/><Key KeyName=\"%s\" KeyValue=\"%s\"/></ApplicationKeyValues><ActionRequest>%s</ActionRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	public static final String REQUIRED_SERVICES = "RequiredServices";

	public static final String MODIFIED_SERVICES = "ModifiedServices";

	public static final String CODE_START_TAG = "<typ:SOResult>";

	public static final String CODE_END_TAG = "</typ:SOResult>";

	public static final String OPERATION_SUCCESSFULLY = "Operation successfully";

	public static final String RESPONSE_START_TAG = "<typ:SOResponseData>";

	public static final String RESPONSE_END_TAG = "</typ:SOResponseData>";

	public static final String PARAMETER_RESPONSE = "RESPONSE";
	
	public static final String PARAMETER_INFO = "INFO";

	public static final String ERROR_START_TAG = "&lt;Response";

	public static final String ERROR_END_TAG = "&lt;/ServiceOrderResponses>";

	public static final String ERROR_MESSAGE = "ERROR: %s";

	public static final String INFO_START_TAG = "Info=\"";

	public static final String INFO_END_TAG = "/>";

	public static final int ERROR_CODE = -1;

	public static final Object CODE_SUCCESS = "0";

	public static final String OPERATION_FAILED = "Operation Failed";

	public static final CharSequence FAULT = "<soapenv:Fault>";

	private TertioConstantsDriver() {

	}
}
