package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants;

/**
 * ConstantsDriver This class contains the constants to be used in the driver´s
 * operations.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018
 */
public final class ConstantsDriver {

	/** The Constant ID. */
	public static final String ATTRIBUTE_DELEGATE = "1";

	/** The Constant MIME_TYPE. */
	public static final String ATTRIBUTE_MIME_TYPE = "text/xml";

	/** The Constant SUCCESS. */
	public static final String ATTRIBUTE_SUCCESS = "SUCCESS";

	/** The Constant ERROR. */
	public static final String ATTRIBUTE_ERROR = "ERROR";

	/** The Constant ATTRIBUTE_ERROR_LOG. */
	public static final String ATTRIBUTE_ERROR_LOG = " ERROR: ";

	/** The Constant ERROR. */
	public static final String ATTRIBUTE_FAILURE = "FAILURE";

	/** The Constant CODE_SUCCESS. */
	public static final int CODE_SUCCESS = 0;

	/** The Constant CODE_ERROR. */
	public static final int CODE_ERROR = 1;

	/** The Constant MSG_SUCCESS_DRIVER. */
	public static final String MSG_SUCCESS_DRIVER = "STATUSCODE";

	/** The Constant SEPARADOR_PARAM. */
	public static final String SEPARADOR_PARAM = "|";

	/** The Constant ATTRIBUTE_QUERY. */
	public static final String ATTRIBUTE_QUERY = "query";

	/** The Constant ATTRIBUTE_NORMAL. */
	public static final String ATTRIBUTE_NORMAL = "normal";

	/** The Constant SEPARADOR_NORMAL. */
	public static final String SEPARADOR_NORMAL = "/";

	/** The Constant SEPARADOR_PARAM_STRING. */
	public static final String SEPARADOR_PARAM_STRING = "?";

	/** The Constant SEPARADOR_PARAM_STRING2. */
	public static final String SEPARADOR_PARAM_STRING2 = "&";

	/** The Constant REPLACE_METHOD. */
	public static final String REPLACE_METHOD = "{{method}}";

	/** The Constant REPLACE_ACTION. */
	public static final String REPLACE_ACTION = "{{action}}";

	/** The Constant REPLACE_PARAMETERS. */
	public static final String REPLACE_PARAMETERS = "{{parameters}}";

	/** The Constant ATTRIBUTE_TRANSACTION. */
	public static final String ATTRIBUTE_TRANSACTION = "transaction";

	/** The Constant ATTRIBUTE_PARAM_STRING. */
	public static final String ATTRIBUTE_PARAM_STRING = "param_string";

	/** The Constant ATTRIBUTE_EJECUTANDO. */
	public static final String ATTRIBUTE_EJECUTANDO = "running ";

	/** The Constant ATTRIBUTE_FINALIZADO. */
	public static final String ATTRIBUTE_FINALIZADO = "ending  ";

	/** The Constant ATTRIBUTE_PARAM_MSG. */
	public static final String ATTRIBUTE_PARAM_MSG = " Task parameters: ";

	/** The Constant CODE_ERROR_TYPE. */
	public static final String CODE_ERROR_TYPE = "-100";

	/** The Constant MSG_ENDPOINT_NULL. */
	public static final String MSG_ENDPOINT_NULL = " EndPoint empty or null.";

	/** The Constant MSG_ERROR_EXECUTE_SERVICE. */
	public static final String MSG_ERROR_EXECUTE_SERVICE = " Error in service execution.";

	/** The Constant REQUEST_GET. */
	public static final String REQUEST_GET = "GET";

	/** The Constant REQUEST_POST. */
	public static final String REQUEST_POST = "POST";

	/** The Constant REQUEST_DELETE. */
	public static final String REQUEST_DELETE = "DELETE";

	/** The Constant ACCEPT. */
	public static final String ACCEPT = "Accept";

	/** The Constant APP_JSON. */
	public static final String APP_JSON = "application/json";

	/** The Constant MSG_ERROR_REST_1. */
	public static final String MSG_ERROR_REST_1 = "Failed to execute REST service ";

	/** The Constant MSG_ERROR_REST_2. */
	public static final String MSG_ERROR_REST_2 = ", no element was obtained (";

	/** The Constant MSG_ERROR_REST_3. */
	public static final String MSG_ERROR_REST_3 = ") response";

	/** The Constant MSG_ERROR_MORE. */
	public static final String MSG_ERROR_MORE = "MORE DETAILS: ";

	/** The Constant MSG_ERROR_MORE. */
	public static final String MSG_JSON_INVALID = "JSON INVALID , CHECK THE STATUS OF SERVICE REST OF ZEROBALANCE. ";

