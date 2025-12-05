package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

/**
 * The class MobiquityAdapterConstants contains the constants for MobiquityAdapter project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com />
 * @version 1.0.0
 * @since 15-jan-2016
 */
public final class MobiquityAdapterConstants {
	/** The Constant ATTRIBUTE_TYPE_CASHIN. */
	public static final String ATTRIBUTE_TYPE_CASHIN = "RCIONREQ";
	/** The Constant ATTRIBUTE_TYPE_CUSREG. */
	public static final String ATTRIBUTE_TYPE_CUSREG = "RSUBREG";
	/** The Constant ATRIBUTE_REGTYPEID. */
	public static final String ATRIBUTE_REGTYPEID = "NO_KYC";
	/** The Constant ATTRIBUTE_MSISDN. */
	public static final String ATTRIBUTE_MSISDN = "MSISDN";
	/** The Constant ATTRIBUTE_MSISDN2. */
	public static final String ATTRIBUTE_MSISDN2 = "MSISDN2";
	/** The Constant ATTRIBUTE_MSISDN3. */
	public static final String ATTRIBUTE_MSISDN3 = "MSISDN3";
	/** The Constant ATTRIBUTE_REQUESTORID. */
	public static final String ATTRIBUTE_REQUESTORID = "REQUESTORID";
	/** The Constant ATTRIBUTE_AMOUNT. */
	public static final String ATTRIBUTE_AMOUNT = "AMOUNT";
	/** The Constant ATTRIBUTE_PIN. */
	public static final String ATTRIBUTE_PIN = "PIN";
	/** The Constant ATTRIBUTE_PARAM. */
	public static final String ATTRIBUTE_PARAM = "PARAM";
	/** The Constant ATTRIBUTE_FNAME. */
	public static final String ATTRIBUTE_FNAME = "FNAME";
	/** The Constant ATTRIBUTE_LNAME. */
	public static final String ATTRIBUTE_LNAME = "LNAME";
	/** The Constant ATTRIBUTE_IDNUMBER. */
	public static final String ATTRIBUTE_IDNUMBER = "IDNUMBER";
	/** The Constant ATTRIBUTE_REGTYPEID. */
	public static final String ATTRIBUTE_REGTYPEID = "REGTYPEID";
	/** The Constant ATTRIBUTE_GENDER. */
	public static final String ATTRIBUTE_GENDER = "GENDER";
	/** The Constant ATTRIBUTE_DOB. */
	public static final String ATTRIBUTE_DOB = "DOB";
	/** Attribute that determine the Constant REQUEST_CONFIG. */
	public static final String REQUEST_CONFIG = "hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapter";

	/** The Constant MAX_THROUGHPUT_POSITION. */
	public static final int MAX_THROUGHPUT_POSITION = 5;

	/** The Constant ENDPOINT_MERCHANT_POSITION. */
	public static final int ENDPOINT_MERCHANT_POSITION = 7;

	/** The Constant ENDPOINT_MOBIQUITY_POSITION. */
	public static final int ENDPOINT_MOBIQUITY_POSITION = 1;

	/** The Constant CONNECT_TIMEPUT_POSITION. */
	public static final int CONNECT_TIMEPUT_POSITION = 3;

	/** The Constant REQUEST_TIMEOUT_POSITION. */
	public static final int REQUEST_TIMEOUT_POSITION = 2;

	public static final String CONFIGURATION_SEPARATOR = ",";

	/** The Constant TYPE_PARAM. */
	public static final String TYPE_PARAM = "TYPE";

	/** The Constant MSISDN_PARAM. */
	public static final String MSISDN_PARAM = "MSISDN";

	/** The Constant TXNID_PARAM. */
	public static final String TXNID_PARAM = "TXNID";

	/** The Constant REQUESTID_PARAM. */
	public static final String REQUESTID_PARAM = "REQUESTID";

	/** The Constant PIN_PARAM. */
	public static final String PIN_PARAM = "PIN";

	/** The Constant LANGUAGE_PARAM. */
	public static final String LANGUAGE_PARAM = "LANGUAGE1";

