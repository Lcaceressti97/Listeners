package hn.com.tigo.core.bank.entity;

import hn.com.tigo.core.bank.dto.DebitoAutomaticoCredDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table DebitoAutomaticoCred db BANK Class DebitoAutomaticoCredEntity.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class DebitoAutomaticoCredEntity extends EntityBase<DebitoAutomaticoCredDTO> {
    private final String _coreSelectByTcnfol;
    private final String _coreSelectByAccunt;

    public DebitoAutomaticoCredEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectByTcnfol = "SELECT tcnfol, account_code FROM DEBITO_AUTOMATICO_CREDOMATIC WHERE tcnfol=?";
        _coreSelectByAccunt = "SELECT tcnfol, account_code FROM DEBITO_AUTOMATICO_CREDOMATIC WHERE account_code=?";
    }

    @Override
    protected final ArrayList<DebitoAutomaticoCredDTO> fillList(ResultSet result) throws PersistenceException {
        DebitoAutomaticoCredDTO dto;
        ArrayList<DebitoAutomaticoCredDTO> lista = new ArrayList<DebitoAutomaticoCredDTO>();
        try {
            while (result.next()) {
                dto = new DebitoAutomaticoCredDTO();
                dto.setTcnfol(result.getString("tcnfol"));
                dto.setAccountCode(result.getString("account_code"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final DebitoAutomaticoCredDTO getBytcnfol(final String tcnfol) throws PersistenceException {
    	String sql = _coreSelectByTcnfol;
		List<DebitoAutomaticoCredDTO> tempDTO= executeSelectStatement(sql, tcnfol);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
    public final DebitoAutomaticoCredDTO getByAccountCode(final String accountCode) throws PersistenceException {
    	String sql = _coreSelectByAccunt;
		List<DebitoAutomaticoCredDTO> tempDTO= executeSelectStatement(sql, accountCode);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
}
