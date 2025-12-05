/**
 * ProductParamQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Product Param use to
 * create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 10/03/2016 14:49:27
 *
 */
public final class ProductParamQuery {

	/**
	 * Constant that defines the insert statement for a product param.
	 */
	public static final String PRODUCTPARAM_INSERT = "INSERT INTO PRODUCT_PARAM (PRODUCT_ID, ORDER_TYPE, PARAM_ID, VALUE, IS_ADDITIONAL) "
			+ " VALUES (?,?,?,?,?)";

	/** The Constant PRODUCTPARAM_INSERT_WITH_ID. */
	public static final String PRODUCTPARAM_INSERT_WITH_ID = "INSERT INTO PRODUCT_PARAM (PRODUCT_PARAM,PRODUCT_ID, ORDER_TYPE, PARAM_ID, VALUE, IS_ADDITIONAL) "
			+ " VALUES (?,?,?,?,?,?)";

	/**
	 * Constant that defines the query that search one product param by its id.
	 */
	public static final String PRODUCTPARAM_GET_BY_ID = "SELECT A.PRODUCT_PARAM, A.PRODUCT_ID, A.ORDER_TYPE, A.PARAM_ID, "
			+ " A.VALUE, A.IS_ADDITIONAL, B.NAME , '' AS PRODUCT_NAME " + " FROM PRODUCT_PARAM A " + "     INNER JOIN PARAM B ON A.PARAM_ID = B.PARAM_ID "
			+ " WHERE PRODUCT_PARAM = ?";

	/**
	 * Constant that defines the update statement for a product param.
	 */
	public static final String PRODUCTPARAM_EDIT = "UPDATE PRODUCT_PARAM" + " 	SET PRODUCT_ID = ?," + "			ORDER_TYPE = ?,"
			+ "			PARAM_ID = ?," + "			VALUE = ?," + "			IS_ADDITIONAL = ?" + "WHERE " + "		PRODUCT_PARAM = ?";

	/**
	 * Constant that defines the delete statement for a product param.
	 */
	public static final String PRODUCTPARAM_DELETE = "DELETE FROM PRODUCT_PARAM WHERE PRODUCT_PARAM = ?";

	/**
	 * Constant that defines the query that counts all the product params.
	 */
	public static final String PRODUCTPARAM_COUNT = "SELECT COUNT(PRODUCT_PARAM) AS TOTAL FROM PRODUCT_PARAM";

	/**
	 * Constant that defines the query that gets a paginated list of all the
	 * product params.
	 */
	public static final String PRODUCTPARAM_GET_PAGED = "SELECT Z.PRODUCT_PARAM, Z.PRODUCT_ID, Z.ORDER_TYPE, Z.PARAM_ID, Z.VALUE, "
			+ "Z.IS_ADDITIONAL, Z.NAME, Z.PRODUCT_NAME, Z.RN " + "	FROM " + "	(SELECT A.PRODUCT_PARAM, A.PRODUCT_ID, A.ORDER_TYPE, A.PARAM_ID, "
			+ "       CASE " + "          WHEN B.DATASOURCE = 'C' THEN  B.VALUE " + "          ELSE A.VALUE " + "       END AS VALUE, "
			+ "       A.IS_ADDITIONAL, B.NAME , C.NAME AS PRODUCT_NAME, ROW_NUMBER () " + "		OVER (ORDER BY A.PRODUCT_PARAM) AS RN "
			+ "FROM PRODUCT_PARAM A " + "     INNER JOIN PARAM B ON A.PARAM_ID = B.PARAM_ID " + "     INNER JOIN PRODUCT C ON A.PRODUCT_ID = C.PRODUCT_ID "
			+ ") Z WHERE Z.RN BETWEEN ? AND ?	";
	/**
	 * Constant that defines the query that gets all the product params for a
	 * specific product id.
	 */
	public static final String PRODUCTPARAM_GET_BY_PRODUCT_ID = "SELECT A.PRODUCT_PARAM, A.PRODUCT_ID, A.ORDER_TYPE, A.PARAM_ID, "
			+ " A.VALUE, A.IS_ADDITIONAL, B.NAME, C.NAME AS PRODUCT_NAME " + "  FROM PRODUCT_PARAM A " + "     INNER JOIN PARAM B ON A.PARAM_ID = B.PARAM_ID "
			+ "     INNER JOIN PRODUCT C ON A.PRODUCT_ID = C.PRODUCT_ID " + "  WHERE A.PRODUCT_ID = ? " + "  ORDER BY A.PRODUCT_PARAM ";

	/**
	 * Constant that defines the query that gets all the product params for a
	 * specific product id and/or param id or nothing (all).
	 */
	public static final String PRODUCTPARAM_GET_BY_PRODUCT_ID_PARAM_ID = "SELECT A.PRODUCT_PARAM, A.PRODUCT_ID, A.ORDER_TYPE, A.PARAM_ID, "
			+ " 		A.VALUE AS VALUE," + "       A.IS_ADDITIONAL, B.NAME, C.NAME AS PRODUCT_NAME " + "  FROM PRODUCT_PARAM A "
			+ "     INNER JOIN PARAM B ON A.PARAM_ID = B.PARAM_ID " + "     INNER JOIN PRODUCT C ON A.PRODUCT_ID = C.PRODUCT_ID "
			+ "  WHERE (A.PRODUCT_ID = ? OR ? IS NULL)" + "			AND (B.PARAM_ID = ? OR ? IS NULL)" + "  ORDER BY A.PRODUCT_PARAM ";

	/**
	 * Default Constructor.
	 */
	private ProductParamQuery() {
	}

}
