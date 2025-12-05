package hn.com.tigo.josm.drivers.as400.core;

import static hn.com.tigo.josm.drivers.as400.AS400DriverMessage.SUCCESS;

import java.util.List;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.exceptions.AS400ServiceException;

/**
 * ExchangeAS400ExecuteProgramOperation, allows execute AS400 programs 
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 30/04/2018 10:28:37 AM 2018
 */
public class ExecuteProgramOperation extends AbstractDriverExecuteProgram {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ExecuteProgramOperation.class);

	/** Attribute that determine {@link ExchangeAS400Request} instance. */
	private final ExchangeAS400Request request;

	/** Attribute that determine parameters of the program. */
	private final AS400DTO[] parameters;

	/** Attribute that encapsulate he output parameters list. */
	private final List<ParameterType> outputParameters;

	/**
	 * Instantiates a new exchange AS 400 execute program operation.
	 *
	 * @param request
	 *            the {@link ExchangeAS400Request} instance
	 * @param parameters
	 *            the parameters of the program
	 * @param outputParameters
	 *            the output parameters list
	 */
	public ExecuteProgramOperation(final ExchangeAS400Request request, final AS400DTO[] parameters,
			final List<ParameterType> outputParameters) {
		super(request);
		this.request = request;
		this.parameters = parameters;
		this.outputParameters = outputParameters;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * hn.com.tigo.josm.drivers.as400.core.AbstractDriverExecuteProgram#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		LOGGER.info("Executing Program (" + request.getProgramName() + ") AS400");

		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(Integer.parseInt(SUCCESS.getCode()));
		response.setResponseDescription(SUCCESS.getValue());

		try {

			final AS400ExecuteProgramResponse output = this.executeProgram(request.getQueueLibName(),
					request.getProgramName(), parameters);

			if (!output.isResult()) {
				final String message = output.getParameters().get(0);
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
			}

			if (!output.getParameters().isEmpty()) {
				response.setParameters(createParameterArray(output.getParameters()));
			}
		} catch (AS400ServiceException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		LOGGER.info("Program Executed.");
		return response;
	}

	/**
	 * Method responsible to creates the output parameter array.
	 *
	 * @param parameters
	 *            the parameters
	 * @return the parameter array
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private ParameterArray createParameterArray(final List<String> parameters) throws AdapterException {
		final ParameterArray paramArray = new ParameterArray();
		int cont = 0;
		for (String paramValue : parameters) {
			final ParameterType parameter = this.outputParameters.get(cont);
			parameter.setValue(paramValue);
			paramArray.getParameter().add(parameter);
			cont++;
		}
		return paramArray;
	}

}
