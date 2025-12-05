package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;
import javax.xml.bind.JAXBElement;

import com.huawei.bme.cbsinterface.bccommon.AccountBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo;
import com.huawei.bme.cbsinterface.bccommon.AccountInfo.CreditLimit;
import com.huawei.bme.cbsinterface.bccommon.Contact;
import com.huawei.bme.cbsinterface.bccommon.CustInfo;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.FreeBillMedium;
import com.huawei.bme.cbsinterface.bccommon.IndividualInfo;
import com.huawei.bme.cbsinterface.bccommon.ObjectFactory;
import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.ProductInst;
import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubBasicInfo;
import com.huawei.bme.cbsinterface.bccommon.SubIdentity;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Account;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.PrimaryOffering;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.RegisterCustomer;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber.SubPaymentMode;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber.SubPaymentMode.AcctList;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.Subscriber.SubPaymentMode.PayRelation;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest.SupplementaryOffering;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.CreateSubscriberOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

/**
 * When an external system invokes this interface, the CreateSubscriber
 * operation is executed in the CBSInterface_BC_Services.wsdl file. A primary
 * offering must be selected during subscriber creation. The OwnershipInfo node
 * specifying the home BE in the message body is mandatory for creating a
 * registrant. The new subscriber can be in the Idle or Active state. The
 * subscriber and primary offering take effect immediately. The supplementary
 * offering takes effect immediately or at a scheduled time. This interface will
 * be used for create a new subscriber.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 23/01/2017
 */
