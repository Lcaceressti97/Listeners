package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.CreateGroupRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.CreateGroupResultMsg;
import com.huawei.bme.cbsinterface.cbscommon.ResultHeader;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the CreateGroup operation is
 * executed in the CBSInterface_BC_Services.wsdl file. This interface is used
 * for create a new group.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:38:04 AM 2018
 */
public class CreateGroupOperations extends AbstractDriver<CreateGroupResultMsg> {

	/** Attribute that determine request. */
	private final CreateGroupRequestMsg request;

	/**
	 * Instantiates a new creates the group operations.
	 *
	 * @param request
	 *            the request
	 */
	public CreateGroupOperations(final CreateGroupRequestMsg request) {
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
		TaskResponseType response = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final CreateGroupResultMsg responseService = this.getResult(result, CreateGroupResultMsg.class);
			final ResultHeader resultHeader = responseService.getResultHeader();

			parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.VERSION, resultHeader.getVersion()));

			response = createDriverToAdapterResponse(resultHeader.getResultCode(), resultHeader.getResultDesc(),
					parameterArray);

		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, CbsDriverConstants.ERROR_MESSAGE);

		}

		validateResponse(response);
		return response;
	}

}
