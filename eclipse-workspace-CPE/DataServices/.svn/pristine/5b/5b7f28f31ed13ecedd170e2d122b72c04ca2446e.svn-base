/**
 * DataTransferBpmQuery.java
 * hn.com.tigo.josm.jdbc.entities.utils
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities.utils;

import hn.com.tigo.josm.common.util.JOSMConstants;

/**
 *
 * Class that stores all the SQL statements that the entity DataTransferBpm use
 * to create, edit, delete and select data from the database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 18/03/2016 11:12:08
 * 
 */
public final class DataTransferBpmQuery {

	/**
	 * Constant that defines the insert statement for a new transfer.
	 */
	public static final String DATATRANSFERBPM_INSERT = "INSERT INTO DATA_TRANSFER_BPM (JSON_VALUE,"
			+ "STATE, PRODUCT_ID,ORDER_TYPE, MAX_VALID_RESTORE_DATE) VALUES (?,?,?,?,SYSDATE)";

	/**
	 * Constant that defines the get by id statement for an existing transfer.
	 */
	public static final String DATATRANSFERBPM_GET_BY_ID = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM " + " WHERE DATA_TRANSFER_BPM_ID = ?";

	/**
	 * Constant that defines the get by id statement for an existing transfer
	 * that match a product id, order type and state.
	 */
	public static final String DATATRANSFERBPM_GET_BY_PRODUCT_ORDERTYPE_STATE = "SELECT DATA_TRANSFER_BPM_ID,'' AS JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, '' AS JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM  "
			+ " WHERE (PRODUCT_ID = ? OR ? IS NULL) " + " AND (ORDER_TYPE = ? OR ? IS NULL) " + " AND  (STATE= ? OR ? IS NULL) "
			+ " ORDER BY MAX_VALID_RESTORE_DATE DESC ";

	/**
	 * Constant that defines the get by id statement for an existing transfer
	 * with an specific state.
	 */
	public static final String DATATRANSFERBPM_GET_BY_ID_STATE = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM "
			+ " WHERE DATA_TRANSFER_BPM_ID = ? AND STATE = ? ";

	/**
	 * Constant that defines the get by id statement for an existing transfer
	 * that is valid for the check method.
	 */
	public static final String DATATRANSFERBPM_GET_BY_ID_CHECK_VALID_STATE = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM "
			+ " WHERE DATA_TRANSFER_BPM_ID = ? AND STATE IN ('" + JOSMConstants.STATE_DATATRANSFER_OPEN + "','" + JOSMConstants.STATE_DATATRANSFER_CHECKED
			+ "') ";

	/**
	 * Constant that defines the get by id statement for an existing transfer
	 * that is valid for the restore method.
	 */
	public static final String DATATRANSFERBPM_GET_BY_ID_RESTORE_VALID_STATE_DATE = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM "
			+ " WHERE DATA_TRANSFER_BPM_ID = ? AND STATE ='" + JOSMConstants.STATE_DATATRANSFER_IMPORTED + "' ";

	/**
	 * Constant that defines the get by product and order type statement for an
	 * existing transfer that is valid for the check method.
	 */
	public static final String DATATRANSFERBPM_GET_BY_PRODUCT_ORDERTYPE_CHECK_VALID_STATE = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ " STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM DATA_TRANSFER_BPM "
			+ " WHERE PRODUCT_ID = ? AND ORDER_TYPE = ? AND STATE IN ('" + JOSMConstants.STATE_DATATRANSFER_OPEN + "','"
			+ JOSMConstants.STATE_DATATRANSFER_CHECKED + "') ";

	/**
	 * Constant that defines the update statement of a transfer.
	 */
	public static final String DATATRANSFERBPM_UPDATE = "UPDATE DATA_TRANSFER_BPM SET STATE = ?, JSON_VALUE = ?, JSON_BACKUP_VALUE = ?, MAX_VALID_RESTORE_DATE = ?  "
			+ " WHERE DATA_TRANSFER_BPM_ID = ?";

	/** The Constant DATATRANSFERBPM_UPDATE_JSON. */
	public static final String DATATRANSFERBPM_UPDATE_JSON = "UPDATE DATA_TRANSFER_BPM SET JSON_VALUE = ?, JSON_BACKUP_VALUE = ? WHERE DATA_TRANSFER_BPM_ID = ?";

	/**
	 * Constant that defines the delete statement for a transfer.
	 */
	public static final String DATATRANSFERBPM_DELETE = "DELETE FROM DATA_TRANSFER_BPM WHERE DATA_TRANSFER_BPM_ID = ? ";

	/**
	 * Constant that defines the get all statement for the data transfer Bpm.
	 */
	public static final String DATATRANSFERBPM_GET_ALL = "SELECT DATA_TRANSFER_BPM_ID, JSON_VALUE,"
			+ "STATE, PRODUCT_ID,ORDER_TYPE, JSON_BACKUP_VALUE, MAX_VALID_RESTORE_DATE " + " FROM  DATA_TRANSFER_BPM ";

	/**
	 * Default constructor.
	 */
	public DataTransferBpmQuery() {

	}

}
