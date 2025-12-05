package hn.com.tigo.josm.orchestrator.pretups.driver.request;

import java.io.Serializable;

/**
 * The class PretupsDirectTransferRequest contains the <Usage of this class> for
 * PretupsDriver project.
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class PretupsDirectTransferRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The type. */
	private String type;

	/** The extnwcode. */
	private String extnwCode;

	/** The msisdn. */
	private String msisdn;

	/** The extcode. */
	private String extCode;

	/** The exttxndate. */
	private String extTxnDate;

	/** The productcode. */
	private String productCode;

	/** The qty. */
	private double qty;

	/** The trfcategory. */
	private String trfCategory;

	/** The refnumber. */
	private String refnumber;

	/** The paymenttype. */
	private String paymentType;

	/** The paymentdate. */
	private String paymentDate;

	/** The remarks. */
	private String remarks;

	/** The extsequencename. */
	private String extSequenceName;

	/** The extprefix. */
	private String extprefix;

	/**
	 * Instantiates a new pretups direct transfer request.
	 */
	public PretupsDirectTransferRequest() {
	}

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
	 * @param type
	 *            the new type
	 */
	public void setType(String type) {
		this.type = type;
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
	 * @param extnwCode
	 *            the new extnw code
	 */
	public void setExtnwCode(String extnwCode) {
		this.extnwCode = extnwCode;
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
	 * @param msisdn
	 *            the new msisdn
	 */
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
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
	 * @param extCode
	 *            the new ext code
	 */
	public void setExtCode(String extCode) {
		this.extCode = extCode;
	}

	/**
	 * Gets the ext txn date.
	 *
	 * @return the ext txn date
	 */
	public String getExtTxnDate() {
		return extTxnDate;
	}

	/**
	 * Sets the ext txn date.
	 *
	 * @param extTxnDate
	 *            the new ext txn date
	 */
	public void setExtTxnDate(String extTxnDate) {
		this.extTxnDate = extTxnDate;
	}

	/**
	 * Gets the product code.
	 *
	 * @return the product code
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * Sets the product code.
	 *
	 * @param productCode
	 *            the new product code
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * Gets the qty.
	 *
	 * @return the qty
	 */
	public double getQty() {
		return qty;
	}

	/**
	 * Sets the qty.
	 *
	 * @param qty
	 *            the new qty
	 */
	public void setQty(double qty) {
		this.qty = qty;
	}

	/**
	 * Gets the trf category.
	 *
	 * @return the trf category
	 */
	public String getTrfCategory() {
		return trfCategory;
	}

	/**
	 * Sets the trf category.
	 *
	 * @param trfCategory
	 *            the new trf category
	 */
	public void setTrfCategory(String trfCategory) {
		this.trfCategory = trfCategory;
	}

	/**
	 * Gets the refnumber.
	 *
	 * @return the refnumber
	 */
	public String getRefnumber() {
		return refnumber;
	}

	/**
	 * Sets the refnumber.
	 *
	 * @param refnumber
	 *            the new refnumber
	 */
	public void setRefnumber(String refnumber) {
		this.refnumber = refnumber;
	}

	/**
	 * Gets the payment type.
	 *
	 * @return the payment type
	 */
	public String getPaymentType() {
		return paymentType;
	}

	/**
	 * Sets the payment type.
	 *
	 * @param paymentType
	 *            the new payment type
	 */
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	/**
	 * Gets the payment date.
	 *
	 * @return the payment date
	 */
	public String getPaymentDate() {
		return paymentDate;
	}

	/**
	 * Sets the payment date.
	 *
	 * @param paymentDate
	 *            the new payment date
	 */
	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	/**
	 * Gets the remarks.
	 *
	 * @return the remarks
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * Sets the remarks.
	 *
	 * @param remarks
	 *            the new remarks
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * Gets the ext sequence name.
	 *
	 * @return the ext sequence name
	 */
	public String getExtSequenceName() {
		return extSequenceName;
	}

	/**
	 * Sets the ext sequence name.
	 *
	 * @param extSequenceName
	 *            the new ext sequence name
	 */
	public void setExtSequenceName(String extSequenceName) {
		this.extSequenceName = extSequenceName;
	}

	/**
	 * Gets the extprefix.
	 *
	 * @return the extprefix
	 */
	public String getExtprefix() {
		return extprefix;
	}

	/**
	 * Sets the extprefix.
	 *
	 * @param extprefix
	 *            the new extprefix
	 */
	public void setExtprefix(String extprefix) {
		this.extprefix = extprefix;
	}

}