@WebService
@Stateless(mappedName = "CreateSubscriberCBSTask")
public class CreateSubscriberCBSTask extends AbstractTask<CreateSubscriberOperation, CbsDriver>
		implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.
	 * josm.common.adapter.dto.TaskRequestType)
	 */
	protected CreateSubscriberOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final CreateSubscriberRequestMsg request = new CreateSubscriberRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(), this.getHostAddress()));
		request.setCreateSubscriberRequest(createRequestCreateSubscriberRequest(taskType));
		return new CreateSubscriberOperation(request);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang
	 * .Object)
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
	 * @return CreateSubscriberRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private CreateSubscriberRequest createRequestCreateSubscriberRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final CreateSubscriberRequest createSubscriberRequest = new CreateSubscriberRequest();
		final RegisterCustomer registerCostumer = new RegisterCustomer();

		final CustInfo custInfo = builRegisterCostumer(taskConfigType, registerCostumer);

		registerCostumer.setCustInfo(custInfo);

		final IndividualInfo individualInfo = new IndividualInfo();
		final ObjectFactory objectFactoryIF = new ObjectFactory();

		buildIndividualInfo(taskConfigType, individualInfo, objectFactoryIF);

		registerCostumer.setIndividualInfo(individualInfo);

		createSubscriberRequest.setRegisterCustomer(registerCostumer);
		validateAccount(taskConfigType, createSubscriberRequest);

		Subscriber subscriber = new Subscriber();

		com.huawei.bme.cbsinterface.bccommon.Subscriber subscriberInfo = buildSubscriberInfo(taskConfigType,
				subscriber);

		SubBasicInfo subBasicInfo = new SubBasicInfo();

		buildSubscriberBasicInfo(taskConfigType, subBasicInfo);

		validateSubProperty(taskConfigType, subBasicInfo);

		subscriberInfo.setSubBasicInfo(subBasicInfo);

		SubIdentity subIdentity = new SubIdentity();

		buildSubIdentity(taskConfigType, subscriberInfo, subIdentity);

		subscriber.setSubscriberInfo(subscriberInfo);

		SubPaymentMode subPaymentMode = new SubPaymentMode();

		buildSubPayMentMode(taskConfigType, subPaymentMode);

		buildSubPaymentPayRelationValid(taskConfigType, subPaymentMode);

		subscriber.setSubPaymentMode(subPaymentMode);

		createSubscriberRequest.setSubscriber(subscriber);

		PrimaryOffering primaryOffering = new PrimaryOffering();

		OfferingKey offeringKey = new OfferingKey();

		builPrimaryOffering(taskConfigType, primaryOffering, offeringKey);

		createSubscriberRequest.setPrimaryOffering(primaryOffering);

		SupplementaryOffering supplementaryOffering = new SupplementaryOffering();

		buildSuplemantaryOffering(taskConfigType, supplementaryOffering);

		EffectMode effectMode = new EffectMode();

		buildEffectMode(taskConfigType, supplementaryOffering, effectMode);

		createSubscriberRequest.getSupplementaryOffering().add(supplementaryOffering);

		return createSubscriberRequest;
	}

	/**
	 * Builds the effect mode.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param supplementaryOffering
	 *            the supplementary offering
	 * @param effectMode
	 *            the effect mode
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildEffectMode(final TaskRequestType taskConfigType, SupplementaryOffering supplementaryOffering,
			EffectMode effectMode) throws AdapterException {
		final String effectTimeMode = CbsAdapter.getParameterValue(
				CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_MODE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_MODE_PARAM, effectTimeMode);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_MODE_PARAM, effectTimeMode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		effectMode.setMode(effectTimeMode);

		final String effectTimeTime = CbsAdapter.getParameterValue(
				CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_TIME_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_TIME_PARAM, effectTimeTime);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_TIME_PARAM, effectTimeTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		effectMode.setTime(effectTimeTime);

		supplementaryOffering.setEffectiveTime(effectMode);
	}

	/**
	 * Builds the suplemantary offering.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param supplementaryOffering
	 *            the supplementary offering
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSuplemantaryOffering(final TaskRequestType taskConfigType,
			SupplementaryOffering supplementaryOffering) throws AdapterException {
		OfferingKey offeringKeySO = new OfferingKey();

		final String offeringIdSO = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_ID_OFFERING_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_ID_OFFERING_KEY_PARAM, offeringIdSO);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_ID_OFFERING_KEY_PARAM, offeringIdSO,
				AdapterValidationType.NUMERIC, Boolean.TRUE);
		if (offeringIdSO != null) {
			offeringKeySO.setOfferingID(BigInteger.valueOf(Long.parseLong(offeringIdSO)));
		}

		supplementaryOffering.setOfferingKey(offeringKeySO);

		final String bundleFlagSO = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_BUNDLED_FLAG_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_BUNDLED_FLAG_PARAM, bundleFlagSO);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_BUNDLED_FLAG_PARAM, bundleFlagSO,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		supplementaryOffering.setBundledFlag(bundleFlagSO);

		final String offeringClassSO = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_OFFERING_CLASS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_OFFERING_CLASS_PARAM, offeringClassSO);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_OFFERING_CLASS_PARAM, offeringClassSO,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		supplementaryOffering.setOfferingClass(offeringClassSO);

		final String statusSO = CbsAdapter.getParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_STATUS_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_STATUS_PARAM, statusSO);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_STATUS_PARAM, statusSO,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		supplementaryOffering.setStatus(statusSO);

		final String expirationTimeSO = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EXPIRATION_TIME_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EXPIRATION_TIME_PARAM, expirationTimeSO);
		validateParameter(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EXPIRATION_TIME_PARAM, expirationTimeSO,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		supplementaryOffering.setExpirationTime(expirationTimeSO);
	}

	/**
	 * Buil primary offering.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param primaryOffering
	 *            the primary offering
	 * @param offeringKey
	 *            the offering key
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void builPrimaryOffering(final TaskRequestType taskConfigType, PrimaryOffering primaryOffering,
			OfferingKey offeringKey) throws AdapterException {
		final String offeringId = CbsAdapter
				.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_ID_OFFERING_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_ID_OFFERING_KEY_PARAM, offeringId);
		validateParameter(CbsAdapterConstants.PRIMARY_OFFERING_ID_OFFERING_KEY_PARAM, offeringId,
				AdapterValidationType.NUMERIC, Boolean.TRUE);
		if (offeringId != null) {
			offeringKey.setOfferingID(BigInteger.valueOf(Long.parseLong(offeringId)));
		}

		primaryOffering.setOfferingKey(offeringKey);

		final String bundleFlag = CbsAdapter.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_BUNDLE_FLAG_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_BUNDLE_FLAG_PARAM, bundleFlag);
		validateParameter(CbsAdapterConstants.PRIMARY_OFFERING_BUNDLE_FLAG_PARAM, bundleFlag,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		primaryOffering.setBundledFlag(bundleFlag);

		final String offeringClass = CbsAdapter
				.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_OFFERING_CLASS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_OFFERING_CLASS_PARAM, offeringClass);
		validateParameter(CbsAdapterConstants.PRIMARY_OFFERING_OFFERING_CLASS_PARAM, offeringClass,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		primaryOffering.setOfferingClass(offeringClass);

		final String statusPO = CbsAdapter.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_STATUS_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_STATUS_PARAM, statusPO);
		validateParameter(CbsAdapterConstants.PRIMARY_OFFERING_STATUS_PARAM, statusPO,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		primaryOffering.setStatus(statusPO);

		boolean productInstValid = true;
		long contadorProductInst = 1;
		while (productInstValid) {
			ProductInst productInst = new ProductInst();
			try {
				final String productId = CbsAdapter.getParameterValue(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_ID_PARAM + "_" + contadorProductInst,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_ID_PARAM + "_" + contadorProductInst,
						productId);
				validateParameter(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_ID_PARAM + "_" + contadorProductInst,
						productId, AdapterValidationType.NUMERIC, Boolean.TRUE);
				if (productId != null) {
					productInst.setProductID(Long.parseLong(productId));
				}

				final String primaryFlagPI = CbsAdapter
						.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRIMARY_FLAG_PARAM + "_"
								+ contadorProductInst, taskConfigType);
				printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRIMARY_FLAG_PARAM + "_"
						+ contadorProductInst, primaryFlagPI);
				validateParameter(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRIMARY_FLAG_PARAM + "_"
								+ contadorProductInst,
						primaryFlagPI, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				productInst.setPrimaryFlag(primaryFlagPI);

				final String packageFlag = CbsAdapter
						.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PACKAGE_FLAG_PARAM + "_"
								+ contadorProductInst, taskConfigType);
				printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PACKAGE_FLAG_PARAM + "_"
						+ contadorProductInst, packageFlag);
				validateParameter(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PACKAGE_FLAG_PARAM + "_"
								+ contadorProductInst,
						packageFlag, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				productInst.setPackageFlag(packageFlag);

				final String networkTypePI = CbsAdapter
						.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_NETWORK_TYPE_PARAM + "_"
								+ contadorProductInst, taskConfigType);
				printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_NETWORK_TYPE_PARAM + "_"
						+ contadorProductInst, networkTypePI);
				validateParameter(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_NETWORK_TYPE_PARAM + "_"
								+ contadorProductInst,
						networkTypePI, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				productInst.setNetworkType(networkTypePI);

				final String productType = CbsAdapter
						.getParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_TYPE_PARAM + "_"
								+ contadorProductInst, taskConfigType);
				printParameterValue(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_TYPE_PARAM + "_"
						+ contadorProductInst, productType);
				validateParameter(
						CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_TYPE_PARAM + "_"
								+ contadorProductInst,
						productType, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				productInst.setProductType(productType);

				primaryOffering.getProductInst().add(productInst);
			} catch (AdapterException error) {
				productInstValid = false;
				if (contadorProductInst == 1) {
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
							AdapterErrorCode.PARAMETERS_ERROR.getMessage());
				}
			}
			contadorProductInst++;
		}
	}

	/**
	 * Builds the sub payment pay relation valid.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subPaymentMode
	 *            the sub payment mode
	 */
	private void buildSubPaymentPayRelationValid(final TaskRequestType taskConfigType, SubPaymentMode subPaymentMode) {
		boolean subPaymentPayRelationValid = true;
		long contadorSubPaymentPayRelation = 1;
		while (subPaymentPayRelationValid) {
			PayRelation payRelation = new PayRelation();
			try {
				final String payRelationKeySub = CbsAdapter
						.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PAY_RELATION_KEY_PARAM
								+ "_" + contadorSubPaymentPayRelation, taskConfigType);
				printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PAY_RELATION_KEY_PARAM + "_"
						+ contadorSubPaymentPayRelation, payRelationKeySub);
				validateParameter(
						CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PAY_RELATION_KEY_PARAM + "_"
								+ contadorSubPaymentPayRelation,
						payRelationKeySub, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				payRelation.setPayRelationKey(payRelationKeySub);

				final String acctKeySub = CbsAdapter
						.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_ACCT_KEY_PARAM + "_"
								+ contadorSubPaymentPayRelation, taskConfigType);
				printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_ACCT_KEY_PARAM + "_"
						+ contadorSubPaymentPayRelation, acctKeySub);
				validateParameter(
						CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_ACCT_KEY_PARAM + "_"
								+ contadorSubPaymentPayRelation,
						acctKeySub, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				payRelation.setAcctKey(acctKeySub);

				final String priority = CbsAdapter
						.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PRIORITY_PARAM + "_"
								+ contadorSubPaymentPayRelation, taskConfigType);
				printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PRIORITY_PARAM + "_"
						+ contadorSubPaymentPayRelation, priority);
				validateParameter(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_PRIORITY_PARAM + "_"
						+ contadorSubPaymentPayRelation, priority, AdapterValidationType.NUMERIC, Boolean.TRUE);
				if (priority != null) {
					payRelation.setPriority(BigInteger.valueOf(Long.parseLong(priority)));
				}

				subPaymentMode.getPayRelation().add(payRelation);
			} catch (AdapterException error) {
				subPaymentPayRelationValid = false;
			}
			contadorSubPaymentPayRelation++;
		}
	}

	/**
	 * Builds the sub pay ment mode.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subPaymentMode
	 *            the sub payment mode
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSubPayMentMode(final TaskRequestType taskConfigType, SubPaymentMode subPaymentMode)
			throws AdapterException {
		final String paymentMode = CbsAdapter.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAYMENTMODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAYMENTMODE_PARAM, paymentMode);
		validateParameter(CbsAdapterConstants.SUB_PAYMENT_MODE_PAYMENTMODE_PARAM, paymentMode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subPaymentMode.setPaymentMode(paymentMode);

		final String payRelationKey = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_KEY_PARAM, payRelationKey);
		validateParameter(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_KEY_PARAM, payRelationKey,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
		subPaymentMode.setPayRelationKey(payRelationKey);

		final String spmAcctKey = CbsAdapter.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_KEY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_KEY_PARAM, spmAcctKey);
		validateParameter(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_KEY_PARAM, spmAcctKey,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
		subPaymentMode.setAcctKey(spmAcctKey);

		boolean subPaymentAcctListValid = true;
		long contadorSubPaymentAcctList = 1;
		while (subPaymentAcctListValid) {
			AcctList acctList = new AcctList();
			try {
				final String acctKey = CbsAdapter
						.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_ACCT_KEY_PARAM + "_"
								+ contadorSubPaymentAcctList, taskConfigType);
				printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_ACCT_KEY_PARAM + "_"
						+ contadorSubPaymentAcctList, acctKey);
				validateParameter(
						CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_ACCT_KEY_PARAM + "_"
								+ contadorSubPaymentAcctList,
						acctKey, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctList.setAcctKey(acctKey);

				final String defAcctFlag = CbsAdapter
						.getParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_DEF_ACCT_FLAG_PARAM + "_"
								+ contadorSubPaymentAcctList, taskConfigType);
				printParameterValue(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_DEF_ACCT_FLAG_PARAM + "_"
						+ contadorSubPaymentAcctList, defAcctFlag);
				validateParameter(
						CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_LIST_DEF_ACCT_FLAG_PARAM + "_"
								+ contadorSubPaymentAcctList,
						defAcctFlag, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctList.setDEFAcctFlag(defAcctFlag);

				subPaymentMode.getAcctList().add(acctList);
			} catch (AdapterException error) {
				subPaymentAcctListValid = false;
			}
			contadorSubPaymentAcctList++;
		}
	}

	/**
	 * Builds the sub identity.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subscriberInfo
	 *            the subscriber info
	 * @param subIdentity
	 *            the sub identity
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSubIdentity(final TaskRequestType taskConfigType,
			com.huawei.bme.cbsinterface.bccommon.Subscriber subscriberInfo, SubIdentity subIdentity)
			throws AdapterException {
		final String subIdentityType = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_TYPE_PARAM, subIdentityType);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_TYPE_PARAM, subIdentityType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subIdentity.setSubIdentityType(subIdentityType);

		final String subIdentityValue = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PARAM, subIdentityValue);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PARAM, subIdentityValue,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subIdentity.setSubIdentity(subIdentityValue);

		final String primaryFlag = CbsAdapter.getParameterValue(
				CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PRIMARY_FLAG_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PRIMARY_FLAG_PARAM, primaryFlag);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PRIMARY_FLAG_PARAM, primaryFlag,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subIdentity.setPrimaryFlag(primaryFlag);

		subscriberInfo.getSubIdentity().add(subIdentity);
	}

	/**
	 * Validate sub property.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subBasicInfo
	 *            the sub basic info
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void validateSubProperty(final TaskRequestType taskConfigType, SubBasicInfo subBasicInfo)
			throws AdapterException {
		boolean subPropertyValid = true;
		long contadorSubProperty = 1;
		while (subPropertyValid) {
			SimpleProperty simpleProperty = new SimpleProperty();
			try {
				final String subPropertyCode = CbsAdapter.getParameterValue(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_CODE_PARAM + "_" + contadorSubProperty,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_CODE_PARAM + "_" + contadorSubProperty,
						subPropertyCode);
				validateParameter(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_CODE_PARAM + "_" + contadorSubProperty,
						subPropertyCode, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				simpleProperty.setCode(subPropertyCode);

				final String subPropertyValue = CbsAdapter.getParameterValue(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_VALUE_PARAM + "_" + contadorSubProperty,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_VALUE_PARAM + "_" + contadorSubProperty,
						subPropertyValue);
				validateParameter(
						CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_VALUE_PARAM + "_" + contadorSubProperty,
						subPropertyValue, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				simpleProperty.setValue(subPropertyValue);

				subBasicInfo.getSubProperty().add(simpleProperty);
			} catch (AdapterException error) {
				subPropertyValid = false;
				if (contadorSubProperty == 1) {
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
							AdapterErrorCode.PARAMETERS_ERROR.getMessage());
				}
			}
			contadorSubProperty++;
		}
	}

	/**
	 * Builds the subscriber basic info.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subBasicInfo
	 *            the sub basic info
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildSubscriberBasicInfo(final TaskRequestType taskConfigType, SubBasicInfo subBasicInfo)
			throws AdapterException {
		final String writtenLang = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_WRITTEN_LANG_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_WRITTEN_LANG_PARAM, writtenLang);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_WRITTEN_LANG_PARAM, writtenLang,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subBasicInfo.setWrittenLang(writtenLang);

		final String ivrLang = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_IVR_LANG_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_IVR_LANG_PARAM, ivrLang);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_IVR_LANG_PARAM, ivrLang,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subBasicInfo.setIVRLang(ivrLang);

		final String subLevel = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_LEVEL_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_LEVEL_PARAM, subLevel);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_LEVEL_PARAM, subLevel,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subBasicInfo.setSubLevel(subLevel);

		final String dunningFlag = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_DUNNING_FLAG_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_DUNNING_FLAG_PARAM, dunningFlag);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_DUNNING_FLAG_PARAM, dunningFlag,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subBasicInfo.setDunningFlag(dunningFlag);
	}

	/**
	 * Builds the subscriber info.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param subscriber
	 *            the subscriber
	 * @return the com.huawei.bme.cbsinterface.bccommon. subscriber
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private com.huawei.bme.cbsinterface.bccommon.Subscriber buildSubscriberInfo(final TaskRequestType taskConfigType,
			Subscriber subscriber) throws AdapterException {
		final String subscriberKey = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, subscriberKey);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, subscriberKey,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriber.setSubscriberKey(subscriberKey);

		com.huawei.bme.cbsinterface.bccommon.Subscriber subscriberInfo = new com.huawei.bme.cbsinterface.bccommon.Subscriber();

		final String userCostumerKey = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_USER_CUSTOMER_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_USER_CUSTOMER_KEY_PARAM, userCostumerKey);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_USER_CUSTOMER_KEY_PARAM, userCostumerKey,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setUserCustomerKey(userCostumerKey);

		final String brand = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_BRAND_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_BRAND_PARAM, brand);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_BRAND_PARAM, brand,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setBrand(brand);

		final String subClass = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_SUB_CLASS_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_SUB_CLASS_PARAM, subClass);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_SUB_CLASS_PARAM, subClass,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setSubClass(subClass);

		final String networkType = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_NETWORK_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_NETWORK_TYPE_PARAM, networkType);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_NETWORK_TYPE_PARAM, networkType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setNetworkType(networkType);

		final String status = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_STATUS_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_STATUS_PARAM, status);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_STATUS_PARAM, status,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setStatus(status);

		final String activeTimeLimit = CbsAdapter
				.getParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_ACTIVE_TIME_LIMIT_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_INFO_ACTIVE_TIME_LIMIT_PARAM, activeTimeLimit);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_INFO_ACTIVE_TIME_LIMIT_PARAM, activeTimeLimit,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		subscriberInfo.setActiveTimeLimit(activeTimeLimit);
		return subscriberInfo;
	}

	/**
	 * Validate account.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param createSubscriberRequest
	 *            the create subscriber request
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void validateAccount(final TaskRequestType taskConfigType,
			final CreateSubscriberRequest createSubscriberRequest) throws AdapterException {
		boolean accountValid = true;
		long contadorAccount = 1;
		while (accountValid) {
			Account account = new Account();
			try {
				final String acctKey = CbsAdapter
						.getParameterValue(CbsAdapterConstants.ACCT_KEY_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_KEY_PARAM + "_" + contadorAccount, acctKey);
				validateParameter(CbsAdapterConstants.ACCT_KEY_PARAM + "_" + contadorAccount, acctKey,
						AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				account.setAcctKey(acctKey);

				AccountInfo acctInfo = new AccountInfo();

				final String acctCode = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_ACCT_CODE_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_ACCT_CODE_PARAM + "_" + contadorAccount, acctCode);
				validateParameter(CbsAdapterConstants.ACCT_INFO_ACCT_CODE_PARAM + "_" + contadorAccount, acctCode,
						AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctInfo.setAcctCode(acctCode);

				final String userCustomerKey = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_USER_CUSTOMER_KEY_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_USER_CUSTOMER_KEY_PARAM + "_" + contadorAccount,
						userCustomerKey);
				validateParameter(CbsAdapterConstants.ACCT_INFO_USER_CUSTOMER_KEY_PARAM + "_" + contadorAccount,
						userCustomerKey, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				acctInfo.setUserCustomerKey(userCustomerKey);

				final String billCycleType = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_BILL_CYCLE_TYPE_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_BILL_CYCLE_TYPE_PARAM + "_" + contadorAccount,
						billCycleType);
				validateParameter(CbsAdapterConstants.ACCT_INFO_BILL_CYCLE_TYPE_PARAM + "_" + contadorAccount,
						billCycleType, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctInfo.setBillCycleType(billCycleType);

				final String acctType = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_ACCT_TYPE_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_ACCT_TYPE_PARAM + "_" + contadorAccount, acctType);
				validateParameter(CbsAdapterConstants.ACCT_INFO_ACCT_TYPE_PARAM + "_" + contadorAccount, acctType,
						AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctInfo.setAcctType(acctType);

				final String paymentType = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_PAYMENT_TYPE_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_PAYMENT_TYPE_PARAM + "_" + contadorAccount,
						paymentType);
				validateParameter(CbsAdapterConstants.ACCT_INFO_PAYMENT_TYPE_PARAM + "_" + contadorAccount, paymentType,
						AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctInfo.setPaymentType(paymentType);

				final String acctClass = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_ACCT_CLASS_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_ACCT_CLASS_PARAM + "_" + contadorAccount, acctClass);
				validateParameter(CbsAdapterConstants.ACCT_INFO_ACCT_CLASS_PARAM + "_" + contadorAccount, acctClass,
						AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctInfo.setAcctClass(acctClass);

				final String currencyId = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_CURRENCY_ID_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_CURRENCY_ID_PARAM + "_" + contadorAccount,
						currencyId);
				validateParameter(CbsAdapterConstants.ACCT_INFO_CURRENCY_ID_PARAM + "_" + contadorAccount, currencyId,
						AdapterValidationType.NUMERIC, Boolean.TRUE);
				if (currencyId != null) {
					acctInfo.setCurrencyID(BigInteger.valueOf(Long.parseLong(currencyId)));
				}

				final String initBalance = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_INIT_BALANCE_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_INIT_BALANCE_PARAM + "_" + contadorAccount,
						initBalance);
				validateParameter(CbsAdapterConstants.ACCT_INFO_INIT_BALANCE_PARAM + "_" + contadorAccount, initBalance,
						AdapterValidationType.NUMERIC, Boolean.TRUE);
				acctInfo.setInitBalance(Long.valueOf(initBalance));

				final String acctPayMethod = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_ACCT_PAY_METHOD_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_ACCT_PAY_METHOD_PARAM + "_" + contadorAccount,
						acctPayMethod);
				validateParameter(CbsAdapterConstants.ACCT_INFO_ACCT_PAY_METHOD_PARAM + "_" + contadorAccount,
						acctPayMethod, AdapterValidationType.NUMERIC, Boolean.TRUE);
				acctInfo.setAcctPayMethod(acctPayMethod);

				AccountBasicInfo acctBasicInfo = new AccountBasicInfo();

				final String abiAcctName = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_NAME_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_NAME_PARAM + "_" + contadorAccount,
						abiAcctName);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_NAME_PARAM + "_" + contadorAccount,
						abiAcctName, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctBasicInfo.setAcctName(abiAcctName);

				final String abiBillLang = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_BILL_LANG_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_BILL_LANG_PARAM + "_" + contadorAccount,
						abiBillLang);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_BILL_LANG_PARAM + "_" + contadorAccount,
						abiBillLang, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctBasicInfo.setBillLang(abiBillLang);

				final String abiDunningFlag = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_DUNNING_FLAG_PARAM + "_" + contadorAccount, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_DUNNING_FLAG_PARAM + "_" + contadorAccount,
						abiDunningFlag);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_DUNNING_FLAG_PARAM + "_" + contadorAccount,
						abiDunningFlag, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				acctBasicInfo.setDunningFlag(abiDunningFlag);

				final String abiLateFeeChargeable = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_LATE_FEE_CHARGEABLE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_LATE_FEE_CHARGEABLE_PARAM + "_" + contadorAccount,
						abiLateFeeChargeable);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_LATE_FEE_CHARGEABLE_PARAM + "_" + contadorAccount,
						abiLateFeeChargeable, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				acctBasicInfo.setLateFeeChargeable(abiLateFeeChargeable);

				final String abiRedListFlag = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_RED_LIST_FLAG_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_RED_LIST_FLAG_PARAM + "_" + contadorAccount,
						abiRedListFlag);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_RED_LIST_FLAG_PARAM + "_" + contadorAccount,
						abiRedListFlag, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				acctBasicInfo.setRedlistFlag(abiRedListFlag);

				Contact contactInfo = new Contact();

				final String ciTitle = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_TITLE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_TITLE_PARAM + "_" + contadorAccount, ciTitle);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_TITLE_PARAM + "_" + contadorAccount,
						ciTitle, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				contactInfo.setTitle(ciTitle);

				final String ciFirstName = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_FIRST_NAME_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_FIRST_NAME_PARAM + "_" + contadorAccount,
						ciFirstName);
				validateParameter(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_FIRST_NAME_PARAM + "_" + contadorAccount,
						ciFirstName, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				contactInfo.setFirstName(ciFirstName);

				final String ciMiddleName = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_MIDDLE_NAME_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_MIDDLE_NAME_PARAM + "_" + contadorAccount,
						ciMiddleName);
				validateParameter(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_MIDDLE_NAME_PARAM + "_" + contadorAccount,
						ciMiddleName, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				contactInfo.setMiddleName(ciMiddleName);

				final String ciLastName = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_LAST_NAME_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_LAST_NAME_PARAM + "_" + contadorAccount,
						ciLastName);
				validateParameter(
						CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_LAST_NAME_PARAM + "_" + contadorAccount,
						ciLastName, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				contactInfo.setLastName(ciLastName);

				acctBasicInfo.setContactInfo(contactInfo);

				buildFreeBillMediumValid(taskConfigType, contadorAccount, acctBasicInfo);

				final SimpleProperty simpleProperty = new SimpleProperty();

				final String acctPropertyCode = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_CODE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_CODE_PARAM + "_" + contadorAccount,
						acctPropertyCode);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_CODE_PARAM + "_" + contadorAccount,
						acctPropertyCode, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
				simpleProperty.setCode(acctPropertyCode);

				final String acctPropertyValue = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_VALUE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_VALUE_PARAM + "_" + contadorAccount,
						acctPropertyValue);
				validateParameter(CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_PROPERTY_VALUE_PARAM + "_" + contadorAccount,
						acctPropertyValue, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
				simpleProperty.setValue(acctPropertyValue);

				if (simpleProperty.getCode() != null) {
					acctBasicInfo.getAcctProperty().add(simpleProperty);
				}

				final CreditLimit creditLimit = new CreditLimit();

				final String aiCreditLimitType = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_TYPE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_TYPE_PARAM + "_" + contadorAccount,
						aiCreditLimitType);
				validateParameter(CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_TYPE_PARAM + "_" + contadorAccount,
						aiCreditLimitType, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
				creditLimit.setLimitType(aiCreditLimitType);

				final String aiCreditLimitValue = CbsAdapter.getParameterValue(
						CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_VALUE_PARAM + "_" + contadorAccount,
						taskConfigType);
				printParameterValue(
						CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_VALUE_PARAM + "_" + contadorAccount,
						aiCreditLimitValue);
				validateParameter(CbsAdapterConstants.ACCT_INFO_CREDIT_LIMIT_LIMIT_VALUE_PARAM + "_" + contadorAccount,
						aiCreditLimitValue, AdapterValidationType.NUMERIC, Boolean.FALSE);
				if (aiCreditLimitValue != null) {
					creditLimit.setLimitValue(Long.parseLong(aiCreditLimitValue));
				}
				acctInfo.getCreditLimit().add(creditLimit);
				acctInfo.setAcctBasicInfo(acctBasicInfo);

				account.setAcctInfo(acctInfo);
				createSubscriberRequest.getAccount().add(account);
			} catch (AdapterException error) {
				accountValid = false;
				if (contadorAccount == 1) {
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
							AdapterErrorCode.PARAMETERS_ERROR.getMessage());
				}
			}
			contadorAccount++;
		}
	}

	/**
	 * Builds the free bill medium valid.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param contadorAccount
	 *            the contador account
	 * @param acctBasicInfo
	 *            the acct basic info
	 */
	private void buildFreeBillMediumValid(final TaskRequestType taskConfigType, long contadorAccount,
			AccountBasicInfo acctBasicInfo) {
		boolean freeBillMediumValid = true;
		long contadorFreeBillMedium = 1;
		while (freeBillMediumValid) {
			FreeBillMedium freeBillMedium = new FreeBillMedium();
			try {
				final String abiFreeBillMediumBMCode = CbsAdapter
						.getParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMCODE_PARAM + "_"
								+ contadorAccount + "_" + contadorFreeBillMedium, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMCODE_PARAM + "_"
						+ contadorAccount + "_" + contadorFreeBillMedium, abiFreeBillMediumBMCode);
				validateParameter(
						CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMCODE_PARAM + "_" + contadorAccount + "_"
								+ contadorFreeBillMedium,
						abiFreeBillMediumBMCode, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				freeBillMedium.setBMCode(abiFreeBillMediumBMCode);

				final String abiFreeBillMediumBMType = CbsAdapter
						.getParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMTYPE_PARAM + "_"
								+ contadorAccount + "_" + contadorFreeBillMedium, taskConfigType);
				printParameterValue(CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMTYPE_PARAM + "_"
						+ contadorAccount + "_" + contadorFreeBillMedium, abiFreeBillMediumBMType);
				validateParameter(
						CbsAdapterConstants.ACCT_BASIC_INFO_FREE_BILL_MEDIUM_BMTYPE_PARAM + "_" + contadorAccount + "_"
								+ contadorFreeBillMedium,
						abiFreeBillMediumBMType, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
				freeBillMedium.setBMType(abiFreeBillMediumBMType);

				acctBasicInfo.getFreeBillMedium().add(freeBillMedium);
			} catch (AdapterException error) {
				/* Ignore */
				freeBillMediumValid = false;
			}
			contadorFreeBillMedium++;
		}
	}

	/**
	 * Builds the individual info.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param individualInfo
	 *            the individual info
	 * @param objectFactoryIF
	 *            the object factory IF
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void buildIndividualInfo(final TaskRequestType taskConfigType, IndividualInfo individualInfo,
			ObjectFactory objectFactoryIF) throws AdapterException {
		final String idType = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_ID_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_ID_TYPE_PARAM, idType);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_ID_TYPE_PARAM, idType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		JAXBElement<String> ifIdType = objectFactoryIF.createIndividualInfoIDType(idType);
		individualInfo.setIDType(ifIdType);

		final String idNumber = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_ID_NUMBER_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_ID_NUMBER_PARAM, idNumber);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_ID_NUMBER_PARAM, idNumber,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		individualInfo.setIDNumber(idNumber);

		final String title = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_TITLE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_TITLE_PARAM, title);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_TITLE_PARAM, title,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		JAXBElement<String> ifTitle = objectFactoryIF.createIndividualInfoTitle(title);
		individualInfo.setTitle(ifTitle);

		final String firstName = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_FIRST_NAME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_FIRST_NAME_PARAM, firstName);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_FIRST_NAME_PARAM, firstName,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		individualInfo.setFirstName(firstName);

		final String middleName = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_MIDDLE_NAME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_MIDDLE_NAME_PARAM, middleName);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_MIDDLE_NAME_PARAM, middleName,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
		individualInfo.setMiddleName(middleName);

		final String lastName = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_LAST_NAME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_LAST_NAME_PARAM, lastName);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_LAST_NAME_PARAM, lastName,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
		individualInfo.setLastName(lastName);

		final String gender = CbsAdapter.getParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_GENDER_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.INDIVIDUAL_INFO_GENDER_PARAM, gender);
		validateParameter(CbsAdapterConstants.INDIVIDUAL_INFO_GENDER_PARAM, gender,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		JAXBElement<String> ifGender = objectFactoryIF.createIndividualInfoGender(gender);
		individualInfo.setGender(ifGender);
	}

	/**
	 * Buil register costumer.
	 *
	 * @param taskConfigType
	 *            the task config type
	 * @param registerCostumer
	 *            the register costumer
	 * @return the cust info
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private CustInfo builRegisterCostumer(final TaskRequestType taskConfigType, RegisterCustomer registerCostumer)
			throws AdapterException {
		final String opType = CbsAdapter.getParameterValue(CbsAdapterConstants.OP_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OP_TYPE_PARAM, opType);
		validateParameter(CbsAdapterConstants.OP_TYPE_PARAM, opType, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);
		registerCostumer.setOpType(opType);

		final String custKey = CbsAdapter.getParameterValue(CbsAdapterConstants.CUST_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.CUST_KEY_PARAM, custKey);
		validateParameter(CbsAdapterConstants.CUST_KEY_PARAM, custKey, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);
		registerCostumer.setCustKey(custKey);

		CustInfo custInfo = new CustInfo();

		final String custType = CbsAdapter.getParameterValue(CbsAdapterConstants.CUST_INFO_CUST_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.CUST_INFO_CUST_TYPE_PARAM, custType);
		validateParameter(CbsAdapterConstants.CUST_INFO_CUST_TYPE_PARAM, custType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		custInfo.setCustType(custType);

		final String custNodeType = CbsAdapter.getParameterValue(CbsAdapterConstants.CUST_INFO_CUST_NODE_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.CUST_INFO_CUST_NODE_TYPE_PARAM, custNodeType);
		validateParameter(CbsAdapterConstants.CUST_INFO_CUST_NODE_TYPE_PARAM, custNodeType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		custInfo.setCustNodeType(custNodeType);

		final String custClass = CbsAdapter.getParameterValue(CbsAdapterConstants.CUST_INFO_CUST_CLASS_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.CUST_INFO_CUST_CLASS_PARAM, custClass);
		validateParameter(CbsAdapterConstants.CUST_INFO_CUST_CLASS_PARAM, custClass,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		custInfo.setCustClass(custClass);

		final String custCode = CbsAdapter.getParameterValue(CbsAdapterConstants.CUST_INFO_CUST_CODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.CUST_INFO_CUST_CODE_PARAM, custCode);
		validateParameter(CbsAdapterConstants.CUST_INFO_CUST_CODE_PARAM, custCode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		custInfo.setCustCode(custCode);
		return custInfo;
	}

}
