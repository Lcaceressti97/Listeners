package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;


/**
 * The persistent class for the CONFIGURATIONLOG database table.
 * 
 */
@Entity
@NamedQuery(name="Configurationlog.findAll", query="SELECT c FROM Configurationlog c")
public class Configurationlog implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long logid;

	@Column(name="\"ACTION\"")
	private String action;

	private BigDecimal configurationid;

	@Temporal(TemporalType.DATE)
	@Column(name="REGISTRATION_DATE")
	private Date registrationDate;

	@Column(name="\"RESULT\"")
	private String result;

	private String usuario;

	public Configurationlog() {
	}

	public long getLogid() {
		return this.logid;
	}

	public void setLogid(long logid) {
		this.logid = logid;
	}

	public String getAction() {
		return this.action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public BigDecimal getConfigurationid() {
		return this.configurationid;
	}

	public void setConfigurationid(BigDecimal configurationid) {
		this.configurationid = configurationid;
	}

	public Date getRegistrationDate() {
		return this.registrationDate;
	}

	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getUsuario() {
		return this.usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

}