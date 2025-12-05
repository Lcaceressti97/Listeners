package hn.com.tigo.josm.orchestrator.adapter.kannel;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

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
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelAdapterConfiguration;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelDriver;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelRequest;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelResponse;

/**
 * The KannelSendSMSPrestamitoTask is responsible to send sms for Kannel
 * service.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 */
@Deprecated
@WebService
@Stateless(mappedName = "KannelSendSMSPrestamitoTask")
public class KannelSendSMSPrestamitoTask extends AbstractTask<KannelRequest, KannelDriver, KannelAdapterConfiguration>
		implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(KannelSendSMSPrestamitoTask.class);

	/** Attribute that determine the Constant STATUS_OK. */
	private static final int STATUS_OK = 202;

	/** Attribute that determine the Constant STATUS_OK. */
	private static final int OK_VALUE = 0;

	/** Attribute that determine the Constant PARAM_FROM. */
	private static final String PARAM_FROM = "FROM";

	/** Attribute that determine the Constant PARAM_TOKEN. */
	private static final String PARAM_TOKEN = "TOKEN";

	/** Attribute that determine the Constant TOKEN_PRESTA. */
	private static final String TOKEN_PRESTA = "PRESTATIGO";

	/** Attribute that determine the Constant PARAM_TO. */
	private static final String PARAM_TO = "TO";

	/** Attribute that determine the Constant PARAM_MESSAGE. */
	private static final String PARAM_MESSAGE = "MESSAGE";

	/** Attribute that determine _kannelAdapter. */
	@EJB
	private KannelAdapter _kannelAdapter;

	/**
	 * Instantiates a new KannelSendSMSPrestamitoTask.
	 */
	public KannelSendSMSPrestamitoTask() {
		super();
	}

	/**
	 * Method responsible to create the request for sendSMSPrestamito task by
	 * setting the incoming parameter.
	 *
	 * @param taskType
	 *            the task type
	 * @return the KannelRequest
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected KannelRequest createRequest(final TaskRequestType taskType) throws AdapterException {
		final KannelRequest kRequest = new KannelRequest();

		String token = KannelAdapter.getParameterValue(PARAM_TOKEN, taskType);
		printParameterValue(PARAM_TOKEN, token);
		validateParameter(PARAM_TOKEN, token, AdapterValidationType.ALFANUMERIC, true);

		if (TOKEN_PRESTA.equals(token)) {
			String paramValue = KannelAdapter.getParameterValue(PARAM_FROM, taskType);
			printParameterValue(PARAM_FROM, paramValue);
			validateParameter(PARAM_FROM, paramValue, AdapterValidationType.ALFANUMERIC, true);
			kRequest.setFrom(paramValue);

			paramValue = KannelAdapter.getParameterValue(PARAM_TO, taskType);
			printParameterValue(PARAM_TO, paramValue);
			validateParameter(PARAM_TO, paramValue, AdapterValidationType.NUMERIC, true);
			kRequest.setTo(paramValue);

			paramValue = KannelAdapter.getParameterValue(PARAM_MESSAGE, taskType) == null ? ""
					: KannelAdapter.getParameterValue(PARAM_MESSAGE, taskType);
			printParameterValue(PARAM_MESSAGE, paramValue);

			try {
				paramValue = URLEncoder.encode(paramValue, StandardCharsets.UTF_8.toString());
			} catch (UnsupportedEncodingException ex) {
				LOGGER.error(ex.getMessage(), ex);
				throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, ex.getMessage(), ex);
			}
			kRequest.setMessage(paramValue);
		} else {
			throw new AdapterException(AdapterErrorCode.INVALID_AUTHENTICATION_ERROR,
					AdapterErrorCode.INVALID_AUTHENTICATION_ERROR.getMessage());
		}

		return kRequest;
	}

	/**
	 * Method responsible to create the response for KannelSendSMSPrestamitoTask
	 * just after the execution of the task.
	 *
	 * @param response
	 *            the response
	 * @return the task response type
	 */
	protected TaskResponseType createResponse(final KannelResponse response) {
		final TaskResponseType resType = new TaskResponseType();
		int code = OK_VALUE;
		if (response.getStatusCode() != STATUS_OK) {
			code = response.getStatusCode();
		}
		resType.setResponseCode(code);
		LOGGER.info("ResponseCode: " + code);
		resType.setResponseDescription(response.getResultMessage());
		LOGGER.info("ResponseDescription: " + response.getResultMessage());

		return resType;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask()
	 */
	@Override
	protected TaskResponseType executeDriverTask(final KannelDriver driver) throws AdapterException {
		final KannelResponse kres;
		try {
			LOGGER.info("Init " + this.getClass().getName());
			kres = driver.sendSMSPrestamito(_request);
			LOGGER.info("Reponse" + this.getClass().getName());
			LOGGER.info("End " + this.getClass().getName());
		} catch (IOException ex) {
			_flagRemoveDriver = Boolean.TRUE;
			LOGGER.error(ex.getMessage(), ex);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, ex.getMessage(), ex);
		}
		if (kres.getStatusCode() != 202) {
			_flagRemoveDriver = Boolean.TRUE;
		}
		final TaskResponseType response = createResponse(kres);

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<KannelDriver, KannelAdapterConfiguration> getSingletonAdapter() {
		return _kannelAdapter;
	}

}
