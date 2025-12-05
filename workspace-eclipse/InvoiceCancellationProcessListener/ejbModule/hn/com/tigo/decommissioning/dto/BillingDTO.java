package hn.com.tigo.decommissioning.dto;

import java.util.Date;
import java.util.List;

/**
 * This class is responsible for mapping the Billing obtained from the database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 29/01/2024
 */
public class BillingDTO extends DTO {

	private Long id;

	private String invoiceNo;

	private String invoiceType;

	private Long idReference;

	private String acctCode;

	private String primaryIdentity;

	private String documentNo;

	private String diplomaticCardNo;

	private String correlativeOrdenExemptNo;

	private String correlativeCertificateExoNo;

	private String xml;

	private String cai;

	private String customer;

	private String customerId;

	private String cashierName;

	private String seller;

	private String sellerCode;

	private Long idBranchOffices;

	private String agency;

	private String warehouse;

	private Date dueDate;

	private String initialRank;

	private String finalRank;

	private Long idCompany;

	private Long idSystem;

	private String numberDei;

	private String deadLine;

	private Long idVoucher;

	private Double subtotal;

	private Double exchangeRate;

	private Double discount;

	private Double discountPercentage;

	private Double tax;

	private Double amountTax;

	private Double amountExo;

	private Double amountTotal;

	private String authorizingUser;

	private Date authorizationDate;

	private String userIssued;

	private Date dateOfIssue;

	private Long exonerationStatus;

	private Long status;

	private Date created;

	private String inventoryType;

	private String subWarehouse;

	private Long channel;

	private Double exemptAmount;

	private String customerAddress;

	private String customerRtnId;

	private String sellerName;

	private String paymentCode;

	private String totalLps;

	private String totalLpsLetters;

	private String includesInsurance;

	private String fiscalProcess;

	private Long idInsuranceClaim;

	private String uti;

	private String tramaEmission;

	private String tramaCancellation;

	private String tramaCancellationIssued;

	private List<InvoiceDetailDTO> invoiceDetails;

	/**
	 * Instantiates a new parameters model.
	 */
	public BillingDTO() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceType() {
		return invoiceType;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public Long getIdReference() {
		return idReference;
	}

	public void setIdReference(Long idReference) {
		this.idReference = idReference;
	}

	public String getAcctCode() {
		return acctCode;
	}

	public void setAcctCode(String acctCode) {
		this.acctCode = acctCode;
	}

	public String getPrimaryIdentity() {
		return primaryIdentity;
	}

	public void setPrimaryIdentity(String primaryIdentity) {
		this.primaryIdentity = primaryIdentity;
	}

	public String getDocumentNo() {
		return documentNo;
	}

	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
	}

	public String getDiplomaticCardNo() {
		return diplomaticCardNo;
	}

	public void setDiplomaticCardNo(String diplomaticCardNo) {
		this.diplomaticCardNo = diplomaticCardNo;
	}

	public String getCorrelativeOrdenExemptNo() {
		return correlativeOrdenExemptNo;
	}

	public void setCorrelativeOrdenExemptNo(String correlativeOrdenExemptNo) {
		this.correlativeOrdenExemptNo = correlativeOrdenExemptNo;
	}

	public String getCorrelativeCertificateExoNo() {
		return correlativeCertificateExoNo;
	}

	public void setCorrelativeCertificateExoNo(String correlativeCertificateExoNo) {
		this.correlativeCertificateExoNo = correlativeCertificateExoNo;
	}

	public String getXml() {
		return xml;
	}

	public void setXml(String xml) {
		this.xml = xml;
	}

	public String getCai() {
		return cai;
	}

