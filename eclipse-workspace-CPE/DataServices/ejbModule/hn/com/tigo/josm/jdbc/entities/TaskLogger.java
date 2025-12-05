package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.util.List;

/**
 * TaskLogger.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 18/05/2016 11:26:29 AM 2016
 */
public class TaskLogger  extends EntityBase<GatewayLog> {

	/** The Constant QUERY_INSERT_LOG. */
	public static final String QUERY_INSERT_LOG = "INSERT INTO TASK_LOGGER (TRANSACTION_ID, TASK_NAME, TIME) VALUES (?,?,?)";

	/** The transaction id. */
	private String transactionId;
	
	/** The task name. */
	private String taskName;
	
	/** The time. */
	private long time; 
	
	/**
	 * Instantiates a new task logger.
	 */
	public TaskLogger(){
		
		
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<GatewayLog> fillList(ResultSet arg0) throws PersistenceException {
		return null;
	}
	
	
	/**
	 * Instantiates a new task logger.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public TaskLogger(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/**
	 * Gets the transaction id.
	 *
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return transactionId;
	}
	
	/**
	 * Sets the transaction id.
	 *
	 * @param transactionId the new transaction id
	 */
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	/**
	 * Gets the task name.
	 *
	 * @return the task name
	 */
	public String getTaskName() {
		return taskName;
	}
	
	/**
	 * Sets the task name.
	 *
	 * @param taskName the new task name
	 */
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	
	/**
	 * Gets the time.
	 *
	 * @return the time
	 */
	public long getTime() {
		return time;
	}
	
	/**
	 * Sets the time.
	 *
	 * @param time the new time
	 */
	public void setTime(long time) {
		this.time = time;
	}

}
