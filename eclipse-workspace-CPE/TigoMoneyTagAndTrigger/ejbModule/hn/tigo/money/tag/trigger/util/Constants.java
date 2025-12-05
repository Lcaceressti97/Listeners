package hn.tigo.money.tag.trigger.util;

@SuppressWarnings("unused")
public class Constants {

    /**
     * EMPTY constant of type String.
     */
    public static final String EMPTY = "";

    /**
     * ZERO constant of type int.
     */
    public static final int ZERO = 0;
    public static final String ZERO_STRING = "0";

    public static final String ERROR = "ERROR";

    public static final String OK = "OK";

    public static final String INFO = "INFO";
    
    public static final String EXISTS = "EXIST";
    
    public static final String NOTEXISTS = "NOTEXIST";
    
   // public static final String NUMBER = "^[0-9][\\.\\d]*(,\\d+)?$";

    /**
     * NUMERIC constant of type string.
     */
   // public static final String NUMERIC = "^[0-9]+$";

    /**
     * DECIMAL constant of type string.
     */
   //public static final String DECIMAL = "^\\-{0,1}\\d+\\.{0,1}[0-9]+$";

    /**
     * ALFANUMERIC constant of type string.
     */
   // public static final String ALFANUMERIC = "^[a-zA-Z0-9\\_]+$";

    /**
     * ALFANUMERIC constant of type string.
     */
    public static final String ALFANUMERIC_EXTENDED = "^[a-zñA-ZÑ0-9\\_\\/\\-\\s\\=\\>\\<\\!\\¡\\:\\.\\,\\;\\*\\¿\\?\\#\\+]+$";

    /**
     * ALFANUMERIC ALL constant of type string.
     */
    public static final String ALFANUMERIC_ALL = "(.*)";

    /**
     * Attribute that determine a Constant of BOOLEAN.
     */
    public static final String BOOLEAN = "(true)|(false)";

    /**
     * Codes and messages of response
     */
    /**
     * Attribute that determine OK Code for service
     */
    public static final String CODE_OK = "0";

    /**
     * Attribute that determine OK Message for service
     */
    public static final String MESSAGE_OK = "Service has been completed";

    /**
     * Attribute that determine ERROR Code for service
     */
    public static final String CODE_ERROR = "1";

    /**
     * Attribute that determine ERROR Message for service
     */
    public static final String MESSAGE_ERROR = "ERROR: Service has not been completed";

    /**
     * Attribute that determine ERROR code for service parameters
     */
    public static final int CODE_ERROR_PARAMETERS = 2;

    /**
     * Attribute that determine the constant missing parameter message.
     */
   // public static final String MESSAGE_MISSING_PARAM = "Missing parameter: %s";

    /**
     * Attribute that determine the constant invalid parameter message.
     */
   // public static final String MESSAGE_INVALID_PARAM = "Parameter %s value is invalid";

    /**
     * Attribute that determine the CODE for TigoMoneyActive no valid *
     */
    public static final int CODE_ERROR_TIGOMONEY_ACTIVE = 3;

    public static final String MESSAGE_ERROR_TIGOMONEY_ACTIVE = "ERROR: Tag and Trigger Service is not actived";

    /**
     * Attribute that determine the CODE for Configuration no active *
     */
    public static final int CODE_ERROR_CONFIGURATION_NO_ACTIVE = 4;

    /**
     * Attribute that determine the MESSAGE for Configuration does not exists
     */
    public static final String MESSAGE_CONFIGURATION_NOT_EXISTS = "ERROR: Configuration does not exists";

    public static final int CODE_ERROR_ASSOCIATED_RULES = 5;

    public static final String MESSAGE_ERROR_ASSOCIATED_RULES = "Rules have not been completed.";

    /**
     * Attribute that determine the MESSAGE for Configuration no active *
     */
    public static final String MESSAGE_CONFIGURATION_NO_ACTIVE = "ERROR: The Configuration is not active";

