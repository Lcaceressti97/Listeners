package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.decommissioning.dto.ChannelDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class ChannelEntity. This class is linked to the MEA_CHANNELS db ASDCMMSSI
 * table
 * 
 * @author Laurent G. Caceres
 * @since 17/12/2024
 */

public class ChannelEntity extends EntityBase<ChannelDTO> {

	/** The core select. */
	private String _coreSelect;

	/**
	 * Instantiates a new channel entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ChannelEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM MEA_CHANNELS WHERE ID = ?";
	}

	protected List<ChannelDTO> fillList(ResultSet resultSet) throws PersistenceException {
		ChannelDTO dto;
		ArrayList<ChannelDTO> lista = new ArrayList<ChannelDTO>();
		try {
			while (resultSet.next()) {
				dto = new ChannelDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setName(resultSet.getString("NAME"));
				dto.setDescription(resultSet.getString("DESCRIPTION"));
				dto.setPayUpFrontNumber(resultSet.getLong("PAYUPFRONTNUMBER"));
				dto.setNonFiscalNote(resultSet.getLong("NONFISCALNOTE"));
				dto.setReserveSerialNumber(resultSet.getLong("RESERVESERIALNUMBER"));
				dto.setReleaseSerialNumber(resultSet.getLong("RELEASESERIALNUMBER"));
				dto.setInventoryDownload(resultSet.getLong("INVENTORYDOWNLOAD"));
				dto.setGenerateTrama(resultSet.getLong("GENERATETRAMA"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setCreated(resultSet.getDate("CREATED"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<ChannelDTO> getChannelById(final long id) throws PersistenceException {
		return executeSelectStatement(_coreSelect, id);
	}
}
