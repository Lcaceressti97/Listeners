/**
 * BPMVersionManagerQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity BpmVersionManager use to create,
 * edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 07/03/2016 18:25:22
 *
 */
public final class BPMVersionManagerQuery {
	
	/**
	 *  Constant that defines the insert statement for a bpm version manager.	
	 */
	public static final String BPMVERSIONMANAGER_INSERT = "INSERT INTO BPM_VERSION_MANAGER "
			+ "(BPM_VERSION_PARENT_ID, BPM_VERSION_CHILD_ID) "
			+ "VALUES(?,?)";
	
	/**
	 * Constant that defines the select statement that gets a bpm version manager record by the child id.
	 */
	public static final String BPMVERSIONMANAGER_GET_BY_CHILD = 
			"SELECT BPM_VERSION_PARENT_ID, BPM_VERSION_CHILD_ID "
			+ " FROM BPM_VERSION_MANAGER"
			+ " WHERE BPM_VERSION_CHILD_ID = ? ";
	
	/**
	 * Constant that defines the delete statement for bpm version manager by the child id.
	 */
	public static final String BPMVERSIONMANAGER_DELETE_BY_CHILD =
			"DELETE FROM BPM_VERSION_MANAGER WHERE BPM_VERSION_CHILD_ID = ? ";

	/**
	 * Default Constructor.
	 * */
	private BPMVersionManagerQuery(){
	}
	
		
}
