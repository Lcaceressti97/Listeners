package hn.com.tigo.core.invoice.model;

import java.util.List;

public class DetailSubsInfoUnifiedModel {
	private String primaryId;
	private String acctCode;
	private List<DetailInvoiceItemsResponseModel> items;
	public String getPrimaryId() {
		return primaryId;
	}
	public void setPrimaryId(String primaryId) {
		this.primaryId = primaryId;
	}
	public String getAcctCode() {
		return acctCode;
	}
	public void setAcctCode(String acctCode) {
		this.acctCode = acctCode;
	}
	public List<DetailInvoiceItemsResponseModel> getItems() {
		return items;
	}
	public void setItems(List<DetailInvoiceItemsResponseModel> items) {
		this.items = items;
	}
}
