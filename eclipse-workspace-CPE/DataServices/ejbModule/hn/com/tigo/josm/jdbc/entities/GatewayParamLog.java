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
 * The GatewayParamLog class is a entity that store the additional parameters
 * information.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 9/07/2015 10:33:04 AM 2015
 */
public class GatewayParamLog extends EntityBase<GatewayParamLog> {

	/** Attribute that determine a Constant of QUERY_INSERT. */
	public static final String QUERY_INSERT = "INSERT INTO GATEWAY_PARAM_LOG (ID, PARAMETER_NAME, PARAMETER_VALUE, DETAIL_LOG_ID, PARAMETER_TYPE, LOGDATE) values (SEQ_GATEWAY_PARAM_LOG.nextval,?,?,?,?,?)";

	/** Attribute that determine the entity identifier as primary key. */
	private long id;

	/** Attribute that determine the additional parameter name. */
	private String parameterName;

	/** Attribute that determine the additional parameter value. */
	private String parameterValue;

	/** Attribute that determine the additional parameter type (IN, OUT). */
	private String parameterType;

	/** Attribute that determine logDate. */
	private long logDate;

	/**
	 * Attribute that determine the gatewayLogDetail entity associate as foreign
	 * key.
	 */
	private GatewayLogDetail gatewayLogDetail;

	/**
	 * Instantiates a new gateway param log.
	 */
	public GatewayParamLog() {

	}

	/**
	 * Constructor method that instantiates a new GatewayParamLog entity.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public GatewayParamLog(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Method responsible to gets the identifier entity.
	 * 
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * Method responsible to sets the identifier entity.
	 * 
	 * @param id
	 *            the new id
	 */
	public void setId(final long id) {
		this.id = id;
	}

	/**
	 * Method responsible to gets the additional parameter name.
	 * 
	 * @return the parameter name
	 */
	public String getParameterName() {
		return parameterName;
	}

	/**
	 * Method responsible to sets the additional parameter name.
	 * 
	 * @param parameterName
	 *            the new parameter name
	 */
	public void setParameterName(final String parameterName) {
		this.parameterName = parameterName;
	}

	/**
	 * Method responsible to gets the additional parameter value.
	 * 
	 * @return the parameter value
	 */
	public String getParameterValue() {
		return parameterValue;
	}

	/**
	 * Method responsible to sets the additional parameter value.
	 * 
	 * @param parameterValue
	 *            the new parameter value
	 */
	public void setParameterValue(final String parameterValue) {
		this.parameterValue = parameterValue;
	}

	/**
	 * Method responsible to gets the additional parameter type indicating if is
	 * Input or Output.
	 * 
	 * @return the parameter type
	 */
	public String getParameterType() {
		return parameterType;
	}

	/**
	 * Sets the parameter type.
	 * 
	 * @param parameterType
	 *            the new parameter type
	 */
	public void setParameterType(final String parameterType) {
		this.parameterType = parameterType;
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
	 * Gets the gateway log detail.
	 * 
	 * @return the gateway log detail
	 */
	public GatewayLogDetail getGatewayLogDetail() {
		return gatewayLogDetail;
	}

	/**
	 * Sets the gateway log detail.
	 * 
	 * @param gatewayLogDetail
	 *            the new gateway log detail
	 */
	public void setGatewayLogDetail(final GatewayLogDetail gatewayLogDetail) {
		this.gatewayLogDetail = gatewayLogDetail;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<GatewayParamLog> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<GatewayParamLog> result = new ArrayList<GatewayParamLog>();

		try {
			while (resultSet.next()) {
				final GatewayParamLog gatewayParamLog = new GatewayParamLog();
				gatewayParamLog.setId(resultSet.getLong("ID"));
				gatewayParamLog.setParameterName(resultSet.getString("PARAMETER_NAME"));
				gatewayParamLog.setParameterValue(resultSet.getString("PARAMETER_VALUE"));
				gatewayParamLog.setLogDate(resultSet.getLong("LOGDATE"));
				result.add(gatewayParamLog);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Method responsible to create the sql parameters necessary for entity's
	 * query.
	 * 
	 * @param detailId
	 *            the detail id
	 * @return the object[]
	 */
	public Object[] createSQLParameters(final long detailId) {
		final Object[] params = { this.parameterName, this.parameterValue, detailId, this.parameterType, this.logDate };
		return params;
	}

}
