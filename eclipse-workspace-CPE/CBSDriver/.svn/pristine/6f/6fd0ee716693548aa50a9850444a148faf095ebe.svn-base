package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeResultMsg;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 *  This class ChangeSubPaymentModeOperationallows the change of subscriber payment mode.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 09-10-2018 04:02:40 PM 2018
 */
public class ChangeSubPaymentModeOperation extends AbstractDriver<ChangeSubPaymentModeResultMsg> {

	/** Attribute that determine request. */
	private final ChangeSubPaymentModeRequestMsg request;
	
	/**
	 * Instantiates a new change sub payment mode operation.
	 *
	 * @param request the request
	 */
	public ChangeSubPaymentModeOperation(final ChangeSubPaymentModeRequestMsg request) {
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
			final ChangeSubPaymentModeResultMsg responseService = this.getResult(result, ChangeSubPaymentModeResultMsg.class);		
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), new ParameterArray());
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
