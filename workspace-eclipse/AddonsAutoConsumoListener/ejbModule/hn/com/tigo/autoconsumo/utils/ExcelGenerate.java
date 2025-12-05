package hn.com.tigo.autoconsumo.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempDTO;

public class ExcelGenerate {
	
	private static HSSFWorkbook workbook;

	public static String[] generarExcel(final List<AutoConsumoTempDTO> listAutoConsumo,final int mes) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        //Fecha actual
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.MONTH, mes);
        Date dayInitReport = calendar.getTime();
        int ultimoDiaMesAnterior=calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(Calendar.DAY_OF_MONTH, ultimoDiaMesAnterior);
        Date dayFinReport = calendar.getTime();
		workbook = new HSSFWorkbook();
		HSSFSheet sheet = workbook.createSheet("Reporte Addons del "+sdf.format(dayInitReport)+" al "+sdf.format(dayFinReport)+".xls");        
        String[] encabezados = {"Fecha Creación", "Estatus", "Ciclo", "Monto", "Id Producto", "Codigo Tipo Cargo", "Subscriber", "Mensaje", "Addons"};
        
        HSSFRow rowhead = sheet.createRow((short)0);
        rowhead.createCell(0).setCellValue("No.");
        for(int i=0;i<encabezados.length ; i++){
            rowhead.createCell(i+1).setCellValue(encabezados[i]);
        }
        
        for (int i=0;i<listAutoConsumo.size() ; i++) {
			HSSFRow row = sheet.createRow((short)i+1);
			row.createCell(0).setCellValue(String.valueOf(i+1));
	        row.createCell(1).setCellValue(listAutoConsumo.get(i).getDateString());
	        row.createCell(2).setCellValue(listAutoConsumo.get(i).getStatus());
	        row.createCell(3).setCellValue(listAutoConsumo.get(i).getCycle());
	        row.createCell(4).setCellValue(listAutoConsumo.get(i).getMonto());
	        row.createCell(5).setCellValue(listAutoConsumo.get(i).getProducId());
	        row.createCell(6).setCellValue(listAutoConsumo.get(i).getChargeCodeType());
	        row.createCell(7).setCellValue(listAutoConsumo.get(i).getSubscriber());
	        row.createCell(8).setCellValue(listAutoConsumo.get(i).getMessage());
	        row.createCell(9).setCellValue(listAutoConsumo.get(i).getAddons());
		}
        
        
        String encodedBase64 = "";
        try {
        	String[] arrayReturn = new String[4];
        	ByteArrayOutputStream baos = new ByteArrayOutputStream();
            workbook.write(baos);
            byte[] bytes =baos.toByteArray();
            encodedBase64 = new String(Base64.encodeBase64(bytes));
            arrayReturn[0]=encodedBase64;
            arrayReturn[1]=sdf.format(dayInitReport);
            arrayReturn[2]=sdf.format(dayFinReport);
            arrayReturn[3]="Reporte_Addons_"+sdf.format(dayInitReport)+"_al_"+sdf.format(dayFinReport)+".xls";
			/*File file = new File("./filesResume/Reporte_Addons_del_"+sdf.format(dayInitReport)+"_al_"+sdf.format(dayFinReport)+".xls");
            //File archivo = new File("ejemplo.xls");
            FileOutputStream out = new FileOutputStream(file);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            //workbook.write(out);
            workbook.write(out);
            out.close();*/
            //System.out.println("Reporte generado");
            return arrayReturn;
        } catch (IOException e) {
        	String[] arrayReturn = new String[1];
        	arrayReturn[0]="ERROR";
        	arrayReturn[1]=e.getMessage();
            return arrayReturn;
        }
        
        //System.out.println("Reporte generado");
		//return null;
        
    }

}
