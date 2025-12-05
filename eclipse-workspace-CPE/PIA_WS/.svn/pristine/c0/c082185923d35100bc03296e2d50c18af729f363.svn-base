package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.dto.User;
import hn.com.tigo.pia.ws.db.ConnectionManager;
import hn.com.tigo.pia.ws.util.Encryption;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

/**
 * The Class UserDAO.
 */
public class UserDAO extends AbstractDAO {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(UserDAO.class);

	/**
	 * Instantiates a new user dao.
	 *
	 * @param connection the connection
	 */
	public UserDAO(Connection connection) {
		super(connection);
	}

	/**
	 * Find.
	 *
	 * @param user the user
	 * @return the user
	 * @throws NotFoundException the not found exception
	 * @throws DAOException the DAO exception
	 */
	public User find(User user) throws NotFoundException, DAOException {
		final String sql = "SELECT USR_LOGIN, USR_PASSWORD, USR_NAME, USR_TYPE, USR_EMAIL, USR_STATUS, USR_CREATED, USR_LAST_CHANGED, USR_IDDOC, USR_ADMINISTRATOR ,USR_PROFILE_ID "+
							"FROM EAF_USR_USER WHERE USR_LOGIN = ? ";

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, user.getLogin());
			rs = pstmt.executeQuery();
			User dto = null;
			if (rs.next()) {
				dto = new User();
				dto.setLogin(rs.getString("USR_LOGIN"));
				dto.setPassword(rs.getString("USR_PASSWORD"));
				dto.setName(rs.getString("USR_NAME"));
				dto.setType(rs.getString("USR_TYPE"));
				dto.setEmail(rs.getString("USR_EMAIL"));
				dto.setStatus(rs.getString("USR_STATUS"));
				dto.setCreated(rs.getDate("USR_CREATED"));
				dto.setLastChanged(rs.getDate("USR_LAST_CHANGED"));
				dto.setIdDoc(rs.getString("USR_IDDOC"));
				dto.setAdministrator(rs.getString("USR_ADMINISTRATOR"));
				dto.setIdPerfil(rs.getString("USR_PROFILE_ID"));
			} else {
				throw new NotFoundException("El usuario no existe.");
			}
			return dto;
		} catch (SQLException e) {
			throw new DAOException(e.getMessage(),e);
		} finally {
			ConnectionManager.close(rs, pstmt);
		}
	}

	/**
	 * Insert user dealer.
	 *
	 * @param name the name
	 * @param email the email
	 * @return true, if successful
	 * @throws DAOException the DAO exception
	 */
	public boolean insertUserDealer(String name, String email) throws DAOException {
		final String sql = "INSERT INTO EAF_USR_USER(USR_LOGIN, USR_PASSWORD, USR_NAME, USR_TYPE, USR_EMAIL, USR_STATUS, USR_CREATED, USR_LAST_CHANGED, USR_IDDOC, USR_ADMINISTRATOR, USR_PROFILE_ID)" +
						   " VALUES(?, ?, ?, ?, ?, ?, SYSDATE,'', ?, ?,?) ";
		PreparedStatement pstmt = null;
		Encryption encryp = new Encryption();
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, name);
			pstmt.setString(2, encryp.encrypt(name));
			pstmt.setString(3, name);
			pstmt.setString(4, "L");
			pstmt.setString(5, email);
			pstmt.setString(6, "A");
			pstmt.setString(7, "");
			pstmt.setString(8, "I");
			return pstmt.execute();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al ingresar usuario.", e);
		} finally {
			ConnectionManager.close(null, pstmt);
		}
	}

	/**
	 * Update password.
	 *
	 * @param login the login
	 * @param newPassword the new password
	 * @return true, if successful
	 * @throws DAOException the DAO exception
	 */
	public boolean updatePassword(String login, String newPassword) throws DAOException {
		final String sql = "UPDATE EAF_USR_USER SET USR_PASSWORD = ? WHERE USR_LOGIN = ? ";
		PreparedStatement pstmt = null;
		Encryption encryp = new Encryption();
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, encryp.encrypt(newPassword));
			pstmt.setString(2, login);
			return pstmt.execute();
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al actualizar contraseña de usuario.", e);
		} finally {
			ConnectionManager.close(null, pstmt);
		}
	}

	/**
	 * Find user password.
	 *
	 * @param login the login
	 * @return the string
	 * @throws NotFoundException the not found exception
	 * @throws DAOException the DAO exception
	 */
	public String findUserPassword(String login) throws NotFoundException, DAOException {
		final String sql = "SELECT USR_PASSWORD FROM EAF_USR_USER WHERE USR_LOGIN = ? ";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, login);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getString("USR_PASSWORD");
			} else {
				throw new NotFoundException("El usuario no existe.");
			}
		} catch (SQLException e) {
			throw new DAOException(e.getMessage(),e);
		} finally {
			ConnectionManager.close(rs, pstmt);
		}
	}

}
