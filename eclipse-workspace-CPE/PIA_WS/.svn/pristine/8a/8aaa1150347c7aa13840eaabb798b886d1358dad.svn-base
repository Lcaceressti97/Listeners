package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.dto.Logbook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;

/**
 * The Class LogbookDAO.
 */
public class LogbookDAO extends AbstractDAO {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(LogbookDAO.class);

	/**
	 * Instantiates a new logbook dao.
	 *
	 * @param connection the connection
	 */
	public LogbookDAO(Connection connection) {
		super(connection);
	}

	/**
	 * Log.
	 *
	 * @param dto the dto
	 * @return true, if successful
	 */
	public boolean log(Logbook dto) {
		return false;
	}

	/**
	 * Encargado de insertar los logs del sistema.
	 *
	 * @param logbook the logbook
	 * @return true, if successful
	 * @throws DAOException the DAO exception
	 */
	public boolean create(Logbook logbook) throws DAOException {
		final String sql = "INSERT INTO EAF_LOG_LOGBOOK(LOG_USER, LOG_IP_ADDRESS, LOG_APP_ID, LOG_TYPE, LOG_MESSAGE, LOG_DATE) VALUES(?, ?, ?, ?, ?, SYSDATE)";
		PreparedStatement pstmt = null;
		try {
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, logbook.getUser());
			pstmt.setString(2, logbook.getIpAddress());
			pstmt.setLong(3, logbook.getLogAppId());
			pstmt.setString(4, logbook.getType());
			pstmt.setString(5, logbook.getMessage());
			return pstmt.execute();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al ingresar log.", e);
		} 
	}
}