    /**
     * Attribute that determine the MESSAGE for TigoMoneyActive no valid
     */
    public static final String MESSAGE_INVALID_TIGOMONEY_ACTIVE = "ERROR: Parameter TIGOMONEY_ACTIVE does not exists";

    /**
     * Attribute that determine the CODE for SubscriberNotFound no valid
     */
    public static final int CODE_ERROR_SUBSCRIBER_NOT_FOUND = 6;

    public static final String MESSAGE_INVALID_SUBSCRIBER_NOT_FOUND = "ERROR: Parameter SUBSCRIBER_NOT_FOUND does not exists";

    public static final int CODE_ERROR_GENDER = 7;

    public static final String MESSAGE_INVALID_GENDER = "ERROR: Parameter GENDER does not exists";

    public static final String MESSAGE_INVALID_MSISDN2 = "ERROR: Parameter MSISDN2 does not exists";

    public static final String MESSAGE_INVALID_MOBIQUITY_CASHIN = "ERROR: Parameter URL_MOBIQUITY_CASHIN does not exists";

    public static final String MESSAGE_INVALID_MOBIQUITY_CUSREG = "ERROR: Parameter URL_MOBIQUITY_CUSREG does not exists";

    public static final String MESSAGE_INVALID_MOBIQUITY_TIGOAPI = "ERROR: Parameter URL_MOBIQUITY_TIGOAPI does not exists";

    public static final String MESSAGE_INVALID_AS400 = "ERROR: Parameter URL_AS400 does not exists";

    public static final String MESSAGE_INVALID_KANNEL = "ERROR: Parameter URL_KANNEL does not exists";

    public static final String MESSAGE_INVALID_URL_ON_THE_FLY = "ERROR: Parameter URL_ON_THE_FLY does not exists";

    public static final String MESSAGE_INVALID_URL_RULE_TRIGGER = "ERROR: Parameter URL_RULE_TRIGGER does not exists";

    public static final int CODE_ERROR_CASH_IN_RESULT = 8;

    public static final String MESSAGE_INVALID_CASH_IN_RESULT = "ERROR: Parameter CASHIN_RESULT does not exists";

    public static final int CODE_ERROR_CHECK_ERROR = 9;

    public static final String MESSAGE_INVALID_CHECK_ERROR = "ERROR: Parameter CHECK_ERROR does not exists";

    public static final int CODE_ERROR_MOBIQUITY_ERROR = 10;

    public static final String MESSAGE_INVALID_MOBIQUITY_ERROR = "ERROR: MobiquityError does not exists or active";

    public static final int CODE_SUBSCRIBER_EXISTS = 11;

    public static final String MESSAGE_SUBSCRIBER_EXISTS = "ERROR: The Subscriber already exists in TigoMoney";

    public static final int CODE_SUBSCRIBER_NO_INFORMATION = 12;

    public static final String MESSAGE_SUBSCRIBER_NO_INFORMATION = "ERROR: No information to register subscriber";

    public static final int CODE_EVENTNAME_IS_EMPTY_NULL = 13;

    public static final String MESSAGE_EVENTNAME_IS_EMPTY_NULL = "ERROR: EventName is null or empty";

    public static final int CODE_EVENTNAME_NOT_RELATED = 14;

    public static final String MESSAGE_EVENTNAME_NOT_RELATED = "ERROR: Configuration does not have a related Event";

    public static final String MESSAGE_GENERAL_ERROR = "ERROR: TagAndTrigger Service deactivated";

    public static final String MESSAGE_CONFIGURATION_ERROR = "ERROR: Configuration deactivated";

    public static final int CODE_ERROR_SEND_PROMOTION = 15;

    public static final String MESSAGE_ERROR_SEND_PROMOTION = "ERROR: Subscriber has on the Fly value";

