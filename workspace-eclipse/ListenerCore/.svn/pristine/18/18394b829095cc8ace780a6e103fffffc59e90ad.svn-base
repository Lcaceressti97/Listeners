package hn.com.tigo.core.bank.manager;


import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.core.bank.dto.BankFileDetailDTO;
import hn.com.tigo.core.bank.dto.BankFileIncluExcluDTO;
import hn.com.tigo.core.bank.dto.BankFileProcessDTO;
import hn.com.tigo.core.bank.dto.BankFileWriteDTO;
import hn.com.tigo.core.bank.dto.BankIncluAndExcluDTO;
import hn.com.tigo.core.bank.dto.BankPayTempDTO;
import hn.com.tigo.core.bank.dto.BanksDTO;
import hn.com.tigo.core.bank.dto.ConfigCyclesDTO;
import hn.com.tigo.core.bank.dto.DebitoAutomaticoCredDTO;
import hn.com.tigo.core.bank.dto.DeleteAccountDTO;
import hn.com.tigo.core.bank.dto.PendingFtpFileDTO;
import hn.com.tigo.core.bank.entity.BankExcluAutoPayEntity;
import hn.com.tigo.core.bank.entity.BankFileDetailEntity;
import hn.com.tigo.core.bank.entity.BankFileIncluExcluEntity;
import hn.com.tigo.core.bank.entity.BankFileProcessEntity;
import hn.com.tigo.core.bank.entity.BankFileWriteEntity;
import hn.com.tigo.core.bank.entity.BankIncluAndExcluEntity;
import hn.com.tigo.core.bank.entity.BankPayTempEntity;
import hn.com.tigo.core.bank.entity.BanksEntity;
import hn.com.tigo.core.bank.entity.ConfigCyclesEntity;
import hn.com.tigo.core.bank.entity.DebitoAutomaticoCredEntity;
import hn.com.tigo.core.bank.entity.DeleteAccountEntity;
import hn.com.tigo.core.bank.entity.ParametersEntity;
import hn.com.tigo.core.bank.entity.PendingFtpFileEntity;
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
public class BankManager extends SessionBase {

	public BankManager(final DataSource dataSource) throws PersistenceException {
		 super(dataSource);
	}
	
