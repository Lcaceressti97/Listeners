package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.josm.component.datatransfer.v1.EnumAction;

import hn.com.tigo.josm.component.interfaces.DataTransferComponent;
import hn.com.tigo.josm.component.interfaces.DataTransferImplService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the get operations of the
 * Data Transfer Bpm.
 *
 * @author Gary Gonzales Zepeda
 * @version 1.0
 * @since 30/05/2016 16:54:51
 *
 */
@Stateless(name = "DataTransferEJB", mappedName = "ejb/DataTransferEJB")
@LocalBean
public class DataTransferEJB extends AbstractConsumerEjb<DataTransferComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(DataTransferEJB.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = DataTransferEJB.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public DataTransferEJB() {
	}

	/**
	 * Gets all the data transfers BPM from the service.
	 *
	 * @param idProduct
	 *            describes the Product ID.
	 * @param orderType
	 *            describes the order type of the Data Transfer product.
	 * @param state
	 *            describes the record state.
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list of all the data transfers.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getDataTransfers(final String idProduct, final EnumAction orderType, final String state, final String partitionFile)
			throws CacheException {
		final JOSMResponse resp = getPort().getDataTransfers(idProduct, orderType, state, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the export method from the data transfer service.
	 *
	 * @param idProduct
	 *            parameter that contains the ID of the product.
	 * @param orderType
	 *            parameter that contains the order type.
	 * @param partitionFile
	 *            the partition file
	 * @param partitionFileExt
	 *            the partition file ext
	 * @return JOSM response of the service.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse export(final String idProduct, final EnumAction orderType, final String partitionFile, final String partitionFileExt)
			throws CacheException {
		final JOSMResponse resp = getPort().export(idProduct, orderType, partitionFile, partitionFileExt);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Gets the data transfers BPM current JSON value and the back up JSON value
	 * from the service.
	 *
	 * @param idDataTransferBpm
	 *            describes
	 * @param partitionFile
	 *            the partition file
	 * @return the response.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getDataTransferById(final String idDataTransferBpm, final String partitionFile) throws CacheException {
		final JOSMResponse resp = getPort().getDataTransferById(idDataTransferBpm, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Checks data using the service.
	 *
	 * @param idDataTransferBpm
	 *            describes the id of the data transfer BPM
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse checkData(final String idDataTransferBpm, final String partitionFile) throws CacheException {
		final JOSMResponse resp = getPort().checkData(idDataTransferBpm, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Makes a roll back from development to production using the service.
	 *
	 * @param idDataTransferBpm
	 *            describes the id of the data transfer BPM
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse restoreBackUp(final String idDataTransferBpm, final String partitionFile) throws CacheException {
		final JOSMResponse resp = getPort().restoreBackUp(idDataTransferBpm, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Imports data transfer BPM using the service.
	 *
	 * @param idDataTransferBpm
	 *            the id of the data transfer BPM
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse importData(final String idDataTransferBpm, final String partitionFile) throws CacheException {
		final JOSMResponse resp = getPort().importData(idDataTransferBpm, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public DataTransferComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.DATA_TRANSFER_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = DataTransferImplService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final DataTransferImplService service = new DataTransferImplService(url);
		final DataTransferComponent port = service.getDataTransferServicePort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
