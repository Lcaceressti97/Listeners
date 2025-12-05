package hn.com.tigo.ocep.retry;

import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.common.util.NEConstant;
import hn.com.tigo.ocep.entity.ConfigQueue;
import hn.com.tigo.ocep.entity.NEFault;
import hn.com.tigo.ocep.event.AdditionalsParamsEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import com.bea.wlevs.adapters.jms.JmsAdapter;

public class RetryClient extends RetryQueueController {

    protected JmsAdapter queue;    
    protected int _retry;
    protected int _delay;
  
    public RetryClient(JmsAdapter queue, int _retry, int _delay) {
        super();
        setQueue(queue);
        setRetry(_retry);
        setDelay(_delay);
    }
    
    public void setDelay(int _delay) {
        this._delay = _delay;
    }

    public int getDelay() {
        return _delay;
    }

    public void setRetry(int _retry) {
        this._retry = _retry;
    }

    public int getRetry() {
        return _retry;
    }

    public int validateRetry() {
        if (getRetry() == -1) {
            setRetry(3);
        }
        return getRetry();
    }

    public JmsAdapter getQueue() {
        return queue;
    }

    public void setQueue(JmsAdapter queue) {
        this.queue = queue;
    }

    @Override
    public Boolean invoke(final NEFault input) throws NotificationEngineException {

        Boolean generalResponse = false;
        validateRetry();

        NEFault neFault = (NEFault) input;

        if (getQueue() != null) {
            neFault.setMaxAttemps(getRetry());
        
        	ConfigQueue config = new ConfigQueue(getQueue().getJndiProviderUrl(), getQueue().getConnectionJndiName(),
                getQueue().getDestinationJndiName());
            neFault.setConfig(config);
            
            if(neFault.getEvent() instanceof  AdditionalsParamsEvent){
            	final AttributeValuePair avp = new AttributeValuePair();
            	avp.setAttribute(NEConstant.ADITTIONALPARAM_NAME_SCHEDULE);
            	avp.setValue(String.valueOf(this._delay));
            	
                neFault.getEvent().getAdditionalsParams().add(avp);
            }
            generalResponse = true;
        }
        
        return generalResponse;

    }


}

