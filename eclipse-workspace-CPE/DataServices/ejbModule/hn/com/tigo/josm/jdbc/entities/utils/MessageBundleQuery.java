/**
 * MessageBundleQuery.java
 * josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities.utils;

/**
 * Class that stores all the SQL statements that the entity Message Bundle use
 * to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 2016/02/12 16:36:00
 *
 */
public final class MessageBundleQuery {

	/**
	 * Constant that defines the insert statement for a message bundle.
	 */
	public static final String MESSAGEBUNDLE_INSERT = "INSERT INTO MESSAGE_BUNDLE (MESSAGE_TEXT, MESSAGE_FROM) VALUES (?,?)";

	/** The Constant MESSAGEBUNDLE_INSERT_WITH_ID. */
	public static final String MESSAGEBUNDLE_INSERT_WITH_ID = "INSERT INTO MESSAGE_BUNDLE (MESSAGE_ID,MESSAGE_TEXT, MESSAGE_FROM) VALUES (?,?,?)";

	/**
	 * Constant that define the query for getting one message bundle by its id.
	 */
	public static final String MESSAGEBUNDLE_GET_BY_ID = "SELECT MESSAGE_ID, MESSAGE_TEXT, MESSAGE_FROM FROM MESSAGE_BUNDLE WHERE MESSAGE_ID = ?";

	/**
	 * Constant that define the update statement of a message bundle by its id.
	 */
	public static final String MESSAGEBUNDLE_EDIT_BY_ID = "UPDATE MESSAGE_BUNDLE SET MESSAGE_TEXT = ?, MESSAGE_FROM = ? WHERE MESSAGE_ID = ?";

	/**
	 * Constant that defines the delete statement of a message bundle by its id.
	 */
	public static final String MESSAGEBUNDLE_DELETE_BY_ID = "DELETE MESSAGE_BUNDLE WHERE MESSAGE_ID = ?";

	/**
	 * Constant that defines the query for getting all the message bundle.
	 */
	public static final String MESSAGEBUNDLE_GET_ALL = "SELECT  MESSAGE_ID, MESSAGE_TEXT, MESSAGE_FROM FROM MESSAGE_BUNDLE ORDER BY MESSAGE_ID";

	/**
	 * Constant that defines the query for getting all the message bundles for
	 * associated with a product id.
	 */
	public static final String MESSAGEBUNDLE_GET_BY_PRODUCT_ID = "SELECT " + "	  A.MESSAGE_ID, A.MESSAGE_TEXT, A.MESSAGE_FROM " + "	FROM  "
			+ "	  MESSAGE_BUNDLE A " + "	  INNER JOIN PRODUCT_MESSAGE B ON A.MESSAGE_ID = B.MESSAGE_ID " + "	WHERE " + "	  B.PRODUCT_ID = ?";

	/** The Constant MESSAGEBUNDLE_GET_BY_MESSAGE_ID. */
	public static final String MESSAGEBUNDLE_GET_BY_MESSAGE_ID = "SELECT A.MESSAGE_ID, A.MESSAGE_TEXT, A.MESSAGE_FROM FROM MESSAGE_BUNDLE A "
			+ "WHERE A.MESSAGE_ID = ?";

	/**
	 * Default Constructor.
	 */
	private MessageBundleQuery() {
	}
}
