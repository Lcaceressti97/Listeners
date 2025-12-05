package hn.com.tigo.josm.mobiquity.util;

/**
 * The Class MobiquityConstants class contains all constant parameters for
 * TigoMoneyAdapter validation.
 *
 * @author Laura Urrego, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 07-jul-2015
 */
public final class MobiquityConstants {

	// Codigos de Servicio
	/**
	 * The Constant CODE_OK.
	 */
	public static final int CODE_OK = 0;

	/**
	 * The Constant CODE_ERROR.
	 */
	public static final int CODE_ERROR = 1;

	// Mensajes de Servicio
	/**
	 * The Constant MESSAGE_OK.
	 */
	public static final String MESSAGE_OK = "Service has been completed";
	/**
	 * The Constant MESSAGE_ERROR.
	 */
	public static final String MESSAGE_ERROR = "Service has not been completed";
	/**
	 * The Constant MESSAGE_ERROR_CONFIGURATION_EXISTS.
	 */
	public static final String MESSAGE_ERROR_CONFIGURATION_EXISTS = "ERROR: Configuration does not exists";
	/**
	 * The Constant MESSAGE_ERROR_CONFIGURATION_EMPTY.
	 */
	public static final String MESSAGE_ERROR_CONFIGURATION_EMPTY = "ERROR: Configuration is empty";
	/**
	 * The Constant MESSAGE_ERROR_EMPTY_STRING.
	 */
	public static final String MESSAGE_ERROR_EMPTY_STRING = "ERROR: parameter empty";
	
	/**
	 * The Constant MESSAGE_ERROR_GENDER.
	 */
	public static final String MESSAGE_ERROR_GENDER = "ERROR: Expected Male or Female";
	
	/**
	 * The Constant MESSAGE_ERROR_DATE.
	 */
	public static final String MESSAGE_ERROR_DATE = "ERROR: bad format date";
	/**
	 * The Constant MESSAGE_ERROR_MSISDN.
	 */
	public static final String MESSAGE_ERROR_MSISDN = "ERROR: Invalid";
	/**
	 * The Constant MESSAGE_ERROR_TYPE_NUM.
	 */
	public static final String MESSAGE_ERROR_TYPE_NUM = "ERROR: Invalid type, Must be numeric";
	
	/**
	 * The Constant MESSAGE_ERROR_TYPE_NUM.
	 */
	public static final String MESSAGE_ERROR_TYPE_STRING = "ERROR: Invalid type, Must be text";
	
	/**
	 * The Constant MESSAGE_ERROR_PRODUCTID.
	 */
	public static final String MESSAGE_ERROR_PRODUCTID = "ERROR: Invalid product ID";
	/**
	 * The Constant MESSAGE_ERROR_KEYWORD.
	 */
	public static final String MESSAGE_ERROR_KEYWORD = "ERROR: Invalid Keyword";
	/**
	 * The Constant MESSAGE_QUERY.
	 */
	public static final String MESSAGE_QUERY = "MESSAGEQUERY";
	/**
	 * The Constant MESSAGE_INVALID_QUANTITY_PARAMS.
	 */
	public static final String MESSAGE_INVALID_QUANTITY_PARAMS = "ERROR: The quantity of received params does not match";

	// Otros
	/**
	 * The Constant PERSISTENCE_UNIT.
	 */
	public static final String PERSISTENCE_UNIT = "TigoMoney";
	/**
	 * The Constant QUERY_PATH.
	 */
	public static final String QUERY_PATH = "/hn/com/tigo/josm/Mobiquity/queries/";
	/**
	 * The Constant SQL_TAG_NAME.
	 */
	public static final String SQL_TAG_NAME = "sql";
	/**
	 * The Constant SQL_ATTRIBUTE_TAG_ID.
	 */
	public static final String SQL_ATTRIBUTE_TAG_ID = "id";
	/**
	 * The Constant QUERY_FILE.
	 */
	public static final String QUERY_FILE = "Queries.xml";
	/**
	 * The Constant PARAM1.
	 */
	public static final String PARAM1 = "PARAM1";
	/**
	 * The Constant PARAM2.
	 */
	public static final String PARAM2 = "PARAM2";
	/**
	 * The Constant PARAM3.
	 */
	public static final String PARAM3 = "PARAM3";
	/**
	 * The Constant PARAM4.
	 */
	public static final String PARAM4 = "PARAM4";
	/**
	 * The Constant PARAM5.
	 */
	public static final String PARAM5 = "PARAM5";

