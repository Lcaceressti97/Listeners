/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import hn.com.tigo.cpe.siebel.driver.common.Parameter;
import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * The Class UpdateStatusNotification, is used to update the satus of notification.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
public class UpdateStatusNotification extends AbstractDriver<Object> {
	
	/** The Constant for writing console message. */
	private static final Logger LOGGER = Logger.getLogger(UpdateStatusNotification.class);
	
	/** Attribute that determine a Constant of OBJECT_ROOT. */
	private static final String OBJECT_ROOT = "gen:GeneralResponse";

	/** Id of subscriber. */
	private String suscriber;
	
	/** Current status of notification. */
	private String currentStatus;

	/** Previous status of notification. */
	private String previousStatus;

	/** Annex code. */
	private String annex;
	
	/**
	 * Instantiates a new UpdateStatusNotification.
	 *
	 * @param suscriber            Id of subscriber.
	 * @param currentStatus            Current status of notification.
	 * @param previousStatus            Previous status of notification.
	 * @param annex            Annex code.
	 * @throws AdapterException the adapter exception
	 */
	public UpdateStatusNotification(final String suscriber, final String currentStatus, final String previousStatus,
			final String annex) throws AdapterException {
		super();
		this.suscriber = suscriber;
		this.currentStatus = currentStatus;
		this.previousStatus = previousStatus;
		this.annex = annex;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.siebel.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final TaskResponseType responseType = new TaskResponseType();
		String response = null;
		final String requestStr = String.format(this.generateRequest(), this.currentStatus, this.previousStatus,
				this.annex, this.suscriber);

		try {
			response = httpConnectorUSN.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(response);
		} catch (HttpClientException e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		final ParameterArray parameterArray = new ParameterArray();
		final JSONObject jsonObject = super.getJsonResponse(response);
		if(jsonObject != null && jsonObject.has(OBJECT_ROOT)) {
			final JSONObject generalResponse = jsonObject.getJSONObject(OBJECT_ROOT);
			parameterArray.getParameter().add(super.getParemeter(SiebelDriverConstants.CODE,  generalResponse.get(Parameter.CODE.name().toLowerCase()).toString()));
			parameterArray.getParameter().add(super.getParemeter(SiebelDriverConstants.MESSAGE,  generalResponse.getString(Parameter.MESSAGE.name().toLowerCase())));
			parameterArray.getParameter().add(super.getParemeter(SiebelDriverConstants.STATUS,  generalResponse.getString(Parameter.STATUS.name().toLowerCase())));
			parameterArray.getParameter().add(super.getParemeter(SiebelDriverConstants.UTI,  generalResponse.getString(Parameter.UTI.name().toLowerCase())));
		}
		responseType.setResponseCode(SiebelResponse.SUCCES.getCode());
		responseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
		responseType.setParameters(parameterArray);
		
		return validateResponse(responseType);
	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 */
	private String generateRequest() {
		final StringBuilder request = new StringBuilder(); 
		request.append("<sch:UpdateStatusNotification 	xmlns:sch=\"http://tigo.com/NotificationServices/UpdateStatusNotification/schema\" xmlns:sch1=\"http://tigo.com/commons/resources/additional/v1/schema\">");
		request.append("<sch:currentStatus>%s</sch:currentStatus>");
		request.append("<sch:previousStatus>%s</sch:previousStatus>");
		request.append("<sch:annex>%s</sch:annex>");
		request.append("<sch:subscriber>%s</sch:subscriber>");
		request.append("</sch:UpdateStatusNotification>");
		return request.toString();
	}

}
