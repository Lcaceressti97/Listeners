package hn.com.tigo.amsys.manager.entity;

import hn.com.tigo.amsys.manager.dto.TagDTO;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.AmsysLogRequest;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * MetaDataEntity manages the DTO of Metadata parameters.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 8/05/2018 03:58:51 PM 2018
 */
public class TagEntity extends EntityBase<TagDTO> {

	/** The _core select. */
	private String _coreSelect;

	/** The _core insert. */
	private String _coreInsert;

	/**
	 * Instantiates a new meta data entity.
	 *
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public TagEntity(SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT PKG_DTHPREPAGO.GETTAG('<PAIS>', <CLIENTE>) as tag FROM DUAL";
		_coreInsert = "INSERT into LOGRECARGAS (CLIENTE, IDPRODUCTO, TAG, STATUS, DURATION,POSITION , COMENTARIO, USERID, STARTDATE, ENDDATE, STATUSSE, GUID, IDERROR, ERRORSTR) Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected final ArrayList<TagDTO> fillList(ResultSet result) throws PersistenceException {
		TagDTO dto;
		ArrayList<TagDTO> lista = new ArrayList<TagDTO>();
		try {
			while (result.next()) {
				dto = new TagDTO();
				dto.setTag(result.getString("tag"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	/**
	 * Gets the tag.
	 *
	 * @param pais
	 *            the pais
	 * @param cliente
	 *            the cliente
	 * @return the tag
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public TagDTO getTag(String pais, String cliente) throws PersistenceException {
		String sql = _coreSelect;
		sql = sql.replace(AmsysConstantsDriver.CLIENTE, cliente);
		sql = sql.replace(AmsysConstantsDriver.PAIS, pais);
		List<TagDTO> list = executeSelectStatement(sql);

		if (list == null || list.size() == 0) {
			return null;
		}

		return list.get(0);
	}

	/**
	 * Insertlog.
	 *
	 * @param data
	 *            the data
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public void insertlog(AmsysLogRequest data) throws PersistenceException {
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
		Date date1 = null;
		try {
			date1 = formatter.parse(data.getStartDate());
		} catch (ParseException e) {
			date1 = null;
		}
		Date date2 = null;
		if (data.getEndDate() != null) {
			try {
				date1 = formatter.parse(data.getStartDate());
			} catch (ParseException e) {
				date1 = null;
			}
		}
		executeInsertStatement(_coreInsert, data.getCliente(), data.getIdproducto(), data.getTag(), data.getStatus(),
				data.getDuration(), data.getPosition(), data.getComentario(), data.getUserId(), date1, date2,
				data.getStatusSe(), data.getGuid(), data.getIdError(), data.getErrorStr());
	}

}
