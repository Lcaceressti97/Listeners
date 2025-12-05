package hn.com.tigo.ne.outbound;

import com.bea.wlevs.adapters.jms.JmsAdapter;
import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;

import hn.com.tigo.ne.common.GeneralResponse;
import hn.com.tigo.ne.common.controller.NEController;
import hn.com.tigo.ne.common.handler.NEAgentLogHandler;
import hn.com.tigo.ne.common.util.ConfigurationLoader;
import hn.com.tigo.ne.common.util.NEConstant;
import hn.com.tigo.ne.common.util.PropertiesCommon;
import hn.com.tigo.ne.common.util.Util;
import hn.com.tigo.ne.entity.NEFault;
import hn.com.tigo.ne.event.Event;
import hn.com.tigo.ne.jmx.MBeanRegister;
import hn.com.tigo.ne.retry.RetryClient;

public class OutboundClient extends NEAgentLogHandler implements StreamSink {

    protected NEController neController;
    protected ConfigurationLoader propertiesLoader;
    protected String agentId;
    protected String resource;
    private int tputApp;
    private MBeanRegister mbeanRegister;
    protected JmsAdapter queue;
    protected int retry;
    protected boolean failover;

    public void setResource(String resource) {
        this.resource = resource;
        propertiesLoader = PropertiesCommon.getInstance();
        this.retry = propertiesLoader.getPropertyInt(this.resource, PropertiesCommon.RETRY_ATTEMPTS);
        this.tputApp = propertiesLoader.getPropertyInt(this.resource, PropertiesCommon.THROUGHPUT);
        this.failover = propertiesLoader.getPropertyBoolean(this.resource, PropertiesCommon.FAILOVER);
    }

    public String getResource() {
        return resource;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setNeController(NEController neController) {
        this.neController = neController;
    }

    public NEController getNeController() {
        return neController;
    }

    public void setMbeanRegister(MBeanRegister mbeanRegister) {
        this.mbeanRegister = mbeanRegister;
    }

    public MBeanRegister getMbeanRegister() {
        return mbeanRegister;
    }

    public JmsAdapter getQueue() {
        return queue;
    }

    public void setQueue(JmsAdapter queue) {
        this.queue = queue;
    }

    public OutboundClient() {
        super();
        
    }

    @Override
    public void onInsertEvent(Object object) throws EventRejectedException {
        mbeanRegister.initTransaction();
        GeneralResponse generalResponse = null;

        if (mbeanRegister.validateThroughput(tputApp)) {
            generalResponse = neController.invoke(object);
            if (generalResponse.getCode() != Integer.valueOf(NEConstant.GENERAL_RESPONSE_CODE_OK)) {

                if (failover) {
                    String faultDescription = generalResponse.getCode() + " - " + generalResponse.getMessage();
                    RetryClient retryQueueClient =
                        new RetryClient(queue, retry, NEConstant.RETRY_DELAY_DEFAULT_MILLISECONDS);
                    retryQueueClient.invoke(new NEFault((Event) object, faultDescription));
                }
            }
        } else {
            generalResponse = Util.generateResponseThroughput(object, Integer.valueOf(agentId));
        }
        mbeanRegister.endTransaction(generalResponse.getCode() == Integer.valueOf(NEConstant.GENERAL_RESPONSE_CODE_OK));
        super.invoke(generalResponse.getNelog());
    }
}
