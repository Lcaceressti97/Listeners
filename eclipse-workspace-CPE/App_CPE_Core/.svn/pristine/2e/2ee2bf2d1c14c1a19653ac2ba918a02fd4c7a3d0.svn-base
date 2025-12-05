package hn.com.tigo.ocep.retry;

import hn.com.tigo.ocep.common.controller.EventQueueController;
import hn.com.tigo.ocep.entity.NEFault;
import hn.com.tigo.ocep.event.AdditionalsParamsEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.interfaces.NEController;

public abstract class NERetry<I> implements NEController<I, Boolean> {

    public NERetry() {
        super();
    }    
    
    protected static String ATTRIB_RETRIES_MAX = "ATTRIB_RETRIES_MAX";
    protected static String ATTRIB_RETRIES_MISSING = "ATTRIB_RETRIES_MISSING";
    protected static int RETRIES_UNENABLED = 0;
    protected static String RETRY_MESSAGE = "Number of attemps max";
    
    private NEController<AdditionalsParamsEvent, Boolean> collectorEventFail;
        
    protected static void decRetryParam(final AdditionalsParamsEvent event, final int maxAttemps) {
        
        int attemps = maxAttemps;
        final String maxRetry = event.getAttributeValue(ATTRIB_RETRIES_MAX);
        
        if (maxRetry == null) {            
            event.setAttributeValue(ATTRIB_RETRIES_MAX, String.valueOf(maxAttemps));
        } else {
            attemps = Integer.valueOf(maxRetry);                     
        }
        attemps--;
        
        event.setAttributeValue(ATTRIB_RETRIES_MISSING, String.valueOf(attemps));
    }
    
    public Boolean retry(NEFault neFault, EventQueueController<AdditionalsParamsEvent> eventQueueController) throws NotificationEngineException{
        
        Boolean response = null;
        AdditionalsParamsEvent event = neFault.getEvent();        
        
        int attemps = Integer.valueOf(event.getAttributeValue(ATTRIB_RETRIES_MISSING));
        int maxAttemps = Integer.valueOf(event.getAttributeValue(ATTRIB_RETRIES_MAX));
        
        if (attemps == -1 || (attemps > 0 && attemps < maxAttemps)){
            maxAttemps = neFault.getMaxAttemps();
            decRetryParam(event, maxAttemps);
            response = eventQueueController.invoke(event);            
        }else{
            if (collectorEventFail != null){
                collectorEventFail.invoke(neFault.getEvent());
            }
        }        
        return response;
    }

    public NEController<AdditionalsParamsEvent, Boolean> getCollectorEventFail() {
        return collectorEventFail;
    }

    public void setCollectorEventFail(NEController<AdditionalsParamsEvent, Boolean> collectorEventFail) {
        this.collectorEventFail = collectorEventFail;
    }
}
