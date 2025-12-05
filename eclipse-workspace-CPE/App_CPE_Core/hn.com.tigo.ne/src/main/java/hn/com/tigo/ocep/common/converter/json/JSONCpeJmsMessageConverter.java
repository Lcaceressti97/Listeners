package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.CpeOcepEvent;

public class JSONCpeJmsMessageConverter extends JSONJmsMessageConverter<CpeOcepEvent> {

    public JSONCpeJmsMessageConverter(){
        clase = CpeOcepEvent.class;
    }
}
