/**
 * MonitoringManager.java
 * DataServices
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.monitor.jmx;

import static javax.ejb.ConcurrencyManagementType.BEAN;
import hn.com.tigo.josm.common.dto.JOSMEvent;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal;
import hn.com.tigo.josm.common.jmx.DriverMonitoring;
import hn.com.tigo.josm.common.jmx.DriverMonitoringMXBean;
import hn.com.tigo.josm.common.jmx.JOSMMonitoring;
import hn.com.tigo.josm.common.jmx.JOSMMonitoringMXBean;
import hn.com.tigo.josm.common.jmx.event.ConnectionRefusedEvent;
import hn.com.tigo.josm.common.jmx.event.ConnectionRefusedEventType;
import hn.com.tigo.josm.common.jmx.event.CreateDriverEvent;
import hn.com.tigo.josm.common.jmx.event.EndpointEvent;
import hn.com.tigo.josm.common.jmx.event.MXBeanType;
import hn.com.tigo.josm.common.jmx.event.MonitoringEventType;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.jmx.event.UseDriverEvent;
import hn.com.tigo.josm.monitor.listener.NotificationListenerImpl;

import java.lang.management.ManagementFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import javax.annotation.PostConstruct;
import javax.ejb.Asynchronous;
import javax.ejb.ConcurrencyManagement;
import javax.ejb.Schedule;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.JMException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.NotificationBroadcasterSupport;
import javax.management.ObjectName;

import org.apache.log4j.Logger;

/**
 * Session Bean implementation class MonitoringManager.
 * This class manages the monitoring beans of JOSM.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 24/02/2015 02:56:52 PM 2015
 */
@Singleton
@Startup
@ConcurrencyManagement(BEAN)
public class MonitoringManager extends NotificationBroadcasterSupport implements MonitoringManagerLocal {
	
	/** Attribute that determine a Constant of ERROR_MSG. */
	private static final String ERROR_MSG = "Problem during registration of Monitoring into JMX:";

	/** Attribute that determine LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MonitoringManager.class);
	
	/** Attribute that determine the Map that contains the metrics. */
	private Map<String, JOSMMonitoringMXBean> _metrics;

	/** Attribute that determine a lock for concurrency control. */
	private Map<String, Lock> _locks;
	
	/** Attribute that determine the MBean server. */
	private MBeanServer _platformMBeanServer;
	
	/**
	 * Construct method that instantiates a new monitoring manager.
	 */
	public MonitoringManager(){
		
	}
	
	/**
	 * Receive event to monitoring with your result info.
	 *
	 * @param event the event
	 */
	@Asynchronous
	public void receiveEvent(final JOSMEvent event) {

		final MonitoringEventType type = event.getType();
		final MXBeanType mxBeanType = event.getMXBeanType();
		final String key = createBase(event.getComponent(), event.getObjectName());
		final Lock lock = getLock(key);

		JOSMMonitoringMXBean bean;

		lock.lock();
		try {
			bean = _metrics.get(key);
			if (bean == null) {
				bean = registerInJMX(key, mxBeanType);
			}

		} finally {
			lock.unlock();
		}
		
		if (type.equals(MonitoringEventType.PERFORMANCE)) {
			final PerformanceEvent performanceEvent = (PerformanceEvent) event;

			if (performanceEvent.isSucess()) {
				bean.incrementSuccessMessages();
			} else {
				bean.incrementFailedMessages();
			}

			bean.setLastTransactionTimeMillis(performanceEvent.getTransactionInMillis());
		} else {
			final DriverMonitoringMXBean driverBean = (DriverMonitoringMXBean)bean;
			
			if (type.equals(MonitoringEventType.CREATE_DRIVER)) {
				final CreateDriverEvent driverEvent = (CreateDriverEvent) event;
				driverBean.setTotalDrivers(driverEvent.getTotalDriver());
			}else if (type.equals(MonitoringEventType.ENDPOINT)) {
				final EndpointEvent driverEvent = (EndpointEvent) event;
				driverBean.setLastEndpointTimeMillis(driverEvent.get_lastEndpointTransactionInMillis());
			}else if (type.equals(MonitoringEventType.USE_DRIVER)) {
				final UseDriverEvent driverEvent = (UseDriverEvent) event;
				driverBean.setIdleDrivers(driverEvent.getIdlesDrivers());
			}else if(type.equals(MonitoringEventType.CONNECTION_REFUSED_DRIVER)){
				final ConnectionRefusedEvent driverEvent = (ConnectionRefusedEvent)event;
				
				if(driverEvent.getErrorType().equals(ConnectionRefusedEventType.DRIVER)){
					driverBean.incrementInsuficientDrivers();
				}else{
					driverBean.incrementConnectionRefused();
				}
				
			}
		}

	}
    
