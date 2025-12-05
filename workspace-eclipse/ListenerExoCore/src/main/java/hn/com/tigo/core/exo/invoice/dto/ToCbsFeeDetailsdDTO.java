/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.dto;

/**
 *
 * @author htc
 */
public class ToCbsFeeDetailsdDTO extends DTO{
   private String priIdentOfSubsc;
   private String billCycleId;
   private String chargeCodeType;
   private String feeItemAmount;
   private String discountedAmount;
   private String extAttribute;
   private String productId;
   private String dataDate;

    public String getPriIdentOfSubsc() {
        return priIdentOfSubsc;
    }

    public void setPriIdentOfSubsc(String priIdentOfSubsc) {
        this.priIdentOfSubsc = priIdentOfSubsc;
    }

    public String getBillCycleId() {
        return billCycleId;
    }

    public void setBillCycleId(String billCycleId) {
        this.billCycleId = billCycleId;
    }

    public String getChargeCodeType() {
        return chargeCodeType;
    }

    public void setChargeCodeType(String chargeCodeType) {
        this.chargeCodeType = chargeCodeType;
    }

    public String getFeeItemAmount() {
        return feeItemAmount;
    }

    public void setFeeItemAmount(String feeItemAmount) {
        this.feeItemAmount = feeItemAmount;
    }

    public String getDiscountedAmount() {
        return discountedAmount;
    }

    public void setDiscountedAmount(String discountedAmount) {
        this.discountedAmount = discountedAmount;
    }

    public String getExtAttribute() {
        return extAttribute;
    }

    public void setExtAttribute(String extAttribute) {
        this.extAttribute = extAttribute;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

	/**
	 * @return the dataDate
	 */
	public final String getDataDate() {
		return dataDate;
	}

	/**
	 * @param dataDate the dataDate to set
	 */
	public final void setDataDate(String dataDate) {
		this.dataDate = dataDate;
	}
    
}
