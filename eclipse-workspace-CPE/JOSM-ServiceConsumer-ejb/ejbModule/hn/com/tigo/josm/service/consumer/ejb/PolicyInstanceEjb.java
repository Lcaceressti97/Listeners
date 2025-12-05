package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.PolicyInstanceComponent;
import hn.com.tigo.josm.component.interfaces.PolicyInstanceService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Policy Instances.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 15/04/2016 03:02:33 PM 2016
 */
@Stateless(name = "PolicyInstanceEjb", mappedName = "ejb/PolicyInstanceEjb")
@LocalBean
public class PolicyInstanceEjb extends AbstractConsumerEjb<PolicyInstanceComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(PolicyInstanceEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = PolicyInstanceEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public PolicyInstanceEjb() {
	}

	/**
	 * Gets all policy instance in a list.
	 *
	 * @param partitionFile
	 *            the partition file
	 * @return the policy instance list.
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getPolicyInstance(final String partitionFile) throws CacheException {

		final JOSMResponse responseService = getPort().getPolicyInstances(partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;

	}

	/**
	 * Delete policy instance.
	 *
	 * @param idPolicyInstance
	 *            the id policy instance
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deletePolicyInstance(final String idPolicyInstance, final String partitionFile) throws CacheException {

		final JOSMResponse responseService = getPort().deletePolicyInstance(idPolicyInstance, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;

	}

	/**
	 * Update policy instance.
	 *
	 * @param idPolicyInstance
	 *            defines the Policy Instance ID.
	 * @param namePolicyInstance
	 *            defines the Policy Instance name.
	 * @param idPolicy
	 *            the id policy.
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse updatePolicyInstance(final String idPolicyInstance, final String namePolicyInstance, final String idPolicy, final String partitionFile)
			throws CacheException {

		final JOSMResponse responseService = getPort().editPolicyInstance(idPolicyInstance, namePolicyInstance, idPolicy, partitionFile);
		GeneralResponse.responseMessage(responseService, CLASS_NAME);
		return responseService;

	}

	/**
	 * Insert policy instance.
	 *
	 * @param namePolicyInstance
	 *            defines the Policy Instance name.
	 * @param idPolicy
	 *            the id policy
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse insertPolicyInstance(final String namePolicyInstance, final String idPolicy, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().createPolicyInstance(namePolicyInstance, idPolicy, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public PolicyInstanceComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.POLICY_INSTANCE_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = PolicyInstanceService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final PolicyInstanceService service = new PolicyInstanceService(url);
		final PolicyInstanceComponent port = service.getPolicyInstanceImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
