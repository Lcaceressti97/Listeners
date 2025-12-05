package hn.com.tigo.josm.orchestrator.adapter.as400;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.DATA;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.KEYORDER;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUEACTION;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUENAME;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.WRITE;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.configuration.dto.AS400DriverType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverIndexedQueue;
import hn.com.tigo.josm.drivers.as400.core.IndexedQueueReaderOperation;
import hn.com.tigo.josm.drivers.as400.core.IndexedQueueWritterOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * The AS400IndexedQueueTask is responsible to read and to write through an
 * AS400 indexed queue.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 02/05/2018 09:58:47
 */
@WebService
@Stateless(mappedName = "AS400IndexedQueueTask")
public class AS400IndexedQueueTask extends AbstractTask<AbstractDriverIndexedQueue, AS400Driver, AS400AdapterConfigType>
		implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400IndexedQueueTask.class.getName());

	/**
	 * EJB instance of the adapter {@link AS400Adapter}.
	 */
	@EJB
	private AS400Adapter adapter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.
	 * josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AbstractDriverIndexedQueue createRequest(final TaskRequestType taskReq) throws AdapterException {

		final String action = AS400Adapter.getParameterValue(QUEUEACTION.name(), taskReq);
		printParameterValue(QUEUEACTION.name(), action);
		validateParameter(QUEUEACTION.name(), action, AS400AdapterConstants.QUEUE_ACTION_PATTERN, true);

		final String name = AS400Adapter.getParameterValue(QUEUENAME.name(), taskReq);
		printParameterValue(QUEUENAME.name(), name);
		validateParameter(QUEUENAME.name(), name, AdapterValidationType.ALFANUMERIC, true);

		final AS400DriverType as400DriverConfig = findByQueueName(name);

		final String key = AS400Adapter.getParameterValue(KEYORDER.name(), taskReq);
		printParameterValue(KEYORDER.name(), key);
		validateParameter(KEYORDER.name(), key, AdapterValidationType.NUMERIC, true);
		validateParameterLength(KEYORDER.name(), key, 10);

		if (action.equals(WRITE.name())) {
			final String data = AS400Adapter.getParameterValue(DATA.name(), taskReq);
			printParameterValue(DATA.name(), data);
			validateParameter(DATA.name(), data, AdapterValidationType.ALL, true);
			return new IndexedQueueWritterOperation(as400DriverConfig.getEndPoint(), as400DriverConfig.getUser(),
					as400DriverConfig.getPassword(), name, as400DriverConfig.getQueueLibName(), key, data);
		}

		return new IndexedQueueReaderOperation(as400DriverConfig.getEndPoint(), as400DriverConfig.getUser(),
				as400DriverConfig.getPassword(), name, as400DriverConfig.getQueueLibName(), key);
	}

	/**
	 * Find by queue name program in AS400Driver in AS400Adapter.xml configuration
	 * file.
	 * 
	 * @param queueName
	 *            the queue name
	 * @return the a s400 driver type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AS400DriverType findByQueueName(final String queueName) throws AdapterException {
		for (AS400DriverType driverConfig : adapter.getProperties().getAs400DriverConfig()) {
			if (driverConfig.getQueueName().equals(queueName)) {
				return driverConfig;
			}
		}
		final String errorMessage = "Queue Name Not found";
		LOGGER.error(errorMessage);
		throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, errorMessage);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AS400Driver, AS400AdapterConfigType> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver driver) throws AdapterException {
		return driver.execute(_request);
	}

}
