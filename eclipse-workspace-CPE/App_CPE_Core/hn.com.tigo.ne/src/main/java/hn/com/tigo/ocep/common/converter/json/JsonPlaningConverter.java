package hn.com.tigo.ocep.common.converter.json;

import hn.com.tigo.ocep.event.PlaningOcepEvent;

public class JsonPlaningConverter extends JSONJmsMessageConverter<PlaningOcepEvent> {
    public JsonPlaningConverter() {
        clase = PlaningOcepEvent.class;
    }
}
