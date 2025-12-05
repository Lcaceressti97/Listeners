package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.ws.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;

/**
 * The Class ConfigIpDAO.
 */
public class ConfigIpDAO extends AbstractDAO {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ConfigIpDAO.class);

	/**
	 * Instantiates a new session dao.
	 *
	 * @param connection the connection
	 */
	public ConfigIpDAO(Connection connection) {
		super(connection);
	}

	/**
	 * Gets the url by ip.
	 *
	 * @param ip the ip
	 * @return the url by ip
	 * @throws NotFoundException the not found exception
	 * @throws DAOException the DAO exception
	 */
	public String getUrlByIp(final String ip) throws DAOException, NotFoundException {
		final String sql = "SELECT URL_PORTAL from EAF_CONFIG_IP WHERE IP_ADDRESS=? and STATUS=1";
		String url=null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = this.connection.prepareStatement(sql);
			pstmt.setString(1, ip);
			rs=pstmt.executeQuery();
			if (rs.next()) {
				url= rs.getString("URL_PORTAL") == null? null: rs.getString("URL_PORTAL").toString();
			} else {
				throw new NotFoundException("No existe configuración para esta Ip.");
			}
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al intentar obtener la Url del Portal.", e);
		} finally {
			ConnectionManager.close(pstmt);
		}
		return url;
	}

}
