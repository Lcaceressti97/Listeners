package hn.com.tigo.josm.gateway.services.cacheManager;

import hn.com.tigo.josm.common.interfaces.GatewayCacheManagerMXBean;
import hn.com.tigo.josm.common.interfaces.MessageCacheRemote;
import hn.com.tigo.josm.common.interfaces.PolicyCacheRemote;
import hn.com.tigo.josm.common.order.EnumOrderType;

import java.lang.management.ManagementFactory;
import java.util.Date;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;

import org.apache.log4j.Logger;

/**
 * CacheManager.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 4/06/2015 06:13:44 PM 2015
 */
@Singleton
@Startup
public class GatewayCacheManager implements GatewayCacheManagerMXBean{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GatewayCacheManager.class);
	
	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;
	
	/** Contains the objectName for jmx. */
	private ObjectName _objectName;
	
	/** The _message cache. */
	@EJB
	private MessageCacheRemote _messageCache;
	
	/** The _policy cache. */
	@EJB
	private PolicyCacheRemote _policyCache;
	

	/**
	 * Instantiates a new cache manager.
	 */
	public GatewayCacheManager(){
	}
	
	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	@PostConstruct
	public void registerInJMX() {
		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=GatewayCacheManager");
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			LOGGER.error("Failed to register the debugger bean in the JMX", e);
		}

	}

	/**
	 * Unregister of MBean Server when monitoring ends.
	 */
	@PreDestroy
	public void unregisterFromJMX() {
		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}

	}

	@Override
	public void resetMessageCache() {
		_messageCache.resetCache();
	}

	@Override
	public void resetPolicyCache() {
		_policyCache.resetCache();
	}

	@Override
	public void resetMessageCacheByProductAndError(final Long productId, final Integer errorCode) {
		_messageCache.resetCacheByProductAndError(productId, errorCode);
	}

	@Override
	public void resetPolicyCacheByProductAndOrder(final Long productId, final EnumOrderType orderType) {
		_policyCache.resetCacheByProductAndOrder(productId, orderType);
	}

	@Override
	public Date getMessageCacheExpiration(final Long productId, final Integer errorCode) {
		return _messageCache.getMessageCacheExpiration(productId, errorCode);
	}

	@Override
	public Date getPolicyCacheExpiration(final Long productId, final EnumOrderType orderType) {
		return _policyCache.getPolicyCacheExpiration(productId, orderType);
	}
	
	
}
