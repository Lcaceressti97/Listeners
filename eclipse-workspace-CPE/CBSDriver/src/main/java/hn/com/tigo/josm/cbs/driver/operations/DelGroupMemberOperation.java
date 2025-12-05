package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the DelGroupMember operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface is used
 * for delete a group member.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 3/05/2018 12:07:59 PM 2018
 */
public class DelGroupMemberOperation extends AbstractDriver<DelGroupMemberResultMsg> {

	/** Attribute that determine request. */
	private final DelGroupMemberRequestMsg request;

	/**
	 * Instantiates a new del group member operation.
	 *
	 * @param request
	 *            the request
	 */
	public DelGroupMemberOperation(final DelGroupMemberRequestMsg request) {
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

			final DelGroupMemberResultMsg responseService = this.getResult(result, DelGroupMemberResultMsg.class);
			parameterArray.getParameter().add(
					this.buildNewParameter(CbsDriverConstants.VERSION, responseService.getResultHeader().getVersion()));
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
