package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.GetPersonalInformation;
import hn.com.tigo.cpe.siebel.driver.request.GetPersonalInformationEntityRequest;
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
 * SiebelGetPersonalInformationTask This class has the web services
 * that will be used to obtain the general information of the client.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:43:29 AM 2019
 */
@WebService
@Stateless(mappedName = "SiebelGetPersonalInformationTask")
public class SiebelGetPersonalInformationTask extends AbstractTask<GetPersonalInformation, SiebelDriver>
		implements Task {

	private static final transient Logger LOGGER = Logger.getLogger(SiebelGetPersonalInformationTask.class);
	/** Attribute that determine adapter. */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetPersonalInformation createRequest(TaskRequestType taskType) throws AdapterException {
		
		final String idapp;
		final String identidad;
		GetPersonalInformationEntityRequest getPersonalInformationEntityRequest;
		
		final String json = SiebelAdapter.getParameterValue(SiebelAdapterConstant.JSON, taskType);
		printParameterValue(SiebelAdapterConstant.JSON, json);
		validateParameter(SiebelAdapterConstant.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			getPersonalInformationEntityRequest = gson.fromJson(json, GetPersonalInformationEntityRequest.class);

			idapp = getPersonalInformationEntityRequest.getGetPersonalInformationRequest().getIdApp();
			printParameterValue(SiebelAdapterConstant.ID_APP, idapp);
			validateParameter(SiebelAdapterConstant.ID_APP, idapp, AdapterValidationType.ALFANUMERIC, true);

			identidad = getPersonalInformationEntityRequest.getGetPersonalInformationRequest().getIdentidad();
			printParameterValue(SiebelAdapterConstant.IDENTIDAD, identidad);
			validateParameter(SiebelAdapterConstant.IDENTIDAD, identidad, AdapterValidationType.NUMERIC, true);
			
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelAdapterConstant.CORRECT_JSON_STRUCTURE,
					e);
		}
		return new GetPersonalInformation(idapp, identidad);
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
