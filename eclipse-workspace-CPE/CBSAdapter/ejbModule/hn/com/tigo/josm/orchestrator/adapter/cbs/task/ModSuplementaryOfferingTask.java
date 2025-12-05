package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.OfferingExpireMode;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.ModifyOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.ChangeSubOfferingOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

/**
 * CBS allows subscribers to change their primary offerings, supplementary
 * offerings, or both. The payment types for the old and new primary offerings
 * must be the same. When an external system invokes this interface, the
 * ChangeSubOffering operation is executed in the CBSInterface_BC_Services.wsdl
 * file. This interface will be used for change a subscriber’s offering.we can
 * add, delete or modify the offering subscription.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "ModSuplementaryOfferingTask")
public class ModSuplementaryOfferingTask
		extends AbstractTask<ChangeSubOfferingOperation, CbsDriver> implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	protected ChangeSubOfferingOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final ChangeSubOfferingRequestMsg request = new ChangeSubOfferingRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setChangeSubOfferingRequest(createRequestChangeSubOfferingRequest(taskType));
		return new ChangeSubOfferingOperation(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Creates the request body.
	 * 
	 * @param taskConfigType
	 *            is the task configuration type is a request parameter represented
	 *            by a set of parameters.
	 * @return AdjustmentRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private ChangeSubOfferingRequest createRequestChangeSubOfferingRequest(final TaskRequestType taskConfigType)
			throws AdapterException {

		final ChangeSubOfferingRequest changeSubOfferingRequest = new ChangeSubOfferingRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String offeringId = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId);
		validateParameter(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId, AdapterValidationType.NUMERIC,
				Boolean.TRUE);

		final String purchaseSeq = CbsAdapter.getParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq);
		validateParameter(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String newEffectiveTime = CbsAdapter.getParameterValue(CbsAdapterConstants.NEW_EFFECTIVE_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.NEW_EFFECTIVE_TIME_PARAM, newEffectiveTime);
		validateParameter(CbsAdapterConstants.NEW_EFFECTIVE_TIME_PARAM, newEffectiveTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		final String newEffectiveMode = CbsAdapter.getParameterValue(CbsAdapterConstants.NEW_EXPIRATION_MODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.NEW_EXPIRATION_MODE_PARAM, newEffectiveMode);
		validateParameter(CbsAdapterConstants.NEW_EXPIRATION_MODE_PARAM, newEffectiveMode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String newExpirationTime = CbsAdapter.getParameterValue(CbsAdapterConstants.NEW_EXPIRATION_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.NEW_EXPIRATION_TIME_PARAM, newExpirationTime);
		validateParameter(CbsAdapterConstants.NEW_EXPIRATION_TIME_PARAM, newExpirationTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);
		
		OfferingKey offeringKey = new OfferingKey();
		offeringKey.setPurchaseSeq(purchaseSeq);
		offeringKey.setOfferingID(BigInteger.valueOf(Long.parseLong(offeringId)));
		
		final ModifyOffering modifyOffering = new ModifyOffering();
		modifyOffering.setOfferingKey(offeringKey);
		if (newEffectiveTime != null) {
			modifyOffering.setNewEffectiveTime(newEffectiveTime);
		}
		
		final OfferingExpireMode expirationTime = new OfferingExpireMode();
		expirationTime.setMode(newEffectiveMode);
		expirationTime.setTime(newExpirationTime);
		modifyOffering.setNewExpirationTime(expirationTime);
		
		final SupplementaryOffering supplementary = new SupplementaryOffering();
		supplementary.getModifyOffering().add(modifyOffering);
		changeSubOfferingRequest.setSupplementaryOffering(supplementary);

		return changeSubOfferingRequest;
	}

}
