package hn.com.tigo.josm.cbs.driver.common;

/**
 * ResponseParameter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see
 * @since 10/04/2018 05:40:23 PM 2018
 */
public enum ResponseParameter {

	/** Attribute that determine SubDeactivationResultMsg. */
	SUBDEACTIVATIONRESULTMSG("bcs:SubDeactivationResultMsg"),
	/** Attribute that determine ResultHeader. */
	RESULTHEADER("ResultHeader"),
	/** Attribute that determine SubDeactivationResult. */
	SUBDEACTIVATIONRESULT("SubDeactivationResult"),
	/** Attribute that determine ResultCode. */
	RESULTCODE("cbs:ResultCode"),
	/** Attribute that determine ResultDesc. */
	RESULTDESC("cbs:ResultDesc"),
	/** Attribute that determine Version. */
	VERSION("cbs:Version"),
	/** Attribute that determine QueryUnbilledAmountResultMsg. */
	QUERYUNBILLEDAMOUNTRESULTMSG("bbs:QueryUnbilledAmountResultMsg"),
	/** Attribute that determine CHANGEGROUPOFFERINGRESULTMSG. */
	CHANGEGROUPOFFERINGRESULTMSG("bcs:ChangeGroupOfferingResultMsg"),
	/** Attribute that determine CHANGEGROUPOFFERINGRESULT. */
	CHANGEGROUPOFFERINGRESULT("ChangeGroupOfferingResult"),
	/** Attribute that determine CHANGECUSTOFFERINGRESULTMSG. */
	CHANGECUSTOFFERINGRESULTMSG("bcs:ChangeCustOfferingResultMsg"),
	/** Attribute that determine FEEDEDUCTIONRESULTMSG. */
	FEEDEDUCTIONRESULTMSG("bcs:FeeDeductionResultMsg"),
	/** Attribute that determine QUERYPAYMENTRELATIONRESULTMSG. */
	QUERYPAYMENTRELATIONRESULTMSG("bcs:QueryPaymentRelationResultMsg");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new response parameter.
	 *
	 * @param value
	 *            the value
	 */
	private ResponseParameter(final String value) {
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
