package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.component.interfaces.PolicyComponent;
import hn.com.tigo.josm.component.interfaces.PolicyService;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.utils.GeneralResponse;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;

/**
 * EJB class that consumes the web service that manage the operations of the
 * Policies.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 13/04/2016 09:41:31 AM 2016
 */
@Stateless(name = "PolicyEjb", mappedName = "ejb/PolicyEjb")
@LocalBean
public class PolicyEjb extends AbstractConsumerEjb<PolicyComponent> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(PolicyEjb.class);

	/**
	 * Attribute that determine a constant of CLASS_NAME.
	 */
	private static final String CLASS_NAME = PolicyEjb.class.getCanonicalName();

	/**
	 * Default constructor.
	 */
	public PolicyEjb() {
	}

	/**
	 * Consumes the getPolicy method from the policy service.
	 *
	 * @param partitionFile
	 *            the partition file
	 * @return the policies list
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse getPolicy(final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().getPolicies(partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the deletePolicy method from the policy service.
	 *
	 * @param idPolicy
	 *            the id policy
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse deletePolicy(final String idPolicy, final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().deletePolicy(idPolicy, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/**
	 * Consumes the editPolicy method from the policy service.
	 *
	 * @param idPolicy
	 *            the id policy
	 * @param namePolicy
	 *            the name policy
	 * @param jndiPolicy
	 *            the jndi policy
	 * @param allOrNothingPolicy
	 *            the all or nothing policy
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse updatePolicy(final String idPolicy, final String namePolicy, final String jndiPolicy, final Boolean allOrNothingPolicy,
			final String partitionFile) throws CacheException {

		final JOSMResponse resp = getPort().editPolicy(idPolicy, namePolicy, jndiPolicy, allOrNothingPolicy, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;

	}

	/**
	 * Consumes the createPolicy method from the policy service.
	 *
	 * @param namePolicy
	 *            the name policy
	 * @param jndiPolicy
	 *            the jndi policy
	 * @param allOrNothingPolicy
	 *            the all or nothing policy
	 * @param partitionFile
	 *            the partition file
	 * @return the JOSM response
	 * @throws CacheException
	 *             the cache exception
	 */
	public JOSMResponse insertPolicy(final String namePolicy, final String jndiPolicy, final Boolean allOrNothingPolicy, final String partitionFile)
			throws CacheException {

		final JOSMResponse resp = getPort().createPolicy(namePolicy, jndiPolicy, allOrNothingPolicy, partitionFile);
		GeneralResponse.responseMessage(resp, CLASS_NAME);
		return resp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public PolicyComponent getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.POLICY_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = PolicyService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final PolicyService service = new PolicyService(url);
		final PolicyComponent port = service.getPolicyImplPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
