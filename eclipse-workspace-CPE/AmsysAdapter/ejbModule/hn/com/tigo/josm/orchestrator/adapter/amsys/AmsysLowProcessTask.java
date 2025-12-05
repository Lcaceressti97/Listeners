package hn.com.tigo.josm.orchestrator.adapter.amsys;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.commons.basicrequest.v1.schema.BasicRequestType;
import com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema.BasicAmsyslowProcessRequestType;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.AmsysLowProcessOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

/**
 * The Class AmsysLowProcessTask is used to execute the method
 * executeAmsysLowProcess(AmsysDriver) The response is exito: Code , Description
 * and parameters(Name:returnName , Value: ResponseService Amsys).
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 16/12/2015
 */
@WebService
@Stateless(mappedName = "AmsysLowProcessTask")
public class AmsysLowProcessTask extends AbstractTask<AmsysLowProcessOperation, AmsysDriver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	AmsysAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AmsysLowProcessOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final BasicAmsyslowProcessRequestType commiRequest = new BasicAmsyslowProcessRequestType();
		BasicRequestType basicRequest = new BasicRequestType();
		final String applicationId = AmsysAdapter
				.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_APPLICATION_ID, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_APPLICATION_ID, applicationId,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_APPLICATION_ID, applicationId);
		basicRequest.setExternalApplicationID(applicationId);
		basicRequest.setExternalTransactionID(taskType.getTransactionId());

		final String utiReference = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_UTI_REFERENCE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_UTI_REFERENCE, utiReference,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_UTI_REFERENCE, utiReference);
		basicRequest.setUtiReference(utiReference);

		final String subscriber = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_SUBSCRIBER_NUMBER,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_SUBSCRIBER_NUMBER, subscriber,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_SUBSCRIBER_NUMBER, subscriber);
		commiRequest.setSubscriberNumber(subscriber);

		commiRequest.setBasicRequest(basicRequest);

		return new AmsysLowProcessOperation(commiRequest);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AmsysDriver driver) throws AdapterException {
		return driver.execute(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AmsysDriver> getSingletonAdapter() {
		return adapter;
	}
}
