package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.josm.component.productbpmversioncomponent.v1.EnumAction;

import hn.com.tigo.josm.component.interfaces.ProductBPMVersionComponent;
import hn.com.tigo.josm.component.interfaces.ProductBpmVersionService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the operations of the
 * Product Bpm Version.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:47:36
 *
 */
@Stateless(name = "ProductBpmVersionEJB", mappedName = "ejb/ProductBpmVersionEJB")
@LocalBean
public class ProductBpmVersionEJB extends AbstractConsumerEjb<ProductBPMVersionComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ProductBpmVersionEJB.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ProductBpmVersionEJB.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ProductBpmVersionEJB() {
	}

	/**
	 * Consumes the method editProductBPMVersion from the Product Bpm Version
	 * Service.
	 *
	 * @param idProductBPMVersion
	 *            id of the productBpmVersion
	 * @param orderType
	 *            the order type
	 * @param bpmStatus
	 *            the status
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse editProductBpmVersion(final String idProductBPMVersion, final EnumAction orderType, final String bpmStatus, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().editProductBPMVersion(idProductBPMVersion, orderType, bpmStatus, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;

	}

	/**
	 * Consumes the method getProductBpmVersionsByProductFamilyOrderType from
	 * the Product Bpm Version service.
	 *
	 * @param orderType
	 *            the order type to search
	 * @param idProductFamily
	 *            the id of the product family to search
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getProductBpmVersion(final EnumAction orderType, final String idProductFamily, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getProductBpmVersionsByProductFamilyOrderType(orderType, idProductFamily, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ProductBPMVersionComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PRODUCT_BPM_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ProductBpmVersionService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ProductBpmVersionService service = new ProductBpmVersionService(url);
		final ProductBPMVersionComponent port = service.getProductBpmVersionImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
