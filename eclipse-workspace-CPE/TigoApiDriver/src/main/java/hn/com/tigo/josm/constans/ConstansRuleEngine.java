package hn.com.tigo.josm.constans;


/**
 * The class ConstansRuleEngine contains the the attributes that the abstract driver
 * needs for TigoApiDriver.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 02/10/2018
 */
public final class ConstansRuleEngine {
	
	/** The Constant PARTITION_FILE. */
	public static final String PARTITION_FILE = "TigoApi";

	/** RESPONSE ATTRIBUTES. */

	public static final String RESPONSE_RULE_AMOUNT_EXECUTED = "Number of Rules Executed (";

	/** The Constant RESPONSE_LIST_RULE_NOT_EXECUTE. */
	public static final String RESPONSE_LIST_RULE_NOT_EXECUTE = "OPERATION NOT PROCESSED";

	/** The Constant PARAM_TYPE_ERROR. */
	public static final String PARAM_TYPE_ERROR = "ERROR";

	/** The Constant RESPONSE_ERROR_GENERAL. */
	public static final String RESPONSE_ERROR_GENERAL = "UNPROCESSED TRANSACTION";

	/** The Constant ATTRIBUTE_PROYECT_ID. */
	public static final String ATTRIBUTE_PROJECT_ID = "PROJECTID";

	/** The Constant ATTRIBUTE_COMPONENT_ID. */
	public static final String ATTRIBUTE_COMPONENT_ID = "COMPONENTID";

	/** The Constant ATTRIBUTE_CONFIG_ID. */
	public static final String ATTRIBUTE_CONFIG_ID = "CONFIGID";

	/** The Constant MAP_RESULT_KEY_VALOR. */
	public static final String MAP_RESULT_KEY_VALOR = "VALOR";

	/** The Constant MAP_RESULT_KEY_RESULT. */
	public static final String MAP_RESULT_KEY_RESULT = "RESULTADO";

	/** The Constant MAP_RESULT_VALUE_ERROR. */
	public static final String MAP_RESULT_VALUE_ERROR = "ERROR";

	/** The Constant MAP_RESULT_VALUE_OK. */
	public static final String MAP_RESULT_VALUE_OK = "OK";

	/** The Constant MESSAGE_MISSING_PARAM. */
	public static final String MESSAGE_MISSING_PARAM = "MISSING PARAMETER ";

	/** The Constant RULE_MAPPING_FIND_ALL. */
	public static final String FIND_RULES_BY_PROYECTID_COMPONENTID = "SELECT * FROM RULES r, RULES_MAPPING m WHERE r.RULE_ID = m.RULE_ID AND r.ACTIVE = 1 AND m.ACTIVE = 1  AND m.PROJECT_ID = ? AND m.COMPONENT_ID = ?";

	/** The Constant RULE_MAPPING_FIND_BY_TYPE. */
	public static final String FIND_RULES_BY_TYPE = "SELECT * FROM RULES r, RULES_MAPPING m WHERE r.RULE_ID = m.RULE_ID	AND r.ACTIVE = 1 AND m.ACTIVE = 1 AND m.PROJECT_ID = ? AND m.COMPONENT_ID = ? AND r.TYPE = ?";

	/** The Constant FIND_A_RULE. */
	public static final String FIND_A_RULE = "SELECT * FROM RULES r  WHERE r.RULE_ID = ? AND r.ACTIVE = 1";

	/** The Constant RESULT_NAME_PARAM_TYPE. */
	public static final String PARAM_TYPE_RESULT = "RESULT";

	/** The Constant PARAM_TYPE_MESSAGE. */
	public static final String PARAM_TYPE_MESSAGE = "MESSAGE";

	/**
	 * Instantiates a new constans driver.
	 */
	private ConstansRuleEngine() {
	}
}
