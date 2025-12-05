package hn.com.tigo.josm.orchestrator.adapter.kannel;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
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
import hn.com.tigo.josm.common.configuration.dto.KannelDriverType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.InstanceType;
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
@WebService
@Stateless(mappedName = "KannelSendSMSTask")
public class KannelSendSMSTask extends AbstractTask<KannelRequest, KannelDriver, KannelAdapterConfiguration>
		implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(KannelSendSMSTask.class);

	/** Attribute that determine the Constant STATUS_OK. */
	private static final int STATUS_OK = 202;

	/** Attribute that determine the Constant STATUS_OK. */
	private static final int OK_VALUE = 0;

	/** Attribute that determine the Constant PARAM_FROM. */
	private static final String PARAM_FROM = "FROM";

	/** Attribute that determine the Constant PARAM_TO. */
	private static final String PARAM_TO = "TO";

	/** Attribute that determine the Constant PARAM_MESSAGE. */
	private static final String PARAM_MESSAGE = "MESSAGE";

	/** Attribute that determine a Constant of INSTANCE. */
	private static final String INSTANCE = "INSTANCE";

	/** Attribute that determine _kannelAdapter. */
	@EJB
	private KannelAdapter _kannelAdapter;

	/** Attribute that determine configList. */
	private Map<String, List<KannelDriverType>> configList;

	/**
	 * Instantiates a new Kannel Send SMS Task.
	 */
	public KannelSendSMSTask() {
		super();
	}

	/**
	 * Inits the configuration map.
	 * @throws AdapterException 
	 */	
	public void init() throws AdapterException {
		this.configList = new HashMap<>();
		
		if(this._kannelAdapter.getAdapterConfig() == null) {
			final String message = "Configuration not found in DB.";
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}
		
		for (InstanceType instance : this._kannelAdapter.getAdapterConfig().getInstances()) {
			final String key = instance.getName().toUpperCase();
			if (!this.configList.containsKey(key)) {
				this.configList.put(key, instance.getKannelDriverConfig());
			}
		}
	}

	/**
	 * Method responsible to create the request for sendSMS task by setting the
	 * incoming parameter.
	 *
	 * @param taskType
	 *            the task type
	 * @return KannelRequest
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected KannelRequest createRequest(final TaskRequestType taskType) throws AdapterException {
		this.init();
		final KannelRequest kRequest = new KannelRequest();
		String paramValue = KannelAdapter.getParameterValue(PARAM_FROM, taskType);
		printParameterValue(PARAM_FROM, paramValue);
		validateParameter(PARAM_FROM, paramValue, AdapterValidationType.ALFANUMERIC, true);
		kRequest.setFrom(paramValue);

		paramValue = KannelAdapter.getParameterValue(PARAM_TO, taskType);
		printParameterValue(PARAM_TO, paramValue);
		validateParameter(PARAM_TO, paramValue, AdapterValidationType.NUMERIC, true);
		validateParameterLength(PARAM_TO, paramValue, 11);
		final String to = paramValue;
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

		paramValue = KannelAdapter.getParameterValue(INSTANCE, taskType) == null ? "DEFAULT"
				: KannelAdapter.getParameterValue(INSTANCE, taskType).toUpperCase();
		printParameterValue(INSTANCE, paramValue);

		if (!configList.containsKey(paramValue)) {
			final String message = "The instance value is not defined in the adapter configuration.";
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR.getError(), message);
		}

		final List<KannelDriverType> list = configList.get(paramValue);
		final long position = Long.parseLong(to) % list.size();

		kRequest.setEndPoint(list.get((int) position).getEndPoint());
		kRequest.setUser(list.get((int) position).getUser());
		kRequest.setPassword(list.get((int) position).getPassword());

		return kRequest;
	}

	/**
	 * Method responsible to create the response for KannelSendSMSTask just after
	 * the execution of the task.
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

	/**
	 * Execute driver task.
	 *
	 * @param driver
	 *            the driver
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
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
			kres = driver.sendSMS(_request);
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

	/**
	 * Gets the singleton adapter.
	 *
	 * @return the singleton adapter
	 */
	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<KannelDriver, KannelAdapterConfiguration> getSingletonAdapter() {
		return this._kannelAdapter;
	}

}
