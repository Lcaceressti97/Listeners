package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.ParamComponent;
import hn.com.tigo.josm.component.interfaces.ParamService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Params. ParamEjb.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 30/05/2016 15:42:26
 *
 */
@Stateless(name = "ParamEjb", mappedName = "ejb/ParamEjb")
@LocalBean
public class ParamEjb extends AbstractConsumerEjb<ParamComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(ParamEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = ParamEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public ParamEjb() {
	}

	/**
	 * Consume the createParam method from the Param Service.
	 *
	 * @param nameParam
	 *            the name of the param
	 * @param valueParam
	 *            the value of the param
	 * @param dataSource
	 *            the datasource of the param
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 */
	public JOSMResponse createParam(final String nameParam, final String valueParam, final String dataSource, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().createParam(nameParam, valueParam, dataSource, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the deleteParam method from the param service.
	 *
	 * @param idParam
	 *            defines the PARAM ID.
	 * @param partitionFile
	 *            the partition file
	 * @return response code.
	 * @throws CacheException
	 */
	public JOSMResponse deleteParam(final String idParam, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deleteParam(idParam, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consume the editParam method from the Param Service.
	 *
	 * @param idParam
	 *            the id of the param
	 * @param nameParam
	 *            the name of the param
	 * @param valueParam
	 *            the value of the param
	 * @param dataSource
	 *            the datasource of the param
	 * @param partitionFile
	 *            the partition file
	 * @return the response
	 * @throws CacheException
	 */
	public JOSMResponse editParam(final String idParam, final String nameParam, final String valueParam, final String dataSource, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().editParam(idParam, nameParam, valueParam, dataSource, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the getParam method from the Param service.
	 *
	 * @param pageNumber
	 *            defines the page number.
	 * @param pageSize
	 *            defines the page size.
	 * @param partitionFile
	 *            the partition file
	 * @return the param list.
	 * @throws CacheException
	 */
	public JOSMResponse getPaginatedParams(final String pageNumber, final String pageSize, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getParams(pageNumber, pageSize, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public ParamComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.PARAM_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = ParamService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final ParamService service = new ParamService(url);
		final ParamComponent port = service.getParamImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
