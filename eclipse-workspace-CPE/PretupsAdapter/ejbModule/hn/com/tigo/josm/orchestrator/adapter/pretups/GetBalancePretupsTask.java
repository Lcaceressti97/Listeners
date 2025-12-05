package hn.com.tigo.josm.orchestrator.adapter.pretups;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.constants.PretupsConstantsAdapter;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.GetBalancePretupsOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.GetBalancePretupsRequest;

/**
 * GetBalancePretupsTask, task which must perform a balance query to the PDV's and PDA's, 
 * to check the balance before making a simcard Activation prepaid for the activations project 2.1.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-08-2019 04:19:36 PM 2019
 */
@WebService
@Stateless(mappedName = "GetBalancePretupsTask")
public class GetBalancePretupsTask extends AbstractTask<GetBalancePretupsOperation, PretupsDriver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private PretupsAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetBalancePretupsOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final GetBalancePretupsRequest requestGetBalancePretups = new GetBalancePretupsRequest();

		final String type = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type, AdapterValidationType.ALFANUMERIC_EXTENDED,
				true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type);
		requestGetBalancePretups.setType(type);

		final String extnwcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode);
		requestGetBalancePretups.setExtnwCode(extnwcode);

		final String msisdn = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn);
		if (!(msisdn.length() < 9)) {

			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					String.format(AdapterConstants.MSG_INVALID_PARAMETER, msisdn),
					String.valueOf(AdapterErrorCode.PARAMETERS_ERROR.getError()), null);

		} else {
			requestGetBalancePretups.setMsisdn(Integer.parseInt(msisdn));
		}

		final String pin = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PIN, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PIN, pin, AdapterValidationType.ALFANUMERIC_ALL, false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PIN, pin);
		requestGetBalancePretups.setPin(pin);

		final String loginId = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, loginId, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, loginId);
		requestGetBalancePretups.setLoginId(loginId);

		final String password = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, password, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, password);
		requestGetBalancePretups.setPassword(password);

		final String extcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode);
		requestGetBalancePretups.setExtCode(extcode);

		final String extRefNum = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM, extRefNum,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM, extRefNum);
		requestGetBalancePretups.setExtRefNum(extRefNum);

		final SimpleDateFormat dateFormat = new SimpleDateFormat(PretupsConstantsAdapter.TRANSFER_DATE_FORMAT);
		requestGetBalancePretups.setDate(dateFormat.format(Calendar.getInstance().getTime()));

		return new GetBalancePretupsOperation(requestGetBalancePretups);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final PretupsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<PretupsDriver> getSingletonAdapter() {
		return adapter;
	}
	
}
