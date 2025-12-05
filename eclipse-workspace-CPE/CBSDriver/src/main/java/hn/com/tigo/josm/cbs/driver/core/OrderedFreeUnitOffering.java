/**
 * 
 */
package hn.com.tigo.josm.cbs.driver.core;

/**
 * The OrderedFreeUnitOffering class contains Offerings for CBSDriver 
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com />
 * Date: 15/10/2015
 * Version  1.0.0
 * 
 */
public class OrderedFreeUnitOffering implements Comparable<OrderedFreeUnitOffering>{
	private String type;
	private String itemInstanceId;
	private String itemDetail;
	private String offeringKey;
	private String effectiveTime;
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(final String type) {
		this.type = type;
	}
	/**
	 * @return the itemInstanceId
	 */
	public String getItemInstanceId() {
		return itemInstanceId;
	}
	/**
	 * @param itemInstanceId the itemInstanceId to set
	 */
	public void setItemInstanceId(final String itemInstanceId) {
		this.itemInstanceId = itemInstanceId;
	}
	/**
	 * @return the itemDetail
	 */
	public String getItemDetail() {
		return itemDetail;
	}
	/**
	 * @param itemDetail the itemDetail to set
	 */
	public void setItemDetail(final String itemDetail) {
		this.itemDetail = itemDetail;
	}
	/**
	 * @return the offeringKey
	 */
	public String getOfferingKey() {
		return offeringKey;
	}
	/**
	 * @param offeringKey the offeringKey to set
	 */
	public void setOfferingKey(final String offeringKey) {
		this.offeringKey = offeringKey;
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
	public void setEffectiveTime(final String effectiveTime) {
		this.effectiveTime = effectiveTime;
	}

	/**
	 * Compare to.
	 *
	 * @param offering the offering
	 * @return the int
	 */
	public int compareTo(OrderedFreeUnitOffering offering){
		long eff1=Long.parseLong(effectiveTime);
		long eff2=Long.parseLong(offering.getEffectiveTime());
		return (int)(eff1-eff2);
	}
}
