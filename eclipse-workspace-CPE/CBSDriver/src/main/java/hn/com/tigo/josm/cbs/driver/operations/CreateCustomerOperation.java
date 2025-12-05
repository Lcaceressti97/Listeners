package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.CreateCustomerRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.CreateCustomerResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the CreateCustomer operation
 * is executed in the CBSInterface_BC_Services.wsdl file. The OwnershipInfo node
 * specifying the home BE in the message body is mandatory for creating a
 * registrant. This interface will be used for create a new customer.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:58 AM 2018
 */
public class CreateCustomerOperation extends AbstractDriver<CreateCustomerResultMsg> {

	/** Attribute that determine request. */
	private final CreateCustomerRequestMsg request;

	/**
	 * Instantiates a new creates the customer operation.
	 *
	 * @param request
	 *            the request
	 */
	public CreateCustomerOperation(final CreateCustomerRequestMsg request) {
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
			final CreateCustomerResultMsg responseService = this.getResult(result, CreateCustomerResultMsg.class);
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
