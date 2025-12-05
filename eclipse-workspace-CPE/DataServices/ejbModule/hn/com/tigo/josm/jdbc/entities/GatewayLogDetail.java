/**
 * GatewayLogDetail.java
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
import java.util.List;

/**
 * The persistent class for the GATEWAY_LOG_DETAIL database table.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 14/11/2014 10:22:28 AM 2014
 */
public class GatewayLogDetail extends EntityBase<GatewayLogDetail> {

	/** Attribute that determine a Constant of QUERY_INSERT. */
	public static final String QUERY_INSERT = "INSERT INTO GATEWAY_LOG_DETAIL (DETAIL_ID,TRANSACTION_ID, SUBSCRIBER_ID,PRODUCT_ID,QUANTITY,ORDER_TYPE,ADDITIONAL_INFO,DETAIL_RESP_CODE,DETAIL_RESP_DESC,LOGDATE) VALUES (SEQ_GATEWAY_LOG_DETAIL.nextval,?,?,?,?,?,?,?,?,?)";

	/** Attribute that determine detailId. */
	private long detailId;

	/** Attribute that determine additionalInfo. */
	private String additionalInfo;

	/** Attribute that determine orderType. */
	private String orderType;

	/** Attribute that determine productId. */
	private Long productId;

	/** Attribute that determine quantity. */
	private Integer quantity;

	/** Attribute that determine subscriberId. */
	private String subscriberId;

	/** Attribute that determine the detail reso code field. */
	private long detailResponseCode;

	/** Attribute that determine the detail resp desc field. */
	private String detailResponseDesc;

	/** Attribute that determine detailDate. */
	private long logDate;

	// bi-directional many-to-one association to GatewayLog
	/** Attribute that determine gatewayLog. */
	private GatewayLog gatewayLog;

	/** Attribute that determine gatewayParamLogs. */
	private List<GatewayParamLog> gatewayParamLogs;

	/**
	 * Instantiates a new gateway log detail.
	 */
	public GatewayLogDetail() {
	}

	/**
	 * Instantiates a new gateway log detail.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public GatewayLogDetail(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the detail id.
	 * 
	 * @return the detail id
	 */
	public long getDetailId() {
		return this.detailId;
	}

	/**
	 * Sets the detail id.
	 * 
	 * @param detailId
	 *            the new detail id
	 */
	public void setDetailId(final long detailId) {
		this.detailId = detailId;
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
	 * Gets the order type.
	 * 
	 * @return the order type
	 */
	public String getOrderType() {
		return this.orderType;
	}

	/**
	 * Sets the order type.
	 * 
	 * @param orderType
	 *            the new order type
	 */
	public void setOrderType(final String orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the product id.
	 * 
	 * @return the product id
	 */
	public Long getProductId() {
		return this.productId;
	}

	/**
	 * Sets the product id.
	 * 
	 * @param productId
	 *            the new product id
	 */
	public void setProductId(final Long productId) {
		this.productId = productId;
	}

	/**
	 * Gets the quantity.
	 * 
	 * @return the quantity
	 */
	public Integer getQuantity() {
		return this.quantity;
	}

	/**
	 * Sets the quantity.
	 * 
	 * @param quantity
	 *            the new quantity
	 */
	public void setQuantity(final Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * Gets the subscriber id.
	 * 
	 * @return the subscriber id
	 */
	public String getSubscriberId() {
		return this.subscriberId;
	}

	/**
	 * Sets the subscriber id.
	 * 
	 * @param subscriberId
	 *            the new subscriber id
	 */
	public void setSubscriberId(final String subscriberId) {
		this.subscriberId = subscriberId;
	}

	/**
	 * Gets the detail response code.
	 * 
	 * @return the detail res code
	 */
	public long getDetailResponseCode() {
		return detailResponseCode;
	}

	/**
	 * Sets the detail response code.
	 * 
	 * @param detailResoCode
	 *            the new detail response code
	 */
	public void setDetailResponseCode(final long detailResoCode) {
		this.detailResponseCode = detailResoCode;
	}

	/**
	 * Gets the detail response description.
	 * 
	 * @return the detail response description
	 */
	public String getDetailResponseDesc() {
		return detailResponseDesc;
	}

	/**
	 * Sets the detail response description.
	 * 
	 * @param detailRespDesc
	 *            the new detail response description
	 */
	public void setDetailResponseDesc(final String detailRespDesc) {
		this.detailResponseDesc = detailRespDesc;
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
	 * Gets the gateway log.
	 * 
	 * @return the gateway log
	 */
	public GatewayLog getGatewayLog() {
		return this.gatewayLog;
	}

	/**
	 * Sets the gateway log.
	 * 
	 * @param gatewayLog
	 *            the new gateway log
	 */
	public void setGatewayLog(final GatewayLog gatewayLog) {
		this.gatewayLog = gatewayLog;
	}

	/**
	 * Gets the gateway param logs.
	 * 
	 * @return the gateway param logs
	 */
	public List<GatewayParamLog> getGatewayParamLogs() {
		if (gatewayParamLogs == null) {
			gatewayParamLogs = new ArrayList<GatewayParamLog>();
		}
		return gatewayParamLogs;
	}

	/**
	 * Sets the gateway param logs.
	 * 
	 * @param gatewayParamLogs
	 *            the new gateway param logs
	 */
	public void setGatewayParamLogs(final List<GatewayParamLog> gatewayParamLogs) {
		this.gatewayParamLogs = gatewayParamLogs;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<GatewayLogDetail> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<GatewayLogDetail> result = new ArrayList<GatewayLogDetail>();

		try {
			while (resultSet.next()) {
				final GatewayLogDetail gatewayLogDetail = new GatewayLogDetail();
				gatewayLogDetail.setDetailId(resultSet.getLong("DETAIL_ID"));
				gatewayLogDetail.setAdditionalInfo(resultSet.getString("ADDITIONAL_INFO"));
				gatewayLogDetail.setDetailResponseCode(resultSet.getLong("DETAIL_RESP_CODE"));
				gatewayLogDetail.setDetailResponseDesc(resultSet.getString("DETAIL_RESP_DESC"));
				gatewayLogDetail.setLogDate(resultSet.getLong("LOGDATE"));
				gatewayLogDetail.setOrderType(resultSet.getString("ORDER_TYPE"));
				gatewayLogDetail.setProductId(resultSet.getLong("PRODUCT_ID"));
				gatewayLogDetail.setQuantity(resultSet.getInt("QUANTITY"));
				gatewayLogDetail.setSubscriberId(resultSet.getString("SUBSCRIBER_ID"));

				result.add(gatewayLogDetail);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return result;
	}

	/**
	 * Creates the sql parameters.
	 * 
	 * @param transactionId
	 *            the transaction id
	 * @return the object[]
	 */
	public Object[] createSQLParameters(final String transactionId) {
		final Object[] params = { transactionId, this.subscriberId, this.productId, this.quantity, this.orderType,
				this.additionalInfo, this.detailResponseCode, this.detailResponseDesc, this.logDate };
		return params;
	}

}