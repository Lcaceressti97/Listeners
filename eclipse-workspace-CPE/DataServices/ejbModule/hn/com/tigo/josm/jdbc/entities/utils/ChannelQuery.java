/**
 * ChannelQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 *  
 * Class that stores all the SQL statements that the entity Channel use to create,
 * edit, delete and select data from the database.
 * @author Saul Villasenor
 * @version 1.0
 * @since	2016/02/12 16:36:00
 *
 */
public final class ChannelQuery {
	
	/**
	 *  Constant that defines the insert statement for a channel.	
	 */
	public static final String CHANNNEL_INSERT = "INSERT INTO CHANNEL (CHANNEL_ID,DESCRIPTION) VALUES (?,?)";
	
	/**
	 * Constant that define the query for getting one channel by its id.
	 */
	public static final String CHANNEL_GET_BY_ID = "SELECT CHANNEL_ID, DESCRIPTION FROM CHANNEL WHERE CHANNEL_ID = ?";
	
	/**
	 * Constant that define the update statement of a channel by its id.
	 */
	public static final String CHANNEL_EDIT_BY_ID = "UPDATE CHANNEL SET DESCRIPTION = ? WHERE CHANNEL_ID = ?";
	
	/**
	 * Constant that defines the delete statement of a channel by its id.
	 */
	public static final String CHANNEL_DELETE_BY_ID = "DELETE CHANNEL WHERE CHANNEL_ID = ?";

	
	/**
	 * Constant that defines the query for getting all the channels.
	 */
	public static final String CHANNEL_GET_ALL = "SELECT  CHANNEL_ID, DESCRIPTION FROM CHANNEL ORDER BY CHANNEL_ID";
		
	/**
	 * Default Constructor.
	 * */
	private ChannelQuery(){
	}
}
