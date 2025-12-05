package hn.com.tigo.josm.mobiquity.executor;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CODE_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MESSAGE_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MESSAGE_ERROR_CUST_REG;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.core.MobiquityCusRegRequest;
import hn.com.tigo.josm.mobiquity.driver.CustRegAbstractDriver;

/**
 * Class responsible for executing the CustReg operation invoking the web service.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 7, 2017
 */
public class CustRegExecutor extends CustRegAbstractDriver<MobiquityCusRegRequest> {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(CustRegExecutor.class);

	/**
	 * Instantiates a new cust reg executor.
	 *
	 * @param request the request
	 */
	public CustRegExecutor(final MobiquityCusRegRequest request) {
		super(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.mobiquity.driver.AbstractDriverBase#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = new TaskResponseType();
		try {
			String finalRequest = generarRequestCustReg(request);
			String xmlStr = httpServiceWb.invoke(finalRequest, StandardCharsets.UTF_8);
			if(xmlStr == null || xmlStr.isEmpty()){
				response = createResponse(CODE_ERROR, MESSAGE_ERROR, null);
				LOGGER.info("CustReg Operation Fail: " + MESSAGE_ERROR);
			}else{
				response = generateResponse(xmlStr);
			}
		} catch (Exception e) {
			LOGGER.error(MESSAGE_ERROR_CUST_REG + e.getMessage(), e);
			response = createResponse(CODE_ERROR, MESSAGE_ERROR_CUST_REG + e.getMessage(), null);
		}
		return response;
	}
}
