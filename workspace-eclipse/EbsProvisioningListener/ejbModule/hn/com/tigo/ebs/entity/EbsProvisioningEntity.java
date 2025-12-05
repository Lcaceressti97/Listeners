package hn.com.tigo.ebs.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.ebs.dto.EbsProvisioningDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class EbsProvisioningEntity. This class is linked to the EBS_VT_PROVISIONING
 * db BSIM table
 * 
 * @author Laurent G. Caceres
 * @since 13/12/2024
 */

public class EbsProvisioningEntity extends EntityBase<EbsProvisioningDTO> {

    private String _coreSelect;
    private String _coreUpdateStatus;
    private String _coreUpdateRetry;

    public EbsProvisioningEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreSelect = "SELECT * FROM STCINVENTORY.EBS_VT_PROVISIONING WHERE STATUS = 'P' AND TRUNC(CREATION_DATE) = TRUNC(SYSDATE)";
        _coreUpdateStatus = "UPDATE STCINVENTORY.EBS_VT_PROVISIONING SET STATUS = ?, PROVISIONING_DATE = SYSDATE, QUANTITY_LINES = ?, DETAIL = ?, RESULT = ?, RETRY_NUMBER = ? WHERE ID = ?";
        _coreUpdateRetry = "UPDATE STCINVENTORY.EBS_VT_PROVISIONING SET RETRY_NUMBER = COALESCE(RETRY_NUMBER, 0) + 1 WHERE ID = ?";
    }

    @Override
    protected List<EbsProvisioningDTO> fillList(ResultSet resultSet) throws PersistenceException {
        EbsProvisioningDTO dto;
        ArrayList<EbsProvisioningDTO> lista = new ArrayList<>();
        try {
            while (resultSet.next()) {
                dto = new EbsProvisioningDTO();
                dto.setId(resultSet.getLong("ID"));
                dto.setFileId(resultSet.getLong("FILE_ID"));
                dto.setFileDate(resultSet.getDate("FILE_DATE"));
                dto.setStatus(resultSet.getString("STATUS"));
                dto.setDescription(resultSet.getString("DESCRIPTION"));
                dto.setProvisioningDate(resultSet.getDate("PROVISIONING_DATE"));
                dto.setQuantityLines(resultSet.getInt("QUANTITY_LINES"));
                dto.setDetail(resultSet.getString("DETAIL"));
                dto.setResult(resultSet.getString("RESULT"));
                dto.setCreationDate(resultSet.getDate("CREATION_DATE"));
                dto.setRetryNumber(resultSet.getInt("RETRY_NUMBER"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<EbsProvisioningDTO> getEbsProvisioning() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }

    public final void updateStatus(final String status, final int quantity, final String detail, final String result, final int retryNumber, final long id)
            throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatus, status, quantity, detail, result, retryNumber, id);
    }

    public final void incrementRetryNumber(final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateRetry, id);
        System.out.println("Rows affected by incrementRetryNumber: " + id);

    }
}
