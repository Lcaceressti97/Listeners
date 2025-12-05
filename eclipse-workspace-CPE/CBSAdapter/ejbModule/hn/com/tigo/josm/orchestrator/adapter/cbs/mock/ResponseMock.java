package hn.com.tigo.josm.orchestrator.adapter.cbs.mock;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

/**
 * Mock for {@link ResponseMock}
 * The Class ResponseMock.
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see
 * @since 14/03/2016
 */
public final class ResponseMock {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(ResponseMock.class);

	/**
	 * Instantiates a new response mock.
	 */
	private ResponseMock() {
	}

	/**
	 * Response Mock Task All.
	 *
	 * @return TaskResponseType
	 */
	public static TaskResponseType responseMock() {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(CbsAdapterConstants.CODE_EXITO);
		response.setResponseDescription(CbsAdapterConstants.RESPONSE);
		response.setParameters(null);
		LOGGER.info(CbsAdapterConstants.RESPONSE);
		return response;
	}
}
