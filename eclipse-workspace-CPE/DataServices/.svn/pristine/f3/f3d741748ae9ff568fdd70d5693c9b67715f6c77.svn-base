/**
 * ProductQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Product use to
 * create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 2016/02/12 16:36:00
 *
 */
public final class ProductQuery {

	/**
	 * Constant that defines the insert statement for a product.
	 */
	public static final String PRODUCT_INSERT = "INSERT INTO PRODUCT (NAME, DESCRIPTION, PRODUCT_FAMILY_ID) VALUES (?,?,?)";

	/** The Constant PRODUCT_INSERT_WITH_ID. */
	public static final String PRODUCT_INSERT_WITH_ID = "INSERT INTO PRODUCT (PRODUCT_ID, NAME, DESCRIPTION, PRODUCT_FAMILY_ID) VALUES (?,?,?,?)";

	/**
	 * Constant that define the query for getting one product by its id.
	 */
	public static final String PRODUCT_GET_BY_ID = "SELECT PRODUCT_ID, NAME, DESCRIPTION, PRODUCT_FAMILY_ID, '' AS PRODUCT_FAMILY_NAME "
			+ "FROM PRODUCT WHERE PRODUCT_ID = ?";

	/**
	 * Constant that define the update statement of a product by its id.
	 */
	public static final String PRODUCT_EDIT_BY_ID = "UPDATE PRODUCT SET NAME = ?, DESCRIPTION = ?, PRODUCT_FAMILY_ID = ? WHERE PRODUCT_ID = ?";

	/**
	 * Constant that defines the delete statement of a product by its id.
	 */
	public static final String PRODUCT_DELETE_BY_ID = "DELETE PRODUCT WHERE PRODUCT_ID = ?";

	/**
	 * Constant that defines the query for counting all rows in products.
	 */
	public static final String PRODUCT_COUNT = "SELECT COUNT(PRODUCT_ID) as TOTAL FROM PRODUCT";

	/**
	 * Constant that defines the query that returns the list of products that
	 * match a product family id.
	 */
	public static final String PRODUCT_GET_BY_PRODUCT_FAMILY = "SELECT A.PRODUCT_ID, A.NAME, A.DESCRIPTION, A.PRODUCT_FAMILY_ID, B.NAME AS PRODUCT_FAMILY_NAME "
			+ "FROM PRODUCT A " + "		INNER JOIN PRODUCT_FAMILY B ON A.PRODUCT_FAMILY_ID = B.PRODUCT_FAMILY_ID " + "WHERE A.PRODUCT_FAMILY_ID = ? ";

	/**
	 * Constant that defines the query for getting all the products, including
	 * the product family name for visual purposes.
	 */
	public static final String PRODUCT_GET_BY_PAGE = "SELECT  PRODUCT_ID, NAME, DESCRIPTION, PRODUCT_FAMILY_ID, PRODUCT_FAMILY_NAME, RN  from "
			+ "((select   A.PRODUCT_ID, A.NAME, A.DESCRIPTION, A.PRODUCT_FAMILY_ID, B.NAME AS PRODUCT_FAMILY_NAME,  row_number()   "
			+ "over (order by PRODUCT_ID)rn  from PRODUCT A LEFT JOIN PRODUCT_FAMILY B ON A.PRODUCT_FAMILY_ID = B.PRODUCT_FAMILY_ID  ) ) "
			+ "where rn between ? and ? order by rn";

	/**
	 * Default Constructor.
	 */
	private ProductQuery() {
	}

}
