package hn.com.tigo.da.dto;

import java.util.Date;

public class DaBankIncluAndExcluDTO extends DTO {

	private String id;

	private String numpla;

	private String typeTran;

	private String anexo;

	private String noCard;

	private String cardIssueDate;

	private String expDate;

	private long status;

	private String cycle;

	private Date created;

	private String fileName;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNumpla() {
		return numpla;
	}

	public void setNumpla(String numpla) {
		this.numpla = numpla;
	}

	public String getTypeTran() {
		return typeTran;
	}

	public void setTypeTran(String typeTran) {
		this.typeTran = typeTran;
	}

	public String getAnexo() {
		return anexo;
	}

	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}

	public String getNoCard() {
		return noCard;
	}

	public void setNoCard(String noCard) {
		this.noCard = noCard;
	}

	public String getCardIssueDate() {
		return cardIssueDate;
	}

	public void setCardIssueDate(String cardIssueDate) {
		this.cardIssueDate = cardIssueDate;
	}

	public String getExpDate() {
		return expDate;
	}

	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	

}
