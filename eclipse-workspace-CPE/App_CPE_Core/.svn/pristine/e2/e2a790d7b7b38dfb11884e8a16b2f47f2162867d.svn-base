package hn.com.tigo.ocep.common.handler;

import com.bea.wlevs.ede.api.FaultHandler;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class NEFaultHandler implements FaultHandler{

    public NEFaultHandler() {
        super();
    }
    
    private static final Log LOGGER = LogFactory.getFactory().getInstance(NEFaultHandler.class);

    @Override
    public void handleFault(Throwable throwable, String[] string) throws Throwable {        
        
        LOGGER.error(new StringBuilder("FAULT HANDLER :: ").append(string.length).append(" - ").
                     append(throwable.getMessage()).append(" CAUSE :: ").append(throwable.getCause()).toString(), throwable);        
    }
}
