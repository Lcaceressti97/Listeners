package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.AssetManagementQueryOperation;
import hn.com.tigo.cpe.siebel.driver.request.AssetManagementQueryRequest;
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
 * SiebelAssetManagementQueryTask this task is to query the asset in Siebel, 
 * and it will consume the MDW ws AssetManagementQuery_Siebel_RA.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:26:04 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelAssetManagementQueryTask")
public class SiebelAssetManagementQueryTask extends AbstractTask<AssetManagementQueryOperation, SiebelDriver>
		implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(SiebelAssetManagementQueryTask.class);
	/** Attribute that determine adapter. */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AssetManagementQueryOperation createRequest(TaskRequestType taskType) throws AdapterException {

		AssetManagementQueryRequest assetManagementQueryRequest = new AssetManagementQueryRequest();
		final String json = SiebelAdapter.getParameterValue(SiebelAdapterConstant.JSON, taskType);
		printParameterValue(SiebelAdapterConstant.JSON, json);
		validateParameter(SiebelAdapterConstant.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			assetManagementQueryRequest = gson.fromJson(json, AssetManagementQueryRequest.class);

		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelAdapterConstant.CORRECT_JSON_STRUCTURE,
					e);
		}

		return new AssetManagementQueryOperation(assetManagementQueryRequest);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang
	 * .Object)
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
