package hn.com.tigo.josm.constans;


/**
 * The class ConstansOnTheFlyBalance contains the the attributes that the abstract driver
 * needs for TigoApiDriver project.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 12/10/2018
 */
public final class ConstansOnTheFlyBalance {

	/** The Constant ON_FLY_BALANCE_CONF. */
	public static final String ON_FLY_BALANCE_CONF="OnTheFlyBalance";

	/** The Constant TAG_NAME_RESPONSE. */
	public static final String TAG_NAME_RESPONSE = "getOnTheFlyBalanceResponse";

	/** The Constant SUCCESS_STATUS. */
	public static final String SUCCESS_STATUS = "OK";

	/** The Constant SUCCESS_RESPONSE_MESSAGE. */
	public static final String SUCCESS_RESPONSE_MESSAGE = "success";

	/** The Constant ON_THE_FLY_RESPONSE_PARAM. */
	public static final String ON_THE_FLY_RESPONSE_PARAM = "RESULT";

	/** The Constant SUCCESS_RESPONSE_CODE. */
	public static final int SUCCESS_RESPONSE_CODE = 0;

	/** The Constant NAMESPACE_TT. */
	public static final String NAMESPACE_OFB = "http://xmlns.tigo.com/MFS/GetOnTheFlyBalanceRequest/V1/schema";

	/** The Constant PREFIX_JAX_ELEMENT. */
	public static final String PREFIX_JAX_ELEMENT = "xmlns";

	/** The Constant TAG_CODE. */
	public static final String TAG_CODE = "ns3:code";

	/** The Constant TAG_MESSAGE. */
	public static final String TAG_MESSAGE = "ns3:message";

	/** The Constant TAG_TRXID. */
	public static final String TAG_TRXID = "ns3:transactionId";

	/** The Constant CODE_SUCESS_TT. */
	public static final String CODE_SUCESS_TT = "0";

	/** The Constant OPERATION_SUCCESS. */
	public static final String OPERATION_SUCCESS = "Operation Successful";

	/** The Constant NAME_UTI_SERVICE_REPONSE. */
	public static final String NAME_TXID_SERVICE_REPONSE = "TRANSACTION_ID";

	/** The Constant NAME_CODE_SERVICE_REPONSE. */
	public static final String NAME_CODE_SERVICE_REPONSE = "CODE";

	/** The Constant NAME_MESSAGE_SERVICE_REPONSE. */
	public static final String NAME_MESSAGE_SERVICE_REPONSE = "MESSAGE";

	/** The Constant FAILURE. */
	public static final String FAILURE = "Failure";

	/** The Constant ERROR_CODE_NODATA. */
	public static final String ERROR_CODE_NODATA = "-2";

	/** The Constant ERROR_CODE_CATCH. */
	public static final String ERROR_CODE_CATCH = "-1";

	/** The Constant ERROR_GENERATE_JAXCONTEXT_CLASS. */
	public final static String ERROR_GENERATE_JAXCONTEXT_CLASS = "Error on Jax Context Class";

	/** The Constant METHOD. */
	public static final String METHOD = "getOnTheFlyBalanceRequest";

	/** The Constant STATIC_URL. */
	public static final String STATIC_URL = "http://192.168.161.59:8003/MFS/GetOnTheFlyBalance/V1?WSDL";
	
	/** The Constant ON_THE_FLY_REFERENCE_PARAM. */
	public static final String ON_THE_FLY_REFERENCE_PARAM = "REFERENCE";

	/** The Constant ON_THE_FLY_DATE_PARAM. */
	public static final String ON_THE_FLY_DATE_PARAM = "DATE";

	/** The Constant ON_THE_FLY_STATUS_PARAM. */
	public static final String ON_THE_FLY_STATUS_PARAM = "STATUS";

	/** The Constant ON_THE_FLY_AMOUNT_PARAM. */
	public static final String ON_THE_FLY_AMOUNT_PARAM = "AMOUNT";

	/** The Constant ON_THE_FLY_SUBSCRIBER_ACCOUNT_PARAM. */
	public static final String ON_THE_FLY_SUBSCRIBER_ACCOUNT_PARAM = "SUBSCRIBER_ACCOUNT";

	/**
	 * Instantiates a new constans driver.
	 */
	private ConstansOnTheFlyBalance() {
	}
}