    public static final int CODE_ERROR_ON_THE_FLY = 1;
    public static final String MESSAGE_INVALID_ON_THE_FLY = "Subscriber has on the Fly value";

    public static final int CODE_ERROR_ON_THE_FLY_EXISTS = 16;

    public static final String MESSAGE_THE_FLY_EXISTS = "ERROR: Value on the fly does not exists or active";

    /**
     * Attribute that determine the CODE for SEND_CASH no valid
     */
    public static final int CODE_ERROR_SEND_CASH_NOT_FOUND = 17;
    public static final String MESSAGE_INVALID_SENDCASH = "ERROR: Value SEND_CASH does not active";

    /**
     * Attribute that determine the length for subscriber
     */
    public static final int LENGTH_SUBSCRIBER = 8;

    public static final String MESSAGE_GENERIC_ERROR_FACADE = "ERROR: No se obtuvo respuesta del servicio";

    public static final int CODE_ERROR_CONEXION_SERVICE = 99;

    /**
     * --------------------------------------------------------------------
     */
    /**
     * Parameters of request
     */
    public static final String PARAM_TRANSACTIONID = "TRANSACTIONID";

    public static final String PARAM_CHANNELID = "CHANNELID";

    public static final String PARAM_SUBSCRIBERID = "SUBSCRIBERID";

    public static final String PARAM_PRODUCTID = "PRODUCTID";
    
    public static final String PARAM_AMOUNT = "AMOUNT";

    public static final String QUERY_PATH = "/main/resources/hn/tigo/money/tag/trigger/queries/";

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
     * The Constant SERVICES_PROPERTIES
     */
    public static final String SERVICES_PROPERTIES = "services.properties";
    public static final String SERVICE_CASH_IN = "MobiquityCashInTaskService";
    public static final String SERVICE_CUS_REG = "MobiquityCusRegTaskService";
    public static final String SERVICE_TIGO_API = "TigoApiQueryTaskService";
    public static final String SERVICE_AS400 = "GetClientInfoTaskService";
    public static final String SERVICE_KANNEL = "KannelSendSMSTaskService";
    public static final String SERVICE_ON_THE_FLY = "TagAndTriggerOnTheFlyTaskService";
    public static final String SERVICE_RULES_TRIGGER = "RulesTriggerExecuterTaskService";

    /**
     * The Constant PERSISTENCE_UNIT
     */
    public static final String PERSISTENCE_UNIT = "TigoMoney";

    /**
     * The Constant PREFIX_504
     */
    public static final String PREFIX_504 = "504";

    public static final String REGEX_DEFAULT = "[A-Za-z0-9_áéíóúÑñ\\s]+";

    /**
     * Property values -----------------------------
     */
    public static final String KANNEL = "url_kannel";
    public static final String TIGOAPI = "url_tigoApi";
    public static final String MOBIQUITY_CASH_IN = "url_mobiquity_CashIn";
    public static final String MOBIQUITY_CUS_REG = "url_mobiquity_CusReg";
    public static final String AS400 = "url_as400";
    public static final String ON_THE_FLY = "url_on_the_fly";
    public static final String RULE_TRIGGER_EXECUTER = "url_rule_trigger_executer";
    /**
     * ---------------------------------------------
     */

    /**
     * Constants for Active States
     */
    public static final String TIGOMONEY_ACTIVE = "1";

    public static final String CONFIGURATION_PRODUCT_ACTIVE = "1";

    public static final String VALIDATE_SUBSCRIBER_ACTIVE = "1";

    public static final String ADD_REGISTER = "1";
    
    public static final String EVENT_LOG = "1";

    public static final String NOTIFICATION_SUCESS = "1";

    public static final String GENERAL_ERROR = "1";

    public static final String CONFIGURATION_ERROR = "1";

    public static final String DELETE_SPACE_FNAME_CUSREG = "1";

    public static final String DELETE_SPACE_LNAME_CUSREG = "1";

