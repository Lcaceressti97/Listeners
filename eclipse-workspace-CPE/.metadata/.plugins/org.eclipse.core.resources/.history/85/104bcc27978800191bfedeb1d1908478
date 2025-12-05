package hn.com.tigo.josm.orchestrator.adapter.siebel.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.cpe.siebel.driver.common.CreateAssetEntity;
import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.cpe.siebel.driver.operation.CreateAsset;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.SiebelAdapter;
import hn.com.tigo.josm.orchestrator.adapter.siebel.common.SiebelAdapterConstant;

/**
 * SiebelCreateAssetTask.
 * This class provides the necessary methods for creating a request and use it to execute the CreateAsset by the SiebelDriver
 *
 * @author David Diaz
 * @since 11/05/2018 2:37 P.M.
 * @version 1.0
 */
@WebService
@Stateless(mappedName = "SiebelCreateAssetTask")
public class SiebelCreateAssetTask extends AbstractTask<CreateAsset, SiebelDriver>
		implements Task {

	/** The adapter instance */
	@EJB
	private SiebelAdapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected CreateAsset createRequest(final TaskRequestType taskType) throws AdapterException {

		final String activationType = SiebelAdapter.getParameterValue(SiebelAdapterConstant.ACTIVATION_TYPE, taskType);
		printParameterValue(SiebelAdapterConstant.ACTIVATION_TYPE, activationType);
		validateParameter(SiebelAdapterConstant.ACTIVATION_TYPE, activationType, AdapterValidationType.ALFANUMERIC,
				true);

		final String platform = SiebelAdapter.getParameterValue(SiebelAdapterConstant.PLATFORM, taskType);
		printParameterValue(SiebelAdapterConstant.PLATFORM, platform);
		validateParameter(SiebelAdapterConstant.PLATFORM, platform, AdapterValidationType.ALFANUMERIC, true);

		final String asset = SiebelAdapter.getParameterValue(SiebelAdapterConstant.ASSET, taskType);
		printParameterValue(SiebelAdapterConstant.ASSET, asset);
		validateParameter(SiebelAdapterConstant.ASSET, asset, AdapterValidationType.ALFANUMERIC, true);

		final String simcardId = SiebelAdapter.getParameterValue(SiebelAdapterConstant.SIMCARD_ID, taskType);
		printParameterValue(SiebelAdapterConstant.SIMCARD_ID, simcardId);
		validateParameter(SiebelAdapterConstant.SIMCARD_ID, simcardId, AdapterValidationType.ALFANUMERIC, true);

		final String msisdn = SiebelAdapter.getParameterValue(SiebelAdapterConstant.MSISDN, taskType);
		printParameterValue(SiebelAdapterConstant.MSISDN, msisdn);
		validateParameter(SiebelAdapterConstant.MSISDN, msisdn, AdapterValidationType.ALFANUMERIC, true);

		final String billing = SiebelAdapter.getParameterValue(SiebelAdapterConstant.BILLING, taskType);
		printParameterValue(SiebelAdapterConstant.BILLING, billing);
		validateParameter(SiebelAdapterConstant.BILLING, billing, AdapterValidationType.ALFANUMERIC, true);

		final String docType = SiebelAdapter.getParameterValue(SiebelAdapterConstant.DOC_TYPE, taskType);
		printParameterValue(SiebelAdapterConstant.DOC_TYPE, docType);
		validateParameter(SiebelAdapterConstant.DOC_TYPE, docType, AdapterValidationType.ALFANUMERIC, true);

		final String docCountry = SiebelAdapter.getParameterValue(SiebelAdapterConstant.DOC_COUNTRY, taskType);
		printParameterValue(SiebelAdapterConstant.DOC_COUNTRY, docCountry);
		validateParameter(SiebelAdapterConstant.DOC_COUNTRY, docCountry, AdapterValidationType.ALFANUMERIC, true);

		final String clientType = SiebelAdapter.getParameterValue(SiebelAdapterConstant.CLIENT_TYPE, taskType);
		printParameterValue(SiebelAdapterConstant.CLIENT_TYPE, clientType);
		validateParameter(SiebelAdapterConstant.CLIENT_TYPE, clientType, AdapterValidationType.ALFANUMERIC, true);

		final String lastName = SiebelAdapter.getParameterValue(SiebelAdapterConstant.LAST_NAME, taskType);
		printParameterValue(SiebelAdapterConstant.LAST_NAME, lastName);
		validateParameter(SiebelAdapterConstant.LAST_NAME, lastName, AdapterValidationType.ALFANUMERIC, true);

		final String firstName = SiebelAdapter.getParameterValue(SiebelAdapterConstant.FIRST_NAME, taskType);
		printParameterValue(SiebelAdapterConstant.FIRST_NAME, firstName);
		validateParameter(SiebelAdapterConstant.FIRST_NAME, firstName, AdapterValidationType.ALFANUMERIC, true);
		
		final String transactionId = taskType.getTransactionId();
		printParameterValue(SiebelAdapterConstant.TRANSACTION_ID, transactionId);
		validateParameter(SiebelAdapterConstant.TRANSACTION_ID, transactionId, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		
		final String typeClient = SiebelAdapter.getParameterValue(SiebelAdapterConstant.TYPE_CLIENT, taskType);
		printParameterValue(SiebelAdapterConstant.TYPE_CLIENT, typeClient);
		validateParameter(SiebelAdapterConstant.TYPE_CLIENT, typeClient, AdapterValidationType.ALFANUMERIC, true);
		
		final String valueClient = SiebelAdapter.getParameterValue(SiebelAdapterConstant.VALUE_CLIENT, taskType);
		printParameterValue(SiebelAdapterConstant.VALUE_CLIENT, valueClient);
		validateParameter(SiebelAdapterConstant.VALUE_CLIENT, valueClient, AdapterValidationType.ALFANUMERIC, true);

		final CreateAssetEntity createAssetEntity = new CreateAssetEntity();
		createAssetEntity.setActivationType(activationType);
		createAssetEntity.setPlatform(platform);
		createAssetEntity.setAsset(asset);
		createAssetEntity.setSimcardId(simcardId);
		createAssetEntity.setMsisdn(msisdn);
		createAssetEntity.setBilling(billing);
		createAssetEntity.setDocType(docType);
		createAssetEntity.setDocCountry(docCountry);
		createAssetEntity.setClientType(clientType);
		createAssetEntity.setLastName(lastName);
		createAssetEntity.setFirstName(firstName);
		createAssetEntity.setTypeClient(typeClient);
		createAssetEntity.setValueClient(valueClient);
		createAssetEntity.setTransactionId(transactionId);
		final CreateAsset createAsset = new CreateAsset(createAssetEntity);
		return createAsset;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(SiebelDriver driver) throws AdapterException {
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
