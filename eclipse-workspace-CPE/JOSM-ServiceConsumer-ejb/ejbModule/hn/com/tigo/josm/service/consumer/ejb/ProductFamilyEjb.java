package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.ProductFamilyComponent;
import hn.com.tigo.josm.component.interfaces.ProductFamilyService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Product Families.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 22/04/2016 09:45:47 AM 2016
 */
@Stateless(name = "ProductFamilyEjb", mappedName = "ejb/ProductFamilyEjb")
@LocalBean
public class ProductFamilyEjb extends AbstractConsumerEjb<ProductFamilyComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductFamilyEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductMessageEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductFamilyEjb() {

	}

	/**
	 * Consumes the method getProductFamily from the Product Family service.
	 *
	 * @param pageNumber
	 *            the page Number to get.
	 * @param pageSize
	 *            the size of the page.
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list of all product families.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductFamilies(final String pageNumber, final String pageSize, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductFamily(pageSize, pageNumber, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Delete product familiy.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deleteProductFamiliy(final String productFamilyId, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteProductFamily(productFamilyId, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Update product familiy.
	 *
	 * @param productFamilyId
	 *            the product family id
	 * @param productFamilyName
	 *            the product family name
	 * @param productFamilyDescription
	 *            the product family description
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse updateProductFamiliy(final String productFamilyId, final String productFamilyName, final String productFamilyDescription,
			final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().editProductFamily(productFamilyId, productFamilyName, productFamilyDescription, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Insert product family.
	 *
	 * @param productFamilyName
	 *            the product family name
	 * @param productFamilyDescription
	 *            the product family description
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse insertProductFamiliy(final String productFamilyName, final String productFamilyDescription, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().createProductFamily(productFamilyName, productFamilyDescription, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductFamilyComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PRODUCT_FAMILY_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ProductFamilyService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductFamilyService service = new ProductFamilyService(url);
		final ProductFamilyComponent port = service.getProductFamilyImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
