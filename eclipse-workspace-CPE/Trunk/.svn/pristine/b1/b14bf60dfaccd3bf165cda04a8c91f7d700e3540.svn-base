package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.GetSimcardInfo;
import hn.com.tigo.cpe.siebel.driver.request.GetSimcardInfoEntityRequest;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.siebel.SiebelAdapter;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;
/**
 * SiebelGetSimcardInfoTask This class has the web service that will be used to obtain the simcard information.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:45:03 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelGetSimcardInfoTask")
public class SiebelGetSimcardInfoTask extends AbstractTask<GetSimcardInfo, SiebelDriver> implements Task {
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(SiebelGetSimcardInfoTask.class);

	/** Attribute that determine adapter. */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetSimcardInfo createRequest(TaskRequestType taskType) throws AdapterException {
		
		final String externalApplicationID;
		final String externalTransactionID;
		final String simcard;
		GetSimcardInfoEntityRequest getSimcardInfoEntityRequest;
		
		final String json = SiebelAdapter.getParameterValue(SiebelAdapterConstant.JSON, taskType);
		printParameterValue(SiebelAdapterConstant.JSON, json);
		validateParameter(SiebelAdapterConstant.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			getSimcardInfoEntityRequest = gson.fromJson(json, GetSimcardInfoEntityRequest.class);

			externalApplicationID = getSimcardInfoEntityRequest.getGetSimcardInfoRequest().getExternalApplicationID();
			printParameterValue(SiebelAdapterConstant.EXTERNAL_APPLICATION_ID, externalApplicationID);
			validateParameter(SiebelAdapterConstant.EXTERNAL_APPLICATION_ID, externalApplicationID,
					AdapterValidationType.NUMERIC, true);

			externalTransactionID = getSimcardInfoEntityRequest.getGetSimcardInfoRequest().getExternalTransactionID();
			printParameterValue(SiebelAdapterConstant.EXTERNAL_TRANSACTION_ID, externalTransactionID);
			validateParameter(SiebelAdapterConstant.EXTERNAL_TRANSACTION_ID, externalTransactionID,
					AdapterValidationType.NUMERIC, true);

			simcard = getSimcardInfoEntityRequest.getGetSimcardInfoRequest().getSimCard();
			printParameterValue(SiebelAdapterConstant.SIMCARD, simcard);
			validateParameter(SiebelAdapterConstant.SIMCARD, simcard, AdapterValidationType.NUMERIC, true);
			
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelAdapterConstant.CORRECT_JSON_STRUCTURE,
					e);
		}
		return new GetSimcardInfo(externalApplicationID, externalTransactionID, simcard);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<SiebelDriver> getSingletonAdapter() {
		return adapter;
	}

}