	// Valores de Validacion
	/**
	 * The Constant MAX_MSISDN_LENGTH.
	 */
	public static final int MAX_MSISDN_LENGTH = 8;
	/**
	 * The Constant EMPTY_STRING.
	 */
	public static final String EMPTY_STRING = "";
	/**
	 * The Constant MINIMUN_PARAMS.
	 */
	public static final int MINIMUN_PARAMS = 1;
	/**
	 * The Constant EMPTY_COUNT.
	 */
	public static final int EMPTY_COUNT = 0;
	/**
	 * The Constant COLUMN_QUERY.
	 */
	public static final int COLUMN_QUERY = 0;
	/**
	 * The Constant COLUMN_DATASOURCE.
	 */
	public static final int COLUMN_DATASOURCE = 1;

	/**
	 * The Constant MESSAGE_ERROR_ENDPOINT.
	 */
	public static final String MESSAGE_ERROR_ENDPOINT = "ERROR: Configuration endpoint is empty or wrong";
	/** The Constant MESSAGE_ERROR_CASH_IN. */
	public static final String MESSAGE_ERROR_CASH_IN = "ERROR al realizar ChashIn: ";
	/** The Constant MESSAGE_ERROR_CUST_REG. */
	public static final String MESSAGE_ERROR_CUST_REG = "ERROR al realizar CustReg: ";

	/** The Constant LOGGER_TAG. */
	public final static String LOGGER_TAG = "Reversiones TigoMoney";

	/** The Constant CASH_IN_TAG. */
	public final static String CASH_IN_TAG = "CASH IN";

	/** The Constant LOGGER_MERCHANT_TAG. */
	public final static String LOGGER_MERCHANT_TAG = "Merchant Payment TigoMoney";

	/** The Constant RESPONSE_CODE_OK. */
	public final static String RESPONSE_CODE_OK = "200";

	/** The Constant RESPONSE_TEXT_OK. */
	public final static String RESPONSE_TEXT_OK = "OK";

	/** The Constant RESPONSE_TEXT_DRIVER_OK. */
	public final static String RESPONSE_TEXT_DRIVER_OK = "EXITO";

	/** The Constant RESPONSE_CODE_DRIVER_OK. */
	public final static String RESPONSE_CODE_DRIVER_OK = "0";

	/** The Constant STRING_EMPTY. */
	public final static String STRING_EMPTY = "";

	/** The Constant TYPE_PARAM. */
	public final static String TYPE_PARAM = "TYPE";

	/** The Constant TXNSTATUS_PARAM. */
	public final static String TXNSTATUS_PARAM = "TXNSTATUS";

	/** The Constant TXNID_PARAM. */
	public final static String TXNID_PARAM = "TXNID";

	/** The Constant MESSAGE_PARAM. */
	public final static String MESSAGE_PARAM = "MESSAGE";

	/** The Constant REQUESTID_PARAM. */
	public final static String REQUESTID_PARAM = "REQUESTID";

	/** The Constant WSDL_TOKEN. */
	public final static String WSDL_TOKEN = "?wsdl";

	/** The Constant LOCALE_ES. */
	public final static String LOCALE_ES = "es";

	/** The Constant LOCALE_HN. */
	public final static String LOCALE_HN = "HN";

	/** The Constant DATE_FORMAT. */
	public final static String DATE_FORMAT = "yyyyMMddhhmmssSSS";