	public void setCai(String cai) {
		this.cai = cai;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getCashierName() {
		return cashierName;
	}

	public void setCashierName(String cashierName) {
		this.cashierName = cashierName;
	}

	public String getSeller() {
		return seller;
	}

	public void setSeller(String seller) {
		this.seller = seller;
	}

	public String getSellerCode() {
		return sellerCode;
	}

	public void setSellerCode(String sellerCode) {
		this.sellerCode = sellerCode;
	}

	public Long getIdBranchOffices() {
		return idBranchOffices;
	}

	public void setIdBranchOffices(Long idBranchOffices) {
		this.idBranchOffices = idBranchOffices;
	}

	public String getAgency() {
		return agency;
	}

	public void setAgency(String agency) {
		this.agency = agency;
	}

	public String getWarehouse() {
		return warehouse;
	}

	public void setWarehouse(String warehouse) {
		this.warehouse = warehouse;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public String getInitialRank() {
		return initialRank;
	}

	public void setInitialRank(String initialRank) {
		this.initialRank = initialRank;
	}

	public String getFinalRank() {
		return finalRank;
	}

	public void setFinalRank(String finalRank) {
		this.finalRank = finalRank;
	}

	public Long getIdCompany() {
		return idCompany;
	}

	public void setIdCompany(Long idCompany) {
		this.idCompany = idCompany;
	}

	public Long getIdSystem() {
		return idSystem;
	}

	public void setIdSystem(Long idSystem) {
		this.idSystem = idSystem;
	}

	public String getNumberDei() {
		return numberDei;
	}

	public void setNumberDei(String numberDei) {
		this.numberDei = numberDei;
	}

	public String getDeadLine() {
		return deadLine;
	}

	public void setDeadLine(String deadLine) {
		this.deadLine = deadLine;
	}

	public Long getIdVoucher() {
		return idVoucher;
	}

	public void setIdVoucher(Long idVoucher) {
		this.idVoucher = idVoucher;
	}

	public Double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(Double subtotal) {
		this.subtotal = subtotal;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Double getDiscountPercentage() {
		return discountPercentage;
	}

	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public Double getTax() {
		return tax;
	}

	public void setTax(Double tax) {
		this.tax = tax;
	}

	public Double getAmountTax() {
		return amountTax;
	}

	public void setAmountTax(Double amountTax) {
		this.amountTax = amountTax;
	}

	public Double getAmountExo() {
		return amountExo;
	}

	public void setAmountExo(Double amountExo) {
		this.amountExo = amountExo;
	}

	public Double getAmountTotal() {
		return amountTotal;
	}

	public void setAmountTotal(Double amountTotal) {
		this.amountTotal = amountTotal;
	}

	public String getAuthorizingUser() {
		return authorizingUser;
	}

	public void setAuthorizingUser(String authorizingUser) {
		this.authorizingUser = authorizingUser;
	}

	public Date getAuthorizationDate() {
		return authorizationDate;
	}

	public void setAuthorizationDate(Date authorizationDate) {
		this.authorizationDate = authorizationDate;
	}

	public String getUserIssued() {
		return userIssued;
	}

	public void setUserIssued(String userIssued) {
		this.userIssued = userIssued;
	}

	public Date getDateOfIssue() {
		return dateOfIssue;
	}

	public void setDateOfIssue(Date dateOfIssue) {
		this.dateOfIssue = dateOfIssue;
	}

	public Long getExonerationStatus() {
		return exonerationStatus;
	}

	public void setExonerationStatus(Long exonerationStatus) {
		this.exonerationStatus = exonerationStatus;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getInventoryType() {
		return inventoryType;
	}

	public void setInventoryType(String inventoryType) {
		this.inventoryType = inventoryType;
	}

	public String getSubWarehouse() {
		return subWarehouse;
	}

	public void setSubWarehouse(String subWarehouse) {
		this.subWarehouse = subWarehouse;
	}

	public Long getChannel() {
		return channel;
	}

	public void setChannel(Long channel) {
		this.channel = channel;
	}

	public Double getExemptAmount() {
		return exemptAmount;
	}

	public void setExemptAmount(Double exemptAmount) {
		this.exemptAmount = exemptAmount;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public String getCustomerRtnId() {
		return customerRtnId;
	}

	public void setCustomerRtnId(String customerRtnId) {
		this.customerRtnId = customerRtnId;
	}

	public String getSellerName() {
		return sellerName;
	}

	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}

	public String getPaymentCode() {
		return paymentCode;
	}

	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}

	public String getTotalLps() {
		return totalLps;
	}

	public void setTotalLps(String totalLps) {
		this.totalLps = totalLps;
	}

	public String getTotalLpsLetters() {
		return totalLpsLetters;
	}

	public void setTotalLpsLetters(String totalLpsLetters) {
		this.totalLpsLetters = totalLpsLetters;
	}

	public String getIncludesInsurance() {
		return includesInsurance;
	}

	public void setIncludesInsurance(String includesInsurance) {
		this.includesInsurance = includesInsurance;
	}

	public String getFiscalProcess() {
		return fiscalProcess;
	}

	public void setFiscalProcess(String fiscalProcess) {
		this.fiscalProcess = fiscalProcess;
	}

	public Long getIdInsuranceClaim() {
		return idInsuranceClaim;
	}

	public void setIdInsuranceClaim(Long idInsuranceClaim) {
		this.idInsuranceClaim = idInsuranceClaim;
	}

	public String getUti() {
		return uti;
	}

	public void setUti(String uti) {
		this.uti = uti;
	}

	public String getTramaEmission() {
		return tramaEmission;
	}

	public void setTramaEmission(String tramaEmission) {
		this.tramaEmission = tramaEmission;
	}

	public String getTramaCancellation() {
		return tramaCancellation;
	}

	public void setTramaCancellation(String tramaCancellation) {
		this.tramaCancellation = tramaCancellation;
	}

	public String getTramaCancellationIssued() {
		return tramaCancellationIssued;
	}

	public void setTramaCancellationIssued(String tramaCancellationIssued) {
		this.tramaCancellationIssued = tramaCancellationIssued;
	}

	public List<InvoiceDetailDTO> getInvoiceDetails() {
		return invoiceDetails;
	}

	public void setInvoiceDetails(List<InvoiceDetailDTO> invoiceDetails) {
		this.invoiceDetails = invoiceDetails;
	}

}
