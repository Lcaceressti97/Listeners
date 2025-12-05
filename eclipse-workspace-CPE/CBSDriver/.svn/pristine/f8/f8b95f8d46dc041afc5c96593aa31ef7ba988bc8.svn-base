package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.CustDeactivationRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.CustDeactivationResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * 
 * This class clients are removed in CBS and recycled in AS400
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see 
 * @since 1/08/2018 11:01:09 AM 2018
 */
public class CustDeactivationOperation extends AbstractDriver<CustDeactivationResultMsg> {
	
	/** Attribute that determine request. */
	private final CustDeactivationRequestMsg request;
	
	/**
	 * Instantiates a new cust deactivation operation.
	 *
	 * @param request the request
	 */
	public CustDeactivationOperation(final CustDeactivationRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType responseDriver = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);

			final CustDeactivationResultMsg responseService = this.getResult(result, CustDeactivationResultMsg.class);
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), new ParameterArray());
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
