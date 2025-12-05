/**
 * ParamQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * 
 * Class that stores all the SQL statements that the entity Param use to create,
 * edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 09/03/2016 11:40:00
 *
 */
public final class ParamQuery {

	/**
	 * Constant that defines the insert statement for a param.
	 */
	public static final String PARAM_INSERT = "INSERT INTO PARAM (NAME, VALUE, DATASOURCE) VALUES (?,?,?)";

	/** The Constant PARAM_INSERT_WITH_ID. */
	public static final String PARAM_INSERT_WITH_ID = "INSERT INTO PARAM (PARAM_ID,NAME, VALUE, DATASOURCE) VALUES (?,?,?,?)";

	/**
	 * Constant that defines the update statement for a param.
	 */
	public static final String PARAM_EDIT = "UPDATE PARAM " + " SET NAME = ?," + "		VALUE = ?," + "		DATASOURCE = ?" + " WHERE PARAM_ID = ?";

	/**
	 * Constant that defines the query used to find one param by its id.
	 */
	public static final String PARAM_GET_BY_ID = "SELECT PARAM_ID, NAME, VALUE, LTRIM(RTRIM(DATASOURCE)) AS DATASOURCE FROM PARAM WHERE PARAM_ID = ? ";

	/**
	 * Constant that defines the delete statement.
	 */
	public static final String PARAM_DELETE = "DELETE FROM PARAM WHERE PARAM_ID = ?";

	/**
	 * Constant that defines the query that gets a paginated list of params.
	 */
	public static final String PARAM_GET_BY_PAGE = "SELECT PARAM_ID, NAME, VALUE, LTRIM(RTRIM(DATASOURCE)) AS DATASOURCE, RN FROM "
			+ "(SELECT PARAM_ID, NAME, VALUE, DATASOURCE, row_number() OVER(ORDER BY PARAM_ID) AS RN FROM PARAM) " + "WHERE RN BETWEEN ? AND ?";

	/**
	 * Constant that defines the query that gets the count of all params.
	 */
	public static final String PARAM_COUNT = "SELECT COUNT(PARAM_ID) as TOTAL FROM PARAM";

	/**
	 * Constant that defines the query that gets all the params associated with
	 * a product.
	 */
	public static final String PARAM_GET_BY_PRODUCT_ID = "SELECT " + "	  A.PARAM_ID, A.NAME, A.VALUE, LTRIM(RTRIM(A.DATASOURCE)) AS DATASOURCE " + "	FROM   "
			+ "	  PARAM A " + "	  INNER JOIN PRODUCT_PARAM B ON A.PARAM_ID = B.PARAM_ID " + "	WHERE " + "	  B.PRODUCT_ID = ? ";

	/** The Constant PARAM_GET_BY_PARAM_ID. */
	public static final String PARAM_GET_BY_PARAM_ID = "SELECT PARAM_ID, NAME, VALUE, LTRIM(RTRIM(DATASOURCE)) AS DATASOURCE FROM "
			+ "PARAM WHERE PARAM_ID = ?";

	/**
	 * Default Constructor.
	 */
	private ParamQuery() {
	}

}
