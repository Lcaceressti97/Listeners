package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.MutacionBajaOcepEvent;

public class JSONMutacionBajaJmsMessageConverter extends
		JSONJmsMessageConverter<MutacionBajaOcepEvent> {
	
    public JSONMutacionBajaJmsMessageConverter() {
        clase = MutacionBajaOcepEvent.class;
    }

}
