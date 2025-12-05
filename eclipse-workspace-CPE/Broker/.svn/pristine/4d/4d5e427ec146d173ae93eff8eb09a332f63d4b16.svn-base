/**
 * BrokerInterceptor.java
 * Broker
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.broker.interceptor;

import hn.com.tigo.josm.broker.business.Broker;
import hn.com.tigo.josm.common.exceptions.BrokerException;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;

import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import org.apache.log4j.Logger;

/**
 * Broker Interceptor. This class works a EJB interceptor, it intercepts
 * Broker's executeOrder method and is used for metric and log purposes on
 * Broker class.
 * 
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @since 27/10/2014 05:34:19 PM 2014
 */
@BrokerInterceptorBinding
@Interceptor
public class BrokerInterceptor {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger
			.getLogger(BrokerInterceptor.class);
	
	
	/** Attribute that determine ifactory. */
	private  InterfaceFactory _ifactory;
	

	/**
     * Default constructor. 
     */
    public BrokerInterceptor() {
    	 _ifactory = new InterfaceFactory();
    }
    

	/**
	 * Execute order. Interceptor for executeOrder Broker's method. It proceeds
	 * with this method execution and obtains the result value.
	 * 
	 * @param ctx
	 *            the invocation context.
	 * @return The Broker's executeOrder result.
	 * @throws Exception
	 *             brokerException if executeOrder fails.
	 */
	@AroundInvoke
	public Object executeOrder(final InvocationContext ctx) throws Exception {

		Object object = null;
		final long timeInit = System.currentTimeMillis();
		final PerformanceEvent event = new PerformanceEvent();
		event.setComponent("broker");
		event.setObjectName(Broker.class.getSimpleName());
		final MonitoringManagerRemote monitoringManager = _ifactory.getMonitoringManagerRemote();
		LOGGER.info("MonitoringManager ::: "+monitoringManager);
		
		try {
			object = ctx.proceed();
			event.setResult(true, System.currentTimeMillis() - timeInit);
			monitoringManager.receiveEvent(event);
		} catch (BrokerException brokerException) {
			event.setResult(false, System.currentTimeMillis() - timeInit);
			monitoringManager.receiveEvent(event);
			throw brokerException;
		}

		return object;
	}

}
