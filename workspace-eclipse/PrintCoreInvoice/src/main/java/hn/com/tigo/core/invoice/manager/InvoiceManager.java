package hn.com.tigo.core.invoice.manager;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.core.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.dto.AutoConsumoTempDTO;
import hn.com.tigo.core.invoice.dto.CallCategoryDTO;
import hn.com.tigo.core.invoice.dto.ChargeCodeAutoConsumoDTO;
import hn.com.tigo.core.invoice.dto.ClientByGroupDTO;
import hn.com.tigo.core.invoice.dto.ConfigFileStatusDTO;
import hn.com.tigo.core.invoice.dto.GroupAccountDTO;
import hn.com.tigo.core.invoice.dto.GroupsDTO;
import hn.com.tigo.core.invoice.dto.InvoiceListB64;
import hn.com.tigo.core.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.dto.LogInvoiceProcessDTO;
import hn.com.tigo.core.invoice.dto.NotifySendingEcoFacturaDto;
import hn.com.tigo.core.invoice.entity.AccountBillEntity;
import hn.com.tigo.core.invoice.entity.AutoConsumoTempEntity;
import hn.com.tigo.core.invoice.entity.CallCategoryEntity;
import hn.com.tigo.core.invoice.entity.ChargeCodeAutoConsumoEntity;
import hn.com.tigo.core.invoice.entity.ClientByGroupEntity;
import hn.com.tigo.core.invoice.entity.ConfigFileStatusEntity;
import hn.com.tigo.core.invoice.entity.FilesCyclesTempEntity;
import hn.com.tigo.core.invoice.entity.GroupAccounEntity;
import hn.com.tigo.core.invoice.entity.GroupsEntity;
import hn.com.tigo.core.invoice.entity.InvoiceListB64Entity;
import hn.com.tigo.core.invoice.entity.InvoiceListEntity;
import hn.com.tigo.core.invoice.entity.InvoiceListParamEntity;
import hn.com.tigo.core.invoice.entity.InvoiceLogProcessEntity;
import hn.com.tigo.core.invoice.entity.ListenerDistFileEntity;
import hn.com.tigo.core.invoice.entity.ListenerDistFileResumeParamEntity;
import hn.com.tigo.core.invoice.entity.ListenerProcessFileEntity;
import hn.com.tigo.core.invoice.entity.LogInvoiceProcessEntity;
import hn.com.tigo.core.invoice.entity.NotifySendingEcoFacturaEntity;
import hn.com.tigo.core.invoice.entity.NotifyStatusEntity;
import hn.com.tigo.core.invoice.entity.ParametersEntity;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see 
 * @since 12-17-2019 04:33:45 PM 2018
 */
public class InvoiceManager extends SessionBase {

	public InvoiceManager(final DataSource dataSource) throws PersistenceException {
		 super(dataSource);
	}
	
