package hn.com.tigo.core.da.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.core.da.dto.DABankDeleteAccountDTO;
import hn.com.tigo.core.da.dto.DABankFileIncluExcluDTO;
import hn.com.tigo.core.da.dto.DABankIncluExcluDTO;
import hn.com.tigo.core.da.dto.DABankProcessDTO;
import hn.com.tigo.core.da.dto.DABankProcessDetailPayDTO;
import hn.com.tigo.core.da.dto.DACardInfoDTO;
import hn.com.tigo.core.da.dto.DAConfigCyclesDTO;
import hn.com.tigo.core.da.dto.DADetailReprocessDTO;
import hn.com.tigo.core.da.dto.DAFieldStringDTO;
import hn.com.tigo.core.da.dto.DAGroupNoCardDTO;
import hn.com.tigo.core.da.dto.DAGroupPaymentDTO;
import hn.com.tigo.core.da.dto.DANoCardGroupPayDTO;
import hn.com.tigo.core.da.entity.DABankDeleteAccountEntity;
import hn.com.tigo.core.da.entity.DABankFileIncluExcluEntity;
import hn.com.tigo.core.da.entity.DABankIncluExcluEntity;
import hn.com.tigo.core.da.entity.DABankProcessDetailPayEntity;
import hn.com.tigo.core.da.entity.DABankProcessEntity;
import hn.com.tigo.core.da.entity.DACardInfoEntity;
import hn.com.tigo.core.da.entity.DAConfigCyclesEntity;
import hn.com.tigo.core.da.entity.DADetailReprocessEntity;
import hn.com.tigo.core.da.entity.DAGroupAcctCodeEntity;
import hn.com.tigo.core.da.entity.DAGroupNoCardEntity;
import hn.com.tigo.core.da.entity.DAGroupPaymentEntity;
import hn.com.tigo.core.da.entity.DALogsDAEntity;
import hn.com.tigo.core.da.entity.DANoCardGroupPayEntity;
import hn.com.tigo.core.da.entity.ParametersEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DAManager extends SessionBase {

	public DAManager(DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<DABankProcessDTO> selectDABankProcess(final long status) throws PersistenceException {
		DABankProcessEntity entity = null;
		try {
			entity = new DABankProcessEntity(this);
			return entity.selectDABankProcess(status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DACardInfoDTO> selectDACardInfo(final long status, final String cycle, final String processorBank)
			throws PersistenceException {
		DACardInfoEntity entity = null;
		try {
			entity = new DACardInfoEntity(this);
			return entity.selectDACardInfo(status, cycle, processorBank);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAFieldStringDTO> countDACardInfo(final long status, final String cycle, final String processorBank)
			throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			return entity.countDACardInfo(status, cycle, processorBank);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateStatusBankProcess(final long statusNew, final long statusOld, final String id)
			throws PersistenceException {
		DABankProcessEntity entity = null;
		try {
			entity = new DABankProcessEntity(this);
			entity.updateStatusBankProcess(statusNew, statusOld, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void insertBankProcessDetailPay(final String id, final String idBankProcess, final long status,
			final String acctcode, final String subscriberId, final String noCard, final String amount,
			final String commentPay, final String invoiceId, final long groupPayment, final String amountTax,
			final String expirationDate) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			entity.insertBankProcessDetailPay(id, idBankProcess, status, acctcode, subscriberId, noCard, amount,
					commentPay, invoiceId, groupPayment, amountTax, expirationDate);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void insertBankProcess(final DABankProcessDTO dto) throws PersistenceException {
		DABankProcessEntity entity = null;
		try {
			entity = new DABankProcessEntity(this);
			entity.insertBankProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateBankProcess(final DABankProcessDTO dto) throws PersistenceException {
		DABankProcessEntity entity = null;
		try {
			entity = new DABankProcessEntity(this);
			entity.updateBankProcess(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void insertGroupPayment1(final String idBankProcess, final long groupPayment, final String noCard)
			throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			entity.insertGroupPayment1(idBankProcess, groupPayment, noCard);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void insertGroupPayment0(final String idBankProcess, final long groupPayment) throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			entity.insertGroupPayment0(idBankProcess, groupPayment);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DANoCardGroupPayDTO> selectDANoCard(final String idBankProcess, final String groupPayment)
			throws PersistenceException {
		DANoCardGroupPayEntity entity = null;
		try {
			entity = new DANoCardGroupPayEntity(this);
			return entity.selectDANoCard(idBankProcess, groupPayment);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAGroupNoCardDTO> selectGroupNoCard(final String idBankProcess, final long groupPayment,
			final String noCard) throws PersistenceException {
		DAGroupNoCardEntity entity = null;
		try {
			entity = new DAGroupNoCardEntity(this);
			return entity.selectGroupNoCard(idBankProcess, groupPayment, noCard);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateGroupPayAcc(final String acctCodeSons, final String amountSons, final String taxAmountSons,
			final long groupPayment, final String noCard, final String idBankProcess) throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			entity.updateGroupPayAcc(acctCodeSons, amountSons, taxAmountSons, groupPayment, noCard, idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DAFieldStringDTO> selectDAGroupAcc(final String idBankProcess) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			return entity.selectDAGroupAcc(idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void insertGroupAcct(final String acctCode, final String idBankProcess) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			entity.insertGroupAcct(acctCode, idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DAGroupPaymentDTO> selectDAGroupPayment(final String idBankProcess, final long status)
			throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			return entity.selectDAGroupPayment(idBankProcess, status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public DAFieldStringDTO selectNameCardInfo(final String noCard, final String acctCode, final long status,
			final long groupPayment, final String processorBank) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			DAFieldStringDTO response = entity.selectNameCardInfo(noCard, acctCode, status, groupPayment,
					processorBank);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DABankIncluExcluDTO> selectDABankIncluExclu(final long status, final String cycle)
			throws PersistenceException {
		DABankIncluExcluEntity entity = null;
		try {
			entity = new DABankIncluExcluEntity(this);
			return entity.selectDABankIncluExclu(status, cycle);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void insertBankFileIncluExclu(final String id, final String fileNameDA, final String fileBase64)
			throws PersistenceException {
		DABankFileIncluExcluEntity entity = null;
		try {
			entity = new DABankFileIncluExcluEntity(this);
			entity.insertBankFileIncluExclu(id, fileNameDA, fileBase64);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateBankIncluExclu(final long newStatus, final String fileName, final long oldStatus,
			final String cycle) throws PersistenceException {
		DABankIncluExcluEntity entity = null;
		try {
			entity = new DABankIncluExcluEntity(this);
			entity.updateIncluExclu(newStatus, fileName, oldStatus, cycle);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateGroupAcct(final String acctCode, final String idBankProcess) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			entity.updateGroupAcct(acctCode, idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DABankProcessDTO> selectDABase64Bank(final long status) throws PersistenceException {
		DABankProcessEntity entity = null;
		try {
			entity = new DABankProcessEntity(this);
			return entity.selectDABase64Bank(status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAGroupPaymentDTO> selectDAAcctSons(final String acctFather, final long status,
			final String idBankProcess) throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			return entity.selectDAAcctSons(acctFather, status, idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateBankProcDetailPay(final String errorBank, final long newStatus, final String txIdPay,
			final String acctCode, final long oldStatus, final long groupPayment, final long retries)
			throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			entity.updateBankProcDetailPay(errorBank, newStatus, txIdPay, acctCode, oldStatus, groupPayment, retries);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateBankProcDetailPayByOne(final String errorBank, final long newStatus, final String txIdPay,
			final String acctCode, final long oldStatus, final long groupPayment, final String invoiceId,
			final String paymentSeq, final long retries) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			entity.updateBankProcDetailPayByOne(errorBank, newStatus, txIdPay, acctCode, oldStatus, groupPayment,
					invoiceId, paymentSeq, retries);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateBPDPByOne(final long newStatus, final String txIdPay, final String acctCode, final long oldStatus,
			final long groupPayment, final String invoiceId) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			entity.updateBPDPByOne(newStatus, txIdPay, acctCode, oldStatus, groupPayment, invoiceId);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DABankProcessDetailPayDTO> selectBankProcessDetailPay(final String acctCode, final long status,
			final String idBankProcess) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			return entity.selectBankProcessDetailPay(acctCode, status, idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DABankProcessDetailPayDTO> selectBankProcessRevert(final String idBankProcess, final long status)
			throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			return entity.selectBankProcessRevert(idBankProcess, status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAFieldStringDTO> countValidate(final String idBankProcess, final long status)
			throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			return entity.countValidate(idBankProcess, status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAFieldStringDTO> amountValidate(final String idBankProcess, final long status)
			throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			return entity.amountValidate(idBankProcess, status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void insertLogs(final String id, final int typeError, final String detailError, final String reference,
			final String srt) throws PersistenceException {
		DALogsDAEntity entity = null;
		try {
			entity = new DALogsDAEntity(this);
			entity.insertLogs(id, typeError, detailError, reference, srt);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DADetailReprocessDTO> selectDADReprocess(final String idReprocess, final String cycle)
			throws PersistenceException {
		DADetailReprocessEntity entity = null;
		try {
			entity = new DADetailReprocessEntity(this);
			return entity.selectDADReprocess(idReprocess, cycle);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DACardInfoDTO> selectDACIReprocess(final long status, final String cycle, final String processorBank,
			final String acctCode, final String subscriberId) throws PersistenceException {
		DACardInfoEntity entity = null;
		try {
			entity = new DACardInfoEntity(this);
			return entity.selectDACIReprocess(status, cycle, processorBank, acctCode, subscriberId);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DAConfigCyclesDTO> selectDAConfCycles(final String cyclecBS) throws PersistenceException {
		DAConfigCyclesEntity entity = null;
		try {
			entity = new DAConfigCyclesEntity(this);
			return entity.selectDAConfCycles(cyclecBS);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DABankDeleteAccountDTO> selectDABankDelAcct(final long status) throws PersistenceException {
		DABankDeleteAccountEntity entity = null;
		try {
			entity = new DABankDeleteAccountEntity(this);
			return entity.selectDABankDelAcct(status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateDeleteAccount(final long newStatus, final String id) throws PersistenceException {
		DABankDeleteAccountEntity entity = null;
		try {
			entity = new DABankDeleteAccountEntity(this);
			entity.updateDeleteAccount(newStatus, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void deleteLogs(final String reference) throws PersistenceException {
		DALogsDAEntity entity = null;
		try {
			entity = new DALogsDAEntity(this);
			entity.deleteLogs(reference);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void deleteGroupP(final String reference) throws PersistenceException {
		DAGroupPaymentEntity entity = null;
		try {
			entity = new DAGroupPaymentEntity(this);
			entity.deleteGroupP(reference);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void deleteGroupAcc(final String reference) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			entity.deleteGroupAcc(reference);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void deleteBPPayDetail(final String reference) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			entity.deleteBPPayDetail(reference);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DABankFileIncluExcluDTO> selectDAFileIncluExclu(final String id) throws PersistenceException {
		DABankFileIncluExcluEntity entity = null;
		try {
			entity = new DABankFileIncluExcluEntity(this);
			return entity.selectDAFileIncluExclu(id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateFileIncluExclu(final String fileBase64, final String id) throws PersistenceException {
		DABankFileIncluExcluEntity entity = null;
		try {
			entity = new DABankFileIncluExcluEntity(this);
			entity.updateFileIncluExclu(fileBase64, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DAFieldStringDTO> sumTotalGPByBP(final String idBankProcess) throws PersistenceException {
		DAGroupAcctCodeEntity entity = null;
		try {
			entity = new DAGroupAcctCodeEntity(this);
			return entity.sumTotalGPByBP(idBankProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<DABankProcessDetailPayDTO> selectApplyPayError(final String idBankProcess, final long status,
			final String errorBank) throws PersistenceException {
		DABankProcessDetailPayEntity entity = null;
		try {
			entity = new DABankProcessDetailPayEntity(this);
			return entity.selectApplyPayError(idBankProcess, status, errorBank);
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
}
