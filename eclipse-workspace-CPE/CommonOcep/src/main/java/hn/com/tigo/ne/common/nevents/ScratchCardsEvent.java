package hn.com.tigo.ne.common.nevents;

import java.io.Serializable;
import java.util.List;

import hn.com.tigo.ne.common.utils.RechargeAmount;

public class ScratchCardsEvent implements Serializable {

	private static final long serialVersionUID = 1L;

	private String eventType;
	private String channelId;
	private String orderType;
	private long productId;
	private String subscriberId;
	private String date;
	private String transactionId;
	private List<RechargeAmount> additionalsParams;

	public ScratchCardsEvent() {
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getChannelId() {
		return channelId;
	}

	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}

	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public long getProductId() {
		return productId;
	}

	public void setProductId(long productId) {
		this.productId = productId;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public List<RechargeAmount> getAdditionalsParams() {
		return additionalsParams;
	}

	public void setAdditionalsParams(List<RechargeAmount> additionalsParams) {
		this.additionalsParams = additionalsParams;
	}
	

}
