package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.ProductMessageComponent;
import hn.com.tigo.josm.component.interfaces.ProductMessageService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the operations of the
 * Product Messages.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:53:12
 *
 */
@Stateless(name = "ProductMessageEjb", mappedName = "ejb/ProductMessageEjb")
@LocalBean
public class ProductMessageEjb extends AbstractConsumerEjb<ProductMessageComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductMessageEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductMessageEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductMessageEjb() {
	}

	/**
	 * Consume the get method from ProductMessageService.
	 *
	 * @param pageNumber
	 *            the page number to get
	 * @param pageSize
	 *            the size of the page
	 * @param partitionFile
	 *            the partition file
	 * @return the response with all the messages
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getAll(final String pageNumber, final String pageSize, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductMessages(pageNumber, pageSize, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the getByProduct method from ProductMessageService.
	 *
	 * @param idProduct
	 *            the id of the product to get.
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list of all the product messages that match
	 *         the idProduct
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getByProduct(final String idProduct, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductMessagesByProduct(idProduct, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the createProductMessage method from the ProductMessage Service.
	 *
	 * @param idProduct
	 *            the id of the product
	 * @param idMessage
	 *            the id of the message
	 * @param startErrorCode
	 *            the start error code
	 * @param endErrorCode
	 *            the end error code
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse create(final String idProduct, final String idMessage, final String startErrorCode, final String endErrorCode,
			final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().createProductMessage(idProduct, idMessage, startErrorCode, endErrorCode, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the editProductMessage method from the ProductMessage Service.
	 *
	 * @param idProductMessage
	 *            the id of the product message
	 * @param idProduct
	 *            the id of the product
	 * @param idMessage
	 *            the id of the message
	 * @param startErrorCode
	 *            the start error code
	 * @param endErrorCode
	 *            the end error code
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse edit(final String idProductMessage, final String idProduct, final String idMessage, final String startErrorCode,
			final String endErrorCode, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().editProductMessage(idProductMessage, idProduct, idMessage, startErrorCode, endErrorCode, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the deleteProductMessage method from the ProductMessage Service.
	 *
	 * @param idProductMessage
	 *            the id of the product message
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse delete(final String idProductMessage, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteProductMessage(idProductMessage, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductMessageComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PRODUCT_MESSAGE_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ProductMessageService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductMessageService service = new ProductMessageService(url);
		final ProductMessageComponent port = service.getProductMessageImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
