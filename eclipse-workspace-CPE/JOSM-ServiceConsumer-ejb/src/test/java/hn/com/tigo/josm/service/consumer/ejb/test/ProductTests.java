/**
 * ProductTests.java
 * JOSMComponent
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.service.consumer.ejb.test;

import static org.junit.Assert.fail;

import java.util.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.junit.Test;

import com.tigo.josm.component.productparamcomponent.v1.EnumAction;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * ProductTests.java
 *
 * @author Kenneth Vittetoe
 * @version 1.0
 * @since Mar 15, 2016
 */
public class ProductTests extends AbstractTest {

	/** The product family id. */
	private String productFamilyId;

	/** The product id. */
	private String productId;

	/** The message id. */
	private String messageId;

	/** The product message id. */
	private String productMessageId;

	/** The param id. */
	private String paramId;

	/** The product param id. */
	private String productParamId;

	/** The policy id. */
	private String policyId;

	/** The policyinstance id. */
	private String policyInstanceId;

	/** The product policyinstance id. */
	private String productPolicyinstanceId;

	/** The start date time. */
	private XMLGregorianCalendar startDateTime;

	/** The end date time. */
	private XMLGregorianCalendar endDateTime;

	/** The data transfer id. */
	private String dataTransferId;

	/**
	 * Instantiates a new product tests.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public ProductTests() throws Exception {
		super();
	}

	/**
	 * Execute product tests.
	 */
	@Test
	public void executeProductTests() {

		try {
			createMethods();
			editMethods();
			getMethods();
			datatransferMethod();
			deleteMethods();
		} catch (Exception e) {
			fail();
		}

	}

