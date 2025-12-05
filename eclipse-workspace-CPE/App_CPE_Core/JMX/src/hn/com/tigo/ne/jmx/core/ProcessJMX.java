package hn.com.tigo.ne.jmx.core;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSink;
import com.bea.wlevs.ede.api.StreamSource;

import hn.com.tigo.ne.common.util.NEConstant;
import hn.com.tigo.ne.event.AdditionalsParamsEvent;
import hn.com.tigo.ne.jmx.MBeanRegister;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class ProcessJMX implements StreamSource, StreamSink {
    private static final Log LOGGER = LogFactory.getFactory().getInstance(ProcessJMX.class);
    private StreamSender streamSender;
    private MBeanRegister mbeanRegister;

    public void setMbeanRegister(MBeanRegister mbeanRegister) {
        this.mbeanRegister = mbeanRegister;
    }

    public MBeanRegister getMbeanRegister() {
        return mbeanRegister;
    }

    public ProcessJMX() {
        super();
    }

    @Override
    public void onInsertEvent(Object object) throws EventRejectedException {
        mbeanRegister.initTransaction();
        streamSender.sendInsertEvent(object);
        mbeanRegister.endTransaction(true);
    }

    @Override
    public void setEventSender(StreamSender streamSender) {
        this.streamSender = streamSender;
    }
}
