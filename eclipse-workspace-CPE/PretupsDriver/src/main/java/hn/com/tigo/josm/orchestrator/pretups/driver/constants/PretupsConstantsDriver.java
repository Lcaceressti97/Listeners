package hn.com.tigo.josm.orchestrator.pretups.driver.constants;

/**
 * The Class PretupsConstantsDriver It contains all variables used in the
 * adapter.
 * 
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-09-2019 04:00:34 PM 2019
 */
public final class PretupsConstantsDriver {

	/** The Constant USER. */
	public static final String USER = "SelfServ";

	/** The Constant PASSWORD. */
	public static final String PASSWORD = "S5R2012";

	/** The Constant SERVER. */
	public static final String SERVER = "c";

	/** The Constant SERVERPORT. */
	public static final Integer SERVERPORT = 190;

	/** The Constant SOURCETYPE. */
	public static final String SOURCETYPE = "EXTGW";

	/** The Constant URL. */
	public static final String URL = "pretups/ChannelReceiver?SOURCE_TYPE=%s&LOGIN=%s&SERVICE_PORT=%s&REQUEST_GATEWAY_CODE=%s&PASSWORD=%s&REQUEST_GATEWAY_TYPE=%s";

	/** The Constant REQUESTGATEWAYCODE. */
	public static final String REQUESTGATEWAYCODE = "SelfServGW";

	/** The Constant REQUESTGATEWAYTYPE. */
	public static final String REQUESTGATEWAYTYPE = "EXTGW";

	/** The Constant REQUESTTIMEOUT. */
	public static final Integer REQUESTTIMEOUT = 15000;

	/** The Constant ERROR_DATABASE_DESCRIPTION. */
	public static final String ERROR_DATABASE_DESCRIPTION = "Error in Persistence";

	/** The Constant ERROR_DATABASE_DESCRIPTION. */
	public static final String ERROR_REQUEST_DESCRIPTION = "Error invalid request: ";

	/** The Constant ERROR_DATABASE_CODE. */
	public static final Integer ERROR_DATABASE_CODE = -1;

	/** The Constant ERROR_DATABASE_DESCRIPTION. */
	public static final String ERROR_NO_DATA = "Error no Data";

	/** The Constant ERROR_DATABASE_DESCRIPTION. */
	public static final String CODE_ERROR = "1";

	/** The Constant XML_APPLY_RECHARGE_HEADER. */
	public static final String XML_HEADER = "<?xml version=\"1.0\"?><!DOCTYPE COMMAND PUBLIC \"-//Ocam//DTD XML Command1.0//EN\"\"xml/command.dtd\">";

	/** The Constant XML_APPLY_RECHARGE_BODY. */
	public static final String XML_APPLY_RECHARGE_BODY = "<COMMAND><TYPE>%s</TYPE><DATE>%s</DATE><EXTNWCODE>%s</EXTNWCODE><MSISDN>%d</MSISDN><PIN>%s</PIN><LOGINID>%s</LOGINID><PASSWORD>%s</PASSWORD><EXTCODE>%s</EXTCODE><EXTREFNUM>%s</EXTREFNUM><MSISDN2>%d</MSISDN2><AMOUNT>%d</AMOUNT><SELECTOR>%s</SELECTOR><LANGUAGE1>%s</LANGUAGE1><LANGUAGE2>%s</LANGUAGE2></COMMAND>";

	/** Attribute that determine a Constant of XML_GET_BALANCE_PRETUPS_BODY. */
	public static final String XML_GET_BALANCE_PRETUPS_BODY = "<COMMAND><TYPE>%s</TYPE><DATE>%s</DATE><EXTNWCODE>%s</EXTNWCODE><MSISDN>%d</MSISDN><PIN>%s</PIN><LOGINID>%s</LOGINID><PASSWORD>%s</PASSWORD><EXTCODE>%s</EXTCODE><EXTREFNUM>%s</EXTREFNUM></COMMAND>";
	
	/** The Constant APPLY_RECHARGE_CONTENT_TYPE. */
	public static final String APPLY_RECHARGE_CONTENT_TYPE = "application/xml";

	/** The Constant APPLY_RECHARGE_CONTENT_METHOD. */
	public static final String APPLY_RECHARGE_METHOD = "POST";

	/** The Constant APPLY_RECHARGE_ACCEPT_HEADER. */
	public static final String APPLY_RECHARGE_ACCEPT_HEADER = "Accept";

	/** The Constant APPLY_RECHARGE_CONTENT_TYPE_HEADER. */
	public static final String APPLY_RECHARGE_CONTENT_TYPE_HEADER = "Content-Type";

	/** The Constant APPLY_RECHARGE_ENCODING. */
	public static final String APPLY_RECHARGE_ENCODING = "UTF8";

	/** The Constant APPLY_RECHARGE_MESSAGE_START_TAG. */
	public static final String APPLY_RECHARGE_MESSAGE_START_TAG = "<MESSAGE>";

