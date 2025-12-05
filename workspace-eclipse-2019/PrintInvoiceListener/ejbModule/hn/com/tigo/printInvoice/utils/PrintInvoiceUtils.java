package hn.com.tigo.printInvoice.utils;

import java.io.InputStream;
import java.util.Scanner;

import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
import hn.com.tigo.printInvoice.dto.PrintInvoiceFilesDTO;

public class PrintInvoiceUtils {
	
	public PrintInvoiceFilesDTO contructPrintInvoice(final String type, final String cycle, final String primarIdentity,final String file,
			final String ext, final String status,final String error,final Long idDistfile,final String fileName,final String transactionId) {
		PrintInvoiceFilesDTO dto = new PrintInvoiceFilesDTO();
		dto.setType(type);
		dto.setCycle(cycle);
		dto.setPrimaryIdentity(primarIdentity);
		dto.setFileB64(file);
		dto.setExtension(ext);
		dto.setStatus(status);
		dto.setError(error);
		dto.setIdDistfile(idDistfile);
		dto.setFileName(fileName);
		dto.setTransactionId(transactionId);
		return dto;
	}
	
	public ListenerDistFileDTO contructDistDTOUpdate(ListenerDistFileDTO dist, String error, long status) {
		ListenerDistFileDTO dto = new ListenerDistFileDTO();
		dto.setId(dist.getId());
		dto.setIdDist(dist.getId());
		dto.setCreatedDate(dist.getCreatedDate());
		dto.setFileName(dist.getFileName());
		dto.setProcessDate(dist.getProcessDate());
		dto.setStatus(status);
		dto.setError(error);
		dto.setIdDist(dist.getIdDist());
		return dto;
	}
	
	public InvoiceProcessPrintListDTO contructDistResumeDTOUpdate(ListenerDistFileResumeParamDTO dist, String error, int status) {
		InvoiceProcessPrintListDTO dto = new InvoiceProcessPrintListDTO();
		dto.setId(String.valueOf((dist.getId())));
		dto.setStatus(status);
		dto.setError(error);
		return dto;
	}
	
	public InvoiceProcessPrintListDTO contructDistResumeDTOUpdate2(ListenerDistPrintDTO dist, String error, int status) {
		InvoiceProcessPrintListDTO dto = new InvoiceProcessPrintListDTO();
		dto.setId(String.valueOf((dist.getId())));
		dto.setStatus(status);
		dto.setError(error);
		return dto;
	}
	
	public String returnText(final InputStream inputStream, final boolean pathDir) {
        String xmlStr = " ";
        if (pathDir) {
            Scanner sc = new Scanner(inputStream);
            xmlStr = sc.useDelimiter("\\Z").next();
            sc.close();
        }
        return xmlStr;
    }
	
	public PrintInvoiceFilesDTO contructPrintInvoice(final String type, final String cycle, final String primarIdentity,final String file,
			final String ext, final String status,final String error,final String fileName,final String transactionId) {
		PrintInvoiceFilesDTO dto = new PrintInvoiceFilesDTO();
		dto.setType(type);
		dto.setCycle(cycle);
		dto.setPrimaryIdentity(primarIdentity);
		dto.setFileB64(file);
		dto.setExtension(ext);
		dto.setStatus(status);
		dto.setError(error);
		dto.setFileName(fileName);
		dto.setTransactionId(transactionId);
		return dto;
	}
	
}