	/**
	 * Creates the methods.
	 * 
	 * @throws Exception
	 */
	private void createMethods() throws Exception {
		JOSMResponse response = iProductFamily.insertProductFamiliy(JOSMTestConstants.PRODUCT_FAMILY_NAME,
				JOSMTestConstants.DESCRIPTION, JOSMTestConstants.PARTITION_FILE_EXT);
		productFamilyId = response.getResponseId();
		response = iProduct.createProducts(JOSMTestConstants.PRODUCT_NAME, JOSMTestConstants.DESCRIPTION,
				productFamilyId, JOSMTestConstants.PARTITION_FILE_EXT);
		productId = response.getResponseId();
		response = iMessageBundle.createMessagBundle(JOSMTestConstants.MESSAGE_TEXT, JOSMTestConstants.MESSAGE_FROM,
				JOSMTestConstants.PARTITION_FILE_EXT);
		messageId = response.getResponseId();
		response = iProductMessage.create(productId, messageId, JOSMTestConstants.START_ERROR_CODE,
				JOSMTestConstants.END_ERROR_CODE, JOSMTestConstants.PARTITION_FILE_EXT);
		productMessageId = response.getResponseId();
		response = iParam.createParam(JOSMTestConstants.PARAM_NAME, null, JOSMTestConstants.DATASOURCE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		paramId = response.getResponseId();
		response = iProductParam.createProductParam(productId, EnumAction.ACTIVATE, paramId,
				JOSMTestConstants.VALUE_PARAM, JOSMTestConstants.ISADITIONAL, JOSMTestConstants.PARTITION_FILE_EXT);
		productParamId = response.getResponseId();
		response = iPolicy.insertPolicy(JOSMTestConstants.POLICY_NAME, JOSMTestConstants.DESCRIPTION, false,
				JOSMTestConstants.PARTITION_FILE_EXT);
		policyId = response.getResponseId();
		response = iPolicyInstance.insertPolicyInstance(JOSMTestConstants.POLICY_INSTANCE_NAME, policyId,
				JOSMTestConstants.PARTITION_FILE_EXT);
		policyInstanceId = response.getResponseId();
		startDateTime = convertToXMLGregorianCalendar(new Date());
		endDateTime = convertToXMLGregorianCalendar(new Date());
		final ProductPolicyInstanceHelper productPolicyInstanceHelper = new ProductPolicyInstanceHelper();
		response = productPolicyInstanceHelper.createProductPolicyInstance(productId, policyInstanceId, startDateTime,
				endDateTime);
		productPolicyinstanceId = response.getResponseId();
		nexusServiceEjb.persistLog("gary.gonzalez", "254", "", "EX", " ", " ", " ");
	}

	/**
	 * Edits the methods.
	 * 
	 * @throws Exception
	 */
	private void editMethods() throws Exception {
		JOSMResponse response = iProductFamily.updateProductFamiliy(productFamilyId,
				JOSMTestConstants.PRODUCT_FAMILY_NAME, JOSMTestConstants.DESCRIPTION,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProduct.editProducts(productId, JOSMTestConstants.PRODUCT_NAME, JOSMTestConstants.DESCRIPTION,
				productFamilyId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iMessageBundle.editMessagBundle(messageId, JOSMTestConstants.MESSAGE_TEXT,
				JOSMTestConstants.MESSAGE_FROM, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductMessage.edit(productMessageId, productId, messageId, JOSMTestConstants.START_ERROR_CODE,
				JOSMTestConstants.END_ERROR_CODE, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iParam.editParam(paramId, JOSMTestConstants.PARAM_NAME, null, JOSMTestConstants.DATASOURCE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductParam.editProductParam(productParamId, productId, EnumAction.ACTIVATE, paramId,
				JOSMTestConstants.VALUE_PARAM, JOSMTestConstants.ISADITIONAL, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicy.updatePolicy(policyId, JOSMTestConstants.POLICY_NAME, JOSMTestConstants.DESCRIPTION, false,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicyInstance.updatePolicyInstance(policyInstanceId, JOSMTestConstants.POLICY_INSTANCE_NAME,
				policyId, JOSMTestConstants.PARTITION_FILE_EXT);
		final ProductPolicyInstanceHelper productPolicyInstanceHelper = new ProductPolicyInstanceHelper();
		response = productPolicyInstanceHelper.editProductPolicyInstance(productPolicyinstanceId, productId,
				policyInstanceId, startDateTime, endDateTime);

		System.out.println(response.getResponseDescription());
	}

	/**
	 * Gets the methods.
	 *
	 * @return the methods
	 * @throws Exception
	 */
	private void getMethods() throws Exception {
		JOSMResponse response = iProductFamily.getProductFamilies(JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProduct.getProducts(JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProduct.getProductsByFamily(productFamilyId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iMessageBundle.getMessageBundle(JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductMessage.getAll(JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductMessage.getByProduct(productId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iParam.getPaginatedParams(JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductParam.getProductParams(JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductParam.getProductParamsByProduct(productId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductParam.getProductParamByProductAndParam(productId, paramId,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicy.getPolicy(JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicyInstance.getPolicyInstance(JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductPolicyInstance.getProductPolicy(productId, JOSMTestConstants.PARTITION_FILE_EXT);
		final ProductBpmnVersionHelper productBpmnVersionHelper = new ProductBpmnVersionHelper();
		response = productBpmnVersionHelper.getProductBPmnVersion(productFamilyId);
		final BpmnVersionHelper bpmnVersionHelper = new BpmnVersionHelper();
		response = bpmnVersionHelper.getBpmnVersions(productFamilyId);
		response = iBpmVersion.getCurrentBpmVersions(JOSMTestConstants.PAGE_NUMBER, JOSMTestConstants.PAGE_SIZE,
				JOSMTestConstants.PARTITION_FILE_EXT);

		nexusServiceEjb.actionsByTab("254", "gary.gonzalez", "0ede9f7107a947f4a14f");
		nexusServiceEjb.validateSession("0ede9f7107a947f4a14f");

		System.out.println(response.getResponseDescription());
	}

	/**
	 * Delete methods.
	 */
	private void deleteMethods() throws CacheException {
		JOSMResponse response = iProductPolicyInstance.deleteProductPolicy(productPolicyinstanceId,
				JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicyInstance.deletePolicyInstance(policyInstanceId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iPolicy.deletePolicy(policyId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductParam.deleteProductParam(productParamId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iParam.deleteParam(paramId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductMessage.delete(productMessageId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iMessageBundle.deleteMessagBundle(messageId, JOSMTestConstants.PARTITION_FILE_EXT);
		this.cloneMethod();
		response = iProduct.deleteProduct(productId, JOSMTestConstants.PARTITION_FILE_EXT);
		response = iProductFamily.deleteProductFamiliy(productFamilyId, JOSMTestConstants.PARTITION_FILE_EXT);

		System.out.println(response.getResponseDescription());
	}

	/**
	 * Datatransfer method.
	 * 
	 * @throws Exception
	 */
	private void datatransferMethod() throws Exception {
		final DataTransferHelper dataTransferHelper = new DataTransferHelper();
		JOSMResponse response = dataTransferHelper.export(productId);
		dataTransferId = response.getResponseId();
		response = iDataTransfer.checkData(dataTransferId, JOSMTestConstants.PARTITION_FILE_EXT_2);
		response = iDataTransfer.importData(dataTransferId, JOSMTestConstants.PARTITION_FILE_EXT_2);
		response = iDataTransfer.restoreBackUp(dataTransferId, JOSMTestConstants.PARTITION_FILE_EXT_2);
		response = iDataTransfer.getDataTransferById(dataTransferId, JOSMTestConstants.PARTITION_FILE_EXT_2);
		response = dataTransferHelper.getDataTransfers(productId);
		System.out.println(response.getResponseDescription());
	}

	/**
	 * Clone method.
	 */
	private void cloneMethod() throws CacheException {
		final JOSMResponse response = iProduct.cloneProduct(productId, "Test Name", "Test Description",
				JOSMTestConstants.PARTITION_FILE_EXT);
		iProduct.deleteProduct(response.getResponseId(), JOSMTestConstants.PARTITION_FILE_EXT);
	}

	/**
	 * Convert to XML gregorian calendar.
	 *
	 * @param date
	 *            the date
	 * @return the XML gregorian calendar
	 */
	private static XMLGregorianCalendar convertToXMLGregorianCalendar(final Date date) {

		if (date != null) {
			final GregorianCalendar gregorianCalendar = new GregorianCalendar();
			gregorianCalendar.setTime(date);

			try {
				datatypeFactoryHolder = DatatypeFactory.newInstance();
			} catch (DatatypeConfigurationException e) {
				fail();
			}
			return datatypeFactoryHolder.newXMLGregorianCalendar(gregorianCalendar);
		} else {
			return null;
		}

	}

}
