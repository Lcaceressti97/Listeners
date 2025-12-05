package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;
import java.util.List;
import java.util.regex.Pattern;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.InstProperty.SubPropInst;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.OfferingOwner;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.ProductInst;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequest.OfferingInst.ProductInst.DelProperty;
import com.huawei.bme.cbsinterface.bcservices.ChangeOfferingPropertyRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.ChangeOfferingPropertyOperation;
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
 * When an external system invokes this interface, the ChangeOfferingProperty
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for change the offering instance attributes.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "DelChangeOfferingPropertyTask")
public class DelChangeOfferingPropertyTask
		extends AbstractTask<ChangeOfferingPropertyOperation, CbsDriver> implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;
	
	/**
	 * Attribute that defines a state for setting the effective time value.
	 */
	boolean efectimeTime;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	protected ChangeOfferingPropertyOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final ChangeOfferingPropertyRequestMsg request = new ChangeOfferingPropertyRequestMsg();
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), this.getHostAddress()));
		request.setChangeOfferingPropertyRequest(createRequestChangeSubOfferingRequest(taskType));
		return new ChangeOfferingPropertyOperation(request);
	}

	private ChangeOfferingPropertyRequest createRequestChangeSubOfferingRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final ChangeOfferingPropertyRequest changeOfferingPropertyRequest = new ChangeOfferingPropertyRequest();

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

		// BUSCANDO PARAMETROS PRODUCT#N
		final List<ParameterFilter> productList = CbsAdapteUtils
				.getParameterListByName(CbsAdapterConstants.PRODUCT_LIST_PARAM, taskConfigType, false);
		final OfferingInst offeringInst = new OfferingInst();
		if (!productList.isEmpty()) {
			for (ParameterFilter prod : productList) {
				boolean productId = Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PROD_ID, prod.getToken());
				ProductInst product = null;
				if (productId) {
					product = new ProductInst();
					// SEARCHING -PRODUCT#N- PARAMETERS
					String searchName = prod.getToken().replace(CbsAdapterConstants.PRODUCT_ID_REPLACE,
							CbsAdapterConstants.STRING_EMPTY);
					List<ParameterFilter> filteredList = CbsAdapteUtils.getParameterListFiltered(searchName,
							productList);
					buildSearchProduct(taskConfigType, prod, product, filteredList);
				}
				if (product != null) {
					offeringInst.getProductInst().add(product);
				}
			}
		}

		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final OfferingOwner offeringOwner = new OfferingOwner();
		offeringOwner.setSubAccessCode(subAccessCode);
		offeringInst.setOfferingOwner(offeringOwner);
		
		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setPurchaseSeq(purchaseSeq);
		offeringKey.setOfferingID(BigInteger.valueOf(Integer.parseInt(offeringId)));
		offeringInst.setOfferingKey(offeringKey);
		changeOfferingPropertyRequest.getOfferingInst().add(offeringInst);

		return changeOfferingPropertyRequest;
	}

	/**
	 * Build search product.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param prod
	 *            the prod
	 * @param product
	 *            the product
	 * @param filteredList
	 *            the filtered list
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSearchProduct(final TaskRequestType taskConfigType, ParameterFilter prod, ProductInst product,
			List<ParameterFilter> filteredList) throws AdapterException {
		if (!filteredList.isEmpty()) {
			final String productN = CbsAdapter.getParameterValue(prod.getToken(), taskConfigType);
			printParameterValue(prod.getToken(), productN);
			validateParameter(prod.getToken(), productN, AdapterValidationType.NUMERIC, Boolean.TRUE);
			product.setProductID(productN);
			// boolean efectimeTime = false;
			efectimeTime = false;
			for (ParameterFilter subData : filteredList) {
				// FILTERED PRODUCTS STARTING WHIT -PRODUCT#N-
				// SUBLIST OF ITEMS -_PP#N-
				String searchNameSubList = subData.getToken().replace(CbsAdapterConstants.PROP_CODE_REPLACE,
						CbsAdapterConstants.STRING_EMPTY);
				List<ParameterFilter> filteredSubList = CbsAdapteUtils.getParameterListFiltered(searchNameSubList,
						filteredList);
				DelProperty delProperty = new DelProperty();
				EffectMode effectMode = new EffectMode();
				for (ParameterFilter internalData : filteredSubList) {
					// FILTERED PRODUCTS STARTING WHIT -PRODUCT#N_PP_M-
					buildPatternMatch(taskConfigType, delProperty, effectMode, internalData);
				}
				buildEvaluateDelProperty(product, delProperty, effectMode);
			}
		}
	}

	/**
	 * Builds the evaluate del property.
	 *
	 * @param product
	 *            the product
	 * @param delProperty
	 *            the del property
	 * @param effectMode
	 *            the effect mode
	 */
	private void buildEvaluateDelProperty(ProductInst product, DelProperty delProperty, EffectMode effectMode) {
		if (delProperty != null && delProperty.getPropCode() != null && delProperty.getPropType() != null) {
			if (efectimeTime) {
				delProperty.setExpirationTime(effectMode);
				efectimeTime = false;
			}
			product.getDelProperty().add(delProperty);
		}
	}

	/**
	 * Build pattern match.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param delProperty
	 *            the del property
	 * @param effectMode
	 *            the effect mode
	 * @param internalData
	 *            the internal data
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildPatternMatch(final TaskRequestType taskConfigType, DelProperty delProperty, EffectMode effectMode,
			ParameterFilter internalData) throws AdapterException {
		if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_CODE, internalData.getToken())) {
			final String propCodeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskConfigType);
			printParameterValue(internalData.getToken(), propCodeNM);
			validateParameter(internalData.getToken(), propCodeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.TRUE);
			delProperty.setPropCode(propCodeNM);
		}
		if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_TYPE, internalData.getToken())) {
			final String propTypeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskConfigType);
			printParameterValue(internalData.getToken(), propTypeNM);
			validateParameter(internalData.getToken(), propTypeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.TRUE);
			delProperty.setPropType(propTypeNM);
		}
		if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_EF_MODE, internalData.getToken())) {
			final String propEfMode = CbsAdapter.getParameterValue(internalData.getToken(), taskConfigType);
			printParameterValue(internalData.getToken(), propEfMode);
			validateParameter(internalData.getToken(), propEfMode, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.FALSE);
			effectMode.setMode(propEfMode);
			efectimeTime = true;
		}
		if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_EF_TIME, internalData.getToken())) {
			final String propEfTime = CbsAdapter.getParameterValue(internalData.getToken(), taskConfigType);
			printParameterValue(internalData.getToken(), propEfTime);
			validateParameter(internalData.getToken(), propEfTime, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.FALSE);
			effectMode.setTime(propEfTime);
			efectimeTime = true;
		}
		if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_PROPERTY, internalData.getToken())) {
			final String propTypeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskConfigType);
			printParameterValue(internalData.getToken(), propTypeNM);
			validateParameter(internalData.getToken(), propTypeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.TRUE);
			String subPropValue = CbsAdapter.getParameterValue(
					internalData.getToken() + CbsAdapterConstants.PROPERTY_VALUE_TOKEN, taskConfigType);
			printParameterValue(internalData.getToken(), subPropValue);
			validateParameter(internalData.getToken(), subPropValue, AdapterValidationType.ALFANUMERIC_EXTENDED,
					Boolean.TRUE);
			SubPropInst subPropInt = new SubPropInst();
			subPropInt.setSubPropCode(propTypeNM);
			subPropInt.setValue(subPropValue);
			delProperty.getSubPropInst().add(subPropInt);
		}
	}

}
