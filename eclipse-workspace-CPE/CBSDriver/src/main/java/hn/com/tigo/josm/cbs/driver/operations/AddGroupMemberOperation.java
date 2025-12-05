package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.AddGroupMemberResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the AddGroupMember operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface is used
 * for add subscriber group members.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 3/05/2018 12:06:55 PM 2018
 */
public class AddGroupMemberOperation extends AbstractDriver<AddGroupMemberResultMsg> {

	/** Attribute that determine request. */
	private final AddGroupMemberRequestMsg request;

	/**
	 * Instantiates a new operation for {@link AddGroupMemberRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public AddGroupMemberOperation(final AddGroupMemberRequestMsg request) {
		this.request = request;
	}

	/*(non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final AddGroupMemberResultMsg responseService = this.getResult(result, AddGroupMemberResultMsg.class);
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(
					this.buildNewParameter(CbsDriverConstants.VERSION, responseService.getResultHeader().getVersion()));
			response = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
