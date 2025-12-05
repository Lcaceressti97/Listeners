package hn.com.tigo.ne.jmx.core;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSource;

import hn.com.tigo.ne.common.controller.queue.CustomQueueOutbound;

import hn.com.tigo.ne.common.util.NEConstant;
import hn.com.tigo.ne.event.AdditionalsParamsEvent;
import hn.com.tigo.ne.jmx.MBeanRegister;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class ProcessFeaturesJMX extends CustomQueueOutbound implements StreamSource {
    private static final Log LOGGER = LogFactory.getFactory().getInstance(ProcessFeaturesJMX.class);
    private StreamSender streamSender;
    private MBeanRegister mbeanRegister;

    public void setMbeanRegister(MBeanRegister mbeanRegister) {
        this.mbeanRegister = mbeanRegister;
    }

    public MBeanRegister getMbeanRegister() {
        return mbeanRegister;
    }
    
    public ProcessFeaturesJMX() {
        super();
    }
    
    @Override
    public void onInsertEvent(Object object) throws EventRejectedException {
        mbeanRegister.initTransaction();
        AdditionalsParamsEvent event = (AdditionalsParamsEvent)object;
        
        if(event.existParam(NEConstant.ADITTIONALPARAM_NAME_SCHEDULE) || event.existParam(NEConstant.ADITTIONALPARAM_NAME_PRIORITY)){
            
            LOGGER.debug("OBJECT CUSTOM QUEUE : " +object);
            super.onInsertEvent(object);            
            
        }else {            
            LOGGER.debug("NORMAL QUEUE : " +object);
            streamSender.sendInsertEvent(object);
        }
        mbeanRegister.endTransaction(true);
    }

    @Override
    public void setEventSender(StreamSender streamSender) {
        this.streamSender = streamSender;
    }
}
