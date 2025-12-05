package hn.com.tigo.processemail.dto;

public class ReportInvoiceDTO extends DTO{
	private String invoiceNo;
	private String invoiceId;
	private String primaryidentity;
	private String acctcode;
	private String idvoucherservice;
	private String charge;
	private String billlingCycledId;
	private String billlingType;
	private String custType;
	private String company;
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}
	public String getPrimaryidentity() {
		return primaryidentity;
	}
	public void setPrimaryidentity(String primaryidentity) {
		this.primaryidentity = primaryidentity;
	}
	public String getAcctcode() {
		return acctcode;
	}
	public void setAcctcode(String acctcode) {
		this.acctcode = acctcode;
	}
	public String getIdvoucherservice() {
		return idvoucherservice;
	}
	public void setIdvoucherservice(String idvoucherservice) {
		this.idvoucherservice = idvoucherservice;
	}
	public String getBilllingCycledId() {
		return billlingCycledId;
	}
	public void setBilllingCycledId(String billlingCycledId) {
		this.billlingCycledId = billlingCycledId;
	}
	public String getBilllingType() {
		return billlingType;
	}
	public void setBilllingType(String billlingType) {
		this.billlingType = billlingType;
	}
	public String getCustType() {
		return custType;
	}
	public void setCustType(String custType) {
		this.custType = custType;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getCharge() {
		return charge;
	}
	public void setCharge(String charge) {
		this.charge = charge;
	}
}