    public static final String CHANGE_FORMAT_DOB = "1";

    public static final String ON_THE_FLY_ACTIVE = "1";

    public static final String ON_THE_FLY_INACTIVE = "0";

    public static final String SEND_CASH = "1";

    public static final String SEND_SMS = "1";
    public static final String EXECUTE_RULES = "1";

    public static final String NOT_SEND_CASH = "0";
    public static final String NOT_ADD_REGISTER = "0";
    public static final String NOT_VALIDATE_SUBSCRIBER = "0";
    public static final String NOT_VALIDATE_ON_THE_FLY = "0";
    
    public static final String NOT_EXECUTE_RULES = "0";

    /**
     * Columns of Configuration ----------------------------
     */
    public static final int COLUMN_CONFIGURATION_ID = 0;
    public static final int COLUMN_CONFIGURATION_NAME = 1;
    public static final int COLUMN_ACTIVE = 2;
    public static final int COLUMN_PREVIOUS_MESSAGE = 3;
    public static final int COLUMN_FINAL_MESSAGE = 4;
    public static final int COLUMN_AMOUNT = 5;
    public static final int COLUMN_MSISDN_PDV = 6;
    public static final int COLUMN_MSISDN_SENDER = 7;
    public static final int COLUMN_PIN = 8;
    public static final int COLUMN_EXPIRATION_DAYS = 9;
    public static final int COLUMN_CONFIGURATION_TYPE = 10;
    public static final int COLUMN_PRODUCT_ID = 11;
    public static final int COLUMN_ERROR_MESSAGE = 12;
    /**
     * -----------------------------------------------------
     */

    /**
     * Columns of Rules-------------------------------------
     */
    public static final int COLUMN_RULE_ID = 0;
    public static final int COLUMN_DESCRIPTION = 1;
    public static final int COLUMN_TYPE = 2;
    public static final int COLUMN_RULE_ACTIVE = 3;
    public static final int COLUMN_VALIDATION_QUERY = 4;
    public static final int COLUMN_QUERY_RESULT = 5;
    public static final int COLUMN_DATASOURCE = 6;
    /**
     * -----------------------------------------------------
     */

    /**
     * Columns of Event -------------------------------------
     */
    public static final int COLUMN_EVENT_ID = 0;
    public static final int COLUMN_EVENT_NAME = 1;
    public static final int COLUMN_EVENT_DESCRIPTION = 2;
    public static final int COLUMN_VALIDATE_SUBSCRIBER = 3;
    public static final int COLUMN_ADD_REGISTER = 4;
    public static final int COLUMN_VALIDATE_ON_FLY = 5;
    public static final int COLUMN_VALIDATE_SEND_CASH = 6;
    public static final int COLUMN_VALIDATE_SEND_SMS = 7;
    public static final int COLUMN_EVENT_LOG = 8;
    public static final int COLUMN_EVENT_RULES = 9;
    /**
     * ------------------------------------------------------
     */

    /**
     * Columns of Mobiquity Error-----------------------------
     */
    public static final int COLUMN_MOBIQUITY_ERROR_ID = 0;
    public static final int COLUMN_MOBIQUITY_ERROR_DESCRIPTION = 1;
    public static final int COLUMN_MOBIQUITY_ERROR_ACTIVE = 2;
    public static final int COLUMN_MOBIQUITY_ERROR_GENERAL_ERROR = 3;
    public static final int COLUMN_MOBIQUITY_ERROR_CONFIGURATION_ERROR = 4;
    public static final int COLUMN_MOBIQUITY_ERROR_SEND_ERROR = 5;
    /**
     * --------------------------------------------------------
     */

    /**
     * Values for KannelAdapter consume
     */
    public static final String TO = "TO";
    public static final String FROM = "FROM";
    public static final String FROM_VALUE = "TIGO";
    public static final String MESSAGE = "MESSAGE";
    /**
     * -------------------------------------------------------
     */

