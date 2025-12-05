package hn.com.tigo.ne.common.converter;

import hn.com.tigo.ocep.common.converter.pipe.PipeConverter;
import hn.com.tigo.ocep.event.CBSOcepEvent;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PipeConverterForCBS{
    private static final Log LOGGER = LogFactory.getFactory().getInstance(PipeConverter.class);
    
    public static CBSOcepEvent obtainCBSEvent(String chain) {

        LOGGER.info("chain :: " +chain);
        if (chain == null || chain.length() < 1) {
            return null;
        }

        CBSOcepEvent cbsEvent = new CBSOcepEvent();
        String[] keyValue;
        
        for (String param : chain.split("\\|")) {

            keyValue = param.split("=");
            
            if (keyValue.length > 1){
            
                switch (keyValue[0].trim()) {
                case "SubscriberPrimaryID":
                    cbsEvent.setSubscriberNumber(keyValue[1].trim());
                //case "AccountCode":
                    //cbsEvent.setSubscriberNumber(keyValue[1].trim().substring(keyValue[1].trim().length()-8));                    
                    break;
                case "eventname":
                    cbsEvent.setNotificationType(keyValue[1].trim());
                    break;
                default:
                    cbsEvent.setAttributeValue(keyValue[0].trim(), keyValue[1].trim());
                    break;
                }
                cbsEvent.setCoreBalance(0);
                cbsEvent.setPrimaryOfferingName("");
            }
            //else{
                //return null;
            //}
        }
        return cbsEvent;
    }
}
