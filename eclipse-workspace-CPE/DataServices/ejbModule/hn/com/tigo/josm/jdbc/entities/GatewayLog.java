/**
 * GatewayLog.java
 * JOSM-jpa
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The persistent class for the GATEWAY_LOG database table.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com /> - Andres
 *         Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version
 * @see
 * @since 14/11/2014 10:22:43 AM 2014
 */
public class GatewayLog extends EntityBase<GatewayLog> {

	/** Attribute that determine a Constant of QUERY_INSERT. */
	public static final String QUERY_INSERT_LOG = "INSERT INTO GATEWAY_LOG (REQUEST_IP, CHANNEL, EXT_TRANSACTION_ID, COMMENTS, REQUEST_DATE_TIME, RESPONSE_CODE, RESPONSE_MESSAGE , ADDITIONAL_INFO, REQUEST_USER, TRANSACTION_ID, LOGDATE, HOST_IP) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

	/** The Constant QUERY_UPDATE. */
	public static final String QUERY_UPDATE_LOG = "UPDATE GATEWAY_LOG SET RESPONSE_CODE = ?, RESPONSE_MESSAGE = ? , RESPONSE_DATE_TIME = ? WHERE TRANSACTION_ID = ? ";

	/** Attribute that determine transactionId. */
	private String transactionId;

	/** Attribute that determine additionalInfo. */
	private String additionalInfo;

	/** Attribute that determine channel. */
	private Integer channel;

	/** Attribute that determine comments. */
	private String comments;

	/** Attribute that determine extTransactionId. */
	private String extTransactionId;

	/** Attribute that determine requestDateTime. */
	private Date requestDateTime;

	/** Attribute that determine requestIp. */
	private String requestIp;

	/** Attribute that determine requestUser. */
	private String requestUser;

	/** Attribute that determine responseCode. */
	private String responseCode;

	/** Attribute that determine responseDateTime. */
	private Date responseDateTime;

	/** Attribute that determine responseMessage. */
	private String responseMessage;

	/** Attribute that determine detailDate. */
	private long logDate;

	/** Attribute that determine hostIp. */
	private String hostIp;

	/** Attribute that determine gatewayLogDetails. */
	private List<GatewayLogDetail> gatewayLogDetails;

	/**
	 * Instantiates a new gateway log.
	 */
	public GatewayLog() {
	}

	/**
	 * Instantiates a new gateway log.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public GatewayLog(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the additional info.
	 * 
	 * @return the additional info
	 */
	public String getAdditionalInfo() {
		return this.additionalInfo;
	}

