package hn.com.tigo.josm.calllocking.constants;

/**
 * The class CallLockingConstants contains the <Usage of this class> for
 * callLocking-driver project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 16-ago-2017
 */
public final class CallLockingConstants {

	/** The Constant IGW_TGU. */
	public static final String IGW_TGU = "\"HNTGUIMSC1\"";

	/** The Constant IGW_SPS. */
	public static final String IGW_SPS = "\"HNSPSIMSC1\"";

	/** The Constant REGISTER_IGW. */
	public static final String REGISTER_IGW = "REG NE:NAME=%s;";

	/** The Constant UNREGISTER_IGW. */
	public static final String UNREGISTER_IGW = "UNREG NE:NAME=%s;";

	/** The Constant END_PROCESS_TELNET. */
	public static final String END_PROCESS_TELNET = "---    END";
	
	/** The Constant RETCODE. */
	public static final String RETCODE = "RETCODE";

	/** The Constant COMMAND_LOCK_NUMBER. */
	public static final String COMMAND_LOCK_NUMBER = "ADD CLRDSG: DSP=%s, CLI=K'%s, DAI=ALL, FUNC=NIN;";

	/** The Constant COMMAND_UNLOCK_NUMBER. */
	public static final String COMMAND_UNLOCK_NUMBER = "RMV CLRDSG: DSP=%s, CLI=K'%s, DAI=ALL;";

	/** The Constant COMMNAND_GET_ALL_LIST. */
	public static final String COMMNAND_GET_ALL_LIST = "LST CLRDSG: DSP=%s;";

	/** The Constant COMMAND_GET_LIST. */
	public static final String COMMAND_GET_LIST = "LST CLRDSG: DSP=%s, SCLI=K'%s, ECLI=K'%s; ";

	/** The Constant LOGOUT_OPERATOR. */
	public static final String LOGOUT_OPERATOR = "LGO:OP=\"%s\";";

	/** The Constant TGU_CITY. */
	public static final String TGU_CITY = "TGU";

	/** The Constant SPS_CITY. */
	public static final String SPS_CITY = "SPS";

	/** The Constant OPERATION_ALL_LIST. */
	public static final String OPERATION_ALL_LIST = "all";

	/** The Constant OPERATION_LIST. */
	public static final String OPERATION_LIST = "one";

	/** The Constant NOT_RESULT_LIST. */
	public static final String NOT_RESULT_LIST = "No matching result is found";

	/** The Constant JSON_TGU. */
	public static final String JSON_TGU = "TGU";

	/** The Constant JSON_SPS. */
	public static final String JSON_SPS = "SPS";

	/** The Constant LOCK_OPERATION. */
	public static final String LOCK_OPERATION = "lock";

	/** The Constant UNLOCK_OPERATION. */
	public static final String UNLOCK_OPERATION = "unlock";
	
	/** The Constant CALLER_NUMBER. */
	public static final String CALLER_NUMBER = "Caller number";
	
	/** The Constant ERROR_GET_LIST. */
	public static final String ERROR_GET_LIST = "Error to get lists";
	
	/** The Constant NO_MATCHING_RESULT. */
	public static final String NO_MATCHING_RESULT = "No matching result is found";
	
	/** The Constant FAIL_OPERATION_CITY. */
	public static final String FAIL_OPERATION_CITY = "Fail to %s %s";
	
	/** The Constant OPERATION_SUCCESS. */
	public static final String OPERATION_SUCCESS = "Operation Success";
	
	/** The Constant DISCRIMINATION_GROUP_NUMBER. */
	public static final String DISCRIMINATION_GROUP_NUMBER = "Discrimination group number";
	
	/** The Constant JSON_RESULT. */
	public static final String JSON_RESULT = "{\"CALLER NUMBERS\": {\"VALUES\":[%s]}}";

	/** Attribute that determine a Constant of PATTERN_RESPONSE. */
	public static final String PATTERN_RESPONSE = "RETCODE = 0  Succes";
	
	/** Attribute that determine a Constant of PATTERN_INCORRECT. */
	public static final String INCORRECT_PATTERN = "RETCODE = 1  Bad Format MML Command";
	
	/** Attribute that determine a Constant of ROOT_PATTERN. */
	public static final String ROOT_PATTERN = "+++    %s";
	
	/**
	 * Instantiates a new call locking constants.
	 */
	private CallLockingConstants() {

	}

}
