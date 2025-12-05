/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.as400;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.configuration.dto.AS400AdapterProgramType;
import hn.com.tigo.josm.common.configuration.dto.AS400ParameterType;
import hn.com.tigo.josm.common.configuration.dto.EnumAS400Type;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.AS400DTO;
import hn.com.tigo.josm.drivers.as400.core.ExchangeAS400Request;
import hn.com.tigo.josm.drivers.as400.core.ExecuteProgramOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;
import hn.com.tigo.josm.orchestrator.adapter.as400.utils.TaskUtils;

/**
 * The AS400ExecuteProgramTask is responsible to get the As400driver response
 * based on parameter commands.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 28/01/2015 08:48:47 AM 2015
 */
@WebService
@Stateless(mappedName = "AS400ExecuteProgramTask")
public class AS400ExecuteProgramTask extends AbstractTask<ExecuteProgramOperation, AS400Driver, AS400AdapterConfigType>
		implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400ExecuteProgramTask.class.getName());

	/** Attribute that determine a Constant of DECIMAL_TYPE. */
	private static final String DECIMAL_TYPE = "decimal";

	/** Attribute that determine the {@link AS400AdapterProgramType} field */
	private AS400AdapterProgramType _as400ProgramConfig;

	/** Attribute that determine output parameters list. */
	private List<ParameterType> _outputParameters;

	/** Attribute that determine {@link AS400Adapter} instance. */
	@EJB
	private AS400Adapter _adapter;

	/**
	 * Instantiates a new ExchangeAS400Task.
	 */
	public AS400ExecuteProgramTask() {
		super();
	}

	/**
	 * Creates the a s400 parameter.
	 *
	 * @param value
	 *            the value
	 * @param type
	 *            the type
	 * @param isOut
	 *            the is out
	 * @param size
	 *            the size
	 * @param complement
	 *            the complement
	 * @param decimals
	 *            the decimals
	 * @return the a s400 dto
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AS400DTO createAS400Parameter(final String value, final String type, final boolean isOut,
			final Integer size, final boolean complement, final Integer decimals) throws AdapterException {
		final AS400DTO as400Dto = new AS400DTO();
		as400Dto.setType(type);
		as400Dto.setIsOut(isOut);
		as400Dto.setSize(size);
		as400Dto.setDecimals(decimals);
		String finalValue = value;
		if (complement && type.equals(DECIMAL_TYPE)) {
			finalValue = StringUtils.leftPad(value, size, "0");
		} else if (complement) {
			finalValue = StringUtils.rightPad(value, size, " ");
		}
		as400Dto.setValue(finalValue);
		return as400Dto;
	}

	/**
	 * Setup program parameters based on parameters on input request parameters and
	 * is used to compare whether the values â€‹â€‹of {@link ExchangeAS400Request}
	 * object's parameters match the values â€‹â€‹of class {@link TaskRequestType}
	 * object's parameter.
	 *
	 * @return the a s400 dt o[]
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AS400DTO[] setupProgramParams(final TaskRequestType taskRequest) throws AdapterException {
		final Map<String, Object> values = TaskUtils.getValues(taskRequest.getParameters());
		final List<AS400DTO> listProgramParameters = new LinkedList<>();
		_outputParameters = new ArrayList<ParameterType>();
		for (AS400ParameterType as400Parameter : _as400ProgramConfig.getAs400ParameterConfig()) {
			Object parameter = values.get(as400Parameter.getName());
			final boolean output = as400Parameter.isOutput();
			if (parameter == null && !output) {
				final String msgError = String.format(AS400AdapterConstants.MSG_FIND_PARAMETER_ERROR,
						as400Parameter.getName());
				LOGGER.error(msgError);
				throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, msgError);
			}
			final int size = as400Parameter.getSize();
			final EnumAS400Type type = as400Parameter.getType();
			final boolean complement = as400Parameter.isComplement();

			if (output) {
				parameter = 0;
				final ParameterType outputParam = new ParameterType();
				outputParam.setName(as400Parameter.getName());
				_outputParameters.add(outputParam);
			} else {
				printParameterValue(as400Parameter.getName(), parameter.toString());
			}
			listProgramParameters.add(createAS400Parameter(parameter.toString(), type.value(), output, size, complement,
					as400Parameter.getDecimals()));
		}

		return listProgramParameters.toArray(new AS400DTO[listProgramParameters.size()]);
	}

	/**
	 * Find by queue name program in AS400Driver in AS400Adapter.xml configuration
	 * file.
	 * 
	 * @param programName
	 *            the queue name corresponding to program name in configuration file
	 *            named AS400Adapter.xml
	 * @return the a s400 driver type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private AS400AdapterProgramType findByProgramName(final String programName) throws AdapterException {
		final AS400AdapterConfigType as400AdapterConfig = _adapter.getAdapterConfig();
		for (AS400AdapterProgramType programConfig : as400AdapterConfig.getAs400ProgramConfig()) {
			if (programConfig.getAs400ProgramName().equals(programName)) {
				_as400ProgramConfig = programConfig;
				return _as400ProgramConfig;
			}
		}
		final String errorMessage = String.format(AS400AdapterConstants.MSG_FIND_PROGRAM_ERROR, programName);
		LOGGER.error(errorMessage);
		throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, errorMessage);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ExecuteProgramOperation createRequest(final TaskRequestType taskReq) throws AdapterException {

		final ExchangeAS400Request request = new ExchangeAS400Request();
		final String paramValue = AS400Adapter.getParameterValue(AS400AdapterConstants.PARAM_PROGRAM_NAME, taskReq);
		printParameterValue(AS400AdapterConstants.PARAM_PROGRAM_NAME, paramValue);
		validateParameter(AS400AdapterConstants.PARAM_PROGRAM_NAME, paramValue, AdapterValidationType.ALFANUMERIC,
				true);
		request.setProgramName(paramValue);

		final AS400AdapterProgramType programConfig = findByProgramName(paramValue);
		request.setQueueIPAddress(programConfig.getEndPoint());
		request.setQueueUser(programConfig.getUser());
		request.setQueuePassword(programConfig.getPassword());
		request.setQueuelibName(programConfig.getAs400ProgramLib());
		return new ExecuteProgramOperation(request, setupProgramParams(taskReq), this._outputParameters);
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
