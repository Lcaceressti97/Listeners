/**
 * PolicyInstanceQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Policy Instance use
 * to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 25/02/2016 16:35:51
 *
 */

public final class PolicyInstanceQuery {

	/**
	 * Constant that defines the insert statement for a policy instance.
	 */
	public static final String POLICY_INSTANCE_INSERT = "INSERT INTO POLICY_INSTANCE (NAME, POLICY_ID) VALUES (?,?)";

	/** The Constant POLICY_INSTANCE_INSERT_WITH_ID. */
	public static final String POLICY_INSTANCE_INSERT_WITH_ID = "INSERT INTO POLICY_INSTANCE (POLICY_INSTANCE_ID, NAME, POLICY_ID) VALUES (?,?,?)";

	/**
	 * Constant that define the query for getting one policy instance by its id.
	 */
	public static final String POLICY_INSTANCE_GET_BY_ID = "SELECT POLICY_INSTANCE_ID, NAME, POLICY_ID, '' AS POLICY_NAME "
			+ "FROM POLICY_INSTANCE WHERE POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that define the update statement of a policy instance by its id.
	 */
	public static final String POLICY_INSTANCE_EDIT_BY_ID = "UPDATE POLICY_INSTANCE SET NAME = ?, POLICY_ID = ? WHERE POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that defines the delete statement of a policy instance by its
	 * id.
	 */
	public static final String POLICY_INSTANCE_DELETE_BY_ID = "DELETE POLICY_INSTANCE WHERE POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that defines the query for getting all the policy instance,
	 * including the policy name for visual purposes.
	 */
	public static final String POLICY_INSTANCE_GET_ALL = "SELECT A.POLICY_INSTANCE_ID, A.NAME, A.POLICY_ID, B.NAME AS POLICY_NAME  "
			+ "FROM POLICY_INSTANCE A INNER JOIN POLICY B ON A.POLICY_ID = B.POLICY_ID ORDER BY A.POLICY_INSTANCE_ID";

	/** The Constant POLICY_INSTANCE_BY_ID. */
	public static final String POLICY_INSTANCE_BY_ID = "SELECT A.POLICY_INSTANCE_ID, A.NAME, A.POLICY_ID, B.NAME AS POLICY_NAME "
			+ "FROM POLICY_INSTANCE A INNER JOIN POLICY B ON A.POLICY_ID = B.POLICY_ID " + "where A.POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that defines the get policy instances associated with a product
	 * policy instance.
	 */
	public static final String POLICY_INSTANCE_GET_BY_PRODUCT_ORDER_TYPE = "SELECT " + "  C.POLICY_INSTANCE_ID, C.POLICY_ID, C.NAME, '' AS POLICY_NAME  "
			+ " FROM " + "  PRODUCT_POLICY_INSTANCE A " + "  INNER JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID "
			+ "  INNER JOIN POLICY_INSTANCE C ON A.POLICY_INSTANCE_ID = C.POLICY_INSTANCE_ID " + " WHERE "
			+ "  B.PRODUCT_ID = ? AND (A.ORDER_TYPE = ? OR A.ORDER_TYPE IS NULL)";

	/**
	 * Default Constructor.
	 */
	private PolicyInstanceQuery() {
	}

}
