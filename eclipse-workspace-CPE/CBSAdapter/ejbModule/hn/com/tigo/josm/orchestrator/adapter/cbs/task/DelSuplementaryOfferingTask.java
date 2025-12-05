package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.DelOffering;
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
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapteUtils;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;
import hn.com.tigo.josm.orchestrator.adapter.cbs.ParameterFilter;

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
@Stateless(mappedName = "DelSuplementaryOfferingTask")
public class DelSuplementaryOfferingTask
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
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
						this.getHostAddress()));
		request.setChangeSubOfferingRequest(createRequestChangeSubOfferingBody(taskType));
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
	 * @return ChangeSubOffering request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private ChangeSubOfferingRequest createRequestChangeSubOfferingBody(final TaskRequestType taskConfigType)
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

		// BUSCANDO PARAMETROS AP_<NOMBRE_PROPIEDAD>
		final List<ParameterFilter> apParam = CbsAdapteUtils.getParameterListByName(CbsAdapterConstants.AP_PARAM,
				taskConfigType, true);
		if (!apParam.isEmpty()) {
			SimpleProperty property = new SimpleProperty();
			for (ParameterFilter param : apParam) {
				final String propertyAp = CbsAdapter.getParameterValue(param.getToken(), taskConfigType);
				printParameterValue(param.getToken(), propertyAp);
				validateParameter(param.getToken(), propertyAp, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.FALSE);

				property.setCode(param.getName());
				property.setValue(propertyAp);
				changeSubOfferingRequest.getAdditionalProperty().add(property);
			}
		}
		final SubAccessCode subAccesCode = new SubAccessCode();
		subAccesCode.setPrimaryIdentity(primaryIdentity);
		changeSubOfferingRequest.setSubAccessCode(subAccesCode);
		
		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(Integer.parseInt(offeringId)));
		offeringKey.setPurchaseSeq(purchaseSeq);
		
		final DelOffering delOffering = new DelOffering();
		delOffering.setOfferingKey(offeringKey);
		
		final SupplementaryOffering supplementaryOffering = new SupplementaryOffering();
		supplementaryOffering.getDelOffering().add(delOffering);
		changeSubOfferingRequest.setSupplementaryOffering(supplementaryOffering);

		return changeSubOfferingRequest;
	}

}