	/** The Constant APPLY_RECHARGE_MESSAGE_END_TAG. */
	public static final String APPLY_RECHARGE_MESSAGE_END_TAG = "</MESSAGE>";

	/** The Constant APPLY_RECHARGE_ERROR_NO_TAG. */
	public static final String APPLY_RECHARGE_ERROR_NO_TAG = "No Message Tag on response.";

	/** The Constant APPLY_RECHARGE_ERROR. */
	public static final String APPLY_RECHARGE_ERROR = "Pretups ApplyRecharge Error: %s";

	/** The Constant SUCCESS_CODE. */
	public static final int SUCCESS_CODE = 0;

	/** The Constant APPLY_RECHARGE_ERROR_CODE. */
	public static final int APPLY_RECHARGE_ERROR_CODE = -7;

	/** The Constant ERROR_CODE_NO_TAG. */
	public static final int ERROR_CODE_NO_TAG = -1;

	/** The Constant ERROR_CODE_TNXSTATUS. */
	public static final int ERROR_CODE_TNXSTATUS = -2;

	/** The Constant ERROR_MESSAGE_TNXSTATUS. */
	public static final String ERROR_MESSAGE_TNXSTATUS = "TXNSTATUS: %s";

	/** The Constant TNXSTATUS_START_TAG. */
	public static final String TNXSTATUS_START_TAG = "<TXNSTATUS>";

	/** The Constant TNXSTATUS_END_TAG. */
	public static final String TNXSTATUS_END_TAG = "</TXNSTATUS>";
	
	/** Attribute that determine a Constant of PARAMETER_TNXSTATUS. */
	public static final String PARAMETER_TNXSTATUS = "TNXSTATUS";

	/** The Constant TNXSTATUS_SUCCESS. */
	public static final String TNXSTATUS_SUCCESS = "200";

	/** The Constant TNXSTATUS_ERROR. */
	public static final String TNXSTATUS_ERROR = "No TNXSTATUS Found";
	
	/** Attribute that determine a Constant of OPERATION_SUCCESSFULLY. */
	public static final String OPERATION_SUCCESSFULLY = "Operation successfully";
	
	/** Attribute that determine a Constant of DATE_START_TAG. */
	public static final String DATE_START_TAG = "<DATE>";
	
	/** Attribute that determine a Constant of DATE_END_TAG. */
	public static final String DATE_END_TAG = "</DATE>";
	
	/** Attribute that determine a Constant of PARAMETER_DATE. */
	public static final String PARAMETER_DATE = "DATE";
	
    /** Attribute that determine a Constant of EXTREFNUM_START_TAG. */
    public static final String EXTREFNUM_START_TAG = "<EXTREFNUM>";
	
	/** Attribute that determine a Constant of EXTREFNUM_END_TAG. */
	public static final String EXTREFNUM_END_TAG = "</EXTREFNUM>";
	
	/** Attribute that determine a Constant of PARAMETER_EXTREFNUM. */
	public static final String PARAMETER_EXTREFNUM = "EXTREFNUM";

	/** Attribute that determine a Constant of PRODUCTCODE_START_TAG. */
	public static final String PRODUCTCODE_START_TAG = "<PRODUCTCODE>";

	/** Attribute that determine a Constant of PRODUCTCODE_END_TAG. */
	public static final String PRODUCTCODE_END_TAG = "</PRODUCTCODE>";

	/** Attribute that determine a Constant of PARAMETER_PRODUCTCODE. */
	public static final String PARAMETER_PRODUCTCODE= "PRODUCTCODE";

	/** Attribute that determine a Constant of PRODUCTSHORTNAME_START_TAG. */
	public static final String PRODUCTSHORTNAME_START_TAG = "<PRODUCTSHORTNAME>";

	/** Attribute that determine a Constant of PRODUCTSHORTNAME_END_TAG. */
	public static final String PRODUCTSHORTNAME_END_TAG = "</PRODUCTSHORTNAME>";

	/** Attribute that determine a Constant of PARAMETER_PRODUCTSHORTNAME. */
	public static final String PARAMETER_PRODUCTSHORTNAME= "PRODUCTSHORTNAME";
	
	/** Attribute that determine a Constant of BALANCE_START_TAG. */
	public static final String BALANCE_START_TAG = "<BALANCE>";

	/** Attribute that determine a Constant of BALANCE_END_TAG. */
	public static final String BALANCE_END_TAG = "</BALANCE>";

	/** Attribute that determine a Constant of PARAMETER_BALANCE. */
	public static final String PARAMETER_BALANCE = "BALANCE";
	
	/** Attribute that determine a Constant of TYPE_START_TAG. */
	public static final String TYPE_START_TAG = "<TYPE>";

	/** Attribute that determine a Constant of TYPE_END_TAG. */
	public static final String TYPE_END_TAG = "</TYPE>";

	/** Attribute that determine a Constant of PARAMETER_TYPE. */
	public static final String PARAMETER_TYPE = "TYPE";
	/**
	 * Instantiates a new pretups constants driver.
	 */
	private PretupsConstantsDriver() {
	}
}
