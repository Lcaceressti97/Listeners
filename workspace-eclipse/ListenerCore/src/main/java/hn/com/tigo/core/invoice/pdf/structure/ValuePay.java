/**
 * Class ValuePay.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;

public class ValuePay {

	private String value;
	private String basicPlanCharge;
	private String additionalCharges;
	private String taxes;
	private Double taxRifasStr;
	private String totalUSD;

	public ValuePay(final BILLINFO objBill, final InvoiceUtils utils) {
		Double monto = (Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE().isEmpty()?"0":objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())
				* Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
		monto = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(monto, 2)));
		Double montoARCredit = 0.0;
		if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0
				&& Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) < 0) {
			if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) + (Double
					.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) < 0) {
				montoARCredit = (Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())
						* Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
				montoARCredit = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoARCredit, 2)));

			}
		}
		this.value = "L    " + utils.decimalformatAmount(utils.roundOutDecimal(monto - montoARCredit, 2));
		if (this.value.split("\\.").length > 1) {
			if (this.value.split("\\.")[1].length() == 1) {
				this.value = this.value + "0";
			}
		} else {
			this.value = this.value + ".00";
		}
		if ((monto - montoARCredit) < 0.0) {
			this.value = "L    0.00";
		}

		this.basicPlanCharge = "0.00";
		for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM()
				.getDISPFEECATEGORY()) {
			if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
				for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
					if ("C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
						this.basicPlanCharge = obj.getCHGFEEWOTAX();
						break;
					}
				}
			}
		}

		Double subAdittionalCharges = 0.0;
		for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM()
				.getDISPFEECATEGORY()) {
			for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
				if (!"C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
					if (obj.getDESC().contains("Descuento")) {
						continue;
					} else if (obj.getDESC().contains("Cuota Equipo")) {
						continue;
					} else if (obj.getDESC().contains("Cuota Financiamiento")) {
						continue;
					} else {
						subAdittionalCharges = subAdittionalCharges + Double.valueOf(obj.getCHGFEEWOTAX());
					}
				}
			}
		}

		Double tax = 0.0, taxRifas = 0.0;
		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
			if (taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
			if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
		}
		taxRifasStr = taxRifas;
		//this.taxes = "$" + utils.space(utils.formatAmount(utils.roundOutDecimal(tax, 2)),
		this.taxes = "" + utils.space(utils.formatAmount(utils.roundOutDecimal(tax, 2)),
				30 - utils.formatAmount(utils.roundOutDecimal(tax, 2)).length()
						- (utils.formatAmount(utils.roundOutDecimal(tax, 2)).split("\\.")[0].length() - 1));
		
		subAdittionalCharges = subAdittionalCharges + taxRifas;
		this.additionalCharges =utils.formatAmount(utils.roundOutDecimal(subAdittionalCharges, 2));
		//totalUSD = "$" + utils.space(utils.formatAmount(utils.roundOutDecimal(Double.valueOf(this.basicPlanCharge) + Double.valueOf(this.additionalCharges),2)),
		totalUSD = "" + utils.space(utils.formatAmount(utils.roundOutDecimal(Double.valueOf(this.basicPlanCharge) + 
				Double.valueOf(this.additionalCharges),2)),
		30 - utils.formatAmount(utils.roundOutDecimal(Double.valueOf(this.basicPlanCharge) 
						+ Double.valueOf(this.additionalCharges),2)).length() -1 );
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getBasicPlanCharge() {
		return basicPlanCharge;
	}

	public void setBasicPlanCharge(String basicPlanCharge) {
		this.basicPlanCharge = basicPlanCharge;
	}

	public String getAdditionalCharges() {
		return additionalCharges;
	}

	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}

	public String getTaxes() {
		return taxes;
	}

	public void setTaxes(String taxes) {
		this.taxes = taxes;
	}

	/**
	 * @return the taxRifasStr
	 */
	public final Double getTaxRifasStr() {
		return taxRifasStr;
	}

	/**
	 * @param taxRifasStr the taxRifasStr to setW
	 */
	public final void setTaxRifasStr(Double taxRifasStr) {
		this.taxRifasStr = taxRifasStr;
	}

	public final String getTotalUSD() {
		return totalUSD;
	}

	public final void setTotalUSD(String totalUSD) {
		this.totalUSD = totalUSD;
	}
	
	

}
