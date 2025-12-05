package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.CreateAccountRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.CreateAccountResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the CreateAccount operation
 * is executed in the CBSInterface_BC_Services.wsdl file. If an account to be
 * created has a parent account, the bill cycle for the account must be the same
 * as that for the parent account. This interface will be used for create a new
 * account.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:52 AM 2018
 */
public class CreateAccountOperation extends AbstractDriver<CreateAccountResultMsg> {

	/** Attribute that determine request. */
	private CreateAccountRequestMsg request;

	/**
	 * Instantiates a new creates the account operation.
	 *
	 * @param request
	 *            the request
	 */
	public CreateAccountOperation(final CreateAccountRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final ParameterArray parameterArray = new ParameterArray();
		TaskResponseType responseDriver = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final CreateAccountResultMsg responseService = this.getResult(result, CreateAccountResultMsg.class);
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		validateResponse(responseDriver);
		return responseDriver;
	}

}