	/** The Constant CODIGO_ERROR. */
	public final static int CODIGO_ERROR = -7;

	/** The Constant DEFAULT_INT. */
	public final static int DEFAULT_INT = 0;

	/** The Constant CODIGO_ERROR_REVERSION. */
	public final static String CODIGO_ERROR_REVERSION = "-1";

	/** The Constant ERROR_NO_RESPUESTA. */
	public final static String ERROR_NO_RESPUESTA = "No Response Found";

	/** The Constant MERCHANT_RESPONSE_STATUS_ERROR. */
	public final static String MERCHANT_RESPONSE_STATUS_ERROR = "ERROR";

	/** The Constant MERCHANT_ADAPTER_CODE_OK. */
	public final static String MERCHANT_ADAPTER_CODE_OK = "0";

	/** The Constant MERCHANT_ADAPTER_CODE_ERROR. */
	public final static String MERCHANT_ADAPTER_CODE_ERROR = "-1";

	/** The Constant MERCHANT_ADAPTER_MESSAGE_OK. */
	public final static String MERCHANT_ADAPTER_MESSAGE_OK = "Success";

	/** The Constant MERCHANT_ADAPTER_MESSAGE_ERROR. */
	public final static String MERCHANT_ADAPTER_MESSAGE_ERROR = "Error on Merchant Service";

	/** The Constant MERCHANT_CORRELATION_ID. */
	public final static String MERCHANT_CORRELATION_ID = "CORRELATION_ID";

	/** The Constant MERCHANT_STATUS. */
	public final static String MERCHANT_STATUS = "STATUS";

	/** The Constant MERCHANT_CODE. */
	public final static String MERCHANT_CODE = "CODE";

	/** The Constant MERCHANT_CODETYPE. */
	public final static String MERCHANT_CODETYPE = "CODETYPE";

	/** The Constant MERCHANT_DESCRIPTION. */
	public final static String MERCHANT_DESCRIPTION = "DESCRIPTION";

	/** The Constant MERCHANT_TNXID. */
	public final static String MERCHANT_TNXID = "TNXID";

	/** The Constant MERCHANT_MESSAGE. */
	public final static String MERCHANT_MESSAGE = "MESSAGE";

	/** The Constant MERCHANT_TRANSACTION_STATUS. */
	public final static String MERCHANT_TRANSACTION_STATUS = "TRANSACTION_STATUS";

	/** The Constant MERCHANT_DEFAULT_STATUS. */
	public final static int MERCHANT_DEFAULT_STATUS = 2;

	/** The Constant MERCHANT_FAULT_TOKEN. */
	public final static String MERCHANT_FAULT_TOKEN = "MerchantPaymentFault";

	/** The Constant MERCHANT_FAULT_TOKEN_2. */
	public final static String MERCHANT_FAULT_TOKEN_2 = "MerchantWalletManagementFault";

	/** The Constant MERCHANT_RESPONSE_HEADER. */
	public final static String MERCHANT_RESPONSE_HEADER_START = "<v31:ResponseHeader>";

	/** The Constant MERCHANT_RESPONSE_HEADER_END. */
	public final static String MERCHANT_RESPONSE_HEADER_END = "</v31:ResponseHeader>";

	/** The Constant MERCHANT_START_TAG. */
	public final static String MERCHANT_START_TAG = "v31:";

	/** The Constant MERCHANT_OK_RESPONSE_HEADER_START. */
	public final static String MERCHANT_OK_RESPONSE_HEADER_START = "<sch:merchantPaymentResponse";

	/** The Constant MERCHANT_REQUEST_SCHEMA_URL. */
	public final static String MERCHANT_REQUEST_SCHEMA_URL = "xmlns:sch=\"http://xmlns.tigo.com/MFS/MerchantPaymentRequest/V1/schema\"";

	/** The Constant MERCHANT_HEADER_SCHEMA_URL. */
	public final static String MERCHANT_HEADER_SCHEMA_URL = "xmlns:v3=\"http://xmlns.tigo.com/ResponseHeader/V3\"";

