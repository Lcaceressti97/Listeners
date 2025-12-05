package hn.com.tigo.josm.gateway.services.gateway;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;

/**
 * KannelAdapterManagerUssd.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 06-09-2015 09:32:26 AM 2015
 */
public class KannelAdapterManager  {

	/** The Constant PREFIX_NUMBER. */
	public static final String PREFIX_NUMBER = "504";

	/** The Constant NUMBER_LENGHT. */
	public static final int NUMBER_LENGHT = 8;

	/** Attribute that determine the Constant PARAM_FROM. */
	public static final String PARAM_FROM = "FROM";

	/** Attribute that determine the Constant PARAM_TO. */
	public static final String PARAM_TO = "TO";

	/** Attribute that determine the Constant PARAM_MESSAGE. */
	public static final String PARAM_MESSAGE = "MESSAGE";

	/**
	 * Builds the task request type.
	 * 
	 * @return the task request type
	 */
	public TaskRequestType buildTaskRequestType(final String from , final String to, final String message) {

		final ParameterType parameterTypeFrom = new ParameterType();
		parameterTypeFrom.setName(PARAM_FROM);
		parameterTypeFrom.setValue(from);

		final ParameterType parameterTypeTo = new ParameterType();
		parameterTypeTo.setName(PARAM_TO);
		parameterTypeTo.setValue(to);

		final ParameterType parameterTypeMessage = new ParameterType();
		parameterTypeMessage.setName(PARAM_MESSAGE);
		parameterTypeMessage.setValue(message);

		final ParameterArray parameterArray = new ParameterArray();
		parameterArray.getParameter().add(parameterTypeFrom);
		parameterArray.getParameter().add(parameterTypeTo);
		parameterArray.getParameter().add(parameterTypeMessage);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);

		return taskRequestType;

	}


}
