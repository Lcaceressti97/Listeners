package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.CRMOcepEvent;

public class JSONCRMJmsMessageConverter extends JSONJmsMessageConverter<CRMOcepEvent> {

    public JSONCRMJmsMessageConverter(){
        clase = CRMOcepEvent.class;
    }

}
