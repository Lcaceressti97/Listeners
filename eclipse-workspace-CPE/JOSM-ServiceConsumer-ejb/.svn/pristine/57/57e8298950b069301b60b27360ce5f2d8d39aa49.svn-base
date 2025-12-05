package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.josm.component.productparamcomponent.v1.EnumAction;

import hn.com.tigo.josm.component.interfaces.ProductParamComponent;
import hn.com.tigo.josm.component.interfaces.ProductParamService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Product Params.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:55:41
 *
 */
@Stateless(name = "ProductParamEjb", mappedName = "ejb/ProductParamEjb")
@LocalBean
public class ProductParamEjb extends AbstractConsumerEjb<ProductParamComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductParamEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductParamEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductParamEjb() {
	}

	/**
	 * Consumes the getProductParams method from the Product Parameter service.
	 *
	 * @param pageNumber
	 *            the page number to get
	 * @param pageSize
	 *            the page size
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductParams(final String pageNumber, final String pageSize, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductParams(pageNumber, pageSize, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getProductParamsByProduct method from the Product Param
	 * service.
	 *
	 * @param idProduct
	 *            the id of the product to search for
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductParamsByProduct(final String idProduct, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductParamByProduct(idProduct, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getProductParamsByProductAndParam method from the Product
	 * Param service.
	 *
	 * @param idProduct
	 *            the id of the product to search for.
	 * @param idParam
	 *            the id of the param to search for.
	 * @param partitionFile
	 *            the partition file
	 * @return the response with the list
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductParamByProductAndParam(final String idProduct, final String idParam, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductParamByProductAndParam(idProduct, idParam, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the createProductParam method from the Product Param service.
	 *
	 * @param idProduct
	 *            the id of the product
	 * @param orderType
	 *            the order type (enum)
	 * @param idParam
	 *            the id of the param
	 * @param value
	 *            the value of the param
	 * @param idAdditional
	 *            the isAdditional attribute
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse createProductParam(final String idProduct, final EnumAction orderType, final String idParam, final String value,
			final String idAdditional, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().createProductParam(idProduct, orderType, idParam, value, idAdditional, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the editProductParam method from the Product Param service.
	 *
	 * @param productParam
	 *            the id of the product param
	 * @param idProduct
	 *            the id of the product
	 * @param orderType
	 *            the order type (enum)
	 * @param idParam
	 *            the id of the param
	 * @param value
	 *            the value of the param
	 * @param idAdditional
	 *            the isAdditional attribute
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse editProductParam(final String productParam, final String idProduct, final EnumAction orderType, final String idParam,
			final String value, final String idAdditional, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().editProductParamById(productParam, idProduct, orderType, idParam, value, idAdditional, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the deleteProductParam method from the Product Param service.
	 *
	 * @param productParam
	 *            the id of the product param
	 * @param partitionFile
	 *            the partition file
	 * @return the response of the operation
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deleteProductParam(final String productParam, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteProductParam(productParam, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductParamComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PRODUCT_PARAM_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ProductParamService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductParamService service = new ProductParamService(url);
		final ProductParamComponent port = service.getProductParamImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
