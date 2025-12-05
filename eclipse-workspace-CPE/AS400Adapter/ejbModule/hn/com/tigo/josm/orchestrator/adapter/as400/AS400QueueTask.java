package hn.com.tigo.josm.orchestrator.adapter.as400;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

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
import hn.com.tigo.josm.drivers.as400.core.AbstractDriverQueue;
import hn.com.tigo.josm.drivers.as400.core.ExchangeAS400Request;
import hn.com.tigo.josm.drivers.as400.core.Mode;
import hn.com.tigo.josm.drivers.as400.core.QueueReaderOperation;
import hn.com.tigo.josm.drivers.as400.core.QueueWritterOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;
import hn.com.tigo.josm.orchestrator.adapter.as400.utils.TaskUtils;

/**
 * The AS400QueueMockTask is responsible to execute As400 driver with execution
 * parameters.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 28/01/2015 08:48:47 AM 2015
 */
@WebService
@Stateless(mappedName = "AS400QueueTask")
public class AS400QueueTask extends AbstractTask<AbstractDriverQueue, AS400Driver, AS400AdapterConfigType>
		implements Task {
	
	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400QueueTask.class.getName());

	/** Attribute that determine _adapter. */
	@EJB
	private AS400Adapter _adapter;

	/**
	 * Instantiates a new ExchangeAS400Task.
	 */
	public AS400QueueTask() {
		super();
	}

	/**
	 * Setup write parameters based on parameters on input request parameters and is
	 * used to compare whether the values ​​of {@link ExchangeAS400Request} object's
	 * parameters match the values ​​of class {@link TaskRequestType} object's
	 * parameter.
	 * 
	 * @param taskType
	 *            the task type is an {@link TaskRequestType} object with AS400
	 *            parameters pair values.
	 * @param exchangeAS400Request
	 *            the exchange as400 request is an {@link ExchangeAS400Request}
	 *            object with AS400 parameters pair values.
	 * @return the As400 parameter list after validation parameter values.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private List<Object> setupWriteParams(final TaskRequestType taskType,
			final ExchangeAS400Request exchangeAS400Request) throws AdapterException {
		final Map<String, Object> values = TaskUtils.getValues(taskType.getParameters());
		final String[] definition = exchangeAS400Request.getQueueDefinition()
				.split("\\" + exchangeAS400Request.getQueueSplit());
		final List<Object> listQueueParameters = new LinkedList<>();
		final StringBuilder strBuilder = new StringBuilder();
		for (String s : definition) {
			if (!values.containsKey(s)) {
				strBuilder.append(s);
				strBuilder.append(" , ");
			}
			listQueueParameters.add(values.get(s));
		}

		final String missingParams = strBuilder.toString();

		if (!missingParams.isEmpty()) {
			final String errorMessage = "Missing Parameters : " + missingParams;
			LOGGER.error(errorMessage);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, errorMessage);
		}
		return listQueueParameters;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AbstractDriverQueue createRequest(final TaskRequestType taskReq) throws AdapterException {
		final ExchangeAS400Request request = new ExchangeAS400Request();
		final String queueMode = AS400Adapter.getParameterValue(AS400AdapterConstants.PARAM_QUEUEMODE, taskReq);
		printParameterValue(AS400AdapterConstants.PARAM_QUEUEMODE, queueMode);
		validateParameter(AS400AdapterConstants.PARAM_QUEUEMODE, queueMode, AdapterValidationType.ALFANUMERIC, true);
		request.setQueueMode(queueMode);

		final String queueName = AS400Adapter.getParameterValue(AS400AdapterConstants.PARAM_QUEUENAME, taskReq);
		printParameterValue(AS400AdapterConstants.PARAM_QUEUENAME, queueName);
		validateParameter(AS400AdapterConstants.PARAM_QUEUENAME, queueName, AdapterValidationType.ALFANUMERIC, true);
		request.setQueueName(queueName);

		final AS400DriverType as400DriverConfig = findByQueueName(queueName);
		request.setQueueUser(as400DriverConfig.getUser());
		request.setQueuePassword(as400DriverConfig.getPassword());
		request.setQueueIPAddress(as400DriverConfig.getEndPoint());
		request.setQueuelibName(as400DriverConfig.getQueueLibName());
		request.setQueueDefinition(as400DriverConfig.getQueueDefinition());
		request.setQueueSplit(as400DriverConfig.getQueueSplit());

		return this.getOperationInstance(request, taskReq);
	}

	/**
	 * Gets the operation instance.
	 *
	 * @param request
	 *            the request
	 * @param taskReq
	 *            the task req
	 * @return the operation instance
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AbstractDriverQueue getOperationInstance(final ExchangeAS400Request request, final TaskRequestType taskReq)
			throws AdapterException {

		final String paramWrite = Mode.WRITE.toString().toLowerCase();
		final String paramRead = Mode.READ.toString().toLowerCase();

		if (request.getQueueMode().equals(paramWrite)) {
			final List<Object> listQueueParameters = setupWriteParams(taskReq, request);
			return new QueueWritterOperation(request,
					listQueueParameters.toArray(new String[listQueueParameters.size()]));
		} else if (request.getQueueMode().equals(paramRead)) {
			return new QueueReaderOperation(request);
		} else {
			final String errorMessage = "Invalid Queue Mode";
			LOGGER.error(errorMessage);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, errorMessage);
		}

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
		for (AS400DriverType driverConfig : _adapter.getProperties().getAs400DriverConfig()) {
			if (driverConfig.getQueueName().equals(queueName)) {
				return driverConfig;
			}
		}
		final String errorMessage = "Queue Name Not found";
		LOGGER.error(errorMessage);
		throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, errorMessage);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver driver) throws AdapterException {
		return driver.execute(_request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AS400Driver, AS400AdapterConfigType> getSingletonAdapter() {
		return _adapter;
	}

}
