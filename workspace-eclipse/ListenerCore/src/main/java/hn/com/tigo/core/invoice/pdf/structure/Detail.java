/**
 * Class Detail.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

public class Detail {

	private String discountSubTotal;
	private String exemptValues;
	private String exoneratedValues;
	private String taxableValues;
	private String alicuotaValues;
	private String isvTaxableValues;
	private String isvAlicuotaValues;
	private String totalBill;
	private String totalBillInLempira;
	private String periodPayment;
	private String totalToPayMonth;

	public Detail(final String discountSubTotal, final String exemptValues, final String exoneratedValues, final String taxableValues,
			final String alicuotaValues, final String isvTaxableValues, final String isvAlicuotaValues, final String totalBill,
			final String totalBillInLempira, final String periodPayment, final String totalToPayMonth) {

		this.discountSubTotal = discountSubTotal;
		this.exemptValues = exemptValues;
		this.exoneratedValues = exoneratedValues;
		this.taxableValues = taxableValues;
		this.alicuotaValues = alicuotaValues;
		this.isvTaxableValues = isvTaxableValues;
		this.isvAlicuotaValues = isvAlicuotaValues;
		this.totalBill = totalBill;
		this.totalBillInLempira = totalBillInLempira;
		this.periodPayment = periodPayment;
		this.totalToPayMonth = totalToPayMonth;
	}

	public String getDiscountSubTotal() {
		return discountSubTotal;
	}

	public void setDiscountSubTotal(String discountSubTotal) {
		this.discountSubTotal = discountSubTotal;
	}

	public String getExemptValues() {
		return exemptValues;
	}

	public void setExemptValues(String exemptValues) {
		this.exemptValues = exemptValues;
	}

	public String getExoneratedValues() {
		return exoneratedValues;
	}

	public void setExoneratedValues(String exoneratedValues) {
		this.exoneratedValues = exoneratedValues;
	}

	public String getTaxableValues() {
		return taxableValues;
	}

	public void setTaxableValues(String taxableValues) {
		this.taxableValues = taxableValues;
	}

	public String getAlicuotaValues() {
		return alicuotaValues;
	}

	public void setAlicuotaValues(String alicuotaValues) {
		this.alicuotaValues = alicuotaValues;
	}

	public String getIsvTaxableValues() {
		return isvTaxableValues;
	}

	public void setIsvTaxableValues(String isvTaxableValues) {
		this.isvTaxableValues = isvTaxableValues;
	}

	public String getIsvAlicuotaValues() {
		return isvAlicuotaValues;
	}

	public void setIsvAlicuotaValues(String isvAlicuotaValues) {
		this.isvAlicuotaValues = isvAlicuotaValues;
	}

	public String getTotalBill() {
		return totalBill;
	}

	public void setTotalBill(String totalBill) {
		this.totalBill = totalBill;
	}

	public String getTotalBillInLempira() {
		return totalBillInLempira;
	}

	public void setTotalBillInLempira(String totalBillInLempira) {
		this.totalBillInLempira = totalBillInLempira;
	}

	public String getPeriodPayment() {
		return periodPayment;
	}

	public void setPeriodPayment(String periodPayment) {
		this.periodPayment = periodPayment;
	}

	public String getTotalToPayMonth() {
		return totalToPayMonth;
	}

	public void setTotalToPayMonth(String totalToPayMonth) {
		this.totalToPayMonth = totalToPayMonth;
	}

}
