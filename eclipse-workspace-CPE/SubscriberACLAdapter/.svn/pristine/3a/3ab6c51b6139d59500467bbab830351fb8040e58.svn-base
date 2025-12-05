package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.configuration.dto.TaskMockDelayType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

/**
 * The SubscriberACLManagerMockTask class is a component responsible to simulate
 * the addition and elimination subscriber to the access control list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/07/2015 04:51:54 PM
 */
@WebService
@Stateless(mappedName = "SubscriberACLManagerMockTask")
public class SubscriberACLManagerMockTask extends AbstractTask<SubscriberACLRequest, SubscriberACLDriver> implements Task {
    /**
     * Attribute that determine a Constant of LOGGER.
     */
    private static final transient Logger LOGGER = Logger.getLogger(SubscriberACLManagerMockTask.class);

    /**
     * Attribute that determine the SubscriberACLManagerTask instance .
     */
    private final SubscriberACLManagerTask task;

    /**
     * EJB injection of the Subscriber ACL Adapter.
     */
    @EJB
    private SubscriberACLAdapter adapter;

    /**
     * Instantiates a new subscriber acl manager mock task.
     */
    public SubscriberACLManagerMockTask() {
        task = new SubscriberACLManagerTask();
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
     */
    @Override
    protected AbstractAdapter<SubscriberACLDriver> getSingletonAdapter() {
        return adapter;
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask()
     */
    @Override
    protected TaskResponseType executeDriverTask(final SubscriberACLDriver driver) throws AdapterException {
        final TaskResponseType response = new TaskResponseType();
        try {
            final TaskMockDelayType dType = findByTaskName(SubscriberACLManagerMockTask.class.getSimpleName());
            if (dType != null) {
                LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
                Thread.sleep(dType.getTaskDelay());
            }
        } catch (InterruptedException ex) {
            LOGGER.error(ex.getMessage(), ex);
            throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, ex.getMessage(), ex);
        }

        response.setResponseCode(0);
        response.setResponseDescription("Operation is successful");

        return response;
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
     */
    @Override
    protected SubscriberACLRequest createRequest(final TaskRequestType taskType) throws AdapterException {
        return task.createRequest(taskType);
    }
}