	/** The Constant FIND_END_POINT_TIGOAPI. */
	public static final String FIND_CONFIG_MOBIQUITY = "SELECT VALUE FROM TIGO_MONEY.TIGO_MONEY_PARAMETERS WHERE NAME = ?";

	/** The Constant CONFIG_MOBIQUITY. */
	public static final String CONFIG_MOBIQUITY = "CONFIG_MOBIQUITY";

	/** The Constant VALUE. */
	public static final String VALUE = "VALUE";

	/** The Size Amount. */
	public static final int SIZE_AMOUNT =2;

	/** The Constant GENDER_FEMALE. */
	public static final String GENDER_FEMALE = "Female";

	/** The Constant GENDER_MALE. */
	public static final String GENDER_MALE = "Male";

	/** The Constant DATA_SOURCE. */
	private static String DATA_SOURCE = "jdbc/tigomoney";

	/** The empty string. */
	public static final String EMPTY_STRING = "";

	/** The Constant LANGUAGE_MERCHANT. */
	public static final String LANGUAGE_MERCHANT = "2";

	/** The Constant COUNTRY_MERCHANT. */
	public static final String COUNTRY_MERCHANT = "HND";

	/** The Constant MERCHANT_COUNTRY_PARAM. */
	public static final String MERCHANT_COUNTRY_PARAM = "COUNTRY";

	/** The Constant MERCHANT_MSISDN_PARAM. */
	public static final String MERCHANT_MSISDN_PARAM = "MERCHANT";

	/** The Constant MERCHANT_PIN_PARAM. */
	public static final String MERCHANT_PIN_PARAM = "MERCHANT_PIN";

	/** The Constant MERCHANT_SUBSCRIBER_PARAM. */
	public static final String MERCHANT_SUBSCRIBER_PARAM = "SUBSCRIBER";

	/** The Constant MERCHANT_AMOUNT_PARAM. */
	public static final String MERCHANT_AMOUNT_PARAM = "AMOUNT";

	/** The Constant MERCHANT_BUSINESS_ID_PARAM. */
	public static final String MERCHANT_BUSINESS_ID_PARAM = "BUSINESS_ID";

	/** The Constant MERCHANT_TERMINAL_ID_PARAM. */
	public static final String MERCHANT_TERMINAL_ID_PARAM = "TERMINAL_ID";

	/** The Constant MERCHANT_EXTERNAL_ID_PARAM. */
	public static final String MERCHANT_EXTERNAL_ID_PARAM = "EXTERNAL_ID";

	/** The Constant MERCHANT_LANGUAGE_PARAM. */
	public static final String MERCHANT_LANGUAGE_PARAM = "LANGUAGE";

	/** The Constant MERCHANT_PRODUCT_ID_PARAM. */
	public static final String MERCHANT_PRODUCT_ID_PARAM = "PRODUCT_ID";

	/** The Constant MERCHANT_INSERT_TRANSACTION. */
	public static final String MERCHANT_INSERT_TRANSACTION = "insert into payment_transactions (id, merchant_id, subscriber_id, product_id, business_id, terminal_id, external_id, correlation_id, transaction_id, amount, response_type, response_code, response_status, response_message, response_description, status) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	/** The Constant MERCHANT_INSERT_TRANSACTION_ERROR. */
	public static final String MERCHANT_INSERT_TRANSACTION_ERROR = "insert into payment_transactions (id, merchant_id, subscriber_id, product_id, business_id, terminal_id, external_id, correlation_id, amount, response_type, response_code, response_status, response_description, status) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	/**
	 * Instantiates a new mobiquity adapter constants.
	 */
	private MobiquityAdapterConstants(){
	}

	/**
	 * Method responsible to gets the datasource.
	 *
	 * @return the datasource
	 */
	public static String getDATASOURCE() {
		return DATA_SOURCE;
	}

	/**
	 * Method responsible to Sets the datasource.
	 *
	 * @param dataSource the new datasource
	 */
	public static void setDATASOURCE(String dataSource) {
		DATA_SOURCE = dataSource;
	}
}
