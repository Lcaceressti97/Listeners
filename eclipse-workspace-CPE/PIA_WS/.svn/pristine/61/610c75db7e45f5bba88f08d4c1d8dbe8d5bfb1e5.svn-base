package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.dto.Session;
import hn.com.tigo.pia.ws.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The Class SessionDAO.
 */
public class SessionDAO extends AbstractDAO {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(SessionDAO.class);

	/**
	 * Instantiates a new session dao.
	 *
	 * @param connection the connection
	 */
	public SessionDAO(Connection connection) {
		super(connection);
	}

	/**
	 * Creates the.
	 *
	 * @param session the session
	 * @return the int
	 * @throws DAOException the DAO exception
	 */
	public int create(Session session) throws DAOException {
		final String sql = "INSERT INTO EAF_SES_SESSION( SES_TOKEN, SES_CREATED, SES_EXPIRES) VALUES(?, ?, ?)";
		PreparedStatement pstmt = null;
		try {
			pstmt = connection.prepareStatement(sql);

			pstmt.setString(1, session.getToken());
			pstmt.setTimestamp(2, new Timestamp(session.getCreatedMillis()));
			pstmt.setTimestamp(3, new Timestamp(session.getExpirationMillis()));

			return pstmt.executeUpdate();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al ingresar la sesión.", e);
		} 
		finally {
			ConnectionManager.close(pstmt);
		}
	}

	/**
	 * Find session.
	 *
	 * @param token the token
	 * @return true, if successful
	 * @throws DAOException the DAO exception
	 */
	public boolean findSession(String token) throws DAOException {
		boolean success=false;
		final String sql = "SELECT SES_ID, SES_TOKEN, SES_CREATED, SES_EXPIRES "+
						   "FROM EAF_SES_SESSION "+
						   "WHERE SES_TOKEN= ?  and SES_EXPIRES > SYSTIMESTAMP";

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, token);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				success= true;
			} else {
				success =false;
			}
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al consultar las sesiones.", e);
		} finally {
			ConnectionManager.close(rs, pstmt);
		}
		return success;
	}

	/**
	 * Find.
	 *
	 * @return the list
	 * @throws NotFoundException the not found exception
	 * @throws DAOException the DAO exception
	 */
	public List<Session> find() throws NotFoundException, DAOException {
		final String sql = "SELECT SES_ID, SES_TOKEN, SES_CREATED, SES_EXPIRES "+
						   "FROM EAF_SES_SESSION ";

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Session> result = new ArrayList<Session>();
		try {
			pstmt = this.connection.prepareStatement(sql);
			rs = pstmt.executeQuery();
			Session dto = null;
			while (rs.next()) {
				dto = new Session();
				dto.setIdSession(rs.getInt("SES_ID"));
				dto.setToken(rs.getString("SES_TOKEN"));
				dto.setCreatedMillis(rs.getTimestamp("SES_CREATED").getTime());
				dto.setExpirationMillis(rs.getTimestamp("SES_EXPIRES").getTime());
				result.add(dto);
			} 
			if (result.isEmpty())
				throw new NotFoundException("No se encontraron sesiones.");
			return result;
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al consultar las sesiones.", e);
		} finally {
			ConnectionManager.close(rs, pstmt);
		}
	}

	/**
	 * Delete expired sessions.
	 *
	 * @return the int
	 * @throws DAOException the DAO exception
	 */
	public int deleteExpiredSessions() throws DAOException {
		final String sql = "DELETE EAF_SES_SESSION " + "WHERE SES_EXPIRES < SYSTIMESTAMP ";
		PreparedStatement pstmt = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			return pstmt.executeUpdate();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al Eliminar las sesiones.", e);
		} finally {
			ConnectionManager.close(pstmt);
		}
	}

	/**
	 * Delete.
	 *
	 * @param token the token
	 * @return the int
	 * @throws DAOException the DAO exception
	 */
	public int delete(String token) throws DAOException {
		final String sql = "DELETE FROM EAF_SES_SESSION "+ "WHERE SES_TOKEN = ? ";
		PreparedStatement pstmt = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, token);
			return pstmt.executeUpdate();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al eliminar la sesión.", e);
		} finally {
			ConnectionManager.close(pstmt);
		}
	}
}
