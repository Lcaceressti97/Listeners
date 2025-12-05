package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the DeductionRollBack
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface is used for add bill statements for customer.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:38:22 AM 2018
 */
public class FeeDeductionRollBackOperation extends AbstractDriver<FeeDeductionRollBackResultMsg> {

	/** Attribute that determine request. */
	private final FeeDeductionRollBackRequestMsg request;

	/**
	 * Instantiates a new fee deduction roll back operation.
	 *
	 * @param request
	 *            the request
	 */
	public FeeDeductionRollBackOperation(final FeeDeductionRollBackRequestMsg request) {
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

			final FeeDeductionRollBackResultMsg responseService = this.getResult(result,
					FeeDeductionRollBackResultMsg.class);
			if (responseService.getFeeDeductionRollBackResult() != null) {
				parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.DEDUCT_SERIAL_NO_PARAM,
						responseService.getFeeDeductionRollBackResult().getDeductSerialNo()));
			}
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
