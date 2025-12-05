package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusResult;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubStatusResultMsg;
import com.huawei.bme.cbsinterface.cbscommon.ResultHeader;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the ChangeSubStatus operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface will be
 * used for change a subscriber’s status.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:47 AM 2018
 */
public class ChangeSubStatusOperation extends AbstractDriver<ChangeSubStatusResultMsg> {

	/** Attribute that determine request. */
	private final ChangeSubStatusRequestMsg request;

	/**
	 * Instantiates a new operation for {@link ChangeSubStatusRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public ChangeSubStatusOperation(final ChangeSubStatusRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;

		try {
			final String requestStr = this.crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final ChangeSubStatusResultMsg changeSubStatusResultMsg = this.getResult(result,
					ChangeSubStatusResultMsg.class);
			final ResultHeader resultHeader = changeSubStatusResultMsg.getResultHeader();
			final ChangeSubStatusResult changeSubStatusResult = changeSubStatusResultMsg.getChangeSubStatusResult();
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.VERSION, resultHeader.getVersion()));

			if (changeSubStatusResult != null) {
				parameterArray.getParameter()
						.add(buildNewParameter(CbsDriverConstants.OLD_STATUS, changeSubStatusResult.getOldStatus()));
				parameterArray.getParameter()
						.add(buildNewParameter(CbsDriverConstants.NEW_STATUS, changeSubStatusResult.getNewStatus()));
			}

			response = createDriverToAdapterResponse(resultHeader.getResultCode(), resultHeader.getResultDesc(),
					parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
