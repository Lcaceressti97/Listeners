package hn.com.tigo.josm.rule.interceptor;

import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.rule.RuleEngineImp;

import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import org.apache.log4j.Logger;

/**
 * RuleEngineInterceptor is used to invoke monitoring manager transaction .
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see 
 * @since 29/07/2015 09:34:08 AM
 */
@RuleEngineInterceptorBinding
@Interceptor
public class RuleEngineInterceptor {
	

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleEngineInterceptor.class);
	
	/** Attribute that determine a Constant of MONITORING_MANAGER_LOCAL. */
	private static String MONITORING_MANAGER_LOCAL = 
				"java:global.RuleEngineAdapterEAR.MonitoringManager-1.0.0.MonitoringManager!hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal";

	/** Attribute that determine _monitoringManager. */
	private MonitoringManagerLocal _monitoringManager;
	

	/**
     * Default constructor. 
     */
    public RuleEngineInterceptor() {
    	 
    }
    

	/**
	 * Intercepts is method used as interceptor for subscriptions methods, it proceeds
	 * with this method execution and obtains the result value.
	 * 
	 * @param ctx
	 *            the invocation context.
	 * @return The MessageACKType result.
	 * @throws Exception
	 *             ResponseFaultMsg if subscription fails.
	 */
	@AroundInvoke
	public Object intercepts(final InvocationContext ctx) throws Exception {

		Object object = null;
		final long timeInit = System.currentTimeMillis();
		final PerformanceEvent event = new PerformanceEvent();
		event.setComponent("ruleengine");
		event.setObjectName(RuleEngineImp.class.getSimpleName());
		try {
			object = ctx.proceed();
			event.setResult(true, System.currentTimeMillis() - timeInit);
			sendEvent(event);
		} catch (RuleEngineFault exception) {
			LOGGER.error(exception.getMessage(), exception);
			event.setResult(false, System.currentTimeMillis() - timeInit);
			sendEvent(event);
			throw exception;
		}

		return object;
	}
	
	
	/**
	 * Send event is used to register  records on Monitoring manager.
	 *
	 * @param event the event
	 */
	private void sendEvent(final PerformanceEvent event){
		
		if(_monitoringManager == null){
			try {
				final ServiceLocator locator = ServiceLocator.getInstance();
				_monitoringManager = locator.getService(MONITORING_MANAGER_LOCAL);
			} catch (ServiceLocatorException e) {
				LOGGER.error("Error in lookup MonitoringManagerLocal: ", e);
			}
		}
		_monitoringManager.receiveEvent(event);
	}

	/**
	 * Sets the monitoring manager local.
	 * 
	 * @param monitoringManagerLocal
	 *            the new monitoring manager local
	 */
	public static void setMonitoringManagerLocal(String monitoringManagerLocal) {
		MONITORING_MANAGER_LOCAL = monitoringManagerLocal;
	}

}
