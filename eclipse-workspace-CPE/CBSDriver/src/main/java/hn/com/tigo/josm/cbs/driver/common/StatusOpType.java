package hn.com.tigo.josm.cbs.driver.common;

/**
 * StatusOpType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 01:51:08 PM 2018
 */
public enum StatusOpType {

	/** Attribute that determine CUSTOMERBARRING. */
	CUSTOMERBARRING("11"),

	/** Attribute that determine CUSTOMERSUSPEND. */
	CUSTOMERSUSPEND("12"),

	/** Attribute that determine REPORT_LOST. */
	REPORT_LOST("22"),

	/** Attribute that determine OSBARRING. */
	OSBARRING("31"),

	/** Attribute that determine OSSUSPEND. */
	OSSUSPEND("32"),

	/** Attribute that determine CREDITBARRING. */
	CREDITBARRING("41"),

	/** Attribute that determine CREDITSUSPEND. */
	CREDITSUSPEND("42"),

	/** Attribute that determine OPRATORBARRING. */
	OPRATORBARRING("61"),

	/** Attribute that determine OPRATORSUSPEND. */
	OPRATORSUSPEND("62"),

	/** Attribute that determine CUSTOMERFRAUDBARRING. */
	CUSTOMERFRAUDBARRING("71"),

	/** Attribute that determine CUSTOMERFRAUDSUSPEND. */
	CUSTOMERFRAUDSUSPEND("72"),

	/** Attribute that determine CUSTOMEREXTORTIONBARRING. */
	CUSTOMEREXTORTIONBARRING("81"),

	/** Attribute that determine CUSTOMEREXTORTIONSUSPEND. */
	CUSTOMEREXTORTIONSUSPEND("82"),

	/** Attribute that determine CUSTOMERBYPASSBARRING. */
	CUSTOMERBYPASSBARRING("91"),

	/** Attribute that determine CUSTOMERBYPASSSUSPEND. */
	CUSTOMERBYPASSSUSPEND("92"),

	/** Attribute that determine CUSTOMERBARRINGSUSPENDREVOCATION. */
	CUSTOMERBARRINGSUSPENDREVOCATION("10"),

	/** Attribute that determine REPORTLOSTREVOCATION. */
	REPORTLOSTREVOCATION("20"),

	/** Attribute that determine OSBARRINGSUSPENDREVOCATION. */
	OSBARRINGSUSPENDREVOCATION("30"),

	/** Attribute that determine CREDITBARRINGSUSPENDREVOCATION. */
	CREDITBARRINGSUSPENDREVOCATION("40"),

	/** Attribute that determine OPRATORREVOCATION. */
	OPRATORREVOCATION("60"),

	/** Attribute that determine CUSTOMERFRAUDREVOCATION. */
	CUSTOMERFRAUDREVOCATION("70"),

	/** Attribute that determine CUSTOMEREXTORTIONREVOCATION. */
	CUSTOMEREXTORTIONREVOCATION("80"),

	/** Attribute that determine CUSTOMERBYPASSREVOCATION. */
	CUSTOMERBYPASSREVOCATION("90");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new status op type.
	 *
	 * @param value
	 *            the value
	 */
	private StatusOpType(final String value) {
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
