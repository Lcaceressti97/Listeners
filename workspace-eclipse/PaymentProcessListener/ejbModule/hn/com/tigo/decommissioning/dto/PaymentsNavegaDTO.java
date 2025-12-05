package hn.com.tigo.decommissioning.dto;

import java.math.BigDecimal;
import java.util.Date;

/**
 * This class is responsible for mapping the Payments Navega obtained from the
 * database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 06/05/2024
 */
public class PaymentsNavegaDTO extends DTO {

	private Long id;

	private String navegaCode;

	private int productCode;

	private String currency;

	private Double paymentAmount;

	private String bank;

	private String bankAcct;

	private Long bankAuthorization;

	private Double exchangeRate;

	private Date paymentDate;

	private int idOrganization;

	private String ebsAccount;

	private String transactionSts;

	private String ouName;

	private String synchron;

	private String recMethod;

	private Date receiptDate;

	private Date glDate;

	private String recNumber;

	private Integer recAmount;

	private String custAcctNum;

	private String comments;

	private String attributeCat;

	private String attribute1;

	private String attribute2;

	private String attribute3;
	
	private BigDecimal receiptNumber;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNavegaCode() {
		return navegaCode;
	}

	public void setNavegaCode(String navegaCode) {
		this.navegaCode = navegaCode;
	}

	public int getProductCode() {
		return productCode;
	}

	public void setProductCode(int productCode) {
		this.productCode = productCode;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(Double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public String getBankAcct() {
		return bankAcct;
	}

	public void setBankAcct(String bankAcct) {
		this.bankAcct = bankAcct;
	}

	public Long getBankAuthorization() {
		return bankAuthorization;
	}

	public void setBankAuthorization(Long bankAuthorization) {
		this.bankAuthorization = bankAuthorization;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public int getIdOrganization() {
		return idOrganization;
	}

	public void setIdOrganization(int idOrganization) {
		this.idOrganization = idOrganization;
	}

	public String getEbsAccount() {
		return ebsAccount;
	}

	public void setEbsAccount(String ebsAccount) {
		this.ebsAccount = ebsAccount;
	}

	public String getTransactionSts() {
		return transactionSts;
	}

	public void setTransactionSts(String transactionSts) {
		this.transactionSts = transactionSts;
	}

	public String getOuName() {
		return ouName;
	}

	public void setOuName(String ouName) {
		this.ouName = ouName;
	}

	public String getSynchron() {
		return synchron;
	}

	public void setSynchron(String synchron) {
		this.synchron = synchron;
	}

	public String getRecMethod() {
		return recMethod;
	}

	public void setRecMethod(String recMethod) {
		this.recMethod = recMethod;
	}

	public Date getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(Date receiptDate) {
		this.receiptDate = receiptDate;
	}

	public Date getGlDate() {
		return glDate;
	}

	public void setGlDate(Date glDate) {
		this.glDate = glDate;
	}

	public String getRecNumber() {
		return recNumber;
	}

	public void setRecNumber(String recNumber) {
		this.recNumber = recNumber;
	}

	public Integer getRecAmount() {
		return recAmount;
	}

	public void setRecAmount(Integer recAmount) {
		this.recAmount = recAmount;
	}

	public String getCustAcctNum() {
		return custAcctNum;
	}

	public void setCustAcctNum(String custAcctNum) {
		this.custAcctNum = custAcctNum;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getAttributeCat() {
		return attributeCat;
	}

	public void setAttributeCat(String attributeCat) {
		this.attributeCat = attributeCat;
	}

	public String getAttribute1() {
		return attribute1;
	}

	public void setAttribute1(String attribute1) {
		this.attribute1 = attribute1;
	}

	public String getAttribute2() {
		return attribute2;
	}

	public void setAttribute2(String attribute2) {
		this.attribute2 = attribute2;
	}

	public String getAttribute3() {
		return attribute3;
	}

	public void setAttribute3(String attribute3) {
		this.attribute3 = attribute3;
	}

	public BigDecimal getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(BigDecimal receiptNumber) {
		this.receiptNumber = receiptNumber;
	}
	
	

}
