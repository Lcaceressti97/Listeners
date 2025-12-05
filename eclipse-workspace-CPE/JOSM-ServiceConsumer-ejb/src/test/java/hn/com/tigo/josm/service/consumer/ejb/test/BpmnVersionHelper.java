package hn.com.tigo.josm.service.consumer.ejb.test;

import com.tigo.josm.component.bpmversion.v1.EnumAction;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * The class BpmnVersionHelper contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 26, 2017
 */
public class BpmnVersionHelper extends AbstractTest {

	/**
	 * Instantiates a new bpmn version helper.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public BpmnVersionHelper() throws Exception {
		super();
	}

	/**
	 * Gets the bpmn versions.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @return the bpmn versions
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getBpmnVersions(final String productFamilyId) throws CacheException {
		final JOSMResponse response = iBpmVersion.getBpmVersions(productFamilyId, EnumAction.ACTIVATE, JOSMTestConstants.PARTITION_FILE_EXT);
		return response;
	}

}
