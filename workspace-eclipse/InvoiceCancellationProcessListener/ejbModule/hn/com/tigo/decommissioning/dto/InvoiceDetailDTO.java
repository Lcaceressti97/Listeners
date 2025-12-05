package hn.com.tigo.decommissioning.dto;

import java.util.Date;

/**
 * This class is responsible for mapping the MEA_INVOICE_DETAIL obtained from
 * the database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 17/12/2024
 */
public class InvoiceDetailDTO {

	private Long id;

	private BillingDTO billing;

	private String model;

	private String description;

	private Double quantity;

	private Double unitPrice;

	private Double subtotal;

	private Double discount;

	private Double tax;

	private Double amountTotal;

	private String serieOrBoxNumber;

	private Long status;

	private Date created;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BillingDTO getBilling() {
		return billing;
	}

	public void setBilling(BillingDTO billing) {
		this.billing = billing;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(Double subtotal) {
		this.subtotal = subtotal;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Double getTax() {
		return tax;
	}

	public void setTax(Double tax) {
		this.tax = tax;
	}

	public Double getAmountTotal() {
		return amountTotal;
	}

	public void setAmountTotal(Double amountTotal) {
		this.amountTotal = amountTotal;
	}

	public String getSerieOrBoxNumber() {
		return serieOrBoxNumber;
	}

	public void setSerieOrBoxNumber(String serieOrBoxNumber) {
		this.serieOrBoxNumber = serieOrBoxNumber;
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

}