	/** The Constant RESPONSE_ERROR. */
	public static final String RESPONSE_ERROR = "responseError";

	/** The Constant RESPONSE_CODE. */
	public static final String RESPONSE_CODE = "responseCode";

	/** The Constant RESPONSE_STATUS. */
	public static final String RESPONSE_STATUS = "status";

	/** The Constant RESPONSE. */
	public static final String RESPONSE = "response";

	/** The Constant RESPONSE_MESSAGE. */
	public static final String RESPONSE_MESSAGE = "responseMessage";

	/** The Constant RESPONSE_OK. */
	public static final String RESPONSE_OK = "OK";

	/** The Constant RESPONSE_CODE_DESCRIPTION. */
	public static final String RESPONSE_CODE_DESCRIPTION = "code || description";

	/** The Constant RESPONSE_OK. */
	public static final String MATCHES = "[+-]?\\d*(\\.\\d+)?";

	// PARAM RESPONSE
	/** The Constant PARAM_CODE. */
	public static final String PARAM_CODE = "code";

	/** The Constant PARAM_DESCRIPTION. */
	public static final String PARAM_DESCRIPTION = "description";

	/** The Constant PARAM_GLOBALSCORING. */
	public static final String PARAM_GLOBALSCORING = "globalScoring";

	/** The Constant PARAM_FAMILYSCORING. */
	public static final String PARAM_FAMILYSCORING = "familyScoring";

	/** The Constant PARAM_FAMILYID. */
	public static final String PARAM_FAMILYID = "familyId";

	/** The Constant PARAM_FAMILYNAME. */
	public static final String PARAM_FAMILYNAME = "familyName";

	/** The Constant PARAM_FAMILYDESCRIPTION. */
	public static final String PARAM_FAMILYDESCRIPTION = "familyDescription";

	/** The Constant PARAM_FAMILYTYPE. */
	public static final String PARAM_FAMILYTYPE = "familyType";

	/** The Constant PARAM_FAMILYCATEGORY. */
	public static final String PARAM_FAMILYCATEGORY = "familyCategory";

	/** The Constant PARAM_SCORING. */
	public static final String PARAM_SCORING = "scoring";

	/** The Constant PARAM_GLOBALDEBT. */
	public static final String PARAM_GLOBALDEBT = "globalDebt";

	/** The Constant PARAM_FAMILYDEBT. */
	public static final String PARAM_FAMILYDEBT = "familyDebt";

	/** The Constant PARAM_ACCDEBT. */
	public static final String PARAM_ACCDEBT = "accDebt";

	/** The Constant PARAM_LOANS. */
	public static final String PARAM_LOANS = "loans";

	/** The Constant PARAM_IDLOAN. */
	public static final String PARAM_IDLOAN = "idLoan";

	/** The Constant PARAM_DUEAMOUNT. */
	public static final String PARAM_DUEAMOUNT = "dueAmount";

	/** The Constant PARAM_LOANDATE. */
	public static final String PARAM_LOANDATE = "loanDate";

	/** The Constant PARAM_PRODUCTID. */
	public static final String PARAM_PRODUCTID = "productId";

	/** The Constant PARAM_LOANAMOUNT. */
	public static final String PARAM_LOANAMOUNT = "loanAmount";

	/** The Constant PARAM_LOANCOMISSION. */
	public static final String PARAM_LOANCOMISSION = "loanComission";

	/** The Constant PARAM_IDOLDLOAN. */
	public static final String PARAM_IDOLDLOAN = "idOldLoan";

	/** The Constant PARAM_IDOLDLOAN. */
	public static final String PARAM_SCORINGTYPE = "scoringType";

	/** The Constant PARAM_RECOVERYID. */
	public static final String PARAM_RECOVERYID = "recoveryId";

	/** The Constant PARAM_RECOVERYDATE. */
	public static final String PARAM_RECOVERYDATE = "recoveryDate";

	/** The Constant PARAM_RECOVERYTYPE. */
	public static final String PARAM_RECOVERYTYPE = "recoveryType";

	/** The Constant PARAM_RECOVERYAMOUNT. */
	public static final String PARAM_RECOVERYAMOUNT = "recoveryAmount";

	/** The Constant PARAM_RECOVERIES. */
	public static final String PARAM_RECOVERIES = "recoveries";

	/** The Constant PARAM_RECOVERIES. */
	public static final String PARAM_LOANID = "loanId";

	/** The Constant PARAM_LOANCANCELLED. */
	public static final String PARAM_LOANCANCELLED = "loanCancelled";

	/** The Constant PARAM_LOANCANCELLED. */
	public static final String PARAM_LOANSCANCELLED = "loansCancelled";