    /**
     * Method responsible to gets the lock.
     *
     * @param key the key
     * @return the lock
     */
    private Lock getLock(final String key){
    	Lock lock = _locks.get(key);
    	
    	if(lock == null){
    		lock = new ReentrantLock();
    		_locks.put(key, lock);
    	}
    	
    	return lock;
    }
    
    /**
     * Register in jmx. 
     * This method register a bean in the jmx server and in metrics.
     *
     * @param beanName the bean name
     * @param mxBeanType the mx bean type
     * @return the JOSM monitoring mx bean
     */
	private JOSMMonitoringMXBean registerInJMX(final String beanName, final MXBeanType mxBeanType) {
		
		JOSMMonitoringMXBean bean = null;
		
		try {
			final ObjectName objectName = new ObjectName(beanName);
			final NotificationListenerImpl cpeListener = new NotificationListenerImpl();
			
			if(_platformMBeanServer.isRegistered(objectName)){
				_platformMBeanServer.unregisterMBean(objectName);
			}
			
			if (mxBeanType.equals(MXBeanType.BASIC)) {
				bean = new JOSMMonitoring();
				_platformMBeanServer.registerMBean(bean, objectName);
			} else {
				bean = new DriverMonitoring();
				_platformMBeanServer.registerMBean((DriverMonitoringMXBean) bean, objectName);
			}

			_platformMBeanServer.addNotificationListener(objectName, cpeListener, null, null);
			_metrics.put(beanName, bean);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException
				| MBeanRegistrationException | NotCompliantMBeanException | InstanceNotFoundException e) {
			LOGGER.error(ERROR_MSG, e);
			throw new IllegalStateException(ERROR_MSG + e.getMessage(), e);
		}
		
		return bean;
	}

    /**
     * Register in jmx server and initializes the metrics. 
     */
    @PostConstruct
    public void registerInServer(){
    	_metrics = new HashMap<String, JOSMMonitoringMXBean>();
    	_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
    	_locks = new Hashtable<String, Lock>();
    }
    
    /**
     * Unregister from jmx server.
     */
    public void unregisterFromJMX() {
		
    	try {
			final Set<String> keys = _metrics.keySet();
			
			for(String key: keys){
				final ObjectName objectName = new ObjectName(key);
				_platformMBeanServer.unregisterMBean(objectName);
			}	
			
		} catch (JMException e) {
			throw new IllegalStateException(ERROR_MSG + e.getMessage(), e);
		}
	}
    
    /**
     * Update TPS in the monitoring beans. 
     * This is a scheduled method that executes itself every second. 
     */
    @Schedule(second="*", minute="*", hour="*")
    public void updateTPS(){
    	final Collection<JOSMMonitoringMXBean> beans = _metrics.values();
    	
    	for(JOSMMonitoringMXBean bean : beans){
    		bean.calculateTPS();
    	}
    }

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal#getTPS(java.lang.String, java.lang.String)
	 */
	@Override
	public long getTPS(final String component, final String objectName) {
		final String key = createBase(component, objectName);
		final JOSMMonitoringMXBean bean = _metrics.get(key);
		
		if(bean == null){
			return 0;
		}
		
		return bean.getTPS();
	}



	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal#unregisterFromJMX(java.lang.String, java.lang.String)
	 */
	@Asynchronous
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
	 * @param component the component
	 * @param objectName the object name
	 * @return the string
	 */
	private String createBase(final String component, final String objectName){
		final StringBuilder mbeanKey = new StringBuilder();
		mbeanKey.append("hn.tigo.com.josm.");
		mbeanKey.append(component);
		mbeanKey.append(":type=");
		mbeanKey.append(objectName);
		
		return mbeanKey.toString();
	}
	
}