	/**
	 * Sets the additional info.
	 * 
	 * @param additionalInfo
	 *            the new additional info
	 */
	public void setAdditionalInfo(final String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	/**
	 * Gets the channel.
	 * 
	 * @return the channel
	 */
	public Integer getChannel() {
		return this.channel;
	}

	/**
	 * Sets the channel.
	 * 
	 * @param channel
	 *            the new channel
	 */
	public void setChannel(final Integer channel) {
		this.channel = channel;
	}

	/**
	 * Gets the comments.
	 * 
	 * @return the comments
	 */
	public String getComments() {
		return this.comments;
	}

	/**
	 * Sets the comments.
	 * 
	 * @param comments
	 *            the new comments
	 */
	public void setComments(final String comments) {
		this.comments = comments;
	}

	/**
	 * Gets the ext transaction id.
	 * 
	 * @return the ext transaction id
	 */
	public String getExtTransactionId() {
		return this.extTransactionId;
	}

	/**
	 * Sets the ext transaction id.
	 * 
	 * @param extTransactionId
	 *            the new ext transaction id
	 */
	public void setExtTransactionId(final String extTransactionId) {
		this.extTransactionId = extTransactionId;
	}

	/**
	 * Gets the request date time.
	 * 
	 * @return the request date time
	 */
	public Date getRequestDateTime() {
		return this.requestDateTime;
	}

	/**
	 * Sets the request date time.
	 * 
	 * @param requestDateTime
	 *            the new request date time
	 */
	public void setRequestDateTime(final Date requestDateTime) {
		this.requestDateTime = requestDateTime;
	}

	/**
	 * Gets the request ip.
	 * 
	 * @return the request ip
	 */
	public String getRequestIp() {
		return this.requestIp;
	}

	/**
	 * Sets the request ip.
	 * 
	 * @param requestIp
	 *            the new request ip
	 */
	public void setRequestIp(final String requestIp) {
		this.requestIp = requestIp;
	}

	/**
	 * Gets the request user.
	 * 
	 * @return the request user
	 */
	public String getRequestUser() {
		return this.requestUser;
	}

	/**
	 * Sets the request user.
	 * 
	 * @param requestUser
	 *            the new request user
	 */
	public void setRequestUser(final String requestUser) {
		this.requestUser = requestUser;
	}

	/**
	 * Gets the response code.
	 * 
	 * @return the response code
	 */
	public String getResponseCode() {
		return this.responseCode;
	}

	/**
	 * Sets the response code.
	 * 
	 * @param responseCode
	 *            the new response code
	 */
	public void setResponseCode(final String responseCode) {
		this.responseCode = responseCode;
	}

	/**
	 * Gets the response date time.
	 * 
	 * @return the response date time
	 */
	public Date getResponseDateTime() {
		return this.responseDateTime;
	}

	/**
	 * Sets the response date time.
	 * 
	 * @param responseDateTime
	 *            the new response date time
	 */
	public void setResponseDateTime(final Date responseDateTime) {
		this.responseDateTime = responseDateTime;
	}

	/**
	 * Gets the response message.
	 * 
	 * @return the response message
	 */
	public String getResponseMessage() {
		return this.responseMessage;
	}

	/**
	 * Sets the response message.
	 * 
	 * @param responseMessage
	 *            the new response message
	 */
	public void setResponseMessage(final String responseMessage) {
		this.responseMessage = responseMessage;
	}

	/**
	 * Gets the transaction id.
	 * 
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return this.transactionId;
	}

	/**
	 * Sets the transaction id.
	 * 
	 * @param transactionId
	 *            the new transaction id
	 */
	public void setTransactionId(final String transactionId) {
		this.transactionId = transactionId;
	}

	/**
	 * Gets the log date.
	 * 
	 * @return the log date
	 */
	public long getLogDate() {
		return logDate;
	}

	/**
	 * Sets the log date.
	 * 
	 * @param logDate
	 *            the new log date
	 */
	public void setLogDate(final long logDate) {
		this.logDate = logDate;
	}

	/**
	 * Gets the host ip.
	 * 
	 * @return the host ip
	 */
	public String getHostIp() {
		return hostIp;
	}

	/**
	 * Sets the host ip.
	 * 
	 * @param hostIp
	 *            the new host ip
	 */
	public void setHostIp(final String hostIp) {
		this.hostIp = hostIp;
	}

	/**
	 * Gets the gateway log details.
	 * 
	 * @return the gateway log details
	 */
	public List<GatewayLogDetail> getGatewayLogDetails() {
		return this.gatewayLogDetails;
	}

	/**
	 * Sets the gateway log details.
	 * 
	 * @param gatewayLogDetails
	 *            the new gateway log details
	 */
	public void setGatewayLogDetails(final List<GatewayLogDetail> gatewayLogDetails) {
		this.gatewayLogDetails = gatewayLogDetails;
	}

	/**
	 * Adds the gateway log detail.
	 * 
	 * @param gatewayLogDetail
	 *            the gateway log detail
	 * @return the gateway log detail
	 */
	public GatewayLogDetail addGatewayLogDetail(final GatewayLogDetail gatewayLogDetail) {
		getGatewayLogDetails().add(gatewayLogDetail);
		gatewayLogDetail.setGatewayLog(this);

		return gatewayLogDetail;
	}

	/**
	 * Removes the gateway log detail.
	 * 
	 * @param gatewayLogDetail
	 *            the gateway log detail
	 * @return the gateway log detail
	 */
	public GatewayLogDetail removeGatewayLogDetail(final GatewayLogDetail gatewayLogDetail) {
		getGatewayLogDetails().remove(gatewayLogDetail);
		gatewayLogDetail.setGatewayLog(null);

		return gatewayLogDetail;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<GatewayLog> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<GatewayLog> result = new ArrayList<GatewayLog>();

		try {
			while (resultSet.next()) {
				final GatewayLog gatewayLog = new GatewayLog();
				gatewayLog.setTransactionId(resultSet.getString("TRANSACTION_ID"));
				gatewayLog.setAdditionalInfo(resultSet.getString("ADDITIONAL_INFO"));
				gatewayLog.setChannel(resultSet.getInt("CHANNEL"));
				gatewayLog.setExtTransactionId(resultSet.getString("EXT_TRANSACTION_ID"));
				gatewayLog.setRequestIp(resultSet.getString("REQUEST_IP"));
				gatewayLog.setComments(resultSet.getString("COMMENTS"));
				gatewayLog.setRequestDateTime(resultSet.getDate("REQUEST_DATE_TIME"));
				gatewayLog.setResponseCode(resultSet.getString("RESPONSE_CODE"));
				gatewayLog.setResponseMessage(resultSet.getString("RESPONSE_MESSAGE"));
				gatewayLog.setRequestDateTime(resultSet.getDate("RESPONSE_DATE_TIME"));
				gatewayLog.setRequestUser(resultSet.getString("REQUEST_USER"));
				gatewayLog.setLogDate(resultSet.getLong("LOGDATE"));
				gatewayLog.setHostIp(resultSet.getString("HOST_IP"));
				result.add(gatewayLog);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return result;
	}

	/**
	 * Creates the sql parameters.
	 * 
	 * @return the object[]
	 */
	public Object[] createSQLParameters() {
		final Object[] params = { this.requestIp, this.channel, this.extTransactionId, this.comments,
				this.requestDateTime, this.responseCode, this.responseMessage,
				this.additionalInfo, this.requestUser, this.transactionId, this.logDate, this.hostIp };
		return params;
	}

	/**
	 * Creates the update sql parameters.
	 * 
	 * @return the object[]
	 */
	public Object[] createUpdateSQLParameters() {
		final Object[] params = { this.responseCode, this.responseMessage, this.responseDateTime, this.transactionId };
		return params;
	}

}