    /**
     * Values for AS400 Service
     */
    public static final String SUBSCRIBERID = "subscriberId";
    public static final String BIRTHDATE = "BIRTHDATE";
    public static final String FIRSTNAME = "FIRSTNAME";
    public static final String LASTNAME = "LASTNAME";
    public static final String DOCUMENTID = "DOCUMENTID";
    public static final String RESULT = "result";
    public static final int AS400_OK = 200;
    /**
     * ---------------------------------------------------------
     */

    /**
     * Values for Mobiquity Service
     */
    public static final String MOBIQUITY_CEL = "21";
    public static final int MOBIQUITY_BASE_NUMBER = 6;
    public static final String MOBIQUITY_REQUESTORID = "0000";
    public static final String MAX_SEQUENCE = "989604";
    public static final String GENERATED_MOBIQUITY_CEL_LENGTH = "4";
    public static final String GENERATED_MOBIQUITY_CEL_REFILL = "0";
    public static final String SEQUENCE_TRANSACTIONS = "99";
    public static final String SEQUENCE_MOBIQUITY = "TIGO_MONEY.SEQ_MOBIQUITY";

    public static final String MSISDN = "MSISDN";
    public static final String MSISDN2 = "MSISDN2";
    public static final String PIN = "PIN";

    /**
     * Values for Mobiquity CUS_REG method
     */
    public static final String FNAME = "FNAME";
    public static final String LNAME = "LNAME";
    public static final String IDNUMBER = "IDNUMBER";
    public static final String GENDER = "GENDER";
    public static final String DOB = "DOB";

    /**
     * Values for Mobiquity CASH_IN method
     */
    public static final String MSISDN3 = "MSISDN3";
    public static final String REQUESTORID = "REQUESTORID";
    public static final String AMOUNT = "AMOUNT";
    /**
     * ---------------------------------------------------------
     */

    /**
     * Values for TigoApi Adapter
     */
    public static final String SUBSCRIBER_ACCOUNT = "SUBSCRIBER_ACCOUNT";
    public static final int TIGO_API_OK = 0;
    public static final int TIGO_API_ERROR = 1;
    public static final String TIGO_MONEY_EXISTS = "TIGO_MONEY_EXISTS";
    /**
     * --------------------------------------------------------
     */

    /**
     * Values for On The Fly Service
     */
    public static final int ON_THE_FLY_OK = 0;
    public static final int ON_THE_FLY_ERROR = -1;
    public static final String PARAMETER_ON_THE_FLY_ERROR = "true";
    public static final String ON_THE_FLY_RESULT = "RESULT";
    public static final String ON_THE_FLY_CONFIGID = "CONFIGID";
    public static final String ON_THE_FLY_PRODUCTID = "PRODUCTID";

    /**
     * --------------------------------------------------------
     */
    /**
     * Values for Rule Trigger
     */
    public static final int RULE_TRIGGER_EXECUTER_OK = 0;
    public static final int RULE_TRIGGER_EXECUTER_ERROR = -1;
    public static final String RULE_TRIGGER_EXECUTER_RESULT = "RESULT";
    public static final String PARAMETER_RULE_TRIGGER_FNAME = "FNAME";
    public static final String PARAMETER_RULE_TRIGGER_LNAME = "LNAME";
    public static final String PARAMETER_RULE_TRIGGER_IDNUMBER = "IDNUMBER";
    public static final String PARAMETER_RULE_TRIGGER_DOB = "DOB";
    public static final String PARAMETER_RULE_TRIGGER_TYPE = "TYPE";
    public static final String VALUE_RULE_TRIGGER_TYPE = "CASHIN";
    public static final String VALUE_RULE_TRIGGER_TYPE_REG = "REGISTRO";

    public static final String PARAMETER_RULE_TRIGGER_EXECUTER_ERROR = "false";
    /**
     * --------------------------------------------------------
     */
}