	/** The Constant PARAM_LOANCANCELLEDRECOVERY. */
	public static final String PARAM_LOANCANCELLEDRECOVERY = "loanRecoveryCancelled";

	/** The Constant PARAM_ISDEFAULT. */
	public static final String PARAM_ISDEFAULT = "isDefault";

	/** The Constant PARAM_DEBTAGE. */
	public static final String PARAM_DEBTAGE = "debtAge";

	/** The Constant PARAM_DEBTDATE. */
	public static final String PARAM_DEBTDATE = "debtDate";

	/** The Constant PARAM_DEBTAMOUNT. */
	public static final String PARAM_DEBTAMOUNT = "debtAmount";

	/** The Constant PARAM_NUMBERODLOANCANCELLED. */
	public static final String PARAM_NUMBERODLOANCANCELLED = "numberOfLoansCancelled";

	/** The Constant PARAM_NUMBERODLOANCANCELLED. */
	// public static final String PARAM_NUMBERODLOANUPDATE = "numberOfLoansUpdated";

	/** The Constant PARAM_FAMILIES. */
	public static final String PARAM_FAMILIES = "families";

	/** The Constant PARAM_CHECKDEFAULTS. */
	public static final String PARAM_CHECKDEFAULTS = "checkDefaults";

	////////////// REQUEST PARAM
	/** The Constant REQUEST_PARAM_MSISDN. */
	public static final String REQUEST_PARAM_MSISDN = "msisdn=";

	/** The Constant REQUEST_PARAM_AMOUNT. */
	public static final String REQUEST_PARAM_AMOUNT = "amount=";

	/** The Constant REQUEST_PARAM_COMISSION. */
	public static final String REQUEST_PARAM_COMISSION = "comission=";

	/** The Constant REQUEST_PARAM_TOTALDEBT. */
	public static final String REQUEST_PARAM_TOTALDEBT = "totalDebt=";

	/** The Constant REQUEST_PARAM_STATUS. */
	public static final String REQUEST_PARAM_STATUS = "status=0";

	/** The Constant REQUEST_PARAM_TOTALDUE. */
	public static final String REQUEST_PARAM_TOTALDUE = "totalDue=";

	/** The Constant REQUEST_PARAM_PRODUCTID. */
	public static final String REQUEST_PARAM_PRODUCTID = "productId=";

	/** The Constant REQUEST_PARAM_FAMILYID. */
	public static final String REQUEST_PARAM_FAMILYID = "familyId=";

	/** The Constant REQUEST_PARAM_TRANSACTIONID. */
	public static final String REQUEST_PARAM_TRANSACTIONID = "transactionId=";
	////////////////////////////////////////////////////////
	/////// HASTA AQUI

	/** The Constant REQUEST_PARAM_SCORINGTYPE. */
	public static final String REQUEST_PARAM_SCORINGTYPE = "scoringType=";

	/** The Constant REQUEST_PARAM_LOANID. */
	public static final String REQUEST_PARAM_LOANID = "loanId=";

	/** The Constant REQUEST_PARAM_CHARGETYPE. */
	public static final String REQUEST_PARAM_CHARGETYPE = "chargeType=";

	/** The Constant REQUEST_PARAM_CHARGEAMOUNT. */
	public static final String REQUEST_PARAM_CHARGEAMOUNT = "chargeAmount=";

	// NAME
	/** The Constant NAME_GLOBAL. */
	public static final String NAME_GLOBAL = "GLOBAL";

	/** The Constant NAME_FAMILY. */
	public static final String NAME_FAMILY = "FAMILIA_";

	/** The Constant NAME_IDPRESTAMO. */
	public static final String NAME_IDPRESTAMO = "ID_PRESTAMO";

	/** The Constant NAME_IDRECOVERY. */
	public static final String NAME_IDRECOVERY = "ID_RECOVERY";

	/** The Constant NAME_DEBT_AGE. */
	public static final String NAME_DEBT_AGE = "DEBT_AGE";

	/** The Constant NAME_DEBT_DATE. */
	public static final String NAME_DEBT_DATE = "DEBT_DATE";

	/** The Constant NAME_DEBT_AMOUNT. */
	public static final String NAME_DEBT_AMOUNT = "DEBT_AMOUNT";

	/** The Constant NAME_CANCELADOS. */
	public static final String NAME_CANCELADOS = "CANCELADOS";

	/** The Constant NAME_FAMILYID. */
	public static final String NAME_FAMILYID = "FAMILY_ID";

	/** The Constant NAME_FAMILYNAME. */
	public static final String NAME_FAMILYNAME = "FAMILY_NAME";

