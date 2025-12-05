/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.josm.component.bpmversion.v1.EnumAction;

import hn.com.tigo.josm.component.interfaces.BpmVersionComponent;
import hn.com.tigo.josm.component.interfaces.BpmVersionImplService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 *
 * EJB class that consumes the web service that manage the get operations of the
 * BPMN.
 *
 * @author Gary Gonzales Zepeda
 * @version 1.0
 * @since 30/05/2016 15:59:31
 *
 */
@Stateless(name = "BpmEjb", mappedName = "ejb/BpmEjb")
@LocalBean
public class BpmEjb extends AbstractConsumerEjb<BpmVersionComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(BpmEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = BpmEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public BpmEjb() {
	}

	/**
	 * Edits the bpm version compilation.
	 *
	 * @param idProductFamily
	 *            the id product family
	 * @param orderType
	 *            the order type
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse editBpmVersionCompilation(final String idProductFamily, final String orderType, final String partitionFile) throws CacheException {
		final JOSMResponse resp = getPort().editBpmVersionCompilation(idProductFamily, this.getOrderTypeBPMN(orderType), partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getBpmVersionXML from the bpm service.
	 *
	 * @param idBpmVersion
	 *            is the ID of the BPMN.
	 * @param partitionFile
	 *            the partition file
	 * @return BPM version with the XML format
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getBpmVersionXML(final String idBpmVersion, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getBpmVersionXML(idBpmVersion, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getBpmVersion method from the service.
	 *
	 * @param idProductFamily
	 *            is the ID of the Product Family.
	 * @param orderType
	 *            is the order type of the Product Family.
	 * @param partitionFile
	 *            the partition file
	 * @return all BPM version data that match the product family id and the
	 *         order type.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getBpmVersions(final String idProductFamily, final EnumAction orderType, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getBpmVersions(idProductFamily, orderType, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getCurrentBpmVersions method from the service.
	 *
	 * @param pageNumber
	 *            is the number of the page.
	 * @param pageSize
	 *            is the size of the page.
	 * @param partitionFile
	 *            the partition file
	 * @return the the list of all the last versions of the bpmns.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getCurrentBpmVersions(final String pageNumber, final String pageSize, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getCurrentBpmVersions(pageNumber, pageSize, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public BpmVersionComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.BPM_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = BpmVersionImplService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final BpmVersionImplService service = new BpmVersionImplService(url);
		final BpmVersionComponent port = service.getBpmVersionServicePort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

	/**
	 * Gets the order type BPMN.
	 *
	 * @param orderType
	 *            the order type
	 * @return the order type BPMN
	 */
	private EnumAction getOrderTypeBPMN(final String orderType) {
		EnumAction response = null;
		switch (orderType) {
		case "ACTIVATE":
			response = EnumAction.ACTIVATE;
			break;
		case "DEACTIVATE":
			response = EnumAction.DEACTIVATE;
			break;
		case "LOAN":
			response = EnumAction.LOAN;
			break;
		case "PURCHASE":
			response = EnumAction.PURCHASE;
			break;
		case "SELL":
			response = EnumAction.SELL;
			break;
		case "TRANSFER":
			response = EnumAction.TRANSFER;
			break;
		default:
			break;
		}

		return response;
	}

}
