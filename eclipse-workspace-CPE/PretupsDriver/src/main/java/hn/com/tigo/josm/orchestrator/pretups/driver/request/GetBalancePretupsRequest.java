package hn.com.tigo.josm.orchestrator.pretups.driver.request;

/**
 * This class GetBalancePretupsRequest, has the necessary objects for the generation of 
 * balance inquiry before performing a simcard Activation prepaid.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-08-2019 03:54:59 PM 2019
 */
public class GetBalancePretupsRequest {

	
	/** Attribute that determine type. */
	private String type;
	
	/** Attribute that determine date. */
	private String date;
	
	/** Attribute that determine extnwCode. */
	private String extnwCode;
	
	/** Attribute that determine msisdn. */
	private int msisdn;

	/** The pin. */
	private String pin;

	/** The login id. */
	private String loginId;

	/** The password. */
	private String password;

	/** The ext code. */
	private String extCode;

	/** The ext ref num. */
	private String extRefNum;
	

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Gets the date.
	 *
	 * @return the date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * Sets the date.
	 *
	 * @param date the new date
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * Gets the extnw code.
	 *
	 * @return the extnw code
	 */
	public String getExtnwCode() {
		return extnwCode;
	}

	/**
	 * Sets the extnw code.
	 *
	 * @param extnwCode the new extnw code
	 */
	public void setExtnwCode(String extnwCode) {
		this.extnwCode = extnwCode;
	}

	/**
	 * Gets the msisdn.
	 *
	 * @return the msisdn
	 */
	public int getMsisdn() {
		return msisdn;
	}

	/**
	 * Sets the msisdn.
	 *
	 * @param msisdn the new msisdn
	 */
	public void setMsisdn(int msisdn) {
		this.msisdn = msisdn;
	}

	/**
	 * Gets the pin.
	 *
	 * @return the pin
	 */
	public String getPin() {
		return pin;
	}

	/**
	 * Sets the pin.
	 *
	 * @param pin the new pin
	 */
	public void setPin(String pin) {
		this.pin = pin;
	}

	/**
	 * Gets the login id.
	 *
	 * @return the login id
	 */
	public String getLoginId() {
		return loginId;
	}

	/**
	 * Sets the login id.
	 *
	 * @param loginId the new login id
	 */
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	/**
	 * Gets the password.
	 *
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Sets the password.
	 *
	 * @param password the new password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * Gets the ext code.
	 *
	 * @return the ext code
	 */
	public String getExtCode() {
		return extCode;
	}

	/**
	 * Sets the ext code.
	 *
	 * @param extCode the new ext code
	 */
	public void setExtCode(String extCode) {
		this.extCode = extCode;
	}

	/**
	 * Gets the ext ref num.
	 *
	 * @return the ext ref num
	 */
	public String getExtRefNum() {
		return extRefNum;
	}

	/**
	 * Sets the ext ref num.
	 *
	 * @param extRefNum the new ext ref num
	 */
	public void setExtRefNum(String extRefNum) {
		this.extRefNum = extRefNum;
	}
	
	
}
