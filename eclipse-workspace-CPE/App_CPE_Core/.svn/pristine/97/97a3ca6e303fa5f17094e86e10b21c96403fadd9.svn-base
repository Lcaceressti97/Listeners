package hn.com.tigo.ocep.common.converter.pipe;

import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.event.CBSOcepEvent;

public class CbsPipeConverter extends PipeConverter<CBSOcepEvent>{
	
	@Override
	protected void appendAttribute(final String[] keyValue, final CBSOcepEvent cbsEvent) {
		switch (keyValue[0].trim()) {
        case "SubscriberPrimaryID":
        	cbsEvent.setSubscriberNumber(keyValue[1].trim());
            break;
        case "eventname":
        	cbsEvent.setNotificationType(keyValue[1].trim());
            break;
        default:
        	final AttributeValuePair attributeValuePair = new AttributeValuePair();
        	attributeValuePair.setAttribute(keyValue[0].trim());
        	attributeValuePair.setValue(keyValue[1].trim());
        	cbsEvent.getAdditionalsParams().add(attributeValuePair);
            break;
        }
	}
}
