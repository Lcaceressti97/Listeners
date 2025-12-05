package hn.com.tigo.josm.service.consumer.ejb.test;

import com.tigo.josm.component.productbpmversioncomponent.v1.EnumAction;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * The class ProductBpmnVersionHelper contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 26, 2017
 */
public class ProductBpmnVersionHelper extends AbstractTest {

	/**
	 * Instantiates a new product bpmn version helper.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public ProductBpmnVersionHelper() throws Exception {
		super();
	}

	/**
	 * Gets the product B pmn version.
	 *
	 * @return the product B pmn version
	 * @throws CacheException
	 */
	public JOSMResponse getProductBPmnVersion(final String productFamilyId) throws CacheException {
		final JOSMResponse response = iProductBPMVersion.getProductBpmVersion(EnumAction.ACTIVATE, productFamilyId, JOSMTestConstants.PARTITION_FILE_EXT);
		return response;
	}

}
