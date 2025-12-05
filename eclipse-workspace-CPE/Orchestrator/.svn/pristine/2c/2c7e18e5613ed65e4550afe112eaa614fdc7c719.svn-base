package hn.com.tigo.josm.orchestrator.business.interceptor;

import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.orchestrator.OrderBootstrapper;
import hn.com.tigo.josm.orchestrator.interfaces.OrchestratorInterceptorBinding;

import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import org.apache.log4j.Logger;

/**
 * OrchestratorInterceptor.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 5/03/2015 01:17:53 PM 2015
 */
@OrchestratorInterceptorBinding
@Interceptor
public class OrchestratorInterceptor {

	/** Attribute that determine the Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(OrchestratorInterceptor.class);
	

	/** Attribute that determine the _order response field. */
	private OrderResponse _orderResponse;
	
	
	/** Attribute that determine ifactory. */
	private final InterfaceFactory ifactory;
	
	/**
     * Default constructor. 
     */
    public OrchestratorInterceptor() {
    	 ifactory = new InterfaceFactory();
    }
	
	/**
	 * Method responsible to intercept the order execution and to store monitoring information.
	 *
	 * @param ctx the ctx
	 * @return the object
	 * @throws Exception the exception
	 */
	@AroundInvoke
	public Object executeOrder(final InvocationContext ctx) throws Exception{
		
    	final long timeInit = System.currentTimeMillis();
    	
    	
    	final PerformanceEvent event = new PerformanceEvent();
		event.setComponent("orchestrator");
		event.setObjectName(OrderBootstrapper.class.getSimpleName());

		final MonitoringManagerRemote monitoringManager = ifactory.getMonitoringManagerRemote();
		LOGGER.info("MonitoringManager ::: "+monitoringManager);
    	
		try{
    		_orderResponse = (OrderResponse) ctx.proceed();
    		event.setResult(true, System.currentTimeMillis() - timeInit);
    		monitoringManager.receiveEvent(event);
			LOGGER.info("Register monitoring event - Orchestrator");
    	}catch(OrchestratorException e){
    		event.setResult(false, System.currentTimeMillis() - timeInit);
    		monitoringManager.receiveEvent(event);
			LOGGER.info("Failed moniroting event: " + e.getMessage());
    		throw e;
    	}
		
    	return _orderResponse;
	}

}
