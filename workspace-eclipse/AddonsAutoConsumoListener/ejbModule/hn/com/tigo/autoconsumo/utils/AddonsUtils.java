package hn.com.tigo.autoconsumo.utils;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempSendEmailsDTO;


public class AddonsUtils {
	public AutoConsumoTempSendEmailsDTO constructAutoConsumoTempSendEmails(String emails, String fileBytes, String extension, String dateIn, String DateEnd,int month,int year,String status,String message) {
		AutoConsumoTempSendEmailsDTO dto = new AutoConsumoTempSendEmailsDTO();
		dto.setEmails(emails);
		dto.setFileB64(fileBytes);
		dto.setExtension(extension);
		dto.setDateIn(dateIn);
		dto.setDateEnd(DateEnd);
		dto.setMonth(month);
		dto.setYear(year);
		dto.setStatus(status);
		dto.setMessage(message);
		return dto;
	}
}
