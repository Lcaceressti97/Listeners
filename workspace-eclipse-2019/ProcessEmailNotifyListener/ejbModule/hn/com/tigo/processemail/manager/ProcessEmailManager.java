package hn.com.tigo.processemail.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.processemail.dto.ParametersDTO;
import hn.com.tigo.processemail.dto.ProcessEmailNotifyDTO;
import hn.com.tigo.processemail.dto.ReportCycleDetailDTO;
import hn.com.tigo.processemail.dto.ReportDtaDTO;
import hn.com.tigo.processemail.dto.ReportInvoiceDTO;
import hn.com.tigo.processemail.entity.ParametersEntity;
import hn.com.tigo.processemail.entity.ProcessEmailNotifyEntity;
import hn.com.tigo.processemail.entity.ReportCycleDetailEntity;
import hn.com.tigo.processemail.entity.ReportCycleInvoicesDetailEntity;
import hn.com.tigo.processemail.entity.ReportDtaEntity;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see
 * @since 12-17-2019 04:33:45 PM 2018
 */
public class ProcessEmailManager extends SessionBase {

	public ProcessEmailManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}
	
	public HashMap<String, String> listAllParamByProcess(final long idProcess) throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByProcess(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ProcessEmailNotifyDTO> selectProcessEmailNotifyByStatus() throws PersistenceException {
		ProcessEmailNotifyEntity entity = null;
        try {
            entity = new ProcessEmailNotifyEntity(this);
            List<ProcessEmailNotifyDTO> response = entity.selectProcessEmailNotifyByStatus(0);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<ReportCycleDetailDTO> selectCycleNotifyDetail(final int idProcess,final boolean isExo) throws PersistenceException {
		ReportCycleDetailEntity entity = null;
        try {
            entity = new ReportCycleDetailEntity(this);
            List<ReportCycleDetailDTO> response = entity.selectCycleNotifyDetail(idProcess,isExo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<ReportInvoiceDTO> selectCycleInvoicesDetail(final String idProcess,final boolean isExo) throws PersistenceException {
		ReportCycleInvoicesDetailEntity entity = null;
        try {
            entity = new ReportCycleInvoicesDetailEntity(this);
            List<ReportInvoiceDTO> response = entity.selectCycleInvoiceDetail(idProcess,isExo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public void updateProcessEmailNotify(final int status, final String base64, final String uuid,final String error) throws PersistenceException {
		ProcessEmailNotifyEntity entity = null;
        try {
            entity = new ProcessEmailNotifyEntity(this);
            entity.updateProcessEmailNotify(status, base64, uuid,error);
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<ReportDtaDTO> selectProcessReportDTA(final long idProcess,final boolean isExo) throws PersistenceException {
		ReportDtaEntity entity = null;
        try {
            entity = new ReportDtaEntity(this);
            List<ReportDtaDTO> response = entity.selectProcessReportDTA(idProcess,isExo);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
}