	/** The Constant MERCHANT_PARAMETER_SCHEMA_URL. */
	public final static String MERCHANT_PARAMETER_SCHEMA_URL = "xmlns:v2=\"http://xmlns.tigo.com/ParameterType/V2\"";

	/** The Constant MERCHANT_V3_TAG. */
	public final static String MERCHANT_V3_TAG = "v3:";

	/** The Constant MERCHANT_V2_TAG. */
	public final static String MERCHANT_V2_TAG = "v2:";

	/** The Constant MERCHANT_OK_RESPONSE_HEADER_END. */
	public final static String MERCHANT_OK_RESPONSE_HEADER_END = "</sch:merchantPaymentResponse>";

	/** The Constant MERCHANT_OK_START_TAG. */
	public final static String MERCHANT_OK_START_TAG = "sch:";

	/** The Constant MERCHANT_TRANSACTION_STATUS_OK. */
	public final static String MERCHANT_TRANSACTION_STATUS_OK = "0";

	/** The Constant MERCHANT_TRANSACTION_STATUS_ERROR. */
	public final static String MERCHANT_TRANSACTION_STATUS_ERROR = "2";

	/** The Constant ERROR_GENERATE_JAXCONTEXT_CLASS. */
	public final static String ERROR_GENERATE_JAXCONTEXT_CLASS = "Error on Jax Context Class";

	/** The Constant CREATE_REQUEST_METHOD. */
	public final static String CREATE_REQUEST_METHOD = "crearRequestHttp Error";

	/** The Constant PARTITION_NAME. */
	public static final String PARTITION_NAME = "Mobiquity";

	/** The Constant MATCH_STATUS. */
	public static final String MATCH_STATUS_UPPER = "(TXNSTATUS)>(.+?)</TXNSTATUS";
	/** The Constant MATCH_STATUS_LOWER. */
	public static final String MATCH_STATUS_LOWER = "(txnstatus)>(.+?)</txnstatus";
	/** The Constant MATCH_MESSAGE. */
	public static final String MATCH_MESSAGE_UPPER = "(MESSAGE)>(.+?)</MESSAGE";
	/** The Constant MATCH_MESSAGE_LOWER. */
	public static final String MATCH_MESSAGE_LOWER = "(message)>(.+?)</message";
	/** The Constant MATCH_TYPE_UPPER. */
	public static final String MATCH_TYPE_UPPER = "(TYPE)>(.+?)</TYPE";
	/** The Constant MATCH_TYPE_LOWER. */
	public static final String MATCH_TYPE_LOWER = "(type)>(.+?)</type";
	/** The Constant MATCH_TXNID_UPPER. */
	public static final String MATCH_TXNID_UPPER = "(TXNID)>(.+?)</TXNID";
	/** The Constant MATCH_TXNID_LOWER. */
	public static final String MATCH_TXNID_LOWER = "(txnid)>(.+?)</txnid";
	/** The Constant MATCH_REQUESTID_UPPER. */
	public static final String MATCH_REQUESTID_UPPER = "(REQUESTID)>(.+?)</REQUESTID";
	/** The Constant MATCH_REQUESTID_LOWER. */
	public static final String MATCH_REQUESTID_LOWER = "(requestid)>(.+?)</requestid";

	/** The test endpoint. */
	private static String TEST_ENDPOINT = null;

	/**
	 * Instantiates a new mobiquity constants.
	 */
	public MobiquityConstants() {
	}

	/**
	 * Method responsible to gets the test endpoint.
	 *
	 * @return the datasource
	 */
	public static String getTEST_ENDPOINT() {
		return TEST_ENDPOINT;
	}

	/**
	 * Method responsible to Sets the test endpoint.
	 *
	 * @param testEndpopint the new test endpoint
	 */
	public static void setTEST_ENDPOINT(String testEndpopint) {
		TEST_ENDPOINT = testEndpopint;
	}
}