	public ConfigCyclesDTO selectByCyclecbs(final String cyclecbs) throws PersistenceException {
		ConfigCyclesEntity entity = null;
		try {
			entity = new ConfigCyclesEntity(this);
			ConfigCyclesDTO response = entity.selectByCyclecbs(cyclecbs);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public BanksDTO selectByName(final String name) throws PersistenceException {
		BanksEntity entity = null;
		try {
			entity = new BanksEntity(this);
			BanksDTO response = entity.selectByName(name);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<PendingFtpFileDTO> getAllPendindFile() throws PersistenceException {
		PendingFtpFileEntity entity = null;
		try {
			entity = new PendingFtpFileEntity(this);
			List<PendingFtpFileDTO> response = entity.getAll();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updatePendingFtpFile(final long status, final String error, final String uuid) throws PersistenceException {
		PendingFtpFileEntity entity = null;
		try {
			entity = new PendingFtpFileEntity(this);
			entity.updatePendingFtpFile(status, error, uuid);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertBankFileProcess(final BankFileProcessDTO dto) throws PersistenceException {
		BankFileProcessEntity entity = null;
		try {
			entity = new BankFileProcessEntity(this);
			entity.insertBankFileProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateBankFileProcess(final BankFileProcessDTO dto) throws PersistenceException {
		BankFileProcessEntity entity = null;
		try {
			entity = new BankFileProcessEntity(this);
			entity.updateBankFileProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertBankFileDetail(final BankFileDetailDTO dto) throws PersistenceException {
		BankFileDetailEntity entity = null;
		try {
			entity = new BankFileDetailEntity(this);
			entity.insertBankFileDetail(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertBankFileIncluExclu(final BankFileIncluExcluDTO dto) throws PersistenceException {
		BankFileIncluExcluEntity entity = null;
		try {
			entity = new BankFileIncluExcluEntity(this);
			entity.insertBankFileIncluExclu(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateBankIncluAndExclu(final String id, final int status) throws PersistenceException {
		BankIncluAndExcluEntity entity = null;
		try {
			entity = new BankIncluAndExcluEntity(this);
			entity.updateBankIncluAndExclu(id, status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<BankIncluAndExcluDTO> selectBankIncluAndExclu(final String cycle) throws PersistenceException {
        BankIncluAndExcluEntity entity = null;
		try {
	            entity = new BankIncluAndExcluEntity(this);
	            return entity.selectBankIncluAndExclu(cycle);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public List<BankFileWriteDTO> selectBankFileWrite(final long status) throws PersistenceException {
		BankFileWriteEntity entity = null;
		try {
	            entity = new BankFileWriteEntity(this);
	            return entity.selectBankFileWrite(status);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public void updateBankFileWrite(final long status, final String base64Final, final String error, final String id) throws PersistenceException {
		BankFileWriteEntity entity = null;
		try {
	            entity = new BankFileWriteEntity(this);
	            entity.updateBankFileWrite(status, base64Final, error, id);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public void updateBankFileWriteStatus(final long status, final String id) throws PersistenceException {
		BankFileWriteEntity entity = null;
		try {
	            entity = new BankFileWriteEntity(this);
	            entity.updateBankFileWriteStatus(status, id);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public void insertBankFileWrite(final BankFileWriteDTO dto) throws PersistenceException {
		BankFileWriteEntity entity = null;
		try {
			entity = new BankFileWriteEntity(this);
			entity.insertBankFileWrite(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<DeleteAccountDTO> getDeleteAccount() throws PersistenceException {
		DeleteAccountEntity entity = null;
		try {
	            entity = new DeleteAccountEntity(this);
	            return entity.getDeleteAccount();
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public void updateBankDeleteStatus(final String id, final String status) throws PersistenceException {
		DeleteAccountEntity entity = null;
		try {
	            entity = new DeleteAccountEntity(this);
	            entity.updateBankDeleteStatus(id, status);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public DebitoAutomaticoCredDTO getBytcnfol(final String tcnfol) throws PersistenceException {
		DebitoAutomaticoCredEntity entity = null;
		try {
			entity = new DebitoAutomaticoCredEntity(this);
			DebitoAutomaticoCredDTO response = entity.getBytcnfol(tcnfol);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public DebitoAutomaticoCredDTO getByAccountCode(final String accountCode) throws PersistenceException {
		DebitoAutomaticoCredEntity entity = null;
		try {
			entity = new DebitoAutomaticoCredEntity(this);
			DebitoAutomaticoCredDTO response = entity.getByAccountCode(accountCode);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public HashMap<String, String> listAllParam() throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			HashMap<String, String> response = entity.listAllParam();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<BankPayTempDTO> selectBankPayTemp(final String id, final int status) throws PersistenceException {
		BankPayTempEntity entity = null;
		try {
	            entity = new BankPayTempEntity(this);
	            return entity.selectBankPayTemp(id, status);
		} catch (PersistenceException e) {
	            throw new PersistenceException(e.getMessage());
		}
    }
	
	public void insertBankPayTemp(final BankPayTempDTO dto) throws PersistenceException {
		BankPayTempEntity entity = null;
		try {
			entity = new BankPayTempEntity(this);
			entity.insertBankPayTemp(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	public void updateBankPayTemp(final BankPayTempDTO dto) throws PersistenceException {
		BankPayTempEntity entity = null;
		try {
			entity = new BankPayTempEntity(this);
			entity.updateBankPayTemp(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	public void updateBankPayTempStatus(final BankPayTempDTO dto) throws PersistenceException {
		BankPayTempEntity entity = null;
		try {
			entity = new BankPayTempEntity(this);
			entity.updateBankPayTempStatus(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void saveBankExcluAutoPay(final String uuid,final String idBankProcess,final String trama, final long type) throws PersistenceException {
		BankExcluAutoPayEntity entity = null;
		try {
			entity = new BankExcluAutoPayEntity(this);
			entity.saveBankExcluAutoPay(uuid, idBankProcess, trama, type);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

}
