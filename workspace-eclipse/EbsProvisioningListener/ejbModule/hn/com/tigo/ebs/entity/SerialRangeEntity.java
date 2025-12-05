package hn.com.tigo.ebs.entity;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import hn.com.tigo.ebs.dto.SerialRangeDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import oracle.jdbc.OracleTypes;

/**
 * Class SerialRangeEntity. This class is responsible for executing the stored
 * procedure sp_get_serial_range and mapping the results to SerialRange DTOs.
 * 
 * @author Laurent G. Caceres
 * @since 30/01/2025
 */
public class SerialRangeEntity extends EntityBase<SerialRangeDTO> {
	private static final String SP_GET_SERIAL_RANGE = "{CALL STCINVENTORY.sp_get_serial_range(?, ?)}";

	public SerialRangeEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	@Override
	protected List<SerialRangeDTO> fillList(ResultSet resultSet) throws PersistenceException {
		List<SerialRangeDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				// Validar que el FILE_ID coincida antes de agregar el rango
				long fileId = resultSet.getLong("FILE_ID");
				SerialRangeDTO dto = new SerialRangeDTO();
				dto.setFileId(fileId);
				dto.setLineId(resultSet.getLong("LINE_ID"));
				dto.setInitialRange(resultSet.getString("INITIAL_RANGE"));
				dto.setEndRange(resultSet.getString("END_RANGE"));
				lista.add(dto);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return lista;
	}

	public List<SerialRangeDTO> getSerialRanges(long fileId) throws PersistenceException {
		List<SerialRangeDTO> serialRanges = new ArrayList<>();
		try (Connection connection = getConnection();
				CallableStatement callableStatement = connection.prepareCall(SP_GET_SERIAL_RANGE)) {

			callableStatement.setLong(1, fileId);
			callableStatement.registerOutParameter(2, OracleTypes.CURSOR);

			callableStatement.execute();

			try (ResultSet resultSet = (ResultSet) callableStatement.getObject(2)) {
				serialRanges = fillList(resultSet);
				// Filtrar solo los rangos que corresponden al FILE_ID
				serialRanges = serialRanges.stream().filter(range -> range.getFileId() == fileId)
						.collect(Collectors.toList());
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return serialRanges;
	}
}
