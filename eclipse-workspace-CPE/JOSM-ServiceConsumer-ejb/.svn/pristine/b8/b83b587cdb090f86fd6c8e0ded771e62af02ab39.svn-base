package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.ProductComponent;
import hn.com.tigo.josm.component.interfaces.ProductService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the operations of the
 * Products.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:49:15
 *
 */
@Stateless(name = "ProductEjb", mappedName = "ejb/ProductEjb")
@LocalBean
public class ProductEjb extends AbstractConsumerEjb<ProductComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductEjb() {

	}

	/**
	 * Consumes the getProducts method from the Product service.
	 *
	 * @param pageNumber
	 *            the page Number to get
	 * @param pageSize
	 *            the size of the page.
	 * @param partitionFile
	 *            the partition file
	 * @return list of all the products.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProducts(final String pageNumber, final String pageSize, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().getProducts(pageNumber, pageSize, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getProductsByFamily method from the Product service.
	 *
	 * @param idProductFamily
	 *            the id of the product family to search.
	 * @param partitionFile
	 *            the partition file
	 * @return the list of all products by an specific family id.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductsByFamily(final String idProductFamily, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().getProductsByProductFamily(idProductFamily, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the method createProduct from the Product service.
	 *
	 * @param nameProduct
	 *            the name of the product
	 * @param descriptionProduct
	 *            the description of the product
	 * @param idProductFamily
	 *            the id of the product family for this product.
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse createProducts(final String nameProduct, final String descriptionProduct,
			final String idProductFamily, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().createProduct(nameProduct, descriptionProduct, idProductFamily,
				partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the method editProduct from the Product service.
	 *
	 * @param idProduct
	 *            the id of the product
	 * @param nameProduct
	 *            the name of the product
	 * @param descriptionProduct
	 *            the description of the product
	 * @param idProductFamily
	 *            the id of the product family for this product.
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse editProducts(final String idProduct, final String nameProduct, final String descriptionProduct,
			final String idProductFamily, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().editProduct(idProduct, nameProduct, descriptionProduct, idProductFamily,
				partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the method deleteProduct from the Product service.
	 *
	 * @param idProduct
	 *            the id of the product to delete
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deleteProduct(final String idProduct, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteProduct(idProduct, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Clone product.
	 *
	 * @param idProduct
	 *            the id product
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse cloneProduct(final String idProduct, final String productName, final String description,
			final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().cloneProduct(idProduct, productName, description, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve()
				.get(ServiceConsumerConstants.PRODUCT_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ProductService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductService service = new ProductService(url);
		final ProductComponent port = service.getProductImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT,
				ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT,
				ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
