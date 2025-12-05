package hn.com.tigo.josm.cbs.driver.common;

/**
 * CustType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:43:44 AM 2018
 */
public enum CustType {

	/** Attribute that determine INDIVIDUAL_CUSTOMER. */
	INDIVIDUAL_CUSTOMER("1"),
	/** Attribute that determine CORPORATE_CUSTOMER. */
	CORPORATE_CUSTOMER("2"),
	/** Attribute that determine FAMILY_CUSTOMER. */
	FAMILY_CUSTOMER("3");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new cust type.
	 *
	 * @param value
	 *            the value
	 */
	CustType(final String value) {
		this.value = value;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

}
