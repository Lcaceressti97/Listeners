package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Product Family use
 * to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/04/2016 11:31:27
 *
 */
public final class ProductFamilyQuery {
	/**
	 * deletes the product family by id.
	 */
	public static final String PRODUCT_FAMILY_DELETE_BY_ID = "DELETE FROM PRODUCT_FAMILY WHERE PRODUCT_FAMILY_ID = ?";

	/**
	 * gets a set of product family tuples based on page size and page number.
	 */
	public static final String PRODUCT_FAMILY_GET_PAGED = "SELECT  PRODUCT_FAMILY_ID, NAME, DESCRIPTION, RN  FROM "
			+ "(SELECT   PRODUCT_FAMILY_ID, NAME, DESCRIPTION,  row_number()   OVER (order by PRODUCT_FAMILY_ID)rn  FROM PRODUCT_FAMILY  )"
			+ " WHERE rn BETWEEN ? AND ? ORDER BY rn ";

	/**
	 * Updates the name and description of the product.
	 */
	public static final String PRUDUCT_FAMILY_UPDATE_BY_ID = "UPDATE PRODUCT_FAMILY SET NAME = ?, DESCRIPTION = ? WHERE PRODUCT_FAMILY_ID = ?";

	/**
	 * Creates a Product Family tuple (id, name, description).
	 */
	public static final String PRODUCT_FAMILY_CRATE = "INSERT INTO PRODUCT_FAMILY (NAME, DESCRIPTION) VALUES (?,?)";

	/** The Constant PRODUCT_FAMILY_CRATE_WITH_ID. */
	public static final String PRODUCT_FAMILY_CRATE_WITH_ID = "INSERT INTO PRODUCT_FAMILY (PRODUCT_FAMILY_ID, NAME, DESCRIPTION) VALUES (?,?,?)";

	/**
	 * Constant that defines the query for counting all rows in products.
	 */
	public static final String PRODUCT_FAMILY_COUNT = "SELECT COUNT(PRODUCT_FAMILY_ID) as TOTAL FROM PRODUCT_FAMILY";

	/**
	 * Constant that defines the query for retrieving a product family by id.
	 */
	public static final String PRODUCT_FAMILY_GET_BY_ID = "SELECT PRODUCT_FAMILY_ID, NAME, DESCRIPTION  FROM PRODUCT_FAMILY WHERE PRODUCT_FAMILY_ID = ?";

	/**
	 * Default Constructor.
	 */
	private ProductFamilyQuery() {
	}
}
