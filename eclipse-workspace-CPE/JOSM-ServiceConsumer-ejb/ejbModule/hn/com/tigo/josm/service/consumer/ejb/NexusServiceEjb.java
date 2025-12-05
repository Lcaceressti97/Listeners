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

import hn.com.tigo.cccportal.services.NexusServices;
import hn.com.tigo.cccportal.services.NexusServicesService;
import hn.com.tigo.cccportal.services.TabServiceResponse;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;


/**
 *
 * EJB class that consumes the services exposed by the Nexus Portal.
 *
 * @author Gary Gonzales Zepeda
 * @version 1.0
 * @since 30/05/2016 15:37:33
 *
 */
@Stateless(name = "NexusServiceEjb", mappedName = "ejb/NexusServiceEjb")
@LocalBean
public class NexusServiceEjb extends AbstractConsumerEjb<NexusServices>{

	
	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(NexusServiceEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = NexusServiceEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public NexusServiceEjb() {
	}

	/**
	 * Consumes the actionByTab service from nexus that gets all the
	 * authorizations for an user, a tabid and a transaction id.
	 *
	 * @param idTab            defines the TAB ID.
	 * @param user            defines the NExus user.
	 * @param trxid            defines the transaction ID.
	 * @return a list tab with actions and the URL.
	 * @throws CacheException the cache exception
	 */
	public TabServiceResponse actionsByTab(final String idTab, final String user, final String trxid) throws CacheException {

		final TabServiceResponse response = getPort().actionsByTab(idTab, user, trxid);
		GeneralResponse.responseTabService(response, CLASS_NAME);
		return response;
	}

	/**
	 * Consumes the service ValidateSession from Nexus that validates a session
	 * according to its id.
	 *
	 * @param idSession            defines the session ID.
	 * @return a message, status, code and type.
	 * @throws CacheException the cache exception
	 */
	public hn.com.tigo.cccportal.services.ValidateSessionResponse.Return validateSession(final String idSession) throws CacheException {

		final hn.com.tigo.cccportal.services.ValidateSessionResponse.Return response;
		response = getPort().validateSession(idSession);
		GeneralResponse.responseValidateSession(response, CLASS_NAME);
		return response;
	}

	/**
	 * Consumes the PersistLog service that is in charge of saving all the logs
	 * in the database of nexus.
	 *
	 * @param userKey            defines the user key.
	 * @param it            defines the it parameter.
	 * @param phone            defines the phone parameter.
	 * @param action            defines the action parameter.
	 * @param description            defines the description parameter.
	 * @param trxId            defines the transaction ID.
	 * @param detail            defines the detail parameter.
	 * @return a message, status, code and type.
	 * @throws CacheException the cache exception
	 */
	public hn.com.tigo.cccportal.services.PersistLogResponse.Return persistLog(final String userKey, final String it, final String phone, final String action,
			final String description, final String trxId, final String detail) throws CacheException {

		final hn.com.tigo.cccportal.services.PersistLogResponse.Return response;
		response = getPort().persistLog(userKey, it, phone, action, description, trxId, detail);
		GeneralResponse.responsePersistLog(response, CLASS_NAME);
		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public NexusServices getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.NEXUS_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = NexusServicesService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final NexusServicesService service = new NexusServicesService(url);
		final NexusServices port = service.getNexusServicesPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
