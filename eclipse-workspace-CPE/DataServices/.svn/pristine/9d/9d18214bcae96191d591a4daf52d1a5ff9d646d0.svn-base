/**
 * DataTransferBpm.java
 * hn.com.tigo.josm.jdbc.entities
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The persistent class for the DATA_TRANSFER_BPM table.
 * @author Saul Villasenor
 * @version 1.0
 * @since 18/03/2016 10:59:07
 * 
 */
public class DataTransferBpm extends EntityBase<DataTransferBpm>  implements Serializable{

		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The id of the data transfer bpm.
	 */
	private long idDataTransferBpm;
	
	/**
	 * The Json Value that encapsulates all the data.
	 */
	private String jsonValue;
	
	/**
	 * The state of the transfer.
	 */
	private String state;
	
	/**
	 * The product Id of the bpm to transfer.
	 */
	private long idProduct;
	
		
	/**
	 * The order type.
	 */
	private String orderType;
	
	/**
	 * The Json value for the backup operation with all the data previous the import.
	 */
	private String backupJsonValue;
	
	/**
	 * The max valid date for a restore backup operation.
	 */
	private Timestamp maxValidRestoreDate; 
	
	/**
	 * Default constructor.
	 */
	public DataTransferBpm(){
		
	}
	
	/**
	 * Default constructor.
	 * @param  sessionBase
	 * 		the session Base.
	 * @throws PersistenceException 
	 * 	the persistence exception.
	 */
	public DataTransferBpm(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<DataTransferBpm> fillList(final ResultSet resultSet)
			throws PersistenceException {
		final List<DataTransferBpm> result = new ArrayList<>();
		try {
			while (resultSet.next()) {
				final DataTransferBpm data = new DataTransferBpm();				
				data.setIdDataTransferBpm(resultSet.getLong("DATA_TRANSFER_BPM_ID"));
				data.setIdProduct(resultSet.getLong("PRODUCT_ID"));
				data.setJSONValue(resultSet.getString("JSON_VALUE"));
				data.setOrderType(resultSet.getString("ORDER_TYPE"));
				data.setState(resultSet.getString("STATE"));
				data.setBackupJsonValue(resultSet.getString("JSON_BACKUP_VALUE"));
				data.setMaxValidRestoreDate(resultSet.getTimestamp("MAX_VALID_RESTORE_DATE"));
				
				result.add(data);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
		
	}

	/**
	 * Gets the id of the data transfer bpm.
	 * @return the idDataTransferBpm
	 */
	public long getIdDataTransferBpm() {
		return idDataTransferBpm;
	}

	/**
	 * Gets the JSON value of the data transfer bpm.
	 * @return the jSONValue
	 */
	public String getJSONValue() {
		return jsonValue;
	}

	/**
	 * Gets the state of the data transfer bpm.
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * Gets the product id of the data transfer bpm.
	 * @return the idProduct
	 */
	public long getIdProduct() {
		return idProduct;
	}

	

	/**
	 * Gets the order type of the data transfer bpm.
	 * @return the orderType
	 */
	public String getOrderType() {
		return orderType;
	}

	/**
	 * Sets the id of the data transfer bpm.
	 * @param idDataTransferBpm the idDataTransferBpm to set
	 */
	public void setIdDataTransferBpm(final long idDataTransferBpm) {
		this.idDataTransferBpm = idDataTransferBpm;
	}

	/**
	 * Sets the JSON value of the data transfer bpm.
	 * @param jsonValue the jsonValue to set
	 */
	public void setJSONValue(final String jsonValue) {
		this.jsonValue = jsonValue;
	}

	/**
	 * Sets the state of the data transfer bpm.
	 * @param state the state to set
	 */
	public void setState(final String state) {
		this.state = state;
	}

	/**
	 *Sets the product id of the data transfer bpm.
	 * @param idProduct the idProduct to set
	 */
	public void setIdProduct(final long idProduct) {
		this.idProduct = idProduct;
	}

	

	/**
	 * Sets the order type of the data transfer bpm.
	 * @param orderType the orderType to set
	 */
	public void setOrderType(final String orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the JSON backup value of the data transfer bpm.
	 * @return the backupJsonValue
	 */
	public String getBackupJsonValue() {
		return backupJsonValue;
	}

	/**
	 * Sets the JSON backup value of the data transfer bpm.
	 * @param backupJsonValue the backupJsonValue to set
	 */
	public void setBackupJsonValue(final String backupJsonValue) {
		this.backupJsonValue = backupJsonValue;
	}

	/**
	 * Gets the max valid restore date of the data transfer bpm.
	 * @return the maxValidRestoreDate
	 */
	public Timestamp getMaxValidRestoreDate() {
		return maxValidRestoreDate;
	}

	/**
	 * Sets the max valid restore date of the data transfer bpm.
	 * @param maxValidRestoreDate the maxValidRestoreDate to set
	 */
	public void setMaxValidRestoreDate(final Timestamp maxValidRestoreDate) {
		this.maxValidRestoreDate = maxValidRestoreDate;
	}

}
