package hn.com.tigo.core.da.dto;

import java.util.Date;

import hn.com.tigo.core.bank.dto.DTO;

public class DABankProcessDTO extends DTO {

	private String id;
	private long bankid;
	private long cycle;
	private String sequence;
	private String amount;
	private long countClient;
	private long status;
	private Date created;
	private Date dateInit;
	private Date dateEnd;
	private String uuidPending;
	private String base64;
	private String fileNameDA;
	private String fileNameBank;
	private String uuidInlcluExclu;
	private String user;
	private String error;
	private String base64Bank;
	private String reprocess;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public long getBankid() {
		return bankid;
	}

	public void setBankid(long bankid) {
		this.bankid = bankid;
	}

	public long getCycle() {
		return cycle;
	}

	public void setCycle(long cycle) {
		this.cycle = cycle;
	}

	public String getSequence() {
		return sequence;
	}

	public void setSequence(String sequence) {
		this.sequence = sequence;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public long getCountClient() {
		return countClient;
	}

	public void setCountClient(long countClient) {
		this.countClient = countClient;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Date getDateInit() {
		return dateInit;
	}

	public void setDateInit(Date dateInit) {
		this.dateInit = dateInit;
	}

	public Date getDateEnd() {
		return dateEnd;
	}

	public void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}

	public String getUuidPending() {
		return uuidPending;
	}

	public void setUuidPending(String uuidPending) {
		this.uuidPending = uuidPending;
	}

	public String getBase64() {
		return base64;
	}

	public void setBase64(String base64) {
		this.base64 = base64;
	}

	public String getFileNameDA() {
		return fileNameDA;
	}

	public void setFileNameDA(String fileNameDA) {
		this.fileNameDA = fileNameDA;
	}

	public String getFileNameBank() {
		return fileNameBank;
	}

	public void setFileNameBank(String fileNameBank) {
		this.fileNameBank = fileNameBank;
	}

	public String getUuidInlcluExclu() {
		return uuidInlcluExclu;
	}

	public void setUuidInlcluExclu(String uuidInlcluExclu) {
		this.uuidInlcluExclu = uuidInlcluExclu;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getBase64Bank() {
		return base64Bank;
	}

	public void setBase64Bank(String base64Bank) {
		this.base64Bank = base64Bank;
	}

	public String getReprocess() {
		return reprocess;
	}

	public void setReprocess(String reprocess) {
		this.reprocess = reprocess;
	}

}
