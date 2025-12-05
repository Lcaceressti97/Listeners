package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.MutacionOcepEvent;

public class JSONMutacionJmsMessageConverter extends JSONJmsMessageConverter<MutacionOcepEvent> {

    public JSONMutacionJmsMessageConverter(){
        clase = MutacionOcepEvent.class;
    }

}
