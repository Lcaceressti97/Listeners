package hn.com.tigo.core.bank.dto;

public class BanksDTO extends DTO {
	private long bankid; // Tipo DB: NUMBER
	private String name; // Tipo DB: VARCHAR2

	public final long getBankid() {
		return bankid;
	}
	public final void setBankid(final long bankid) {
		this.bankid = bankid;
	}

	public final String getName() {
		return name;
	}
	public final void setName(final String name) {
		this.name = name;
	}

}