	public CallCategoryDTO getCategory(final String category) throws PersistenceException {
		CallCategoryEntity entity = null;
		try {
			entity = new CallCategoryEntity(this);
			CallCategoryDTO response = entity.getCategory(category);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void UpdateSendingEcoFactura(final String status, final String uuid) throws PersistenceException {
		NotifySendingEcoFacturaEntity entity = null;
		try {
			entity = new NotifySendingEcoFacturaEntity(this);
			entity.UpdateSendingEcoFactura(status, uuid);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public GroupsDTO getGroupAccountByBillingAndCug(final String grupCug, final String billingAccount) throws PersistenceException {
		GroupsEntity entity = null;
        try {
            entity = new GroupsEntity(this);
            GroupsDTO response = entity.getGroupAccountByBillingAndCug(grupCug, billingAccount);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<ListenerDistFileResumeParamDTO> distResumePrintByIdProcess(final long idProcess, final int thread) throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			List<ListenerDistFileResumeParamDTO> response = entity.distResumePrintByIdProcess(idProcess, thread);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<GroupsDTO> getGroupAccountByBillingAccount(final String billingAccount) throws PersistenceException {
		GroupsEntity entity = null;
        try {
            entity = new GroupsEntity(this);
            List<GroupsDTO> response = entity.getGroupAccountByBillingAccount(billingAccount);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<GroupAccountDTO> getGroupAccountByGroupClient(final long groupClient) throws PersistenceException {
		GroupAccounEntity entity = null;
        try {
            entity = new GroupAccounEntity(this);
            List<GroupAccountDTO> response = entity.getGroupAccountByGroupClient(groupClient);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<InvoiceListB64> getInvoiceAcctCodeAndBillCycle(final String acctCode, final String billCycle) throws PersistenceException {
        InvoiceListParamEntity entity = null;
        try {
            entity = new InvoiceListParamEntity(this);
            List<InvoiceListB64> response = entity.getInvoiceAcctCodeAndBillCycle(acctCode, billCycle);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public String getInvoiceB64(final String uuid) throws PersistenceException {
        InvoiceListB64Entity entity = null;
        try {
            entity = new InvoiceListB64Entity(this);
            List<InvoiceListB64> response = entity.getInvoiceB64(uuid);
            if (response.isEmpty()) {
                return null;
            }
            return response.get(0).getInvoicebase64();
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public AccountBillDTO selectByIdIntegration(final String id) throws PersistenceException {
        AccountBillEntity entity = null;
        try {
            entity = new AccountBillEntity(this);
            AccountBillDTO response = entity.selectByIdIntegration(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public AccountBillDTO selectById(final long id) throws PersistenceException {
        AccountBillEntity entity = null;
        try {
            entity = new AccountBillEntity(this);
            AccountBillDTO response = entity.selectById(id);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<NotifySendingEcoFacturaDto> getSendEcoFactura(final String status) throws PersistenceException {
		NotifySendingEcoFacturaEntity entity = null;
		try {
			entity = new NotifySendingEcoFacturaEntity(this);
			List<NotifySendingEcoFacturaDto> response = entity.getSendEcoFactura(status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ClientByGroupDTO> getClientByIdGcAll(final long idGc) throws PersistenceException {
		ClientByGroupEntity entity = null;
		try {
			entity = new ClientByGroupEntity(this);
			List<ClientByGroupDTO> response = entity.getClientByIdGcAll(idGc);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public HashMap<String, String> listAllParam(final long idProcess) throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByProcess(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ListenerProcessFileDTO> getListProcessFile(final long status) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			List<ListenerProcessFileDTO> response = entity.getListProcessFile(status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ListenerProcessFileDTO> getListProcessFileResume(final long status) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			List<ListenerProcessFileDTO> response = entity.getListProcessFileResume(status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.saveDist(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void saveProcess(final ListenerProcessFileDTO dto) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			entity.saveProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateProcessResume(final ListenerProcessFileDTO dto) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			entity.updateProcessResume(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateProcessNotify(final long id) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			entity.updateProcessNotify(id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertLogInvoiceProcess(final LogInvoiceProcessDTO dto) throws PersistenceException {
		LogInvoiceProcessEntity entity = null;
		try {
			entity = new LogInvoiceProcessEntity(this);
			entity.insertLogInvoiceProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ListenerDistFileDTO> getListDistFile(final long idDist, final int thread) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			List<ListenerDistFileDTO> response = entity.getListDistFile(idDist, thread);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ListenerDistFileDTO> getListDistFileNotify(final long idProcess) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			List<ListenerDistFileDTO> response = entity.getListDistFileNotify(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateDistNotify(final long id) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.updateDistNotify(id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertNotifyStatus(final long id,final long statusEmail,final long statusSms,final long statusPrint, final String cycle, final String errorEmail, final String errorSms, final String errorPrint) throws PersistenceException {
		NotifyStatusEntity entity = null;
		try {
			entity = new NotifyStatusEntity(this);
			entity.insertNotifyStatus(id, statusEmail, statusSms, statusPrint,cycle,errorEmail,errorSms,errorPrint);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateDist(final ListenerDistFileDTO dto, final String subTotal, final String total) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.updateDist(dto, subTotal, total);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public String saveInvoice(final String voucherNo, final String cai, final String tax, final String invoiceId, final String company, final long idProcess, final String pdfInvoiceStringBase64, final BILLINFO objJson, final String responseVoucher, final String subTotal, final String cycle) throws PersistenceException, ParseException {
		InvoiceListEntity entity = null;
		try {
			entity = new InvoiceListEntity(this);
			return entity.saveInvoice(voucherNo, cai, tax, invoiceId, company, idProcess,
					pdfInvoiceStringBase64, objJson, responseVoucher, subTotal, cycle);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void saveInvoiceResume(final String voucherNo, final String cai, final String tax, final String invoiceId, final String company, final long idProcess, final String pdfInvoiceStringBase64, final BILLLIST.BILLINFO objJson, final String responseVoucher, final String subTotal, final String cycle) throws PersistenceException, ParseException {
		InvoiceListEntity entity = null;
		try {
			entity = new InvoiceListEntity(this);
			entity.saveInvoiceResume(voucherNo, cai, tax, invoiceId, company, idProcess,
					pdfInvoiceStringBase64, objJson, responseVoucher, subTotal, cycle);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void saveLog(final InvoiceLogProcessDTO dto) throws PersistenceException {
		InvoiceLogProcessEntity entity = null;
		try {
			entity = new InvoiceLogProcessEntity(this);
			entity.saveLog(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public ConfigFileStatusDTO getValidThread(final long id, final long status, final String thread) throws PersistenceException {
		ConfigFileStatusEntity entity = null;
		try {
			entity = new ConfigFileStatusEntity(this);
			ConfigFileStatusDTO response = entity.getValidThread(id, status, thread);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<ConfigFileStatusDTO> getValidAllThread(final long id, final long status) throws PersistenceException {
		ConfigFileStatusEntity entity = null;
		try {
			entity = new ConfigFileStatusEntity(this);
			List<ConfigFileStatusDTO> response = entity.getValidAllThread(id, status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateConfigFileStatus(final long status, final long id, final String thread) throws PersistenceException {
		ConfigFileStatusEntity entity = null;
		try {
			entity = new ConfigFileStatusEntity(this);
			entity.updateConfigFileStatus(status, id, thread);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	//================ AUTO CONSUMO
	
	public List<AutoConsumoTempDTO> selectAutoConsumoTemp() throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			List<AutoConsumoTempDTO> response = entity.selectAutoConsumoTemp();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<AutoConsumoTempDTO> selectAutoConsumoTempByDate(final String date) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			List<AutoConsumoTempDTO> response = entity.selectAutoConsumoTempByDate(date);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public ChargeCodeAutoConsumoDTO selectByItemName(final String itemName) throws PersistenceException {
		ChargeCodeAutoConsumoEntity entity = null;
		try {
			entity = new ChargeCodeAutoConsumoEntity(this);
			ChargeCodeAutoConsumoDTO response = entity.selectByItemName(itemName);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertAutoConsumoTemp(final AutoConsumoTempDTO dto) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			entity.insertAutoConsumoTemp(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateAutoConsumoTemp(final long status, final String message, final String id) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			entity.updateAutoConsumoTemp(status, message, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertCyclesTemp(final String path,final String cycle,final String thread) throws PersistenceException {
		FilesCyclesTempEntity entity = null;
		try {
			entity = new FilesCyclesTempEntity(this);
			entity.insertCyclesTemp(path,cycle,thread);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}
