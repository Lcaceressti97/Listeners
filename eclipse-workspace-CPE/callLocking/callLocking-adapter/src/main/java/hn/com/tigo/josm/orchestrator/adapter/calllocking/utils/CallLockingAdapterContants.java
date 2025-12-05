package hn.com.tigo.josm.orchestrator.adapter.calllocking.utils;

/**
 * The class CallLockingAdapterContants contains the Attributes that are constant for the callLockingadapter.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 17-ago-2017
 */
public class CallLockingAdapterContants {

	/** The Constant PARAM_PHONE_NUMBER. */
	public static final String PARAM_PHONE_NUMBER = "phone_number";
	
	/** The Constant PARAM_COMPANY_ID. */
	public static final String PARAM_COMPANY_ID = "company_id";
	
	/** The Constant GET_ALL_NUMBERS. */
	public static final String GET_ALL_NUMBERS = "all";
	
	/** The Constant GET_ONE_VALUE_LIST. */
	public static final String GET_ONE_VALUE_LIST = "one";
	
	/** The Constant LOCK_OPERATION. */
	public static final String LOCK_OPERATION = "lock";
	
	/** The Constant UNLOCK_OPERATION. */
	public static final String UNLOCK_OPERATION = "unlock";
	
	/** The Constant CODE_OK. */
	public static final int CODE_OK = 0;
	
	/** The Constant SUCCESS. */
	public static final String SUCCESS = "Operation Success";
	
	/** The Constant PARAMETER_TGU. */
	public static final String PARAMETER_TGU = "TGU";
	
	/** The Constant PARAMETER_SPS. */
	public static final String PARAMETER_SPS = "SPS"; 
	
	/** The Constant VALUE_LIST_SPS. */
	public static final String VALUE_LIST_SPS = "{\"CALLER NUMBERS\": {\"VALUES\":[11111111,33030812,33030892,33033424,33036464,33039659,33045745,33047168,33054090,33073921,33078998,33223301,33223322]}}" ;
	
	/** The Constant VALUE_LIST_TGU. */
	public static final String VALUE_LIST_TGU = "{\"CALLER NUMBERS\": {\"VALUES\":[11111111,33030812,33030892,33033424,33036464,33039659,33045745,33047168,33054090,33073921,33078998,33223301,33223322,80000000]}}" ;

	
	/** The Constant VALUE_BY_NUMBER_TGU. */
	public static final String VALUE_BY_NUMBER_TGU = "Discrimination group number  =  31\n" +
			"              Caller number  =  %s\n" +
			"             Address nature  =  All number\n" +
			"              Function code  =  Reject incoming call\n" +
			"      Minimum number length  =  255\n" +
			"      Maximum number length  =  255\n" +
			"           Call source name  =  NULL\n" +
			"       Charging source code  =  255\n" +
			"       Barring group number  =  65535\n" +
			"  Caller number change name  =  DEFAULT\n" +
			"\n" +
			"(Number of results = 1)";
	
	/** The Constant VALUE_BY_NUMBER_SPS. */
	public static final String VALUE_BY_NUMBER_SPS =  "Discrimination group number  =  31\n" +
			"              Caller number  =  %s\n" +
			"             Address nature  =  All number\n" +
			"              Function code  =  Reject incoming call\n" +
			"      Minimum number length  =  255\n" +
			"      Maximum number length  =  255\n" +
			"           Call source name  =  NULL\n" +
			"       Charging source code  =  255\n" +
			"       Barring group number  =  65535\n" +
			"  Caller number change name  =  DEFAULT\n" +
			"\n" +
			"(Number of results = 1)";
	
	/** The Constant RETCODE. */
	public static final String RETCODE = "RETCODE = 0  Operation succeeded";
	
	/** Attribute that determine the Constant MSG_INVALID_PARAMETER. */
	public static final String MSG_INVALID_PARAMETER_LENGTH = "In the field %s are required %s digits";
	
	/**
	 * Instantiates a new call locking adapter contants.
	 */
	private CallLockingAdapterContants(){
		
	}
}
