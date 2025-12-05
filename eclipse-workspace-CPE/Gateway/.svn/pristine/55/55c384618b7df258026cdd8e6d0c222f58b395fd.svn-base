/**
 * PluginLoader.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.business;

import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.PluginRequest;
import hn.com.tigo.josm.common.order.PluginResponse;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.gateway.cache.PolicyCache;
import hn.com.tigo.josm.jdbc.entities.PluginData;
import hn.com.tigo.josm.persistence.core.ServiceSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import org.apache.log4j.Logger;

/**
 * PluginLoader.
 * 
 * Class that allow to load the plugin order.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 23/01/2015 18:04:16
 */
@Stateless
@LocalBean
@TransactionAttribute(value = TransactionAttributeType.REQUIRES_NEW)
public class PluginLoader {

	/**
	 * This attribute will store an instance of log4j for GatewayInterceptor
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(PluginLoader.class);

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;
	
	/** Attribute that determine _policyCache. */
	@EJB
	private PolicyCache _policyCache;
	
	/**
	 * Load
	 * 
	 * Method that load the policies of a order.
	 *
	 * @param metaOrderRequest
	 *            the meta order request
	 * @return true, if successful
	 * @throws GatewayException
	 *             the gateway exception
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	public boolean load(final MetaOrderRequest metaOrderRequest) throws GatewayException,
			GatewayPolicyException {

		final ComplexOrderRequest complexProductOrderRequest = metaOrderRequest.getComplexOrderRequest();
		final List<OrderRequestDetail> simpleProductRequestList = complexProductOrderRequest
				.getOrderRequestDetail();

		int orderIndex = 0; 
		
		for (OrderRequestDetail orderRequestDetail : simpleProductRequestList) {

			LOGGER.info("Initialize the map of policy instance.");
			final MapPolicy mapPolicy = this.initListInstance(orderRequestDetail.getProductId(), orderRequestDetail.getOrderType());

			final PluginRequest pluginRequest = mappingMetaOrderRequest(metaOrderRequest, orderRequestDetail);

			LOGGER.info("Find Map Policy Instance");
			for (Entry<Long, Map<Long, GatewayPolicyRemote>> entry : mapPolicy.getMapPolicyInstance().entrySet()) {

				final Map<Long, GatewayPolicyRemote> mapGatewayPolicy = entry.getValue();
				
				final PluginResponse response = executePolicies(mapGatewayPolicy, pluginRequest, mapPolicy.getMapPluginData());

				LOGGER.info("Executing instance policies.");
				
				if (response != null) {
					LOGGER.info(response.getMessage());
					throw new GatewayException(orderIndex, response.getCode(), response.getMessage(),null);
				}
			}
			
			orderIndex ++;
		}

		LOGGER.info("Return value : TRUE");
		return Boolean.TRUE;
	}
	
	/**
	 * Inits the list of instances.
	 *
	 * @param productId
	 *            the product id
	 * @throws GatewayException
	 *             the gateway exception
	 */
	private MapPolicy initListInstance(final long productId, final EnumOrderType orderType) throws GatewayException {

		final MapPolicy mapPolicy = new MapPolicy();

		LOGGER.info("initListInstance method.");

		final CacheData<List<PluginData>> listPluginDataCache = _policyCache.getCachePolicies(productId, orderType);
		final List<PluginData> listPluginDatas = listPluginDataCache.getData();

		for (PluginData pluginData : listPluginDatas) {

			LOGGER.info("Loop Plugin list.");
			if (!mapPolicy.getMapPluginData().containsKey(pluginData.getInstanceId())) {
				mapPolicy.getMapPluginData().put(pluginData.getInstanceId(), pluginData);
			}

			final GatewayPolicyRemote gatewayPolicyRemote = this.getServiceGatewayPolicyRemote(pluginData.getJndi());

			if (mapPolicy.getMapPolicyInstance().containsKey(pluginData.getPolicyId())) {
				mapPolicy.getMapPolicyInstance().get(pluginData.getPolicyId())
						.put(pluginData.getInstanceId(), gatewayPolicyRemote);
			} else {
				final Map<Long, GatewayPolicyRemote> mapInstance = new HashMap<Long, GatewayPolicyRemote>();
				mapInstance.put(pluginData.getInstanceId(), gatewayPolicyRemote);
				mapPolicy.getMapPolicyInstance().put(pluginData.getPolicyId(), mapInstance);
				mapPolicy.getMapPolicyInstancePluginData().put(pluginData.getPolicyId(), pluginData);
			}

		}

		return mapPolicy;
	}

