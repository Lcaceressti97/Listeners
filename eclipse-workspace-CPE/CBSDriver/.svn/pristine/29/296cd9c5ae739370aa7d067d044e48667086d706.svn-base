package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the ChangeOfferingProperty
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for change the offering instance attributes.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:16 AM 2018
 */
public class ChangeOfferingPropertyOperation extends AbstractDriver<ChangeOfferingPropertyResultMsg> {

	/** Attribute that determine request. */
	private final ChangeOfferingPropertyRequestMsg request;

	/**
	 * Instantiates a new operation for {@link ChangeOfferingPropertyRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public ChangeOfferingPropertyOperation(final ChangeOfferingPropertyRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final ChangeOfferingPropertyResultMsg responseService = this.getResult(result,
					ChangeOfferingPropertyResultMsg.class);
			response = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), new ParameterArray());
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
