package hn.com.tigo.josm.service.consumer.ejb.test;

import javax.xml.datatype.XMLGregorianCalendar;

import com.tigo.josm.component.productpolicyinstancecomponent.v1.EnumAction;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * The class ProductPolicyInstanceHelper contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 26, 2017
 */
public class ProductPolicyInstanceHelper extends AbstractTest {

	/**
	 * Instantiates a new product policy instance helper.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public ProductPolicyInstanceHelper() throws Exception {
		super();
	}

	/**
	 * Creates the product policy instance.
	 *
	 * @param productId
	 *            the product id
	 * @param policyInstanceId
	 *            the policy instance id
	 * @param startDateTime
	 *            the start date time
	 * @param endDateTime
	 *            the end date time
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse createProductPolicyInstance(final String productId, final String policyInstanceId, final XMLGregorianCalendar startDateTime,
			final XMLGregorianCalendar endDateTime) throws CacheException {
		JOSMResponse response = iProductPolicyInstance.insertProductPolicy(productId, policyInstanceId, startDateTime.toString(), endDateTime.toString(),
				JOSMTestConstants.PRIORITY, EnumAction.ACTIVATE, JOSMTestConstants.PARTITION_FILE_EXT);
		return response;
	}

	/**
	 * Edits the product policy instance.
	 *
	 * @param productId
	 *            the product id
	 * @param policyInstanceId
	 *            the policy instance id
	 * @param startDateTime
	 *            the start date time
	 * @param endDateTime
	 *            the end date time
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse editProductPolicyInstance(final String productPolicyinstanceId, final String productId, final String policyInstanceId,
			final XMLGregorianCalendar startDateTime, final XMLGregorianCalendar endDateTime) throws CacheException {
		JOSMResponse response = iProductPolicyInstance.updateProductPolicy(productPolicyinstanceId, productId, startDateTime.toString(), endDateTime.toString(),
				JOSMTestConstants.PRIORITY, policyInstanceId, EnumAction.ACTIVATE, JOSMTestConstants.PARTITION_FILE_EXT);
		return response;
	}

}
