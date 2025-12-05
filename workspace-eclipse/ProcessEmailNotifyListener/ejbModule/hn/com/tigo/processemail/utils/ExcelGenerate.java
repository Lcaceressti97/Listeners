package hn.com.tigo.processemail.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.codec.binary.Base64;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import hn.com.tigo.processemail.dto.ReportCycleDetailDTO;
import hn.com.tigo.processemail.dto.ReportDtaDTO;
import hn.com.tigo.processemail.dto.ReportInvoiceDTO;

public class ExcelGenerate {
	
	static SXSSFWorkbook workbook = null;
	private static HSSFWorkbook workbook1;
	
	public static String[] generarExcelNotificaciones(final List<ReportCycleDetailDTO> listReport,final String cycle) throws IOException {
		System.out.println("Reporte notificaciones "+cycle);
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Reporte notificaciones "+cycle);

		Map<String, Object[]> data = new TreeMap<String, Object[]>();
        data.put("0", new Object[] {"Nombre", "Suscriptor", "Billmedium", "Correo",  "Correo 2", "Correo 3", "Correo 4", "Correo 5", "Estado de correo", "Error de correo"});
        for(int i=0;i<listReport.size();i++){               
            data.put(String.valueOf(i+1), new Object[] {
            		listReport.get(i).getName(),
        	        listReport.get(i).getPrimaryIdentity(),
        	        listReport.get(i).getBillMedium(),
        	        listReport.get(i).getEmail(),
        	        listReport.get(i).getEmail2(),
        	        listReport.get(i).getEmail3(),
        	        listReport.get(i).getEmail4(),
        	        listReport.get(i).getEmail5(),
        	        listReport.get(i).getStatusEmail().equals("1") ? "Notificación enviada" : "Notificación no enviada",
        	        listReport.get(i).getErrorEmail().equals("BillMedium not valid")?"El billMedium configurado es solo para generación DTA":listReport.get(i).getErrorEmail(),
	        		listReport.get(i).getInfo(),
	        		listReport.get(i).getRuta()
            });
        }

        Set<String> keyset = data.keySet();
        int rownum = 0;
        for (String key : keyset)
        {
            Row row = sheet.createRow(rownum++);
            Object [] objArr = data.get(key);
            int cellnum = 0;
            for (Object obj : objArr)
            {
               Cell cell = row.createCell(cellnum++);
               if(obj instanceof String)
                    cell.setCellValue((String)obj);
                else if(obj instanceof Integer)
                    cell.setCellValue((Integer)obj);
            }
        }
    	String encodedBase64 = "";
    	String[] arrayReturn = new String[2];
    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
    	workbook.write(baos);
        byte[] bytes =baos.toByteArray();
        encodedBase64 = new String(Base64.encodeBase64(bytes));
        arrayReturn[0]=encodedBase64;
        arrayReturn[1]="Reporte_notificaciones_ciclo-"+cycle+".xlsx";		
        return arrayReturn;
    }
	
	public static String[] generarExcelInvoices(final List<ReportInvoiceDTO> listReport,final String cycle) throws IOException {
		
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Reporte Facturas "+cycle);

		Map<String, Object[]> data = new TreeMap<String, Object[]>();
        data.put("0", new Object[] {"INVOICENO","INVOICEID","PRIMARYIDENTITY", "ACCTCODE", "IDVOUCHERSERVICE", "CHARGE", "BILLINGCYCLEID", "BILLINGTYPE", "CUSTTYPE", "COMPANY"});
        for(int i=0;i<listReport.size();i++){               
            data.put(String.valueOf(i+1), new Object[] {
            		listReport.get(i).getInvoiceNo(),
        	        listReport.get(i).getInvoiceId(),
        	        listReport.get(i).getPrimaryidentity(),
        	        listReport.get(i).getAcctcode(),
        	        listReport.get(i).getIdvoucherservice(),
        	        listReport.get(i).getCharge(),
        	        listReport.get(i).getBilllingCycledId(),
        	        listReport.get(i).getBilllingType(),
        	        listReport.get(i).getCustType(),
        	        listReport.get(i).getCompany().equals("0") ? "Tigo" : "Navega",
            });
        }

        Set<String> keyset = data.keySet();
        int rownum = 0;
        for (String key : keyset)
        {
            Row row = sheet.createRow(rownum++);
            Object [] objArr = data.get(key);
            int cellnum = 0;
            for (Object obj : objArr)
            {
               Cell cell = row.createCell(cellnum++);
               if(obj instanceof String)
                    cell.setCellValue((String)obj);
                else if(obj instanceof Integer)
                    cell.setCellValue((Integer)obj);
            }
        }
    	String encodedBase64 = "";
    	String[] arrayReturn = new String[2];
    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
    	workbook.write(baos);
        byte[] bytes =baos.toByteArray();
        encodedBase64 = new String(Base64.encodeBase64(bytes));
        arrayReturn[0]=encodedBase64;
        arrayReturn[1]="Reporte_facturas_ciclo-"+cycle+".xlsx";		
        return arrayReturn;
    }
	
	public static String[] generarExcelDTA(final List<ReportDtaDTO> listReport,final String cycle) throws IOException {
		
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Reporte de DTA "+cycle);

		Map<String, Object[]> data = new TreeMap<String, Object[]>();
        data.put("0", new Object[] {"No.","No. Identidad","No. Telefono", "Nombre", "Billmedium", "Estado de Generacion", "Estado de Error de DTA", "Archivo DTA"});
        for(int i=0;i<listReport.size();i++){               
            data.put(String.valueOf(i+1), new Object[] {
            		i+1,
            		listReport.get(i).getIdentify(),
        	        listReport.get(i).getPrimaryIdentity(),
        	        listReport.get(i).getName(),
        	        listReport.get(i).getBillmedium(),
        	        listReport.get(i).getNotifyPrint(),
        	        listReport.get(i).getErrorPrint(),
        	        listReport.get(i).getFileNameDta()
            });
        }

        Set<String> keyset = data.keySet();
        int rownum = 0;
        for (String key : keyset)
        {
            Row row = sheet.createRow(rownum++);
            Object [] objArr = data.get(key);
            int cellnum = 0;
            for (Object obj : objArr)
            {
               Cell cell = row.createCell(cellnum++);
               if(obj instanceof String)
                    cell.setCellValue((String)obj);
                else if(obj instanceof Integer)
                    cell.setCellValue((Integer)obj);
            }
        }
    	String encodedBase64 = "";
    	String[] arrayReturn = new String[2];
    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
    	workbook.write(baos);
        byte[] bytes =baos.toByteArray();
        encodedBase64 = new String(Base64.encodeBase64(bytes));
        arrayReturn[0]=encodedBase64;
        arrayReturn[1]="Reporte_de_DTA-"+cycle+".xlsx";		
        return arrayReturn;
    }
}
