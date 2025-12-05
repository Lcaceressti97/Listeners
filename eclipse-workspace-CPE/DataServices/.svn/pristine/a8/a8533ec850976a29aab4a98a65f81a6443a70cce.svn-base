/**
 * ProductMessageQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Product Message use
 * to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 2016/02/12 16:36:00
 *
 */
public final class ProductMessageQuery {

	/**
	 * Constant that defines the insert statement for a product message.
	 */
	public static final String PRODUCTMESSAGE_INSERT = "INSERT INTO PRODUCT_MESSAGE " + "(PRODUCT_ID, MESSAGE_ID, START_ERROR_CODE, END_ERROR_CODE) "
			+ " VALUES (?,?,?,?)";

	/** The Constant PRODUCTMESSAGE_INSERT_WITH_ID. */
	public static final String PRODUCTMESSAGE_INSERT_WITH_ID = "INSERT INTO PRODUCT_MESSAGE "
			+ "(PRODUCT_MESSAGE_ID,PRODUCT_ID, MESSAGE_ID, START_ERROR_CODE, END_ERROR_CODE) " + " VALUES (?,?,?,?,?)";

	/**
	 * Constant that define the query for getting one product message by its id.
	 */
	public static final String PRODUCTMESSAGE_GET_BY_ID = "SELECT PRODUCT_MESSAGE_ID, PRODUCT_ID, MESSAGE_ID,"
			+ " START_ERROR_CODE, END_ERROR_CODE, '' AS PRODUCT_NAME, '' AS MESSAGE_TEXT " + " FROM PRODUCT_MESSAGE WHERE PRODUCT_MESSAGE_ID = ?";

	/**
	 * Constant that define the update statement of a product message by its id.
	 */
	public static final String PRODUCTMESSAGE_EDIT_BY_ID = "UPDATE PRODUCT_MESSAGE SET PRODUCT_ID = ?, " + "MESSAGE_ID = ?, START_ERROR_CODE = ?,"
			+ "END_ERROR_CODE = ?  WHERE PRODUCT_MESSAGE_ID = ?";

	/**
	 * Constant that defines the delete statement of a product message by its
	 * id.
	 */
	public static final String PRODUCTMESSAGE_DELETE_BY_ID = "DELETE PRODUCT_MESSAGE WHERE PRODUCT_MESSAGE_ID = ?";

	/**
	 * Constant that defines the query for counting all the rows in product
	 * message for the page information.
	 */
	public static final String PRODUCTMESSAGE_COUNT = "SELECT COUNT(PRODUCT_MESSAGE_ID) as TOTAL FROM PRODUCT_MESSAGE";

	/**
	 * Constant that defines the query for getting all the product messages,
	 * including the product name and message text for visual purposes.
	 */
	public static final String PRODUCTMESSAGE_GET_BY_PAGE = "SELECT  PRODUCT_MESSAGE_ID,PRODUCT_ID,MESSAGE_ID,START_ERROR_CODE,"
			+ "END_ERROR_CODE,PRODUCT_NAME,MESSAGE_TEXT, RN " + "from ((select  A.PRODUCT_MESSAGE_ID, A.PRODUCT_ID, A.MESSAGE_ID, "
			+ "		A.START_ERROR_CODE, A.END_ERROR_CODE, "
			+ "		B.NAME AS PRODUCT_NAME, C.MESSAGE_TEXT,  row_number()   over (order by PRODUCT_MESSAGE_ID)rn "
			+ "     from PRODUCT_MESSAGE A LEFT JOIN PRODUCT B ON A.PRODUCT_ID = B.PRODUCT_ID "
			+ "	LEFT JOIN MESSAGE_BUNDLE C ON A.MESSAGE_ID = C.MESSAGE_ID ) ) " + "where rn between ? and ? order by rn";

	/**
	 * Constant that defines the query for getting all the params associated to
	 * a product id.
	 */
	public static final String PRODUCTMESSAGE_GET_BY_PRODUCT_ID = "SELECT A.PRODUCT_MESSAGE_ID, A.PRODUCT_ID, A.MESSAGE_ID,"
			+ " A.START_ERROR_CODE, A.END_ERROR_CODE, C.NAME AS PRODUCT_NAME, B.MESSAGE_TEXT AS MESSAGE_TEXT " + " FROM PRODUCT_MESSAGE A "
			+ "      INNER JOIN MESSAGE_BUNDLE B ON A.MESSAGE_ID = B.MESSAGE_ID " + "		 INNER JOIN PRODUCT C ON A.PRODUCT_ID = C.PRODUCT_ID"
			+ " WHERE A.PRODUCT_ID = ?";

	/**
	 * Default Constructor.
	 */
	private ProductMessageQuery() {
	}

}
