package hn.com.tigo.josm.broker.jmx.cacheManager;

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

import hn.com.tigo.josm.common.broker.compiler.task.ScriptTaskCache;
import hn.com.tigo.josm.common.interfaces.BrokerCacheRemote;
import hn.com.tigo.josm.common.interfaces.CacheManagerMXBean;
import hn.com.tigo.josm.common.interfaces.ParameterCacheRemote;
import hn.com.tigo.josm.common.interfaces.ProductCacheRemote;
import hn.com.tigo.josm.common.order.EnumOrderType;

/**
 * The class CacheManager contains the <Usage of this class> for Broker project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jul 5, 2017
 */
@Singleton
@Startup
public class CacheManager implements CacheManagerMXBean {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(CacheManager.class);

	/** Attribute that determine cache. */
	private static ScriptTaskCache cache = ScriptTaskCache.getInstance();

	/** The platform M bean server. */
	private MBeanServer _platformMBeanServer;

	/** The object name. */
	private ObjectName _objectName;

	/** The parameter cache. */
	@EJB
	private ParameterCacheRemote _parameterCache;

	/** The broker cache. */
	@EJB
	private BrokerCacheRemote _brokerCache;

	/** The product cache. */
	@EJB
	private ProductCacheRemote _productCache;

	/**
	 * Register in JMX.
	 */
	@PostConstruct
	public void registerInJMX() {
		try {
			this._objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=BrokerCacheManager");
			this._platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			this._platformMBeanServer.registerMBean(this, this._objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			LOGGER.error("Failed to register the debugger bean in the JMX", e);
		}
	}

	/**
	 * Unregister from JMX.
	 */
	@PreDestroy
	public void unregisterFromJMX() {
		try {
			this._platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetBpmVersionCache()
	 */
	@Override
	public void resetBpmVersionCache() {
		this._brokerCache.resetCache();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#getBpmnVersionCacheExpiration(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public Date getBpmnVersionCacheExpiration(Long productFamilyId, EnumOrderType orderType) {
		return this._brokerCache.getCacheExpiration(productFamilyId, orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetBpmCacheByProductFamilyAndOrder(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public void resetBpmCacheByProductFamilyAndOrder(Long productFamilyId, EnumOrderType orderType) {
		this._brokerCache.resetCacheByBpmn(productFamilyId, orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetParameterCache()
	 */
	@Override
	public void resetParameterCache() {
		this._parameterCache.resetCache();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetParameterCacheByProductAndOrder(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public void resetParameterCacheByProductAndOrder(Long productId, EnumOrderType orderType) {
		this._parameterCache.resetCacheByProductAndOrder(productId.longValue(), orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#getParameterCacheExpiration(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public Date getParameterCacheExpiration(Long productId, EnumOrderType orderType) {
		return this._parameterCache.getProducCacheExpiration(productId.longValue(), orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetProductCache()
	 */
	@Override
	public void resetProductCache() {
		this._productCache.resetCache();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetProductCacheById(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public void resetProductCacheById(Long productId, EnumOrderType orderType) {
		this._productCache.resetProductCacheById(productId.longValue(), orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#getProductCacheExpiration(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType)
	 */
	@Override
	public Date getProductCacheExpiration(Long productId, EnumOrderType orderType) {
		return this._productCache.getProductCacheExpiration(productId.longValue(), orderType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#changeStatusProduct(java.lang.Long, hn.com.tigo.josm.common.order.EnumOrderType, java.lang.Boolean)
	 */
	@Override
	public String changeStatusProduct(Long productId, EnumOrderType orderType, Boolean enable) {
		return this._productCache.changeStatusProduct(productId, orderType, enable);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.CacheManagerMXBean#resetScriptTaskConfig()
	 */
	@Override
	public void resetScriptTaskConfig() {
		cache.reset();
	}

}
