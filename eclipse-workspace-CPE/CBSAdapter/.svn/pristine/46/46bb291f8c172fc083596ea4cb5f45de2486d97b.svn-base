package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;
import java.util.List;
import java.util.regex.Pattern;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.ActiveMode;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.InstProperty.SubPropInst;
import com.huawei.bme.cbsinterface.bccommon.OfferingInst.OInstProperty;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.ProductInst;
import com.huawei.bme.cbsinterface.bccommon.ProductInst.PInstProperty;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequest.SupplementaryOffering.AddOffering;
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
 * offerings, or both.
 * 
 * The payment types for the old and new primary offerings must be the same.
 * When an external system invokes this interface, the ChangeSubOffering
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for change a subscriber’s offering.we can add, delete
 * or modify the offering subscription.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "AddSuplementaryOfferingTask")
public class AddSuplementaryOfferingTask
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
		
		final ChangeSubOfferingOperation operation = new ChangeSubOfferingOperation(request);
		operation.setTaskType(taskType);
		return operation;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Creates a {@link ChangeSubOfferingRequest} instance.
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
		validateParameter(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId, AdapterValidationType.NUMERIC,	true);
		validateParameterLength(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId, 19);

		final String purchaseSeq = CbsAdapter.getParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq);
		validateParameter(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String status = CbsAdapter.getParameterValue(CbsAdapterConstants.STATUS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.STATUS_PARAM, status);
		validateParameter(CbsAdapterConstants.STATUS_PARAM, status, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String bundleFlag = CbsAdapter.getParameterValue(CbsAdapterConstants.BUNDLE_FLAG, taskConfigType);
		printParameterValue(CbsAdapterConstants.BUNDLE_FLAG, bundleFlag);
		validateParameter(CbsAdapterConstants.BUNDLE_FLAG, bundleFlag, AdapterValidationType.ALFANUMERIC_EXTENDED,
				false);

		final String offeringClass = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERING_CLASS, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERING_CLASS, offeringClass);
		validateParameter(CbsAdapterConstants.OFFERING_CLASS, offeringClass, AdapterValidationType.ALFANUMERIC_EXTENDED,
				false);

		final SupplementaryOffering supOffering = new SupplementaryOffering();
		final AddOffering offer = new AddOffering();

		if (bundleFlag != null) {
			offer.setBundledFlag(bundleFlag);
		}

		if (offeringClass != null) {
			offer.setOfferingClass(offeringClass);
		}

		// BUSCANDO PARAMETROS PRODUCT#N
		final List<ParameterFilter> productList = CbsAdapteUtils
				.getParameterListByName(CbsAdapterConstants.PRODUCT_LIST_PARAM, taskConfigType, false);
		if (!productList.isEmpty()) {
			buildSearchParamProduct(taskConfigType, offer, productList);
		}

		final String effectiveMode = CbsAdapter.getParameterValue(CbsAdapterConstants.EFFECTIVE_MODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.EFFECTIVE_MODE_PARAM, effectiveMode);
		validateParameter(CbsAdapterConstants.EFFECTIVE_MODE_PARAM, effectiveMode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String effectiveTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime);
		validateParameter(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String expirationTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM, expirationTime);
		validateParameter(CbsAdapterConstants.EXPIRE_TIME_PARAM, expirationTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String activationMode = CbsAdapter.getParameterValue(CbsAdapterConstants.ACTIVATION_MODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ACTIVATION_MODE_PARAM, activationMode);
		validateParameter(CbsAdapterConstants.ACTIVATION_MODE_PARAM, activationMode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final OfferingKey offeringKey = new OfferingKey();
		offeringKey.setOfferingID(BigInteger.valueOf(Long.parseLong(offeringId)));
		offeringKey.setPurchaseSeq(purchaseSeq);
		offer.setOfferingKey(offeringKey);
		offer.setStatus(status);
		
		final EffectMode effectMode = new EffectMode();
		effectMode.setMode(effectiveMode);
		effectMode.setTime(effectiveTime);
		offer.setEffectiveTime(effectMode);
		
		final ActiveMode activeMode = new ActiveMode();
		activeMode.setMode(activationMode);
		offer.setActivationTime(activeMode);
		offer.setExpirationTime(expirationTime);

		final List<ParameterFilter> oipParam = CbsAdapteUtils.getParameterListByName(CbsAdapterConstants.OIP_PARAM,
				taskConfigType, true);
		buildOipParam(taskConfigType, offer, oipParam);

		supOffering.getAddOffering().add(offer);
		changeSubOfferingRequest.setSupplementaryOffering(supOffering);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		changeSubOfferingRequest.setSubAccessCode(subAccessCode);

		// BUSCANDO PARAMETROS AP_<NOMBRE_PROPIEDAD>
		final List<ParameterFilter> apParam = CbsAdapteUtils.getParameterListByName(CbsAdapterConstants.AP_PARAM,
				taskConfigType, true);
		buildSearchApParam(taskConfigType, changeSubOfferingRequest, apParam);

		return changeSubOfferingRequest;
	}

	/**
	 * Builds the search ap param.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param changeSubOfferingRequest
	 *            the change sub offering request
	 * @param apParam
	 *            the ap param
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSearchApParam(final TaskRequestType taskConfigType,
			final ChangeSubOfferingRequest changeSubOfferingRequest, final List<ParameterFilter> apParam)
			throws AdapterException {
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
	}

	/**
	 * Builds the oip param.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param offer
	 *            the offer
	 * @param oipParam
	 *            the oip param
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildOipParam(final TaskRequestType taskConfigType, AddOffering offer,
			final List<ParameterFilter> oipParam) throws AdapterException {
		OInstProperty oiProperty;
		if (!oipParam.isEmpty()) {
			for (ParameterFilter param : oipParam) {
				if (!param.getName().endsWith(CbsAdapterConstants.OIP_PROPTYPE_PARAM)
						&& !param.getName().endsWith(CbsAdapterConstants.OIP_PROPVALUE_PARAM)) {
					oiProperty = new OInstProperty();
					String propTypeToken = new StringBuffer().append(param.getToken())
							.append(CbsAdapterConstants.OIP_PROPTYPE_PARAM).toString();
					String propValueToken = new StringBuffer().append(param.getToken())
							.append(CbsAdapterConstants.OIP_PROPVALUE_PARAM).toString();

					printParameterValue(param.getToken(), param.getValue());
					validateParameter(param.getToken(), param.getValue(), AdapterValidationType.ALFANUMERIC_EXTENDED,
							Boolean.TRUE);

					final String propertyValue = CbsAdapter.getParameterValue(propValueToken, taskConfigType);
					printParameterValue(propValueToken, propertyValue);
					validateParameter(propValueToken, propertyValue, AdapterValidationType.ALFANUMERIC_EXTENDED,
							Boolean.FALSE);

					final String propertyType = CbsAdapter.getParameterValue(propTypeToken, taskConfigType);
					printParameterValue(propTypeToken, propertyType);
					validateParameter(propTypeToken, propertyType, AdapterValidationType.ALFANUMERIC_EXTENDED,
							Boolean.TRUE);

					oiProperty.setPropCode(param.getValue());
					oiProperty.setValue(propertyValue);
					oiProperty.setPropType(propertyType);
					offer.getOInstProperty().add(oiProperty);
				}
			}
		}
	}

	/**
	 * Builds the search param product.
	 *
	 * @param taskConfigType
	 *             the {@link TaskRequestType} instance
	 * @param offer
	 *            the offer
	 * @param productList
	 *            the product list
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSearchParamProduct(final TaskRequestType taskConfigType, final AddOffering offer,
			final List<ParameterFilter> productList) throws AdapterException {
		for (ParameterFilter prod : productList) {
			boolean productId = Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PROD_ID, prod.getToken());
			ProductInst product = null;
			if (productId) {
				product = new ProductInst();
				// SEARCHING -PRODUCT#N- PARAMETERS
				String searchName = prod.getToken().replace(CbsAdapterConstants.PRODUCT_ID_REPLACE,
						CbsAdapterConstants.STRING_EMPTY);
				List<ParameterFilter> filteredList = CbsAdapteUtils.getParameterListFiltered(searchName, productList);
				if (!filteredList.isEmpty()) {
					final String productN = CbsAdapter.getParameterValue(prod.getToken(), taskConfigType);
					printParameterValue(prod.getToken(), productN);
					validateParameter(prod.getToken(), productN, AdapterValidationType.NUMERIC, Boolean.TRUE);
					product.setProductID(Long.parseLong(productN));
					buildFilterList(taskConfigType, product, filteredList);
				}
			}
			if (product != null) {
				offer.getProductInst().add(product);
			}
		}
	}

	/**
	 * Builds the filter list.
	 *
	 * @param taskRequestType
	 *            the task config type
	 * @param product
	 *            the product
	 * @param filteredList
	 *            the filtered list
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildFilterList(final TaskRequestType taskRequestType, final ProductInst product,
			List<ParameterFilter> filteredList) throws AdapterException {
		for (ParameterFilter subData : filteredList) {
			// FILTERED PRODUCTS STARTING WHIT -PRODUCT#N-
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PRIM_FLAG, subData.getToken())) {
				final String primFlagN = CbsAdapter.getParameterValue(subData.getToken(), taskRequestType);
				printParameterValue(subData.getToken(), primFlagN);
				validateParameter(subData.getToken(), primFlagN, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				product.setPrimaryFlag(subData.getValue());
				continue;
			}
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PAK_FLAG, subData.getToken())) {
				final String pakFlagN = CbsAdapter.getParameterValue(subData.getToken(), taskRequestType);
				printParameterValue(subData.getToken(), pakFlagN);
				validateParameter(subData.getToken(), pakFlagN, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				product.setPackageFlag(subData.getValue());
				continue;
			}
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_NET_TYPE, subData.getToken())) {
				final String netTypeN = CbsAdapter.getParameterValue(subData.getToken(), taskRequestType);
				printParameterValue(subData.getToken(), netTypeN);
				validateParameter(subData.getToken(), netTypeN, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				product.setNetworkType(subData.getValue());
				continue;
			}
			// SUBLIST OF ITEMS -_PP#N-
			String searchNameSubList = subData.getToken().replace(CbsAdapterConstants.PROP_CODE_REPLACE,
					CbsAdapterConstants.STRING_EMPTY);
			List<ParameterFilter> filteredSubList = CbsAdapteUtils.getParameterListFiltered(searchNameSubList,
					filteredList);
			PInstProperty instProp = new PInstProperty();
			bildFilterParameter(taskRequestType, filteredSubList, instProp);
			if (instProp != null && instProp.getPropCode() != null && instProp.getPropType() != null) {
				product.getPInstProperty().add(instProp);
			}
		}
	}

	/**
	 * add a {@link ParameterFilter} to the referenced filteredSubList.
	 *
	 * @param taskRequestType
	 *            the {@link TaskRequestType} instance
	 * @param filteredSubList
	 *            the filtered sub list
	 * @param instProp
	 *            the inst prop
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void bildFilterParameter(final TaskRequestType taskRequestType, final List<ParameterFilter> filteredSubList,
			final PInstProperty instProp) throws AdapterException {
		for (ParameterFilter internalData : filteredSubList) {
			// FILTERED PRODUCTS STARTING WHIT -PRODUCT#N_PP_M-
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_CODE, internalData.getToken())) {
				final String propCodeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskRequestType);
				printParameterValue(internalData.getToken(), propCodeNM);
				validateParameter(internalData.getToken(), propCodeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				instProp.setPropCode(propCodeNM);
			}
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_TYPE, internalData.getToken())) {
				final String propTypeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskRequestType);
				printParameterValue(internalData.getToken(), propTypeNM);
				validateParameter(internalData.getToken(), propTypeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				instProp.setPropType(propTypeNM);
			}
			if (Pattern.matches(CbsAdapterConstants.REGEX_PROD_LIST_PP_LIST_PROPERTY, internalData.getToken())) {
				final String propTypeNM = CbsAdapter.getParameterValue(internalData.getToken(), taskRequestType);
				printParameterValue(internalData.getToken(), propTypeNM);
				validateParameter(internalData.getToken(), propTypeNM, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				final String subPropValue = CbsAdapter.getParameterValue(
						internalData.getToken() + CbsAdapterConstants.PROPERTY_VALUE_TOKEN, taskRequestType);
				printParameterValue(internalData.getToken(), subPropValue);
				validateParameter(internalData.getToken(), subPropValue, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.TRUE);
				final SubPropInst subPropInt = new SubPropInst();
				subPropInt.setSubPropCode(propTypeNM);
				subPropInt.setValue(subPropValue);
				instProp.getSubPropInst().add(subPropInt);
			}
		}
	}

}
