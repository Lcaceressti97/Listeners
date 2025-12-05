package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.RechargeOcepEvent;

public class JSONRechargeJmsMessageConverter extends JSONJmsMessageConverter<RechargeOcepEvent> {
    
    public JSONRechargeJmsMessageConverter(){
        clase = RechargeOcepEvent.class;
    }
}
