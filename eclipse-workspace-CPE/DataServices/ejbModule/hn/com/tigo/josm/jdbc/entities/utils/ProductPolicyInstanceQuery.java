/**
 * ProductPolicyInstanceQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * 
 * Class that stores all the SQL statements that the entity Product Policy
 * Instance use to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 26/02/2016 14:20:14
 *
 */
public final class ProductPolicyInstanceQuery {

	/**
	 * Constant that defines the insert statement for a PRODUCT_POLICY_INSTANCE.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_INSERT = "INSERT INTO PRODUCT_POLICY_INSTANCE ("
			+ "PRODUCT_ID, POLICY_INSTANCE_ID, START_DATE_TIME, END_DATE_TIME, PRIORITY, ORDER_TYPE) " + "VALUES (?,?,?,?,?,?)";

	/** The Constant PRODUCT_POLICY_INSTANCE_INSERT_WITH_ID. */
	public static final String PRODUCT_POLICY_INSTANCE_INSERT_WITH_ID = "INSERT INTO PRODUCT_POLICY_INSTANCE ("
			+ "PRODUCT_POLICY_INSTANCE_ID,PRODUCT_ID, POLICY_INSTANCE_ID, START_DATE_TIME, END_DATE_TIME, PRIORITY, ORDER_TYPE) " + "VALUES (?,?,?,?,?,?,?)";

	/**
	 * Constant that define the query for getting one PRODUCT_POLICY_INSTANCE by
	 * its id.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_GET_BY_ID = "SELECT PRODUCT_POLICY_INSTANCE_ID, PRODUCT_ID, POLICY_INSTANCE_ID, "
			+ "	START_DATE_TIME, END_DATE_TIME, PRIORITY, ORDER_TYPE, '' AS PRODUCT_NAME, '' AS POLICY_INSTANCE_NAME "
			+ " FROM PRODUCT_POLICY_INSTANCE WHERE PRODUCT_POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that define the update statement of a PRODUCT_POLICY_INSTANCE by
	 * its id.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_EDIT_BY_ID = "UPDATE PRODUCT_POLICY_INSTANCE "
			+ "	SET PRODUCT_ID = ?, POLICY_INSTANCE_ID = ?, START_DATE_TIME = ?, END_DATE_TIME = ?, PRIORITY = ?,  ORDER_TYPE = ?"
			+ " WHERE  PRODUCT_POLICY_INSTANCE_ID = ? ";

	/**
	 * Constant that defines the delete statement of a PRODUCT_POLICY_INSTANCE
	 * by its id.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_DELETE_BY_ID = "DELETE PRODUCT_POLICY_INSTANCE WHERE PRODUCT_POLICY_INSTANCE_ID = ?";

	/**
	 * Constant that defines the query for counting all rows in
	 * PRODUCT_POLICY_INSTANCEs.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_COUNT = "SELECT COUNT(PRODUCT_POLICY_INSTANCE_ID) as TOTAL FROM PRODUCT_POLICY_INSTANCE";

	/**
	 * Constant that defines the query for getting all the
	 * PRODUCT_POLICY_INSTANCEs.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_GET_BY_PAGE = "SELECT  PRODUCT_POLICY_INSTANCE_ID,PRODUCT_ID,POLICY_INSTANCE_ID, START_DATE_TIME, "
			+ "END_DATE_TIME, PRIORITY, ORDER_TYPE, PRODUCT_NAME,POLICY_INSTANCE_NAME "
			+ "FROM (SELECT A.PRODUCT_POLICY_INSTANCE_ID, A.PRODUCT_ID, A.POLICY_INSTANCE_ID, "
			+ "A.START_DATE_TIME, A.END_DATE_TIME, A.PRIORITY, A.ORDER_TYPE, B.NAME AS PRODUCT_NAME, C.NAME AS POLICY_INSTANCE_NAME, row_number() "
			+ " OVER(ORDER BY A.PRODUCT_POLICY_INSTANCE_ID)rn " + "FROM PRODUCT_POLICY_INSTANCE A INNER JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID "
			+ "INNER JOIN POLICY_INSTANCE C ON A.POLICY_INSTANCE_ID = C.POLICY_INSTANCE_ID) " + "WHERE rn BETWEEN ? AND ? ORDER BY PRODUCT_POLICY_INSTANCE_ID";

	/**
	 * Constant that defines the query for getting all the product policy
	 * instance by product id.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_GET_BY_PRODUCT_ID = "SELECT " + " A.END_DATE_TIME, A.ORDER_TYPE, A.POLICY_INSTANCE_ID, A.PRIORITY, "
			+ "A.PRODUCT_ID, A.PRODUCT_POLICY_INSTANCE_ID, A.START_DATE_TIME, " + "  B.NAME AS PRODUCT_NAME, C.NAME AS POLICY_INSTANCE_NAME " + " FROM "
			+ "  PRODUCT_POLICY_INSTANCE A " + "  INNER JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID "
			+ " INNER JOIN POLICY_INSTANCE C ON  A.POLICY_INSTANCE_ID = C.POLICY_INSTANCE_ID " + " WHERE " + "  B.PRODUCT_ID = ? ";

	/**
	 * Constant that defines the query for getting all the product policy
	 * instance by product id and order type.
	 */
	public static final String PRODUCT_POLICY_INSTANCE_GET_BY_PRODUCT_ID_ORDER_TYPE = "SELECT "
			+ " A.END_DATE_TIME, A.ORDER_TYPE, A.POLICY_INSTANCE_ID, A.PRIORITY, " + "A.PRODUCT_ID, A.PRODUCT_POLICY_INSTANCE_ID, A.START_DATE_TIME, "
			+ " '' AS PRODUCT_NAME, '' AS POLICY_INSTANCE_NAME " + " FROM " + "  PRODUCT_POLICY_INSTANCE A "
			+ "  INNER JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID " + " WHERE " + "  B.PRODUCT_ID = ? AND (A.ORDER_TYPE = ? OR A.ORDER_TYPE IS NULL) ";

	/**
	 * Default Constructor.
	 */
	private ProductPolicyInstanceQuery() {
	}

}
