package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.UpsertServiceRequestOperation;
import hn.com.tigo.cpe.siebel.driver.request.UpsertServiceRequest;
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
 * SiebelUpsertServiceRequestTask This task is to perform the SRT request in Siebel, 
 * these SRTs will be created by process management through external channels, 
 * and will consume the MDW upsert_service_request service.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:24:59 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelUpsertServiceRequestTask")
public class SiebelUpsertServiceRequestTask extends AbstractTask<UpsertServiceRequestOperation, SiebelDriver>
		implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(SiebelUpsertServiceRequestTask.class);
	/** Attribute that determine adapter. */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected UpsertServiceRequestOperation createRequest(TaskRequestType taskType) throws AdapterException {

		UpsertServiceRequest upsertServiceRequest = new UpsertServiceRequest();
		final String json = SiebelAdapter.getParameterValue(SiebelAdapterConstant.JSON, taskType);
		printParameterValue(SiebelAdapterConstant.JSON, json);
		validateParameter(SiebelAdapterConstant.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			upsertServiceRequest = gson.fromJson(json, UpsertServiceRequest.class);

		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelAdapterConstant.CORRECT_JSON_STRUCTURE,
					e);
		}

		return new UpsertServiceRequestOperation(upsertServiceRequest);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<SiebelDriver> getSingletonAdapter() {
		return adapter;
	}

}
