package hn.com.tigo.printInvoice.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.core.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.core.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.core.invoice.entity.AccountBillEntity;
import hn.com.tigo.core.invoice.entity.ListenerDistFileResumeXmlEntity;
import hn.com.tigo.core.invoice.entity.ListenerProcessFileEntity;
import hn.com.tigo.core.invoice.entity.ListenerProcessFileResumeEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.DeptoMuniDTO;
import hn.com.tigo.printInvoice.dto.InvoiceList;
import hn.com.tigo.printInvoice.dto.InvoiceListResumeDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistResumeXmlDTO;
import hn.com.tigo.printInvoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.printInvoice.dto.NotifyPrintInvoiceDTO;
import hn.com.tigo.printInvoice.dto.PrintInvoiceFilesDTO;
import hn.com.tigo.printInvoice.entity.DeptoMuniEntity;
import hn.com.tigo.printInvoice.entity.InvoiceListEntity;
import hn.com.tigo.printInvoice.entity.InvoiceListResumeParamEntity;
import hn.com.tigo.printInvoice.entity.InvoicePrintListEntity;
import hn.com.tigo.printInvoice.entity.InvoiceProcessGroupEntity;
import hn.com.tigo.printInvoice.entity.InvoiceProcessPrintCanceledEntity;
import hn.com.tigo.printInvoice.entity.InvoiceProcessPrintEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistFileEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistFileResumeParamEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistFileXmlEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistPrintEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistPrintResumeEntity;
import hn.com.tigo.printInvoice.entity.ListenerDistPrintXmlEntity;
import hn.com.tigo.printInvoice.entity.ListenerProcessFileExoEntity;
import hn.com.tigo.printInvoice.entity.NotifyPrintInvoiceEntity;
import hn.com.tigo.printInvoice.entity.ParametersEntity;
import hn.com.tigo.printInvoice.entity.PrintInvoiceFilesEntity;

public class PrintInvoiceManager extends SessionBase {

