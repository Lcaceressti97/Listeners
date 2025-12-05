package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import org.junit.Test;

import hn.com.tigo.josm.cbs.driver.common.DunningFlag;
import hn.com.tigo.josm.cbs.driver.common.LateFeeChargeable;
import hn.com.tigo.josm.cbs.driver.common.RedlistFlag;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

public class CreateSubscriberCBSMockTaskTest extends AbstractTest {

	public CreateSubscriberCBSMockTaskTest() throws Exception {
		super("java:global/CBSAdapter/CreateSubscriberCBSMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() throws AdapterException {
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(CbsAdapterConstants.OP_TYPE_PARAM, "2");
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(CbsAdapterConstants.CUST_KEY_PARAM, AdapterTest.customerId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.CUST_INFO_CUST_TYPE_PARAM, AdapterTest.custType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.CUST_INFO_CUST_NODE_TYPE_PARAM, AdapterTest.custNodeType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.CUST_INFO_CUST_CLASS_PARAM, AdapterTest.custClass);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.CUST_INFO_CUST_CODE_PARAM, AdapterTest.customerId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_ID_TYPE_PARAM, AdapterTest.idType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_ID_NUMBER_PARAM, AdapterTest.idNumber);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_TITLE_PARAM, AdapterTest.title);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_FIRST_NAME_PARAM, AdapterTest.firstName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_MIDDLE_NAME_PARAM, AdapterTest.middleName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_LAST_NAME_PARAM, AdapterTest.lastName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.INDIVIDUAL_INFO_GENDER_PARAM, AdapterTest.gender);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_KEY_PARAM + "_1", AdapterTest.acctKey);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_ACCT_CODE_PARAM + "_1", AdapterTest.acctKey);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_USER_CUSTOMER_KEY_PARAM + "_1", AdapterTest.customerId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_BILL_CYCLE_TYPE_PARAM + "_1", AdapterTest.billCycleType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_ACCT_TYPE_PARAM + "_1", AdapterTest.acctType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_PAYMENT_TYPE_PARAM + "_1", AdapterTest.paymentType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_ACCT_CLASS_PARAM + "_1", AdapterTest.acctClass);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_CURRENCY_ID_PARAM + "_1", AdapterTest.Currency);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_INIT_BALANCE_PARAM + "_1", AdapterTest.initBalance);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_INFO_ACCT_PAY_METHOD_PARAM + "_1", AdapterTest.acctPayMethod);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_ACCT_NAME_PARAM + "_1", AdapterTest.firstName + " " + AdapterTest.middleName + " " + AdapterTest.lastName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_BILL_LANG_PARAM + "_1", AdapterTest.Language);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_DUNNING_FLAG_PARAM + "_1", DunningFlag.NOTIFICATION_AND_SUSPENSION_PERMITTED.getValue());
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_LATE_FEE_CHARGEABLE_PARAM + "_1", LateFeeChargeable.WAIVE_LATE_PAYMENT_FEE.getValue());
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_RED_LIST_FLAG_PARAM + "_1", RedlistFlag.NO.getValue());
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_TITLE_PARAM + "_1", AdapterTest.title);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_FIRST_NAME_PARAM + "_1", AdapterTest.firstName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_MIDDLE_NAME_PARAM + "_1", AdapterTest.middleName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.ACCT_BASIC_INFO_CONTACT_INFO_LAST_NAME_PARAM + "_1", AdapterTest.lastName);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, AdapterTest.subscriber);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_USER_CUSTOMER_KEY_PARAM, AdapterTest.customerId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_BRAND_PARAM, AdapterTest.brand);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_SUB_CLASS_PARAM, AdapterTest.subscriberSubClass);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_NETWORK_TYPE_PARAM, AdapterTest.networkType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_STATUS_PARAM, AdapterTest.status);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_INFO_ACTIVE_TIME_LIMIT_PARAM, AdapterTest.activeTimeLimit);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_WRITTEN_LANG_PARAM, AdapterTest.Language);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_IVR_LANG_PARAM, AdapterTest.Language);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_LEVEL_PARAM, AdapterTest.subLevel);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_DUNNING_FLAG_PARAM, DunningFlag.NOTIFICATION_AND_SUSPENSION_NOT_PERMITTED.getValue());
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_CODE_PARAM + "_1", AdapterTest.simplePropertyCode);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_PROPERTY_VALUE_PARAM + "_1", AdapterTest.simplePropertyValue);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_TYPE_PARAM, AdapterTest.subIdentityType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PARAM, AdapterTest.subscriber);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUBSCRIBER_BASIC_INFO_SUB_IDENTITY_PRIMARY_FLAG_PARAM, AdapterTest.primaryFlagSubIdentity);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUB_PAYMENT_MODE_PAYMENTMODE_PARAM, AdapterTest.paymentType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUB_PAYMENT_MODE_PAY_RELATION_KEY_PARAM, AdapterTest.subscriber);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_KEY_PARAM, AdapterTest.acctKey);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUB_PAYMENT_MODE_ACCT_KEY_PARAM, AdapterTest.acctKey);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_ID_OFFERING_KEY_PARAM, AdapterTest.offeringID);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_BUNDLE_FLAG_PARAM, AdapterTest.bundleFlag);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_OFFERING_CLASS_PARAM, AdapterTest.offeringClass);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_STATUS_PARAM, AdapterTest.status);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_ID_PARAM + "_1", AdapterTest.productId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRIMARY_FLAG_PARAM + "_1", AdapterTest.primaryFlagProductInst);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PACKAGE_FLAG_PARAM + "_1", AdapterTest.packageFlag);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_NETWORK_TYPE_PARAM + "_1", AdapterTest.networkType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.PRIMARY_OFFERING_PRODUCT_INST_PRODUCT_TYPE_PARAM + "_1", AdapterTest.productType);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_ID_OFFERING_KEY_PARAM, AdapterTest.suplementaryOfferingId);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_BUNDLED_FLAG_PARAM, AdapterTest.bundleFlag);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_OFFERING_CLASS_PARAM, AdapterTest.offeringClass);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_STATUS_PARAM, AdapterTest.status);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EXPIRATION_TIME_PARAM, AdapterTest.expireTime);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_MODE_PARAM, AdapterTest.effectiveMode);
		parameterArray.getParameter().add(parameterType);
		
		parameterType = getParameterType(CbsAdapterConstants.SUPPLEMENTARY_OFFERING_EFFECTIVE_TIME_TIME_PARAM, AdapterTest.effectiveTime);
		parameterArray.getParameter().add(parameterType);
		
		taskType.setParameters(parameterArray);

		return taskType;
	}
}
