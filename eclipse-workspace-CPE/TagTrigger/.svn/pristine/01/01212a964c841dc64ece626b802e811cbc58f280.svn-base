package hn.com.tigo.triggerserverproxy;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

public class EventDetailRecord {
       private String eventType;
       private String channelId;
       private String orderType;
       private int productId;
       private String subscriberNumber;
       private Date date;
       private String transactionId;
       private List<AttributeValuePair> additionalsParams;
       private Hashtable<String, String> params;
       private String subscriberId;
       private String msisdn;
       private String consumo;
       
       public EventDetailRecord() {
             super();
             additionalsParams = new ArrayList<AttributeValuePair>();
             params = new Hashtable<String, String>();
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

       public String getsubscriberNumber() {
             return subscriberNumber;
       }

       public void setsubscriberNumber(String subscriberNumber) {
             this.subscriberNumber = subscriberNumber;
       }

       public Date getDate() {
             return date;
       }

       public void setDate(Date date) {
             this.date = date;
       }

       public String getTransactionId() {
             return transactionId;
       }

       public void setTransactionId(String transactionId) {
             this.transactionId = transactionId;
       }

       public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public List<AttributeValuePair> getAdditionalParams() {
             return additionalsParams;
    }
	
	public void setAdditionalParams(List<AttributeValuePair> additionalParams) {
        this.additionalsParams = additionalParams;
	}

	public String getParameterValue(String parameterName) {
		return params.get(parameterName);
	}
	
	public void updateParametersHash() {
        params.clear();
        if(this.additionalsParams == null)
        	return;
        for(AttributeValuePair a : this.additionalsParams) {
        	params.put(a.getAttribute(), a.getValue());
        	//System.out.println(String.format("%s=%s", a.getAttribute(), a.getValue()));
        }
	}
	
	
	@Override
	public String toString() {
		StringBuilder params = new StringBuilder();
		for (AttributeValuePair avp : additionalsParams){
			params.append(String.format("{\"%s\":\"%s\"},", avp.getAttribute(), avp.getValue()));
		}
		String json  = String.format("{\"eventType\":\"%s\",\"channelId\":\"%s\",\"msisdn\":\"%s\",\"subscriberId\":\"%s\",\"orderType\":\"%s\",\"productId\":%d,\"subscriberId\":\"%s\",\"date\":\"%s\",\"transactionId\":\"%s\",\"additionalsParams\":[%s]}", eventType, channelId, msisdn , subscriberId, orderType,productId, subscriberNumber, date, transactionId, params.substring(0, params.length()-1));
		return json;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getConsumo() {
		return consumo;
	}

	public void setConsumo(String consumo) {
		this.consumo = consumo;
	}

	public String getMsisdn() {
		return msisdn;
	}

	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}

}
