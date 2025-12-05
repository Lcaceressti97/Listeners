package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.dto.AppMenuDTO;
import hn.com.tigo.pia.dto.User;
import hn.com.tigo.pia.ws.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The Class AppMenuDAO.
 */
public class AppMenuDAO extends AbstractDAO {
	
	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AppMenuDAO.class);

	/**
	 * Instantiates a new app menu dao.
	 *
	 * @param connection the connection
	 */
	public AppMenuDAO(Connection connection) {
		super(connection);
	}

	/**
	 * Find app by user.
	 *
	 * @param user the user
	 * @return the array list
	 * @throws NotFoundException the not found exception
	 * @throws DAOException the DAO exception
	 */
	public List<AppMenuDTO> findAppByUser(User user) throws NotFoundException, DAOException {
		final String select = "SELECT M.MENU_ID, M.MENU_NAME, M.MENU_URL, M.PARENT_ID, M.MENU_STATUS, " +
				"M.MENU_ICON, M.MENU_ORDER, M.CREATED, M.CHANGED  FROM EAF_APP_MENU M WHERE M.MENU_STATUS=1 AND M.MENU_ID IN " +
				"(SELECT P.PRM_MENU_ID  FROM EAF_PERMISSION P INNER JOIN EAF_PROFILE F  " +
				"ON  P.PRM_PROFILE_ID=F.PROFILE_ID WHERE F.PROFILE_STATUS=1 AND F.PROFILE_ID=?) order by decode(parent_id,null,'0',parent_id) asc, menu_order";
		List<AppMenuDTO> lista = new ArrayList<AppMenuDTO>();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = connection.prepareStatement(select);
			pstmt.setString(1, user.getIdPerfil());
			rs = pstmt.executeQuery();
			while(rs.next()) {
				lista.add(populate(rs));
			}
			return lista;
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al consultar lista de menus por usuario.", e);
		}finally {
			ConnectionManager.close(rs, pstmt);
		}
	}

	/**
	 * Populate.
	 *
	 * @param rs the rs
	 * @return the app menu dto
	 * @throws SQLException the SQL exception
	 */
	private AppMenuDTO populate(ResultSet rs) throws SQLException {
		AppMenuDTO appTemp = new AppMenuDTO();
		appTemp.setMenuId(rs.getInt("MENU_ID"));
		appTemp.setMenuName(rs.getString("MENU_NAME"));
		appTemp.setParentId(rs.getString("PARENT_ID"));
		appTemp.setMenuOrder(rs.getLong("MENU_ORDER"));
		appTemp.setMenuUrl(rs.getString("MENU_URL"));
		appTemp.setMenuStatus(rs.getInt("MENU_STATUS"));
		appTemp.setMenuIcon(rs.getString("MENU_ICON"));
		appTemp.setCreated(rs.getDate("CREATED"));
		appTemp.setChanged(rs.getDate("CHANGED"));
		return appTemp;
	}
}
