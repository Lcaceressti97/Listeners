package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.ChangeCustInfoRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeCustInfoResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class the information of clients on CBS is modified.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see 
 * @since 1/08/2018 01:44:12 PM 2018
 */
public class ChangeCustInfoOperation extends AbstractDriver<ChangeCustInfoResultMsg> {
	
	/** Attribute that determine request. */
	private final ChangeCustInfoRequestMsg request;
	
	/**
	 * Instantiates a new change cust info operation.
	 *
	 * @param request the request
	 */
	public ChangeCustInfoOperation(final ChangeCustInfoRequestMsg request) {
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

			final ChangeCustInfoResultMsg responseService = this.getResult(result, ChangeCustInfoResultMsg.class);
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), new ParameterArray());
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
