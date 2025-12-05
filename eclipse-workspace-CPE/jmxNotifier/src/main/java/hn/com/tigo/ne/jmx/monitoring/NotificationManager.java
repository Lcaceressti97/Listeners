package hn.com.tigo.ne.jmx.monitoring;

import java.lang.management.ManagementFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.JMException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.NotificationBroadcasterSupport;
import javax.management.ObjectName;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.RunnableBean;

import hn.com.tigo.ne.jmx.events.MXBeanType;
import hn.com.tigo.ne.jmx.events.NotificationEvent;
import hn.com.tigo.ne.jmx.events.NotificationEventType;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.interfaces.NotificationManagerLocal;
import hn.com.tigo.ne.jmx.interfaces.NotificationMonitoringMXBean;

/**
 * NotificationManager.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 02:36:53 PM 2018
 */
public class NotificationManager extends NotificationBroadcasterSupport
		implements NotificationManagerLocal, RunnableBean {

	/** Attribute that determine a Constant of ERROR_MSG. */
	private static final String ERROR_MSG = "Problem during registration of Monitoring into JMX:";

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(NotificationManager.class);

	/** Attribute that determine the Map that contains the metrics. */
	private Map<String, NotificationMonitoringMXBean> _metrics;

	/** Attribute that determine a lock for concurrency control. */
	private Map<String, Lock> _locks;

	/** Attribute that determine the MBean server. */
	private MBeanServer _platformMBeanServer;

	/** Attribute that determine suspended. */
	private boolean suspended = false;

	/**
	 * Instantiates a new notification manager.
	 */
	public NotificationManager() {
		this.registerInServer();
	}

	/**
	 * Receive event to monitoring with your result info.
	 *
	 * @param event
	 *            the event
	 */
	public void receiveEvent(final NotificationEvent event) {

		final NotificationEventType type = event.getType();
		final MXBeanType mxBeanType = event.getMxBeanType();
		final String key = createBase(event.getComponent(), event.getObjectName());
		final Lock lock = getLock(key);

		NotificationMonitoringMXBean bean;

		lock.lock();
		try {
			bean = _metrics.get(key);
			if (bean == null) {
				bean = registerInJMX(key, mxBeanType);
			}

		} finally {
			lock.unlock();
		}

		if (type.equals(NotificationEventType.PERFORMANCE) && event instanceof PerformanceEvent) {
			final PerformanceEvent performanceEvent = (PerformanceEvent) event;

			if (performanceEvent.isSucess()) {
				bean.incrementSuccessMessages();
			} else {
				bean.incrementFailedMessages();
			}

			bean.setLastTransactionTimeMillis(performanceEvent.getTransactionInMillis());

		}

	}

	/**
	 * Method responsible to gets the lock.
	 *
	 * @param key
	 *            the key
	 * @return the lock
	 */
	private Lock getLock(final String key) {
		Lock lock = _locks.get(key);

		if (lock == null) {
			lock = new ReentrantLock();
			_locks.put(key, lock);
		}

		return lock;
	}

	/**
	 * Register in jmx. This method register a bean in the jmx server and in
	 * metrics.
	 *
	 * @param beanName
	 *            the bean name
	 * @param mxBeanType
	 *            the mx bean type
	 * @return the JOSM monitoring mx bean
	 */
	private NotificationMonitoringMXBean registerInJMX(final String beanName, final MXBeanType mxBeanType) {

		NotificationMonitoringMXBean bean = null;

		try {
			final ObjectName objectName = new ObjectName(beanName);

			if (_platformMBeanServer.isRegistered(objectName)) {
				_platformMBeanServer.unregisterMBean(objectName);
			}

			if (mxBeanType.equals(MXBeanType.BASIC)) {
				bean = new NotificationMonitoring();
				_platformMBeanServer.registerMBean(bean, objectName);
			}

			_metrics.put(beanName, bean);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException | InstanceNotFoundException e) {
			LOGGER.error(ERROR_MSG, e);
			throw new IllegalStateException(ERROR_MSG + e.getMessage(), e);
		}

		return bean;
	}

	/**
	 * Unregister from jmx server.
	 */
	private void unregisterFromJMX() {

		try {
			final Set<String> keys = _metrics.keySet();

			for (String key : keys) {
				final ObjectName objectName = new ObjectName(key);
				_platformMBeanServer.unregisterMBean(objectName);
			}

		} catch (JMException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalStateException(ERROR_MSG + e.getMessage(), e);
		}
	}

	/**
	 * Update TPS in the monitoring beans. This is a scheduled method that executes
	 * itself every second.
	 */
	private void updateTPS() {
		final Collection<NotificationMonitoringMXBean> beans = _metrics.values();
		for (NotificationMonitoringMXBean bean : beans) {
			bean.calculateTPS();
		}
	}

	/**
	 * Register in jmx server and initializes the metrics.
	 */
	private void registerInServer() {
		_metrics = new HashMap<String, NotificationMonitoringMXBean>();
		_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
		_locks = new Hashtable<String, Lock>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal#getTPS(java.lang.
	 * String, java.lang.String)
	 */
	@Override
	public long getTPS(final String component, final String objectName) {
		final String key = createBase(component, objectName);
		final NotificationMonitoringMXBean bean = _metrics.get(key);

		if (bean == null) {
			return 0;
		}

		return bean.getTPS();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal#unregisterFromJMX(
	 * java.lang.String, java.lang.String)
	 */
	@Override
	public void unregisterFromJMX(final String component, final String objectName) {
		final String key = createBase(component, objectName);

		try {
			final ObjectName mbean = new ObjectName(key);
			_platformMBeanServer.unregisterMBean(mbean);
			_metrics.remove(key);
		} catch (JMException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalStateException(ERROR_MSG + e.getMessage(), e);
		}

	}

	/**
	 * Method responsible to create MBean base name for register into JMX platform.
	 *
	 * @param component
	 *            the component
	 * @param objectName
	 *            the object name
	 * @return the string
	 */
	private String createBase(final String component, final String objectName) {
		final StringBuilder mbeanKey = new StringBuilder();
		mbeanKey.append("hn.tigo.com.ne.");
		mbeanKey.append(component);
		mbeanKey.append(":type=");
		mbeanKey.append(objectName);

		return mbeanKey.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {

		try {
			while (!this.suspended) {
				this.updateTPS();
				Thread.sleep(1000L);
			}
		} catch (InterruptedException e) {
			LOGGER.error(e.getMessage(), e);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.SuspendableBean#suspend()
	 */
	public synchronized void suspend() {
		this.suspended = true;
		this.unregisterFromJMX();
	}

}
