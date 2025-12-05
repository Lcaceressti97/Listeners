package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.PrintInvoiceFilesDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PrintInvoiceFilesEntity extends EntityBase<PrintInvoiceFilesDTO> {
	private String _coreInsert;
	private String _coreSelect;
	private String _coreUpdateListByIdProcess;

	public PrintInvoiceFilesEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreInsert = "INSERT INTO PRINT_INVOICE_FILES(TYPE,CYCLE,PRIMAYIDENTITY,FILEB64,EXTENSION,STATUS,ERROR,ID_DIST_FILE,FILENAME,TRANSACTION_ID) VALUES(?,?,?,?,?,?,?,?,?,?)";
		_coreUpdateListByIdProcess = "UPDATE INVOICE_PROCESS_PRINT SET STATUS=?,REPORT=? WHERE ID=?";
	}

	@Override
	protected final ArrayList<PrintInvoiceFilesDTO> fillList(ResultSet result) throws PersistenceException {
		PrintInvoiceFilesDTO dto;
		ArrayList<PrintInvoiceFilesDTO> lista = new ArrayList<PrintInvoiceFilesDTO>();
		try {
			while(result.next()){
				dto = new PrintInvoiceFilesDTO();
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public void insertFile(final PrintInvoiceFilesDTO dto) throws PersistenceException {
		 executeInsertStatement(_coreInsert,dto.getType(),dto.getCycle(),dto.getPrimaryIdentity(),dto.getFileB64(),dto.getExtension(),dto.getStatus(),dto.getError(),dto.getIdDistfile(),dto.getFileName(),dto.getTransactionId());
	}
	
	public void updatePrintListByIdProcess(final String uuid,final long status,final long report) throws PersistenceException {
		 executeInsertStatement(_coreUpdateListByIdProcess,status,report,uuid);
	}
}