	/** The Constant NAME_FAMILYDESCRIPTION. */
	public static final String NAME_FAMILYDESCRIPTION = "FAMILY_DESCRIPTION";

	/** The Constant NAME_TYPE. */
	public static final String NAME_FAMILYTYPE = "FAMILY_TYPE";

	/** The Constant NAME_CATEGORY. */
	public static final String NAME_FAMILYCATEGORY = "FAMILY_CATEGORY";

	/** The Constant NAME_IDLOAN. */
	public static final String NAME_IDLOAN = "ID_LOAN";

	/** The Constant NAME_DATE_RECOVERY. */
	public static final String NAME_DATE_RECOVERY = "DATE_RECOVERY";

	/** The Constant NAME_TYPERECOVERY. */
	public static final String NAME_TYPERECOVERY = "TYPE_RECOVERY";

	/** The Constant NAME_AMOUNTRECOVERY. */
	public static final String NAME_AMOUNTRECOVERY = "AMOUNT_RECOVERY";

	/** The Constant NAME_TOTALCREDITLIMIT. */
	public static final String NAME_TOTALCREDITLIMIT = "TOTAL_CREDIT_LIMIT";

	/** The Constant NAME_TOTALDEBT. */
	public static final String NAME_TOTALDEBT = "TOTAL_DEBT";

	/** The Constant NAME_TOTALCREDITAVAILABLE. */
	public static final String NAME_TOTALCREDITAVAILABLE = "TOTAL_CREDIT_AVAILABLE";

	/** The Constant NAME_DEBTAGE. */
	public static final String NAME_DEBTAGE = "DEBT_AGE";

	/** The Constant NAME_MAXPAYMENTDATE. */
	public static final String NAME_MAXPAYMENTDATE = "MAX_PAYMENT_DATE";

	/** The Constant NAME_PRODUCTS. */
	public static final String NAME_PRODUCTS = "PRODUCTS";

	// TYPE
	/** The Constant TYPE_CHECKDEFAULT. */
	public static final String TYPE_CHECKDEFAULT = "CheckDefault";

	/** The Constant TYPE_GETACTIVELOANBYCLIENT. */
	public static final String TYPE_GETACTIVELOANBYCLIENT = "GetActiveLoansbyClient";

	/** The Constant TYPE_GETACTIVELOANDETAILSBYCLIENT. */
	public static final String TYPE_GETACTIVELOANDETAILSBYCLIENT = "GetActiveLoansDetailsbyClient";

	/** The Constant TYPE_GETPAIDLOANBYCLIENT. */
	public static final String TYPE_GETPAIDLOANBYCLIENT = "GetPaidLoansbyClient";

	/** The Constant TYPE_GETPAIDLOANDETAILSBYCLIENT. */
	public static final String TYPE_GETPAIDLOANDETAILSBYCLIENT = "GetPaidLoansDetailsbyClient";

	/** The Constant TYPE_GETSCORING. */
	public static final String TYPE_GETSCORING = "GetScoring";

	/** The Constant TYPE_GETTOTALDEBT. */
	public static final String TYPE_GETTOTALDEBT = "GetTotalDebt";

	/** The Constant TYPE_REGISTERDEFAULTSCORING. */
	public static final String TYPE_REGISTERDEFAULTSCORING = "RegisterDefaultScoring";

	/** The Constant TYPE_REGISTERLOAN. */
	public static final String TYPE_REGISTERLOAN = "RegisterLoan";

	/** The Constant TYPE_CANCELLOAN. */
	public static final String TYPE_CANCELLOAN = "CancelLoan";

	/** The Constant TYPE_REGISTERLOANRECOBERY. */
	public static final String TYPE_REGISTERLOANRECOVERY = "RegisterLoanRecovery";

	/** The Constant TYPE_CANCELLOANRECOVERY. */
	public static final String TYPE_CANCELLOANRECOVERY = "CancelLoanRecovery";

	/** The Constant TYPE_GETFAMILIES. */
	public static final String TYPE_GETFAMILIES = "GetFamilies";

	/** The Constant TYPE_RECYCLESUBSCRIBER. */
	public static final String TYPE_RECYCLESUBSCRIBER = "RecycleSubscriber";

	/** The Constant TYPE_CHANGE_NUMBER. */
	public static final String TYPE_CHANGE_NUMBER = "ChangeNumber";
	
	/** Attribute that determine a Constant of STATIC_URL. */
	public static final String STATIC_URL = "https://api.tigo.com.hn/ZBPGateway/zbpgw/api/v1/";

	/**
	 * Instantiates a new constants driver.
	 */
	private ConstantsDriver() {
	}
	
}
