/**
 * BPMVersionQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * 
 * Class that stores all the SQL statements that the entity BPMVersion use to create,
 * edit, delete and select data from the database.
 * @author Saul Villasenor
 * @version 1.0
 * @since	2016/02/12 16:36:00
 *
 */
public final class BPMVersionQuery {
	
	/**
	 *  Constant that defines the insert statement for a bpm version.	
	 */
	public static final String BPMVERSION_INSERT = "INSERT INTO BPM_VERSION "
			+ "(BPM_VERSION, BPM_XML, BPM_NAME) "
			+ "VALUES(?,?,?)";
	
	/**
	 * Constant that define an statement that updates the version of the bpm. Used in the import method of the data transfer component.
	 */
	public static final String BPMVERSION_UPDATE_VERSION_BY_ID = "UPDATE BPM_VERSION SET BPM_VERSION = ? WHERE BPM_VERSION_ID = ? ";
	
	/**
	 * Constant that define the query for getting one bpm version by its id.
	 */
	public static final String BPMVERSION_GET_BY_ID = "SELECT A.BPM_VERSION_ID, A.BPM_VERSION, A.BPM_XML, A.BPM_NAME, B.BPM_VERSION_CHILD_ID "
			+ " FROM BPM_VERSION A "
			+ " 		LEFT JOIN BPM_VERSION_MANAGER B ON A.BPM_VERSION_ID = B.BPM_VERSION_PARENT_ID "
			+ " WHERE A.BPM_VERSION_ID = ?";
	
	
	/**
	 * Constant that define the get all the current bpm versions query.
	 */
	public static final String BPMVERSION_GET_CURRENT_BPMS = "SELECT BPM_VERSION_ID, BPM_VERSION, BPM_XML, BPM_NAME, RN, '' AS BPM_VERSION_CHILD_ID "
														+" FROM "
														+ " (SELECT A.BPM_VERSION_ID, A.BPM_VERSION, A.BPM_XML, A.BPM_NAME, "
														+ "	row_number() over(order by A.BPM_VERSION_ID) AS RN FROM " 
														+ " BPM_VERSION A LEFT JOIN BPM_VERSION_MANAGER B ON A.BPM_VERSION_ID = B.BPM_VERSION_PARENT_ID " 
														+ " WHERE B.BPM_VERSION_PARENT_ID IS 	NULL) R "
														+ " WHERE R.RN  BETWEEN ? AND ?";
	
	
	
	/** Constant that define the query for counting all the bpms, only the current versions are considered.	 */
	public static final String BPMVERSION_COUNT_CURRENT_BPMS= "SELECT COUNT(A.BPM_VERSION_ID) AS TOTAL FROM " 
														+ " BPM_VERSION A LEFT JOIN BPM_VERSION_MANAGER B ON A.BPM_VERSION_ID = B.BPM_VERSION_PARENT_ID " 
														+ " WHERE B.BPM_VERSION_PARENT_ID IS 	NULL";

	/** Constant that define the query to get all the version of a specific bpm. */
	public static final String BPMVERSION_GET_ALL_VERSION_BY_ID = "SELECT " 
														+"  Z.BPM_VERSION_ID, Z.BPM_NAME, '' AS BPM_XML, Z.BPM_VERSION, '' AS BPM_VERSION_CHILD_ID"
														+" FROM "
														+"  BPM_VERSION Z "
														+"  INNER JOIN ( "
														+"        SELECT A.BPM_VERSION_PARENT_ID "
														+"        FROM BPM_VERSION_MANAGER A    "
														+"             START WITH A.BPM_VERSION_CHILD_ID = ? "
														+"             CONNECT BY PRIOR A.BPM_VERSION_PARENT_ID = A.BPM_VERSION_CHILD_ID "
														+"            ) Z2 ON Z.BPM_VERSION_ID = Z2.BPM_VERSION_PARENT_ID "
														+"   ORDER BY Z.BPM_VERSION_ID DESC";
	
	/**
	 * Constant that define the query to get all the bpm associated with a product family and an order type.
	 */
	public static final String BPMVERSION_GET_BY_PRODUCT_FAMILY_ORDER_TYPE = 
			" SELECT "+
			"  B.BPM_VERSION_ID, B.BPM_VERSION, B.BPM_XML, B.BPM_NAME, '' AS BPM_VERSION_CHILD_ID "+
			" FROM "+
			"  PRODUCT_BPM_VERSION A "+
			"  INNER JOIN BPM_VERSION B ON A.BPM_VERSION_ID = B.BPM_VERSION_ID "+
			" WHERE "+
			"  A.PRODUCT_FAMILY_ID = ? AND A.ORDER_TYPE = ? ";
	
	/**
	 * Constant that defines the delete statement by bpmVersion id.
	 */
	public static final String BPMVERSION_DELETE_BY_ID = 
			"DELETE FROM BPM_VERSION WHERE BPM_VERSION_ID = ? ";
	
	/**
	 * Default Constructor.
	 * */
	private BPMVersionQuery(){
	}
															
		
}
