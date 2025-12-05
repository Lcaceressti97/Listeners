package hn.com.tigo.core.bank.dto;

public class ConfigCyclesDTO extends DTO {
	private String cyclecbs; // Tipo DB: VARCHAR2
	private String bu; // Tipo DB: VARCHAR2
	private String cyclebac; // Tipo DB: VARCHAR2
	private String cycleas400; // Tipo DB: VARCHAR2

	public final String getCyclecbs() {
		return cyclecbs;
	}
	public final void setCyclecbs(final String cyclecbs) {
		this.cyclecbs = cyclecbs;
	}

	public final String getBu() {
		return bu;
	}
	public final void setBu(final String bu) {
		this.bu = bu;
	}

	public final String getCyclebac() {
		return cyclebac;
	}
	public final void setCyclebac(final String cyclebac) {
		this.cyclebac = cyclebac;
	}

	public final String getCycleas400() {
		return cycleas400;
	}
	public final void setCycleas400(final String cycleas400) {
		this.cycleas400 = cycleas400;
	}

}
