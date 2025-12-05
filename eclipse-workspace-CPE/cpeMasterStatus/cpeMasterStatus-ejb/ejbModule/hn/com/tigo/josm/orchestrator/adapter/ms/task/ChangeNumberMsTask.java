package hn.com.tigo.josm.orchestrator.adapter.ms.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.ms.CpeMasterStatusAdapter;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.ChangeNumberOperation;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class has a web service task, which replaces the number of an old subscriber with a new subscriber.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 7/06/2018 12:53:40 PM 2018
 */
@WebService
@Stateless(mappedName = "ChangeNumberMsTask")
public class ChangeNumberMsTask extends AbstractTask<ChangeNumberOperation, Driver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private CpeMasterStatusAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<Driver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(Driver driver) throws AdapterException {
		return driver.execute(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ChangeNumberOperation createRequest(TaskRequestType taskType) throws AdapterException {
		
		final String newSubscriber = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.NEW_SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.NEW_SUBSCRIBER, newSubscriber);
		validateParameter(MasterStatusConstants.NEW_SUBSCRIBER, newSubscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtilities.validateLong(newSubscriber);
		
		final String oldSubscriber = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.OLD_SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.OLD_SUBSCRIBER, oldSubscriber);
		validateParameter(MasterStatusConstants.OLD_SUBSCRIBER, oldSubscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtilities.validateLong(oldSubscriber);
		
		return new ChangeNumberOperation(Long.parseLong(oldSubscriber), Long.parseLong(newSubscriber));
	}

}
