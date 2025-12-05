/**
 * ProductBPMVersionQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Product Bpm Version
 * use to edit and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 2016/02/12 16:36:00
 *
 */
public final class ProductBPMVersionQuery {

	/**
	 * Constant that defines the insert statement for a product bpm version.
	 */
	public static final String PRODUCTBPMVERSION_INSERT = "INSERT INTO PRODUCT_BPM_VERSION " + "(PRODUCT_FAMILY_ID,BPM_VERSION_ID,BPM_STATUS,ORDER_TYPE ) "
			+ "VALUES(?,?,?,?)";

	/** The Constant PRODUCTBPMVERSION_INSERT_WITH_ID. */
	public static final String PRODUCTBPMVERSION_INSERT_WITH_ID = "INSERT INTO PRODUCT_BPM_VERSION "
			+ "(PRODUCT_BPM_VERSION_ID,PRODUCT_FAMILY_ID,BPM_VERSION_ID,BPM_STATUS,ORDER_TYPE ) " + "VALUES(?,?,?,?,?)";

	/**
	 * Constant that define the query for getting one product bpm version by its
	 * id.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_ID = "SELECT PRODUCT_BPM_VERSION_ID, PRODUCT_FAMILY_ID, '' AS PRODUCT_FAMILY_NAME, BPM_VERSION_ID, "
			+ "'' AS BPM_NAME, BPM_STATUS, ORDER_TYPE, '' AS BPM_VERSION_NUMBER  " + "FROM PRODUCT_BPM_VERSION " + "WHERE PRODUCT_BPM_VERSION_ID = ?";

	/**
	 * Constant that define the query for getting all the product bpm versions
	 * that match the the bpm version id.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_BPM_ID = "SELECT PRODUCT_BPM_VERSION_ID, PRODUCT_FAMILY_ID, '' AS PRODUCT_FAMILY_NAME, BPM_VERSION_ID, "
			+ "'' AS BPM_NAME, BPM_STATUS, ORDER_TYPE, '' AS BPM_VERSION_NUMBER  " + "FROM PRODUCT_BPM_VERSION " + "WHERE BPM_VERSION_ID = ?";

	/**
	 * Constant that define the query for getting all the product bpm versions
	 * that match the the bpm version id and order type.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_BPM_ID_ORDER_TYPE = "SELECT PRODUCT_BPM_VERSION_ID,"
			+ "  PRODUCT_FAMILY_ID, '' AS PRODUCT_FAMILY_NAME, BPM_VERSION_ID, " + "'' AS BPM_NAME, BPM_STATUS, ORDER_TYPE , '' AS BPM_VERSION_NUMBER "
			+ "FROM PRODUCT_BPM_VERSION " + "WHERE BPM_VERSION_ID = ? AND ORDER_TYPE = ? ";

	/**
	 * Constant that define the update statement of a product bpm version by its
	 * id.
	 */
	public static final String PRODUCTBPMVERSION_EDIT_BY_ID = "UPDATE PRODUCT_BPM_VERSION " + " SET " + "	  ORDER_TYPE= ?, " + "     BPM_STATUS = ? "
			+ " WHERE " + "     PRODUCT_BPM_VERSION_ID = ? ";

	/**
	 * Constant that define the update statement of a product bpm version by the
	 * bpm id.
	 */
	public static final String PRODUCTBPMVERSION_EDIT_BPM_BY_ID = "UPDATE PRODUCT_BPM_VERSION " + " SET " + "     BPM_VERSION_ID = ? " + " WHERE "
			+ "     PRODUCT_BPM_VERSION_ID = ? ";

	/**
	 * Constant that defines the delete statement of a product bpm version by
	 * its id.
	 */
	public static final String PRODUCTBPMVERSION_DELETE_BY_ID = "DELETE FROM PRODUCT_BPM_VERSION WHERE PRODUCT_BPM_VERSION_ID = ?";

	/**
	 * Constant that defines the query for counting all rows in product bpm
	 * version..
	 */
	public static final String PRODUCTBPMVERSION_COUNT = "SELECT COUNT(PRODUCT_BPM_VERSION_ID) AS TOTAL FROM PRODUCT_BPM_VERSION";

	/**
	 * Constant that defines the query for getting all the paginated product bpm
	 * versions.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_PAGE = "SELECT A.PRODUCT_BPM_VERSION_ID, A.PRODUCT_FAMILY_ID, A.BPM_VERSION_ID, "
			+ "A.BPM_STATUS, A.ORDER_TYPE, A.RN, B.NAME AS PRODUCT_FAMILY_NAME, C.BPM_NAME, '' AS BPM_VERSION_NUMBER  "
			+ "FROM (SELECT PRODUCT_BPM_VERSION_ID, PRODUCT_FAMILY_ID, "
			+ "		BPM_VERSION_ID, BPM_STATUS, ORDER_TYPE, ROW_NUMBER() OVER (ORDER BY PRODUCT_BPM_VERSION_ID) AS RN  FROM PRODUCT_BPM_VERSION) A "
			+ "LEFT JOIN PRODUCT_FAMILY B ON A.PRODUCT_FAMILY_ID = B.PRODUCT_FAMILY_ID " + "LEFT JOIN BPM_VERSION C ON A.BPM_VERSION_ID = C.BPM_VERSION_ID "
			+ "WHERE A.RN BETWEEN ? AND ? ORDER BY A.PRODUCT_BPM_VERSION_ID";

	/**
	 * Constant that defines the query for getting all the product bpm versions
	 * (with the FK info) of a product family and an order type. Each parameter
	 * is optional.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_PF_OT_PARAMETERS = "SELECT A.PRODUCT_BPM_VERSION_ID, A.PRODUCT_FAMILY_ID, A.BPM_VERSION_ID, "
			+ "	A.BPM_STATUS, A.ORDER_TYPE, B.NAME AS PRODUCT_FAMILY_NAME, C.BPM_NAME, C.BPM_VERSION AS BPM_VERSION_NUMBER  " + "FROM "
			+ "    PRODUCT_BPM_VERSION A " + "    LEFT JOIN PRODUCT_FAMILY B ON A.PRODUCT_FAMILY_ID = B.PRODUCT_FAMILY_ID "
			+ "    LEFT JOIN BPM_VERSION C ON A.BPM_VERSION_ID = C.BPM_VERSION_ID    " + "WHERE " + "    (A.PRODUCT_FAMILY_ID = ? OR ? IS NULL) AND "
			+ "    (A.ORDER_TYPE = ? OR ? IS NULL) ";
	/**
	 * Constant that defines the query for getting all the product bpm versions
	 * of a product family and an order type.
	 */
	public static final String PRODUCTBPMVERSION_GET_BY_PRODUCT_FAMILY_ORDER_TYPE = "SELECT "
			+ " PRODUCT_BPM_VERSION_ID, PRODUCT_FAMILY_ID, '' AS PRODUCT_FAMILY_NAME, BPM_VERSION_ID, "
			+ " '' AS BPM_NAME, BPM_STATUS, ORDER_TYPE, '' AS BPM_VERSION_NUMBER  " + "	FROM " + "	  PRODUCT_BPM_VERSION A " + "	WHERE "
			+ "	  A.PRODUCT_FAMILY_ID = ? AND A.ORDER_TYPE = ? AND BPM_STATUS = '1' ";

	/**
	 * Default Constructor.
	 */
	private ProductBPMVersionQuery() {
	}

}
