package hn.com.tigo.ocep.retry;

import hn.com.tigo.ocep.common.controller.EventQueueController;
import hn.com.tigo.ocep.entity.NEFault;
import hn.com.tigo.ocep.event.AdditionalsParamsEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;

public class RetryQueueController extends NERetry<NEFault> {

    public RetryQueueController() {
        super();
    }

    public Boolean invoke(NEFault input) throws NotificationEngineException {
        EventQueueController<AdditionalsParamsEvent> eventQueueController = new EventQueueController<AdditionalsParamsEvent>();
        return retry(input, eventQueueController);
    }

}
