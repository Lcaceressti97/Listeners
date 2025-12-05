package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the CreateSubscriber
 * operation is executed in the CBSInterface_BC_Services.wsdl file. A primary
 * offering must be selected during subscriber creation. The OwnershipInfo node
 * specifying the home BE in the message body is mandatory for creating a
 * registrant. The new subscriber can be in the Idle or Active state. The
 * subscriber and primary offering take effect immediately. The supplementary
 * offering takes effect immediately or at a scheduled time. This interface will
 * be used for create a new subscriber.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:38:10 AM 2018
 */
public class CreateSubscriberOperation extends AbstractDriver<CreateSubscriberResultMsg> {

	/** Attribute that determine request. */
	private final CreateSubscriberRequestMsg request;

	/**
	 * Instantiates a new creates the subscriber operation.
	 *
	 * @param request
	 *            the request
	 */
	public CreateSubscriberOperation(final CreateSubscriberRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);

			final CreateSubscriberResultMsg responseService = this.getResult(result, CreateSubscriberResultMsg.class);
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), new ParameterArray());
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);
		}

		return validateResponse(responseDriver);
	}

}
