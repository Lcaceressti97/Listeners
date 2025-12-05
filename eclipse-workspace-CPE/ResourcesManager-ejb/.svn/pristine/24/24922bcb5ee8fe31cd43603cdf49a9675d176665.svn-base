package com.millicom.rm.ejb.manager.util;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Map;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * AsyncReportUtil.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 18-oct-2016 0:30:59 2016
 */
public class AsyncReportUtil implements Serializable{
	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of logger. */
	private static final RMLogger logger = RMLoggerFactory.getLogger(AsyncReportUtil.class);
	
	/**
	 * Sets the query params.
	 *
	 * @param ps
	 *            the ps
	 * @param parametersPosition
	 *            the parameters position
	 * @throws SQLException
	 *             the SQL exception
	 */
	public static void setQueryParams(PreparedStatement ps, Map<Integer, Object> parametersPosition)
			throws SQLException {

		for (Map.Entry<Integer, Object> parameter : parametersPosition.entrySet()) {

			if (parameter.getValue() instanceof Date) {
				ps.setTimestamp(parameter.getKey(), new Timestamp(((Date) parameter.getValue()).getTime()));
			} else if (parameter.getValue() instanceof Integer) {
				ps.setInt(parameter.getKey(), (Integer) parameter.getValue());
			} else if (parameter.getValue() instanceof Long) {
				ps.setLong(parameter.getKey(), (Long) parameter.getValue());
			} else if (parameter.getValue() instanceof Double) {
				ps.setDouble(parameter.getKey(), (Double) parameter.getValue());
			} else if (parameter.getValue() instanceof Float) {
				ps.setFloat(parameter.getKey(), (Float) parameter.getValue());
			} else if (parameter.getValue() instanceof String) {
				ps.setString(parameter.getKey(), (String) parameter.getValue());
			}
		}
	}

}
