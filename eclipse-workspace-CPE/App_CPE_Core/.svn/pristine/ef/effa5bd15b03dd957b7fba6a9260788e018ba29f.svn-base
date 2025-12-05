package hn.com.tigo.ocep.common.handler;

import java.util.Collection;
import java.util.Iterator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.EventProcessingException;
import com.bea.wlevs.ede.api.FaultHandler;

public class NEFaultHandlerAgentLog extends NEAgentLogHandler implements FaultHandler{

    public NEFaultHandlerAgentLog() {
        super();
        insertLog = true;
    }
    
    private static final Log LOGGER = LogFactory.getFactory().getInstance(NEFaultHandlerAgentLog.class);
    protected boolean insertLog;
    protected int applicationID;
    protected Collection<Object> events;
    public static final int ACTION_FAULT_HANDLER = 503;
    
    @Override
    public void handleFault(Throwable throwable, String[] string) throws Throwable {        
        
        String stringDetail = string != null && string.length > 0 ? string.length +string[0]  : "";
        
        String response = new StringBuilder("FAULT HANDLER :: ").append(stringDetail).append(" - ").
            append(throwable.getMessage()).append(" CAUSE :: ").append(throwable.getCause()).toString();
        
        LOGGER.error(response, throwable);
        
        if (string.length == 0){
            return;
        }
        
        if (throwable instanceof EventProcessingException){
            events = ((EventProcessingException)throwable).getInsertEvents();            
            if (insertLog && events != null) {
                Iterator iterator = events.iterator();                
                if(iterator.hasNext()) {
                   // insertLog((Event)events.iterator().next(), response);
                }
            }
        }
    }
    
//    private void insertLog (Event event, String response){
//        if (event != null){
//            ComponentLog agentLog = new ComponentLog();
//            agentLog.setResponseCode("-1");
//            agentLog.setResponseDesc(response);
//            agentLog.setAction(ACTION_FAULT_HANDLER);
//            agentLog.setSource(getHost());
//            agentLog.setComponent(applicationID);            
//            agentLog.setSubscriberID(event != null ? event.getID() : "NULL");            
//            agentLog.setSourceData(event != null ? event.toString():""); 
//            super.invoke(agentLog);    
//        }else{
//            LOGGER.warn("Event to insert is NULL");
//        }
//    }
}
