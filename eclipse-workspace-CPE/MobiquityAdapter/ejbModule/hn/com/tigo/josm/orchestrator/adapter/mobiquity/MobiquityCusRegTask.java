package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.core.MobiquityCusRegRequest;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;
import hn.com.tigo.josm.mobiquity.executor.CustRegExecutor;
import hn.com.tigo.josm.mobiquity.util.MobiquityConstants;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.MobiquityDriverConfig;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The Class MobiquityCusRegTask is used to retrieve information over entity
 * tables .The response is an error code and description error field.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 20-jul-2015
 */
@WebService
@Stateless(mappedName = "MobiquityCusRegTask")
public class MobiquityCusRegTask extends AbstractTask<CustRegExecutor, MobiquityDriver, MobiquityDriverConfig> implements Task {
	/**
	 * Inject  MobiquityAdapter EJB.
	 */
	@EJB
	private MobiquityAdapter adapter;
	/**
	 * Instantiates a new Mobiquity Get Info Task.
	 */
	public MobiquityCusRegTask() {
		super();
	}

	/**
	 * Method used to get Singleton for MobiquityAdapter.
	 * 
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<MobiquityDriver, MobiquityDriverConfig> getSingletonAdapter() {
		return adapter;
	}

	/**
	 * Method main responsible to execute Mobiquity task. This method
	 * executes queries to retrieve a single message to deliver at subscriber
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description
	 *         attributes.
	 * @throws AdapterException             the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final MobiquityDriver driver) throws AdapterException {
		return driver.executeDriver(_request);
	}

	/**
	 * Method responsible to create the request for execute queries.
	 * 
	 * @param arg0
	 *            the arg0 is an object with a set of parameters with pair
	 *            values.
	 * @return the MobiquityRequest
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected CustRegExecutor createRequest(TaskRequestType arg0)throws AdapterException {
		final MobiquityCusRegRequest request = new MobiquityCusRegRequest();
		final String type = MobiquityAdapterConstants.ATTRIBUTE_TYPE_CUSREG; 

		final String fName = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_FNAME, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_FNAME, fName);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_FNAME, fName, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String lName = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_LNAME, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_LNAME, lName);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_LNAME, lName, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String msisdn = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_MSISDN, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_MSISDN, msisdn);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);

		final String msisdn2 = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_MSISDN2, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_MSISDN2, msisdn2);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_MSISDN2, msisdn2, AdapterValidationType.NUMERIC, true);

		final String idNumber = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_IDNUMBER, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_IDNUMBER, idNumber);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_IDNUMBER, idNumber, AdapterValidationType.NUMERIC, true);

		final String regType = MobiquityAdapterConstants.ATRIBUTE_REGTYPEID;

		final String gender = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_GENDER, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_GENDER, gender);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_GENDER, gender, AdapterValidationType.ALFANUMERIC, true);

		final String pin = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_PIN, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_PIN, pin);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_PIN, pin, AdapterValidationType.NUMERIC, true);

		final String dob = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.ATTRIBUTE_DOB, arg0);
		printParameterValue(MobiquityAdapterConstants.ATTRIBUTE_DOB, dob);
		validateParameter(MobiquityAdapterConstants.ATTRIBUTE_DOB, dob, AdapterValidationType.NUMERIC, true);

		if (!gender.equals(MobiquityAdapterConstants.GENDER_FEMALE) && !gender.equals(MobiquityAdapterConstants.GENDER_MALE)) {
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, String.format(MobiquityConstants.MESSAGE_ERROR_GENDER+
					" param %s", MobiquityAdapterConstants.ATTRIBUTE_GENDER));
		}

		request.setType(type);
		request.setfName(fName);
		request.setlName(lName);
		request.setMsisdn(msisdn);
		request.setMsisdn2(msisdn2);
		request.setIdnumber(idNumber);
		request.setRegTypeId(regType);
		request.setGender(gender);
		request.setPin(pin);
		request.setDob(dob);
		return new CustRegExecutor(request);
	}
}
