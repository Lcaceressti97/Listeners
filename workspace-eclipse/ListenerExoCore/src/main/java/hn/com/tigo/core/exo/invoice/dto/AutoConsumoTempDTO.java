/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.dto;

import java.util.Date;

/**
 *
 * @author htc
 */
public class AutoConsumoTempDTO extends DTO{
    private String id;
    private Date created;
    private long status;
    private String cycle;
    private String freeItemAmount;
    private String discountedAmount;
    private String extAttribute;
    private String productId;
    private String chargeCodeType;
    private String primaryIdentity;
    private String message;
    private String dataDate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }

    public String getFreeItemAmount() {
        return freeItemAmount;
    }

    public void setFreeItemAmount(String freeItemAmount) {
        this.freeItemAmount = freeItemAmount;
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

    public String getChargeCodeType() {
        return chargeCodeType;
    }

    public void setChargeCodeType(String chargeCodeType) {
        this.chargeCodeType = chargeCodeType;
    }

	/**
	 * @return the primaryIdentity
	 */
	public final String getPrimaryIdentity() {
		return primaryIdentity;
	}

	/**
	 * @param primaryIdentity the primaryIdentity to set
	 */
	public final void setPrimaryIdentity(String primaryIdentity) {
		this.primaryIdentity = primaryIdentity;
	}

	/**
	 * @return the message
	 */
	public final String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public final void setMessage(String message) {
		this.message = message;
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
