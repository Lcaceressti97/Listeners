package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.ParametersDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParametersEntity extends EntityBase<ParametersDTO> {
	private String _coreSelect;

	public ParametersEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CONFIG_PARAMETERS WHERE ID_APPLICATION=? OR ID_APPLICATION IN('1000','1001') OR NAME='SET_ARCREDIT-PREVBAL_RESUMEN'";
	}

	@Override
	protected final ArrayList<ParametersDTO> fillList(ResultSet result) throws PersistenceException {
		ParametersDTO dto;
		ArrayList<ParametersDTO> lista = new ArrayList<ParametersDTO>();
		try {
			while(result.next()){
				dto = new ParametersDTO();
				dto.setIdApplication(result.getLong("ID_APPLICATION"));
				dto.setName(result.getString("NAME"));
				dto.setValue(result.getString("VALUE"));
				dto.setDescription(result.getString("DESCRIPTION"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final HashMap<String,String> listAllParamByProcess(final long idProcess) throws PersistenceException {
		final HashMap<String,String> param = new HashMap<>();
		final List<ParametersDTO> list = executeSelectStatement(_coreSelect,idProcess);
		for (ParametersDTO parametersModel : list) {
			param.put(parametersModel.getName(), parametersModel.getValue());
		}
		return param;
	}
	
	public final ParametersDTO paramDayGenerateReport() throws PersistenceException {
		_coreSelect+="WHERE NAME='GENERATION_DAY_REPORT_EMAIL_ADDONS'";
		List<ParametersDTO> listParamDto = executeSelectStatement(_coreSelect);
		//paramDto=
		ParametersDTO paramDto = !listParamDto.isEmpty() ? listParamDto.get(0) : null;
		return paramDto;
	}
	
	public final ParametersDTO paramMonthReport() throws PersistenceException {
		_coreSelect+="WHERE NAME='MONTH_REPORT_ADDONS'";
		List<ParametersDTO> listParamDto = executeSelectStatement(_coreSelect);
		//paramDto=
		ParametersDTO paramDto = !listParamDto.isEmpty() ? listParamDto.get(0) : null;
		return paramDto;
	}

}