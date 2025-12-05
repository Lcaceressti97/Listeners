package hn.com.tigo.josm.mobiquity.executor;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CASH_IN_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CODE_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MESSAGE_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MESSAGE_ERROR_CASH_IN;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.core.MobiquityCashInRequest;
import hn.com.tigo.josm.mobiquity.driver.CashInAbstractDriver;

/**
 * Class responsible for executing the CashIn operation invoking the web service.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 7, 2017
 */
public class CashInExecutor extends CashInAbstractDriver<MobiquityCashInRequest> {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(CashInExecutor.class);

	/**
	 * Instantiates a new cash in executor.
	 *
	 * @param request the request
	 */
	public CashInExecutor(final MobiquityCashInRequest request) {
		super(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.mobiquity.driver.CashInAbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = new TaskResponseType();
		try {
			String finalRequest = generarRequestCashIn(request);
			String xmlStr = httpServiceWb.invoke(finalRequest, StandardCharsets.UTF_8);
			LOGGER.info(CASH_IN_TAG + " Request: " + finalRequest + " Response: " + xmlStr);
			if(xmlStr == null || xmlStr.isEmpty()) {
				response = createResponse(CODE_ERROR, MESSAGE_ERROR, null);
				LOGGER.info("Operation Fail: " + MESSAGE_ERROR);
			}else{
				response = generateResponse(xmlStr);
			}
		} catch (Exception e) {
			LOGGER.error(MESSAGE_ERROR_CASH_IN + e.getMessage(), e);
			response = createResponse(CODE_ERROR, MESSAGE_ERROR_CASH_IN + e.getMessage(), null);
		}
		return response;
	}
}
