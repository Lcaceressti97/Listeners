package hn.com.tigo.josm.orchestrator.adapter.zerobalance;

import java.util.UUID;

/**
 * AdapterTestConstants.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 17/09/2018 11:36:59 AM 2018
 */
public final class AdapterTestConstants {

	/** Attribute that determine a Constant of ADAPTER. */
	private static final AdapterTestConstants ADAPTER = new AdapterTestConstants();

	/** Attribute that determine a Constant of MSISDN. */
	public static final String MSISDN = "99999999";

	/** Attribute that determine a Constant of BAD_MSISDN. */
	public static final String BAD_MSISDN = "11111222";

	/** Attribute that determine a Constant of PRODUCT. */
	public static final String PRODUCT = "12";

	/** Attribute that determine a Constant of AMOUNT. */
	public static final String AMOUNT = "250";

	/** Attribute that determine a Constant of COMMISSION. */
	public static final String COMMISSION = "5.0";

	/** Attribute that determine a Constant of FAMILY. */
	public static final String FAMILY = "4";

	/** Attribute that determine a Constant of CHARGE_TYPE. */
	public static final String CHARGE_TYPE = "C";

	/** Attribute that determine a Constant of CHARGE_AMOUNT. */
	public static final String CHARGE_AMOUNT = "25";

	/** Attribute that determine idLoan. */
	private static String idLoan;

	/** Attribute that determine idRecovery. */
	private static String idRecovery;

	/**
	 * Instantiates a new driver test constants.
	 */
	public AdapterTestConstants() {
	}

	/**
	 * Gets the single instance of DriverTestConstants.
	 *
	 * @return single instance of DriverTestConstants
	 */
	public static AdapterTestConstants getInstance() {
		return ADAPTER;
	}

	/**
	 * Generate transaction.
	 *
	 * @return the string
	 */
	public static String generateTransaction() {
		return UUID.randomUUID().toString();
	}

	/**
	 * Gets the id loan.
	 *
	 * @return the id loan
	 */
	public String getIdLoan() {
		return idLoan;
	}

	/**
	 * Sets the id loan.
	 *
	 * @param idLoan
	 *            the new id loan
	 */
	public void setIdLoan(String idLoan) {
		AdapterTestConstants.idLoan = idLoan;
	}

	/**
	 * Gets the id recovery.
	 *
	 * @return the id recovery
	 */
	public String getIdRecovery() {
		return idRecovery;
	}

	/**
	 * Sets the id recovery.
	 *
	 * @param idRecovery
	 *            the new id recovery
	 */
	public void setIdRecovery(String idRecovery) {
		AdapterTestConstants.idRecovery = idRecovery;
	}

}
