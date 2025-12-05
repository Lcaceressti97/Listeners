package hn.com.tigo.josm.orchestrator.adapter.pretups;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.constants.PretupsConstantsAdapter;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.operations.ApplyRechargeOperation;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.ApplyRechargeRequest;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The Class ApplyRechargeTask is used to execute the method applyRechargeTask
 * to send a recharges request to Pretups platform (PretupsDriver).
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 * 
 */
@WebService
@Stateless(mappedName = "ApplyRechargeTask")
public class ApplyRechargeTask extends AbstractTask<ApplyRechargeOperation, PretupsDriver> implements Task {

	/** The adapter. */
	@EJB
	private PretupsAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<PretupsDriver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ApplyRechargeOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final ApplyRechargeRequest requestApplyRecharge = new ApplyRechargeRequest();

		final String type = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type, AdapterValidationType.ALFANUMERIC_EXTENDED,
				true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_TYPE, type);
		requestApplyRecharge.setType(type);

		final String extnwcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTNWCODE, extnwcode);
		requestApplyRecharge.setExtnwCode(extnwcode);

		final String msisdn = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN, msisdn);
		requestApplyRecharge.setMsisdn(Integer.parseInt(msisdn));

		final String pin = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PIN, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PIN, pin, AdapterValidationType.ALFANUMERIC_ALL, false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PIN, pin);
		requestApplyRecharge.setPin(pin);

		final String loginId = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, loginId, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LOGINID, loginId);
		requestApplyRecharge.setLoginId(loginId);

		final String password = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, password, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_PASSWORD, password);
		requestApplyRecharge.setPassword(password);

		final String extcode = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTCODE, extcode);
		requestApplyRecharge.setExtCode(extcode);

		final String extRefNum = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM, extRefNum,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_EXTREFNUM, extRefNum);
		requestApplyRecharge.setExtRefNum(extRefNum);

		final String msisdn2 = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN2, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_MSISDN2, msisdn2, AdapterValidationType.NUMERIC, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_MSISDN2, msisdn2);
		requestApplyRecharge.setMsisdn2(Integer.parseInt(msisdn2));

		final String amount = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_AMOUNT, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_AMOUNT, amount, AdapterValidationType.NUMERIC, true);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_AMOUNT, amount);
		requestApplyRecharge.setAmount(Integer.parseInt(amount));

		final String selector = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_SELECTOR, taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_SELECTOR, selector, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_SELECTOR, selector);
		requestApplyRecharge.setSelector(selector);

		final String language1 = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE1,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE1, language1, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE1, language1);
		requestApplyRecharge.setLanguage1(language1);

		final String language2 = PretupsAdapter.getParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE2,
				taskType);
		validateParameter(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE2, language2, AdapterValidationType.ALFANUMERIC_ALL,
				false);
		printParameterValue(PretupsConstantsAdapter.ATTRIBUTE_LANGUAGE2, language2);
		requestApplyRecharge.setLanguage2(language2);

		final SimpleDateFormat dateFormat = new SimpleDateFormat(PretupsConstantsAdapter.TRANSFER_DATE_FORMAT);
		requestApplyRecharge.setDate(dateFormat.format(Calendar.getInstance().getTime()));

		return new ApplyRechargeOperation(requestApplyRecharge);

	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final PretupsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
