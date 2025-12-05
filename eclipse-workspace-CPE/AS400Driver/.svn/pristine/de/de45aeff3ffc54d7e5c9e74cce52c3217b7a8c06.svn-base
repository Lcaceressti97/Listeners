package hn.com.tigo.josm.drivers.as400.dto;

import hn.com.tigo.josm.persistence.core.Entity;

/**
 * This class is a DTO for querying V4STCD.V1SERHED table from AS400 system.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 2/03/2015 04:37:55 PM 2015
 */
public class SubscriberInfoDTO implements Entity {

	/** The plan code. */
	private String planCode;

	/** The subscriber type. */
	private String subscriberType;

	/** The msisdn. */
	private String msisdn;

	/** The anex. */
	private String annex;

	/** The state. */
	private String state;

	/** The alta. */
	private String alta;

	/** The credit limit. */
	private String creditLimit;
	
	/** Attribute that determine the client's billing day. */
	private String billingDay;
	
	/** Attribute that determine simCard. */
	private String simCard;
	
	/** Attribute that determine imsi. */
	private String imsi;
	
	/** Attribute that determine ate. */
	private String planVasCode;
	
	/** Attribute that determine planVasEntitlement. */
	private String planVasEntitlement;
	
	/** Attribute that determine codigoPDV. */
	private String codigoPDV;
	
	/** Attribute that determine segmentoSUS. */
	private String segmentoSUS;
	
	/** Attribute that determine horaActivacion. */
	private String horaActivacion;
	
	private String billingCycle;

	/**
	 * Gets the subscriber type.
	 *
	 * @return the subscriber type
	 */
	public String getSubscriberType() {
		return subscriberType;
	}

	/**
	 * Sets the subscriber type.
	 *
	 * @param plcTpl the new subscriber type
	 */
	public void setSubscriberType(String plcTpl) {
		this.subscriberType = plcTpl;
	}

	/**
	 * Gets the anex.
	 *
	 * @return the anex
	 */
	public String getAnnex() {
		return annex;
	}

	/**
	 * Sets the anex.
	 *
	 * @param tcnFol the new anex
	 */
	public void setAnnex(String tcnFol) {
		this.annex = tcnFol;
	}

	/**
	 * Gets the plan code.
	 *
	 * @return the plan code
	 */
	public String getPlanCode() {
		return planCode;
	}

	/**
	 * Sets the plan code.
	 *
	 * @param tccOpl the new plan code
	 */
	public void setPlanCode(String tccOpl) {
		this.planCode = tccOpl;
	}

	/**
	 * Gets the msisdn.
	 *
	 * @return the msisdn
	 */
	public String getMsisdn() {
		return msisdn;
	}

	/**
	 * Sets the msisdn.
	 *
	 * @param tcnTel the new msisdn
	 */
	public void setMsisdn(String tcnTel) {
		this.msisdn = tcnTel;
	}

	/**
	 * Gets the state.
	 *
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * Sets the state.
	 *
	 * @param tcEsta the new state
	 */
	public void setState(String tcEsta) {
		if (tcEsta.matches("[2YW]") || tcEsta.equals("Active")){
			this.state = "Active";
		} else{
			this.state = "Inactive";
		}
	}

	/**
	 * Gets the alta.
	 *
	 * @return the alta
	 */
	public String getAlta() {
		return alta;
	}

	/**
	 * Sets the alta.
	 *
	 * @param alta the new alta
	 */
	public void setAlta(String alta) {
		this.alta = alta;
	}

	/**
	 * Gets the credit limit.
	 *
	 * @return the credit limit
	 */
	public String getCreditLimit() {
		return this.creditLimit;
	}

	/**
	 * Sets the credit limit.
	 *
	 * @param creditLimit the new credit limit
	 */
	public void setCreditLimit(String creditLimit) {
		this.creditLimit = creditLimit;
	}

	/**
	 * Method responsible to get the billing day of client
	 *
	 * @return the billing day
	 */
	public String getBillingDay() {
		return billingDay;
	}

	/**
	 * Method responsible to set the billing day of client.
	 *
	 * @param billingDay the new billing day
	 */
	public void setBillingDay(String billingDay) {
		this.billingDay = billingDay;
	}

	/**
	 * Method responsible to gets the simcard number.
	 *
	 * @return the sim card
	 */
	public String getSimCard() {
		return simCard;
	}

	/**
	 * Method responsible to sets the simcard number.
	 *
	 * @param simCard the new sim card
	 */
	public void setSimCard(String simCard) {
		this.simCard = simCard;
	}

	/**
	 * Method responsible to gets the imsi.
	 *
	 * @return the imsi
	 */
	public String getImsi() {
		return imsi;
	}

	/**
	 * Method responsible to sets the imsi.
	 *
	 * @param imsi the new imsi
	 */
	public void setImsi(String imsi) {
		this.imsi = imsi;
	}

	public String getPlanVasCode() {
		return planVasCode;
	}

	/**
	 * Sets the plan vas code.
	 *
	 * @param planVasCode the new plan vas code
	 */
	public void setPlanVasCode(String planVasCode) {
		this.planVasCode = planVasCode;
	}

	/**
	 * Gets the plan vas entitlement.
	 *
	 * @return the plan vas entitlement
	 */
	public String getPlanVasEntitlement() {
		return planVasEntitlement;
	}

	/**
	 * Sets the plan vas entitlement.
	 *
	 * @param planVasEntitlement the new plan vas entitlement
	 */
	public void setPlanVasEntitlement(String planVasEntitlement) {
		this.planVasEntitlement = planVasEntitlement;
	}

	/**
	 * Gets the codigo pdv.
	 *
	 * @return the codigo pdv
	 */
	public String getCodigoPDV() {
		return codigoPDV;
	}

	/**
	 * Sets the codigo pdv.
	 *
	 * @param codigoPDV the new codigo pdv
	 */
	public void setCodigoPDV(String codigoPDV) {
		this.codigoPDV = codigoPDV;
	}

	/**
	 * Gets the segmento sus.
	 *
	 * @return the segmento sus
	 */
	public String getSegmentoSUS() {
		return segmentoSUS;
	}

	/**
	 * Sets the segmento sus.
	 *
	 * @param segmentoSUS the new segmento sus
	 */
	public void setSegmentoSUS(String segmentoSUS) {
		this.segmentoSUS = segmentoSUS;
	}

	/**
	 * Gets the hora activacion.
	 *
	 * @return the hora activacion
	 */
	public String getHoraActivacion() {
		return horaActivacion;
	}

	/**
	 * Sets the hora activacion.
	 *
	 * @param horaActivacion the new hora activacion
	 */
	public void setHoraActivacion(String horaActivacion) {
		this.horaActivacion = horaActivacion;
	}

	public String getBillingCycle() {
		return billingCycle;
	}

	public void setBillingCycle(String billingCycle) {
		this.billingCycle = billingCycle;
	}
	
}
