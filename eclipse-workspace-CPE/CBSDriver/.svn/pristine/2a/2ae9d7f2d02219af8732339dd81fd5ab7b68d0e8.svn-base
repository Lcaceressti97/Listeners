package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeAcctBillCycleResultMsg;
import com.huawei.bme.cbsinterface.cbscommon.ResultHeader;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the ChangeAcctBillCycle
 * operation is executed in the CBSInterface_BC_Services.wsdl file. A new bill
 * cycle can take effect at 00:00:00 the next day or on a specified date. If an
 * account whose bill cycle needs to be changed is hierarchical, the bill cycles
 * of all accounts in the account tree must be changed. This interface will be
 * used for change a account’s bill cycle.
 *
 * 
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:09 AM 2018
 */
public class ChangeAcctBillCycleOperation extends AbstractDriver<ChangeAcctBillCycleResultMsg> {

	/** Attribute that determine request. */
	private final ChangeAcctBillCycleRequestMsg request;

	/**
	 * Instantiates a new operation for {@link ChangeAcctBillCycleRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public ChangeAcctBillCycleOperation(final ChangeAcctBillCycleRequestMsg request) {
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
			final ChangeAcctBillCycleResultMsg responseService = this.getResult(result,
					ChangeAcctBillCycleResultMsg.class);
			final ResultHeader resultHeader = responseService.getResultHeader();
			final ParameterArray parameterArray = new ParameterArray();
			parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.VERSION, resultHeader.getVersion()));
			response = createDriverToAdapterResponse(resultHeader.getResultCode(), resultHeader.getResultDesc(),
					parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
