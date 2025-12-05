package hn.com.tigo.josm.cbs.driver.core;

/**
 * The OrderedOffering class contains Offerings for CBSDriver 
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com />
 * version 1.0.0
 * Date: 15/10/2015
 * 
 */
public class OrderedOffering implements Comparable<OrderedOffering>{
	private String offeringId;
	private String purchaseSeq;
	private String effectiveTime;
	/**
	 * @return the offeringId
	 */
	public String getOfferingId() {
		return offeringId;
	}
	/**
	 * @param offeringId the offeringId to set
	 */
	public void setOfferingId(String offeringId) {
		this.offeringId = offeringId;
	}
	/**
	 * @return the purchaseSeq
	 */
	public String getPurchaseSeq() {
		return purchaseSeq;
	}
	/**
	 * @param purchaseSeq the purchaseSeq to set
	 */
	public void setPurchaseSeq(String purchaseSeq) {
		this.purchaseSeq = purchaseSeq;
	}
	/**
	 * @return the effectiveTime
	 */
	public String getEffectiveTime() {
		return effectiveTime;
	}
	/**
	 * @param effectiveTime the effectiveTime to set
	 */
	public void setEffectiveTime(String effectiveTime) {
		this.effectiveTime = effectiveTime;
	}

	/**
	 * Compare to.
	 *
	 * @param offering the offering
	 * @return the int
	 */
	public int compareTo(OrderedOffering offering){
		long eff1=Long.parseLong(effectiveTime);
		long eff2=Long.parseLong(offering.getEffectiveTime());
		return (int)(eff1-eff2);
	}
}