	/**
	 * Execute policies.
	 * 
	 * Method of running instances of a policy that has a product.
	 *
	 * @param mapGatewayPolicy
	 *            the map gateway policy
	 * @param pluginRequest
	 *            the plugin request
	 * @return PluginResponse null, if successful
	 * @throws GatewayPolicyException
	 *             the gateway policy exception
	 */
	private PluginResponse executePolicies(final Map<Long, GatewayPolicyRemote> mapGatewayPolicy,
			final PluginRequest pluginRequest, final Map<Long, PluginData> mapPluginData)
			throws GatewayPolicyException {

		PluginResponse pluginResponse = null;
		int allOrNothing = 0;

		LOGGER.info("Init Execute Policies.");
		for (Entry<Long, GatewayPolicyRemote> entry : mapGatewayPolicy.entrySet()) {

			final PluginData pluginData = mapPluginData.get(entry.getKey());
			allOrNothing = pluginData.getAllOrNothing();
			buildPluginRequest(pluginRequest, allOrNothing, pluginData);

			pluginResponse = entry.getValue().validate(pluginRequest);
			
			if (pluginResponse.isResult() && allOrNothing == 0) {
				return null;
			}

			if (!pluginResponse.isResult() && allOrNothing == 1) {
				return pluginResponse;
			}

		}

		if (pluginResponse.isResult() && allOrNothing == 1) {
			pluginResponse = null;
		}

		return pluginResponse;

	}

	/**
	 * Builds the plugin request.
	 *
	 * @param pluginRequest the plugin request
	 * @param allOrNothing the all or nothing
	 * @param pluginData the plugin data
	 */
	private void buildPluginRequest(final PluginRequest pluginRequest, int allOrNothing,
			final PluginData pluginData) {
		pluginRequest.setAllOrNorthing(String.valueOf(allOrNothing));
		pluginRequest.setPolicyId(pluginData.getPolicyId());
		pluginRequest.setPolicy(pluginData.getPolicyName());
		pluginRequest.setInstanceId(pluginData.getInstanceId());
		pluginRequest.setInstance(pluginData.getInstanceName());
	}

	/**
	 * Method to encapsulate a detail level metadata by product.
	 *
	 * @param metaOrderRequest
	 *            the meta order request
	 * @param orderRequestDetail
	 *            the order request detail
	 * @return the list
	 */
	private PluginRequest mappingMetaOrderRequest(final MetaOrderRequest metaOrderRequest,
			final OrderRequestDetail orderRequestDetail) {

		final ComplexOrderRequest complexProductOrderRequest = metaOrderRequest.getComplexOrderRequest();
		final PluginRequest pluginRequest = new PluginRequest();
		final SimpleOrderRequest simpleOrderRequest = new SimpleOrderRequest();

		// Load the SimpleOrderRequest object.
		simpleOrderRequest.setChannelId(complexProductOrderRequest.getChannelId());
		simpleOrderRequest.setComment(complexProductOrderRequest.getComment());
		simpleOrderRequest.setExternalTransacionId(complexProductOrderRequest.getExternalTransacionId());
		simpleOrderRequest.setProductId(orderRequestDetail.getProductId());
		simpleOrderRequest.setQuantity(orderRequestDetail.getQuantity());
		simpleOrderRequest.setSubscriberId(orderRequestDetail.getSubscriberId());
		simpleOrderRequest.setAdditionalParameters(orderRequestDetail.getAdditionalParameters());

		// Load the PluginRequest object.
		
		pluginRequest.setPolicyId(null);
		pluginRequest.setPolicy(null);
		pluginRequest.setInstanceId(null);
		pluginRequest.setInstance(null);
		pluginRequest.setOrderType(orderRequestDetail.getOrderType().toString());
		pluginRequest.setIpAddress(metaOrderRequest.getIpAddress());
		pluginRequest.setTransactionID(metaOrderRequest.getTransactionID());
		pluginRequest.setUserPrincipal(metaOrderRequest.getUserPrincipal());
		pluginRequest.setSimpleOrderRequest(simpleOrderRequest);

		return pluginRequest;

	}

	/**
	 * Gets the service gateway policy remote.
	 *
	 * @param jndi
	 *            the jndi of the policy
	 * @return the service gateway policy remote
	 * @throws GatewayException
	 *             the gateway exception
	 */
	public GatewayPolicyRemote getServiceGatewayPolicyRemote(final String jndi) throws GatewayException {

		GatewayPolicyRemote gatewayPolicy = null;

		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			gatewayPolicy = serviceLocator.getService(jndi);

		} catch (ServiceLocatorException e) {
			LOGGER.error("Failed to get the services gateway policy remote", e);
			throw new GatewayException(EnumValidateResponse.REMOTE_SERVICE_ERROR.getCode(),
					EnumValidateResponse.REMOTE_SERVICE_ERROR.getMessage());

		}

		return gatewayPolicy;

	}

}