	public PrintInvoiceManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public void insertFile(final PrintInvoiceFilesDTO dto) throws PersistenceException {
		PrintInvoiceFilesEntity entity = null;
		try {
			entity = new PrintInvoiceFilesEntity(this);
			entity.insertFile(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void insertFileGroup(final String idProcess, final String fileName, final long status, final String error)
			throws PersistenceException {
		InvoiceProcessGroupEntity entity = null;
		try {
			entity = new InvoiceProcessGroupEntity(this);
			entity.saveInvoiceProcessPrintGroup(idProcess, fileName, status, error);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerProcessFileResumeDTO> getListProcessFileResume(final long status) throws PersistenceException {
		ListenerProcessFileResumeEntity entity = null;
		try {
			entity = new ListenerProcessFileResumeEntity(this);
			List<ListenerProcessFileResumeDTO> response = entity.getAllListenerProcessFileResume(status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void UpdateProcessResume(final long status, final long id) throws PersistenceException {
		ListenerProcessFileResumeEntity entity = null;
		try {
			entity = new ListenerProcessFileResumeEntity(this);
			entity.updateListenerProcessFileResume(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateDist(final ListenerDistFileDTO dto, final long reProcess, final Boolean exo,
			final String fileName, final String depto, final String muni, final int pag_num)
			throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.updateDist(dto, reProcess, exo, fileName, depto, muni, pag_num);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateDistCanceled(final ListenerDistFileDTO dto, final long reProcess, final Boolean exo,
			final String fileName, final String depto, final String muni, final int pag_num)
			throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.updateDistCanceled(dto, reProcess, exo, fileName, depto, muni, pag_num);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateAllDist(final long isResume, final long reProcess, final long exo, final long idProcess,
			final String cycle, final String localidad, final String company) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			entity.updateAllDist(isResume, reProcess, exo, idProcess, cycle, localidad, company);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public DeptoMuniDTO getDeptoMuni(final String nombreDepto, final String nombreMuni) throws PersistenceException {
		DeptoMuniEntity entity = null;
		DeptoMuniDTO response = null;
		if (nombreDepto != null || nombreMuni != null) {
			try {
				entity = new DeptoMuniEntity(this);
				response = entity.getDeptoMuni(nombreDepto, nombreMuni);
			} catch (PersistenceException e) {
				throw new PersistenceException(e.getMessage());
			}
		}
		return response;
	}

	public DeptoMuniDTO getNombreDeptoMuni(final String CodDepto, final String CodMuni) throws PersistenceException {
		DeptoMuniEntity entity = null;
		DeptoMuniDTO response = null;
		try {
			entity = new DeptoMuniEntity(this);
			response = entity.getNombreDeptoMuni(CodDepto, CodMuni);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
		return response;
	}

	public DeptoMuniDTO getDepto(final String nombreDepto, final String nombreMuni) throws PersistenceException {
		DeptoMuniEntity entity = null;
		DeptoMuniDTO response = null;
		if (nombreDepto != null || nombreMuni != null) {
			try {
				entity = new DeptoMuniEntity(this);
				response = entity.getDeptoMuni(nombreDepto, nombreMuni);
			} catch (PersistenceException e) {
				throw new PersistenceException(e.getMessage());
			}
		}
		return response;
	}

	public void updateDistResume(final InvoiceProcessPrintListDTO dto, final long reProcess, final String fileName)
			throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			entity.updateDistResume(dto, reProcess, fileName);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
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

	public ListenerDistFileDTO getDistFileNormalByIdTransaction(final String idTransaction)
			throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalByIdTransaction(idTransaction);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileDTO getDistFileNormalByAcctCode(final String idProcess, final String acctCode,
			final String cycle, final long reProcess, final int routeId) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalByAcctCode(idProcess, acctCode, cycle, reProcess,
					routeId);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileDTO getDistFileNormalByAcctCodeAndCycle(final String acctCode, final String cycle,
			final long reprocess, final boolean isExo) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalByAcctCodeAndCycle(acctCode, cycle, reprocess,
					isExo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileDTO getDistFileNormalByAcctCodeAndCycle2(final String acctCode, final String cycle,
			final long reprocess, final boolean isExo) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalByAcctCodeAndCycle2(acctCode, cycle, reprocess,
					isExo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileDTO getDistFileNormalXmlByUuid(final String uuid, final boolean exo)
			throws PersistenceException {
		ListenerDistFileXmlEntity entity = null;
		try {
			entity = new ListenerDistFileXmlEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalByUuid(uuid, exo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileDTO getDistFileNormalXmlByAcctAndBillCycle(final String acctCode, final String cycle,
			final long reprocess, final boolean isExo) throws PersistenceException {
		ListenerDistFileXmlEntity entity = null;
		try {
			entity = new ListenerDistFileXmlEntity(this);
			ListenerDistFileDTO response = entity.getDistFileNormalXmlByAcctAndBillCycle(acctCode, cycle, reprocess,
					isExo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileResumeParamDTO getDistFileResumeByIdTransaction(final String noFactura)
			throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			ListenerDistFileResumeParamDTO response = entity.getDistFileResumeByIdTransaction(noFactura);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistFileResumeParamDTO getDistFileResumeXml(final String uuid) throws PersistenceException {
		ListenerDistFileResumeXmlEntity entity = null;
		try {
			entity = new ListenerDistFileResumeXmlEntity(this);
			ListenerDistFileResumeParamDTO response = entity.distResumeXmlByUuid(uuid);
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

	public ListenerProcessFileDTO getListProcessFileById(final long id, final Boolean exo) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			ListenerProcessFileDTO response = entity.getListProcessFileById(id, exo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerProcessFileDTO getListProcessFileByCycle(final String cycle, final boolean isExo)
			throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			ListenerProcessFileDTO response = entity.getListProcessFileByCycle(cycle, isExo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerProcessFileResumeDTO getListProcessFileResumeById(final long id) throws PersistenceException {
		ListenerProcessFileResumeEntity entity = null;
		try {
			entity = new ListenerProcessFileResumeEntity(this);
			ListenerProcessFileResumeDTO response = entity.getListenerProcessFileResumeById(id);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateProcess(final long status, final long id) throws PersistenceException {
		ListenerProcessFileEntity entity = null;
		try {
			entity = new ListenerProcessFileEntity(this);
			entity.updateProcess(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistFileDTO> getListDistFilePrint(final long idDist, final int thread, final int routeId,
			final long reProcess, final Boolean exo, final String companyCategory, final String billType,
			final String cycle) throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			List<ListenerDistFileDTO> response = entity.getListDistFilePrint(idDist, thread, routeId, reProcess, exo,
					companyCategory, billType, cycle);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistFileDTO> getListDistFilePrintCanceled(final long idDist, final int thread,
			final int routeId, final Boolean exo, final String companyCategory, final String billType)
			throws PersistenceException {
		ListenerDistFileEntity entity = null;
		try {
			entity = new ListenerDistFileEntity(this);
			List<ListenerDistFileDTO> response = entity.getListDistFilePrintCanceled(idDist, thread, routeId, exo,
					companyCategory, billType);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistFileResumeParamDTO> getListDistFileResume(final long idDist, final int thread,
			final long reProcess) throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			List<ListenerDistFileResumeParamDTO> response = entity.getDistFileResumePrint(idDist, thread, reProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistFileResumeParamDTO> getDistFileResumePrintByAcct(final long idDist, final int thread,
			final String acctCode, final String routeId) throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			List<ListenerDistFileResumeParamDTO> response = entity.getDistFileResumePrintByAcct(idDist, thread,
					acctCode, routeId);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistFileResumeParamDTO> getDistFileResumePrintByAcctAndGrupo(final long idDist,
			final int thread, final String acctCode, final String groupName, final String routeId)
			throws PersistenceException {
		ListenerDistFileResumeParamEntity entity = null;
		try {
			entity = new ListenerDistFileResumeParamEntity(this);
			List<ListenerDistFileResumeParamDTO> response = entity.getDistFileResumePrintByAcctAndGrupo(idDist, thread,
					acctCode, groupName, routeId);
			return response;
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

	public InvoiceProcessPrintListDTO selectInvoiceProcessPrintByStatus(final long status, final long type,
			final int routeId) throws PersistenceException {
		InvoiceProcessPrintEntity entity = null;
		try {
			entity = new InvoiceProcessPrintEntity(this);
			return entity.selectInvoiceProcessPrintByStatus(status, type, routeId);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public InvoiceProcessPrintListDTO selectInvoiceProcessPrintCanceledByStatus(final long status, final long type,
			final int routeId) throws PersistenceException {
		InvoiceProcessPrintCanceledEntity entity = null;
		try {
			entity = new InvoiceProcessPrintCanceledEntity(this);
			return entity.selectInvoiceProcessPrintByStatus(status, type, routeId);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<InvoiceProcessPrintListDTO> selectListPrintInvoice(final int idProcess, final int status,
			final int type) throws PersistenceException {
		InvoiceProcessPrintEntity entity = null;
		try {
			entity = new InvoiceProcessPrintEntity(this);
			return entity.selectListPrintInvoice(idProcess, status, type);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public InvoiceProcessPrintListDTO selectInvoiceProcessPrintByGroup(final long status) throws PersistenceException {
		InvoiceProcessPrintEntity entity = null;
		try {
			entity = new InvoiceProcessPrintEntity(this);
			return entity.selectInvoiceProcessPrintByGroup(status);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void saveInvoiceProcessPrint(final InvoiceProcessPrintDTO dto) throws PersistenceException {
		InvoiceProcessPrintEntity entity = null;
		try {
			entity = new InvoiceProcessPrintEntity(this);
			entity.saveInvoiceProcessPrint(dto);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateInvoiceProcessPrint(final long status, final String id, final long countFiles)
			throws PersistenceException {
		InvoiceProcessPrintEntity entity = null;
		try {
			entity = new InvoiceProcessPrintEntity(this);
			entity.updateInvoiceProcessPrint(status, id, countFiles);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateInvoiceProcessCanceledPrint(final long status, final String id, final long countFiles)
			throws PersistenceException {
		InvoiceProcessPrintCanceledEntity entity = null;
		try {
			entity = new InvoiceProcessPrintCanceledEntity(this);
			entity.updateInvoiceProcessPrint(status, id, countFiles);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public InvoiceListResumeDTO getInvoiceListResume(final long idProcess) throws PersistenceException {
		InvoiceListResumeParamEntity entity = null;
		try {
			entity = new InvoiceListResumeParamEntity(this);
			InvoiceListResumeDTO response = entity.getInvoiceListResume(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public InvoiceList getInvoiceListNormal(final long idProcess) throws PersistenceException {
		InvoiceListEntity entity = null;
		try {
			entity = new InvoiceListEntity(this);
			InvoiceList response = entity.getInvoiceListNormal(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	////////////////////////// LIST//////////////////////
	public InvoiceProcessPrintListDTO getListPrint() throws PersistenceException {
		InvoicePrintListEntity entity = null;
		try {
			entity = new InvoicePrintListEntity(this);
			InvoiceProcessPrintListDTO response = entity.getListPrint();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<InvoiceProcessPrintListDTO> getListPrintNormalByCycle(final String cycle, final String routeId)
			throws PersistenceException {
		InvoicePrintListEntity entity = null;
		try {
			entity = new InvoicePrintListEntity(this);
			List<InvoiceProcessPrintListDTO> response = entity.getListPrintNormalByCycle(cycle, routeId);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public InvoiceProcessPrintListDTO getCicloResumenByNormal(final String cycle, final String routeId)
			throws PersistenceException {
		InvoicePrintListEntity entity = null;
		try {
			entity = new InvoicePrintListEntity(this);
			InvoiceProcessPrintListDTO response = entity.getCicloResumenByNormal(cycle, routeId);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public InvoiceProcessPrintListDTO getCicloNormalByResume(final String cycle, final String routeId,
			final boolean isExo) throws PersistenceException {
		InvoicePrintListEntity entity = null;
		try {
			entity = new InvoicePrintListEntity(this);
			InvoiceProcessPrintListDTO response = entity.getCicloNormalByResumen(cycle, routeId, isExo);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistNormalPrintFile(final long idProcess, final String localidad,
			final String company) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistPrintFile(idProcess, localidad, company);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistExoPrintFile(final long idProcess, final String billingCycleId,
			final String localidad, final String company) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistExoPrintFile(idProcess, billingCycleId, localidad,
					company);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistResumePrintFile(final long idProcess, final String localidad,
			final long reProcess, final int type, final int processAccounts) throws PersistenceException {
		ListenerDistPrintResumeEntity entity = null;
		try {
			entity = new ListenerDistPrintResumeEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistResumePrintFile(idProcess, localidad, reProcess,
					type, processAccounts);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updatePrintListByIdProcess(final String uuid, final long status, final long report)
			throws PersistenceException {
		PrintInvoiceFilesEntity entity = null;
		try {
			entity = new PrintInvoiceFilesEntity(this);
			entity.updatePrintListByIdProcess(uuid, status, report);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistResumeXmlDTO getListDistResumeNoDirPrintXML(final long id) throws PersistenceException {
		ListenerDistPrintXmlEntity entity = null;
		try {
			entity = new ListenerDistPrintXmlEntity(this);
			ListenerDistResumeXmlDTO response = entity.getListDistResumeXml(id);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistResumeXmlDTO getXmlByCuentaAndCycle(final String cuenta, final String cycle)
			throws PersistenceException {
		ListenerDistPrintXmlEntity entity = null;
		try {
			entity = new ListenerDistPrintXmlEntity(this);
			ListenerDistResumeXmlDTO response = entity.getXmlByCuentaAndCycle(cuenta, cycle);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerDistResumeXmlDTO getXmlByIdResume(final long id) throws PersistenceException {
		ListenerDistPrintXmlEntity entity = null;
		try {
			entity = new ListenerDistPrintXmlEntity(this);
			ListenerDistResumeXmlDTO response = entity.getXmlByIdResume(id);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistNormalAnexos(final long idProcess, final String localidad,
			final String company) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistNormalAnexos(idProcess, localidad, company);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistExoAnexos(final long idProcess,final String billingCycleId, final String localidad,
			final String company, final String billCycle) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistExoAnexos(idProcess,billingCycleId, localidad, company, billCycle);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistNormalNoDirPrintFile(final long idProcess, final String localidad,
			final String company) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistPrintNoDirFile(idProcess, localidad, company);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistExoNoDirPrintFile(final long idProcess,final String billingCycleId, final String localidad,
			final String company, final String billCycle) throws PersistenceException {
		ListenerDistPrintEntity entity = null;
		try {
			entity = new ListenerDistPrintEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListExoPrintNoDirFile(idProcess,billingCycleId, localidad, company,
					billCycle);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ListenerDistPrintDTO> getListDistResumeAnexos(final long idProcess, final String localidad)
			throws PersistenceException {
		ListenerDistPrintResumeEntity entity = null;
		try {
			entity = new ListenerDistPrintResumeEntity(this);
			List<ListenerDistPrintDTO> response = entity.getListDistResumeAnexos(idProcess, localidad);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public NotifyPrintInvoiceDTO getNotifyPrintInvoice(final int status) throws PersistenceException {
		NotifyPrintInvoiceEntity entity = null;
		try {
			entity = new NotifyPrintInvoiceEntity(this);
			NotifyPrintInvoiceDTO response = entity.getNotify(status);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void UpdateNotify(final int status, final String emails, final String error, final int idProcess)
			throws PersistenceException {
		NotifyPrintInvoiceEntity entity = null;
		try {
			entity = new NotifyPrintInvoiceEntity(this);
			entity.updateNotify(status, emails, error, idProcess);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public ListenerProcessFileExoDTO getListenerProcessFileExoCycle(final long idProcess) throws PersistenceException {
		ListenerProcessFileExoEntity entity = null;
		try {
			entity = new ListenerProcessFileExoEntity(this);
			ListenerProcessFileExoDTO response = entity.getCycle(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}
