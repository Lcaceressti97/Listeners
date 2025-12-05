/**
 * Class Customers.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

public class Customers {

	private String fullName;
	private String cellPhoneNumber;
	private String rtn;
	private String email;
	private String address;
	private String titleHeadNumberPhone;
	private String titleHeadNumberbill;
	
	private String nameCustomer;
	private String subscriber;
	
	public Customers(final BILLINFO objBill) {
		if("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
			this.fullName = normalizedSpaceC(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME());
		}else {
			this.fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME();
		}
		if(this.fullName == null) {
			this.fullName = "N/A";
		}
		if("".equals(this.fullName)) {
			this.fullName = "N/A";
		}
		if("".equals(this.fullName.trim())) {
			this.fullName = "N/A";
		}
		
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			this.cellPhoneNumber = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER().toString());
			this.cellPhoneNumber = "(504)" + this.cellPhoneNumber;
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			this.cellPhoneNumber = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER());
			this.cellPhoneNumber = "(504)" + this.cellPhoneNumber;
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			this.cellPhoneNumber = "(504)" + normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3());
		}else {
			this.cellPhoneNumber = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE());
		}
		if ("B2B Corp SMS".equalsIgnoreCase(((BILLINFO.BILLRUN.ACCTINFO)((BILLINFO.BILLRUN)objBill.getBILLRUN().get(0)).getACCTINFO().get(0)).getACCTPROP().getACCOUNTINFO2())) {
			this.cellPhoneNumber = "(504)" + ((BILLINFO.BILLRUN.ACCTINFO)((BILLINFO.BILLRUN)objBill.getBILLRUN().get(0)).getACCTINFO().get(0)).getACCTPROP().getACCOUNTINFO3();
		}
		if("".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN()) || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN() == null || "0".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN())) {
			this.rtn = normalizedSpaceC(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE());
			this.rtn = this.rtn.replace("CCHN", "");
			this.rtn = this.rtn.replace("NIHN", "");
			this.rtn = this.rtn.replace("ASHN", "");
		}else {
			this.rtn = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN());
		}

		this.email = (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR()==null?"N/A":objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().length() >60) {
			this.address = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().substring(0, 60));
		}else {
			this.address = normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1());
		}
		if(this.address == null) {
			this.address = "N/A";
		}
		if("".equals(this.address)) {
			this.address = "N/A";
		}
		if("".equals(this.address.trim())) {
			this.address = "N/A";
		}
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			this.titleHeadNumberPhone = "No. Telefono:  ";
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			this.titleHeadNumberPhone = "No. Telefono:  ";
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			this.titleHeadNumberPhone = "No. Telefono:  ";
		}else {
			this.titleHeadNumberPhone = "No. Cuenta:  ";
		}
		this.titleHeadNumberbill = "No. Factura:  ";
	}
	
	/*
	 * @author kimberly Ardon
	 * @date diciembre 2023
	 * para unificada y no unifada
	 */
	public String name(final BILLINFO objBill) {

	nameCustomer = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE().toLowerCase().contentEquals("cliente corporativo")?
						(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME().isEmpty()?
								normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTNAME().getFULLNAME()):
									normalizedSpaceC(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME())):
										normalizedSpaceC(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTNAME().getFULLNAME());

		return nameCustomer;
	}

	/*
	 * @author kimberly Ardon
	 * @date diciembre 2023
	 * para unificada y no unifada
	 */
	public String getSubscriber(final BILLINFO objBill) {
		subscriber = ","; 
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().isEmpty()) {
			subscriber = (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().isEmpty()?"(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().trim():
			(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()?
					(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER().contentEquals("")?objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER():objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()):
					(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()?
							objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER() : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE())
			)
		);
//			subscriber = (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().isEmpty()?"(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().trim():
//							(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()?
//									(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER().isEmpty()?objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER():objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()):
//									(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER().isEmpty()?
//											objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER() : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE())
//							)
//						);  
			
		} else {
			subscriber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().toLowerCase().startsWith("unificada")?
					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().toLowerCase().replace("unificada-", ""):
						(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().isEmpty()?
								"(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3().trim():
									(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()?
											!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER().contentEquals("")?objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER():objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE():
											!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER().contentEquals("")?objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER():objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()));
		}
		
		//if (subscriber.toLowerCase().startsWith("(504)") || (subscriber.toLowerCase().startsWith("9") && subscriber.length()==8) || (subscriber.toLowerCase().startsWith("2") && subscriber.length()==8) ) {
		if (subscriber.toLowerCase().startsWith("(504)")) {
			subscriber = "Número de teléfono:," + subscriber;
		} else { 
			//subscriber = "Número de cuenta:," + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE();
			subscriber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().toLowerCase().startsWith("unificada")?
					"Número Padre:," + subscriber:subscriber.contentEquals(",")?"1,1":"Número de cuenta:," + subscriber;
		}

		return  normalizedSpaceC(subscriber);
	}
	
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getCellPhoneNumber() {
		return cellPhoneNumber;
	}

	public void setCellPhoneNumber(String cellPhoneNumber) {
		this.cellPhoneNumber = cellPhoneNumber;
	}

	public String getRtn() {
		return rtn;
	}

	public void setRtn(String rtn) {
		this.rtn = rtn;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddres() {
		return address;
	}

	public void setAddres(String address) {
		this.address = address;
	}

	public String getTitleHeadNumberPhone() {
		return titleHeadNumberPhone;
	}

	public void setTitleHeadNumberPhone(String titleHeadNumberPhone) {
		this.titleHeadNumberPhone = titleHeadNumberPhone;
	}

	public String getTitleHeadNumberbill() {
		return titleHeadNumberbill;
	}

	public void setTitleHeadNumberbill(String titleHeadNumberbill) {
		this.titleHeadNumberbill = titleHeadNumberbill;
	}
	public String normalizedSpaceC(String cadena) {
		
		   return cadena.trim().replace("\n", " ").replace("·", "-").replaceAll("[\\p{Cntrl}]", "")
				   .replace("Ã©", "é")
				   .replace("Ã±", "ñ")
				   .replace("Ã¡", "á")
				   .replace("Ã³", "ó")
				   .replace("Ãº", "ú")
				   .replace("Ã¡", "á")
				   .replace("Ã©", "é")
				   .replace("Ã­", "í")
				   .replace("Ã³", "ó")
				   .replace("Ãº", "ú")
				   .replace("Ã±", "ñ")
				   .replace("Ã¼", "ü")
				   .replace("ÃÁ", "Á")
				   .replace("ÃÉ", "É")
				   .replace("ÃÍ", "Í")
				   .replace("ÃÓ", "Ó")
				   .replace("ÃÚ", "Ú")
				   .replace("ÃÑ", "Ñ")
				   .replace("ÃÜ", "Ü");
	}
}
