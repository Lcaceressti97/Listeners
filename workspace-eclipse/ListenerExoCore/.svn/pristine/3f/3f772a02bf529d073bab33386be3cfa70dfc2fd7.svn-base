/**
 * Class Customers.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

public class Customers {

	private String fullName;
	private String cellPhoneNumber;
	private String rtn;
	private String email;
	private String address;
	private String titleHeadNumberPhone;
	private String titleHeadNumberbill;

	public Customers(final BILLINFO objBill) {
		if("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
			this.fullName = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME();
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
			this.cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER();
			this.cellPhoneNumber = "(504)" + this.cellPhoneNumber;
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			this.cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER();
			this.cellPhoneNumber = "(504)" + this.cellPhoneNumber;
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			this.cellPhoneNumber = "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
		}else {
			this.cellPhoneNumber = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE();
		}
		if("B2B Corp SMS".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
			this.cellPhoneNumber ="(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
		}
		if("".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN()) || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN() == null || "0".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN())) {
			this.rtn = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
			this.rtn = this.rtn.replace("CCHN", "");
			this.rtn = this.rtn.replace("NIHN", "");
			this.rtn = this.rtn.replace("ASHN", "");
		}else {
			this.rtn = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN();
			this.rtn = this.rtn.replace("CCHN", "");
			this.rtn = this.rtn.replace("NIHN", "");
			this.rtn = this.rtn.replace("ASHN", "");
		}

		this.email = (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR()==null?"N/A":objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
		if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().length() >60) {
			this.address = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1().substring(0, 60);
		}else {
			this.address = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR1();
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

}
