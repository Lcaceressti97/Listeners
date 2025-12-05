/**
 * PolicyQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Policy use to
 * create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 25/02/2016 11:38:35
 *
 */
public final class PolicyQuery {

	/**
	 * Constant that defines the insert statement for a policy.
	 */
	public static final String POLICY_INSERT = "INSERT INTO POLICY (NAME, JNDI, ALLORNOT) VALUES (?,?,?)";

	/** The Constant POLICY_INSERT_WITH_ID. */
	public static final String POLICY_INSERT_WITH_ID = "INSERT INTO POLICY (POLICY_ID, NAME, JNDI, ALLORNOT) VALUES (?,?,?,?)";

	/**
	 * Constant that define the query for getting one policy by its id.
	 */
	public static final String POLICY_GET_BY_ID = "SELECT POLICY_ID, NAME, JNDI, ALLORNOT FROM POLICY WHERE POLICY_ID = ?";

	/**
	 * Constant that define the update statement of a policy by its id.
	 */
	public static final String POLICY_EDIT_BY_ID = "UPDATE POLICY SET NAME=?, JNDI=?, ALLORNOT=? WHERE POLICY_ID = ?";

	/**
	 * Constant that defines the delete statement of a policy by its id.
	 */
	public static final String POLICY_DELETE_BY_ID = "DELETE POLICY WHERE POLICY_ID = ?";

	/**
	 * Constant that defines the query for getting all the policies.
	 */
	public static final String POLICY_GET_ALL = "SELECT  POLICY_ID, NAME, JNDI, ALLORNOT  FROM POLICY ORDER BY POLICY_ID";

	/**
	 * Constant that defines the query for getting all the policies associated
	 * with all the policy instances that are associated with a product and an
	 * order type.
	 */
	public static final String POLICY_GET_BY_PRODUCT_ORDER_TYPE = "SELECT " + "	  D.POLICY_ID, D.NAME, D.JNDI, D.ALLORNOT " + "	FROM "
			+ "	  PRODUCT_POLICY_INSTANCE A " + "	  INNER JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID "
			+ "	  INNER JOIN POLICY_INSTANCE C ON A.POLICY_INSTANCE_ID = C.POLICY_INSTANCE_ID " + "	  INNER JOIN POLICY D ON C.POLICY_ID = D.POLICY_ID "
			+ "	WHERE " + "	  B.PRODUCT_ID = ? AND (A.ORDER_TYPE = ? OR A.ORDER_TYPE IS NULL)";

	/**
	 * Default Constructor.
	 */
	private PolicyQuery() {
	}
}
