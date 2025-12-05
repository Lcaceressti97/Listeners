package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.josm.component.productpolicyinstancecomponent.v1.EnumAction;

import hn.com.tigo.josm.component.interfaces.ProductPolicyInstanceComponent;
import hn.com.tigo.josm.component.interfaces.ProductPolicyInstanceService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Product Policy Instances.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 27/04/2016 01:53:29 PM 2016
 */
@Stateless(name = "ProductPolicyInstanceEjb", mappedName = "ejb/ProductPolicyInstanceEjb")
@LocalBean
public class ProductPolicyInstanceEjb extends AbstractConsumerEjb<ProductPolicyInstanceComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductPolicyInstanceEjb.class);

	/**
	 * The constant 0.
	 */
	private static final String ZERO = "0";

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductPolicyInstanceEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductPolicyInstanceEjb() {
	}

	/**
	 * Gets the product policy instances.
	 *
	 * @param partitionFile
	 *            the partition file
	 * @return the list of all the product policy instances.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductPolicyAll(final String partitionFile) throws CacheException {

		final JOSMResponse responseService = getPort().getPagedProductPolicyInstance(ZERO, ZERO, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;

	}

	/**
	 * Gets the product policy instances that match a product id.
	 *
	 * @param idProduct
	 *            the id product to search for.
	 * @param partitionFile
	 *            the partition file
	 * @return the list of product policy instances.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductPolicy(final String idProduct, final String partitionFile) throws CacheException {
		JOSMResponse responseService = getPort().getProductPolicyInstancesByProduct(idProduct, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;
	}

	/**
	 * Delete policy instance.
	 *
	 * @param idProductPolicyInstance
	 *            the id product policy instance
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deleteProductPolicy(final String idProductPolicyInstance, final String partitionFile) throws CacheException {

		final JOSMResponse responseService = getPort().deleteProductPolicyInstance(idProductPolicyInstance, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;
	}

	/**
	 * Update policy instance.
	 *
	 * @param idProductPolicyInstance
	 *            the id product policy instance
	 * @param idProduct
	 *            the id product
	 * @param idPolicyInstance
	 *            the id policy instance
	 * @param startDateTime
	 *            the start date time
	 * @param endDateTime
	 *            the end date time
	 * @param priority
	 *            the priority
	 * @param orderType
	 *            the order type
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse updateProductPolicy(final String idProductPolicyInstance, final String idProduct, final String idPolicyInstance,
			final String startDateTime, final String endDateTime, final String priority, final EnumAction orderType, final String partitionFile)
			throws CacheException {

		final JOSMResponse responseService = getPort().editProductPolicyInstance(idProductPolicyInstance, idProduct, idPolicyInstance, startDateTime,
				endDateTime, priority, orderType, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;

	}

	/**
	 * Insert policy instance.
	 *
	 * @param idProduct
	 *            the id product
	 * @param idPolicyInstance
	 *            the id policy instance
	 * @param startDateTime
	 *            the start date time
	 * @param endDateTime
	 *            the end date time
	 * @param priority
	 *            the priority
	 * @param orderType
	 *            the order type
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse insertProductPolicy(final String idProduct, final String idPolicyInstance, final String startDateTime, final String endDateTime,
			final String priority, final EnumAction orderType, final String partitionFile) throws CacheException {

		final JOSMResponse responseService;
		responseService = getPort().createProductPolicyInstance(idProduct, idPolicyInstance, startDateTime, endDateTime, priority, orderType, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductPolicyInstanceComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PRODUCT_POLICY_INSTANCE_WSDL)
				.toString();

		URL url = null;
		try {
			final URL baseUrl = ProductPolicyInstanceService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductPolicyInstanceService service = new ProductPolicyInstanceService(url);
		final ProductPolicyInstanceComponent port = service.getProductPolicyInstanceImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
