/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.ejb.jmx;

import java.lang.management.ManagementFactory;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.LocalBean;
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

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheManager;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.utils.JsonLoader;

/**
 *
 * Class responsible to register the reset cache method in the JMC.
 *
 * @author Gary Gonzales Zepeda
 * @version 1.0
 * @since 30/05/2016 16:16:40
 *
 */
@Singleton
@Startup
@LocalBean
public class JosmServiceConsumerManagerMXBean implements JosmServiceConsumerMXBean {

	/**
	 * This attribute will store an instance of log4j for MonitoringDebugger
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(JosmServiceConsumerManagerMXBean.class);

	/**
	 * Attribute that determine a Constant of MESSAGE_FAILED.
	 */
	private static final String MESSAGE_FAILED = "Failed to register the debugger bean in the JMX";

	/** Attribute that determine _cacheManager. */
	private static CacheManager cacheManager = FactoryCache.getInstance().getCacheManager();

	/** The json loader partitions. */
	private static JsonLoader jsonLoaderPartitions = FactoryCache.getInstance().getJsonLoaderPartitions();

	/** The json loader partitions. */
	private static JsonLoader jsonLoaderRisks = FactoryCache.getInstance().getJsonLoaderRisks();

	/**
	 * Attribute that determine platformMBeanServer.
	 */
	private MBeanServer _platformMBeanServer;

	/**
	 * Contains the objectName for jmx.
	 */
	private ObjectName _objectName;

	/**
	 * Instantiates a new debugger manager.
	 */
	public JosmServiceConsumerManagerMXBean() {
	}

	/**
	 * This post construct method initializes the platform Mbean server.
	 */
	@PostConstruct
	public void registerInJMX() {

		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=JosmServiceConsumerCache");
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (InstanceAlreadyExistsException e) {
			LOGGER.error(MESSAGE_FAILED, e);
			unregisterFromJMX();
			registerInJMX();
		} catch (MalformedObjectNameException | MBeanRegistrationException | NotCompliantMBeanException e) {
			LOGGER.error(MESSAGE_FAILED, e);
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.jmx.JosmServiceConsumerMXBean#
	 * resetCache()
	 */
	@Override
	public void resetCache() {
		cacheManager.reset();
		jsonLoaderPartitions.reset();
		jsonLoaderRisks.reset();
		FactoryCache.getInstance().setNewReset(true);
	}

}
