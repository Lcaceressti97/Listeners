package hn.com.tigo.josm.drivers.as400.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class V1SerHedEntity extends EntityBase<V1SerHedEntity> {

	private String planCode;

	private String msisdn;

	private String annex;

	private String alta;

	private String creditLimit;
	
	private String billingCycle;
	
	private String codigoPvd;
	
	private String segmentoSUS;

	public V1SerHedEntity() {
		super();
	}

	public V1SerHedEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	@Override
	protected List<V1SerHedEntity> fillList(final ResultSet resultSet) throws PersistenceException {
		
		final ArrayList<V1SerHedEntity> result = new ArrayList<V1SerHedEntity>();

		try {
			while (resultSet.next()) {
				final V1SerHedEntity v1SerHedEntity = new V1SerHedEntity();
				v1SerHedEntity.setMsisdn(resultSet.getString("TCNTEL"));
				v1SerHedEntity.setAnex(resultSet.getString("TCNFOL"));
				v1SerHedEntity.setPlanCode(resultSet.getString("TCCOPL"));
				final String day = resultSet.getString("TCDCON").length() == 1 ? "0".concat(resultSet
						.getString("TCDCON")) : resultSet.getString("TCDCON");
				final String month = resultSet.getString("TCMCON").length() == 1 ? "0".concat(resultSet
						.getString("TCMCON")) : resultSet.getString("TCMCON");
				final String year = resultSet.getString("TCACON");
				final String altaValue = year.concat(month).concat(day);
				v1SerHedEntity.setAlta(altaValue);
				v1SerHedEntity.setCreditLimit(resultSet.getString("TCLICM"));
				v1SerHedEntity.setBillingCycle(resultSet.getString("TCCGRF"));
				v1SerHedEntity.setCodigoPvd(resultSet.getString("TCVUNI"));
				v1SerHedEntity.setSegmentoSUS(resultSet.getString("TCSEGM"));
				result.add(v1SerHedEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	public List<V1SerHedEntity> selectRows(final String subscriberId) throws PersistenceException {
		List<V1SerHedEntity> result = null;
		final String select = "Select TCNTEL,TCNFOL,TCCOPL,TCACON,TCDCON,TCMCON,TCLICM,TCCGRF,TCVUNI,TCSEGM From V4STCD.V1SERHED Where TCNTEL = ?";
		result = super.executeSelectStatement(select, subscriberId);
		
		return result;
	}

	public String getAnnex() {
		return annex;
	}

	public void setAnex(final String tcnFol) {
		this.annex = tcnFol;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(final String tccOpl) {
		this.planCode = tccOpl;
	}

	public String getMsisdn() {
		return msisdn;
	}

	public void setMsisdn(final String tcnTel) {
		this.msisdn = tcnTel;
	}

	public String getAlta() {
		return alta;
	}

	public void setAlta(final String alta) {
		this.alta = alta;
	}

	public String getCreditLimit() {
		return this.creditLimit;
	}

	public void setCreditLimit(final String creditLimit) {
		this.creditLimit = creditLimit;
	}

	public String getBillingCycle() {
		return billingCycle;
	}

	public void setBillingCycle(String billingCycle) {
		this.billingCycle = billingCycle;
	}

	public String getCodigoPvd() {
		return codigoPvd;
	}

	public void setCodigoPvd(String codigoPvd) {
		this.codigoPvd = codigoPvd;
	}

	public String getSegmentoSUS() {
		return segmentoSUS;
	}

	public void setSegmentoSUS(String segmentoSUS) {
		this.segmentoSUS = segmentoSUS;
	}

	
}
