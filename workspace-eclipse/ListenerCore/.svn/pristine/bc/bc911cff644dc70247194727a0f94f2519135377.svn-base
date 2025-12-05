package hn.com.tigo.core.bank.entity;

import hn.com.tigo.core.bank.dto.BankIncluAndExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BankIncluAndExcluEntity extends EntityBase<BankIncluAndExcluDTO> {

    
    private String _coreSelect;
    private String _coreInsert;
    private String _coreUpdate;
    private String _coreDelete;

    public BankIncluAndExcluEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,numpla,tiptra,anexo,numtar,fecemi,fecven,status FROM Bank_inclu_and_exclu ";
		_coreInsert = "INSERT INTO Bank_inclu_and_exclu (id, numpla,tiptra,anexo,numtar,fecemi,fecven,status) VALUES (?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE Bank_inclu_and_exclu SET status = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Bank_inclu_and_exclu WHERE id = ?";
	}

	@Override
	protected final ArrayList<BankIncluAndExcluDTO> fillList(ResultSet result) throws PersistenceException {
		BankIncluAndExcluDTO dto;
		ArrayList<BankIncluAndExcluDTO> lista = new ArrayList<BankIncluAndExcluDTO>();
		try {
			while(result.next()){
				dto = new BankIncluAndExcluDTO();
				dto.setId(result.getString("id"));
				dto.setNumpla(result.getString("numpla"));
				dto.setTiptra(result.getString("tiptra"));
				dto.setAnexo(result.getString("anexo"));
				dto.setNumtar(result.getString("numtar"));
				dto.setFecemi(result.getString("fecemi"));
				dto.setFecven(result.getString("fecven"));
				dto.setStatus(result.getLong("status"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BankIncluAndExcluDTO> selectBankIncluAndExclu(final String cycle) throws PersistenceException {
		String sql = _coreSelect + " where status=0 and cycle = ? order by CREATED, tiptra desc";
		return executeSelectStatement(sql, cycle);
	}

	public final BankIncluAndExcluDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<BankIncluAndExcluDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BankIncluAndExcluDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBankIncluAndExclu(final BankIncluAndExcluDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getId(), dto.getNumpla(),dto.getTiptra(),dto.getAnexo(),dto.getNumtar(),dto.getFecemi(),dto.getFecven(),dto.getStatus());
	}

	public final void updateBankIncluAndExclu(final String id, final int status) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,status, id);
	}

	public final void deleteBank_inclu_and_exclu(final BankIncluAndExcluDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
