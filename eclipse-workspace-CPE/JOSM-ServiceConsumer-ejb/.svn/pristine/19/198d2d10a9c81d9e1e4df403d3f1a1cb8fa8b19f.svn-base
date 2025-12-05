package hn.com.tigo.josm.service.consumer.ejb.test;

import com.tigo.josm.component.datatransfer.v1.EnumAction;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * The class DataTransferHelper contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 26, 2017
 */
public class DataTransferHelper extends AbstractTest {

	/**
	 * Instantiates a new data transfer helper.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public DataTransferHelper() throws Exception {
		super();
	}

	/**
	 * Export.
	 *
	 * @param productId
	 *            the product id
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse export(final String productId) throws CacheException {
		final JOSMResponse response = iDataTransfer.export(productId, EnumAction.ACTIVATE, JOSMTestConstants.PARTITION_FILE_EXT,
				JOSMTestConstants.PARTITION_FILE_EXT_2);
		return response;
	}

	/**
	 * Gets the data transfers.
	 *
	 * @param productId
	 *            the product id
	 * @return the data transfers
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getDataTransfers(final String productId) throws CacheException {
		final JOSMResponse response = iDataTransfer.getDataTransfers(productId, EnumAction.ACTIVATE, "I", JOSMTestConstants.PARTITION_FILE_EXT_2);
		return response;
	}

}
