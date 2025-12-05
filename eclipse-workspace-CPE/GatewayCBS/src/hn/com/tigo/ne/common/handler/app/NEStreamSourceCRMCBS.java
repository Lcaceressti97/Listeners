package hn.com.tigo.ne.common.handler.app;

import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSource;

public class NEStreamSourceCRMCBS implements StreamSource {
    
    protected static StreamSender streamSender;
    
    public NEStreamSourceCRMCBS() {
        super();
    }    

    @Override
    public  void setEventSender(StreamSender sSender) {
        streamSender = sSender;
    }
}
