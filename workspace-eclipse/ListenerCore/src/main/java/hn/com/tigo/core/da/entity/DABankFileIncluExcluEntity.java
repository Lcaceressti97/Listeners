package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DABankFileIncluExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DABankFileIncluExcluEntity extends EntityBase<DABankFileIncluExcluDTO> {

	private String _coreInsert;
	private String _coreSelect;
	private String _coreUpdate;

	public DABankFileIncluExcluEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreInsert = "INSERT INTO DA_BANK_FILE_INCLU_AND_EXCLU (ID, FILE_NAME_DA, FILEBASE64) VALUES (?,?,?) ";
		_coreSelect = "SELECT ID, CREATED, FILE_NAME_DA, FILEBASE64 FROM DA_BANK_FILE_INCLU_AND_EXCLU ";
		_coreUpdate = "UPDATE DA_BANK_FILE_INCLU_AND_EXCLU SET FILEBASE64 = ? ";
	}

	@Override
	protected List<DABankFileIncluExcluDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DABankFileIncluExcluDTO dto;
		ArrayList<DABankFileIncluExcluDTO> lista = new ArrayList<DABankFileIncluExcluDTO>();
		try {
			while (resultSet.next()) {
				dto = new DABankFileIncluExcluDTO();
				dto.setId(resultSet.getString("ID"));
				dto.setCreated(resultSet.getDate("CREATED"));
				dto.setFileNameDA(resultSet.getString("FILE_NAME_DA"));
				dto.setFileBase64(resultSet.getString("FILEBASE64"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void insertBankFileIncluExclu(final String id, final String fileNameDA, final String fileBase64)
			throws PersistenceException {
		executeUpdateStatement(_coreInsert, id, fileNameDA, fileBase64);
	}

	public final List<DABankFileIncluExcluDTO> selectDAFileIncluExclu(final String id) throws PersistenceException {
		String sql = _coreSelect + " WHERE ID = ? ORDER BY CREATED DESC ";
		return executeSelectStatement(sql, id);
	}

	public final void updateFileIncluExclu(final String fileBase64, final String id) throws PersistenceException {
		String sql = _coreUpdate + " WHERE ID = ? ";
		executeUpdateStatement(sql, fileBase64, id);
	}
}
