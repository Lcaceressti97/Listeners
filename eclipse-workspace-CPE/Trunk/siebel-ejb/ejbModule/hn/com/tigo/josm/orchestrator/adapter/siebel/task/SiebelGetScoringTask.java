package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.GetScoring;
import hn.com.tigo.cpe.siebel.driver.request.GetScoringEntityRequest;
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
 * SiebelGetScoringTask This class has the web service for to obtain the credit history of the client.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:40:33 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelGetScoringTask")
public class SiebelGetScoringTask extends AbstractTask<GetScoring, SiebelDriver> implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(SiebelGetScoringTask.class);
	/** Attribute that determine adapter. */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetScoring createRequest(TaskRequestType taskType) throws AdapterException {

		final String id;
		final String idType;
		final String reason;
		GetScoringEntityRequest getScoringEntityRequest;

		final String json = SiebelAdapter.getParameterValue(SiebelAdapterConstant.JSON, taskType);
		printParameterValue(SiebelAdapterConstant.JSON, json);
		validateParameter(SiebelAdapterConstant.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			getScoringEntityRequest = gson.fromJson(json, GetScoringEntityRequest.class);

			id = getScoringEntityRequest.getGetScoringRequest().getId();
			printParameterValue(SiebelAdapterConstant.ID, id);
			validateParameter(SiebelAdapterConstant.ID, id, AdapterValidationType.NUMERIC, true);

			idType = getScoringEntityRequest.getGetScoringRequest().getIdType();
			printParameterValue(SiebelAdapterConstant.ID_TYPE, idType);
			validateParameter(SiebelAdapterConstant.ID_TYPE, idType, AdapterValidationType.ALFANUMERIC, true);

			reason = getScoringEntityRequest.getGetScoringRequest().getReason();
			printParameterValue(SiebelAdapterConstant.REASON, reason);
			validateParameter(SiebelAdapterConstant.REASON, reason, AdapterValidationType.NUMERIC, true);
			
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelAdapterConstant.CORRECT_JSON_STRUCTURE,
					e);
		}
		return new GetScoring(id, idType, reason);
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
