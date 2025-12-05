package com.millicom.rm.web.beans.async.jobgroup;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The listener interface for receiving jobServletContext events. The class that
 * is interested in processing a jobServletContext event implements this
 * interface, and the object created with that class is registered with a
 * component using the component's <code>addJobServletContextListener<code>
 * method. When the jobServletContext event occurs, that object's appropriate
 * method is invoked.
 *
 * @see JobServletContextEvent
 */
public class JobServletContextListener implements ServletContextListener {
	
	/**
	 * 
	 */
	private static RMLogger LOGGER = RMLoggerFactory.getLogger(JobServletContextListener.class);

	/* (non-Javadoc)
	 * @see javax.servlet.ServletContextListener#contextInitialized(javax.servlet.ServletContextEvent)
	 */
	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		LOGGER.debug("Start JobServletContextListener");
		
		try {
			LOGGER.debug("Start scheduleJobGroupAtAplicationStart");
			
			HandlerLookupEjb.getSchedulerJob().scheduleJobGroupAtAplicationStart();
		} finally {
			LOGGER.debug("End scheduleJobGroupAtAplicationStart");
		}
		
	}
	
	/* (non-Javadoc)
	 * @see javax.servlet.ServletContextListener#contextDestroyed(javax.servlet.ServletContextEvent)
	 */
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		LOGGER.debug("Destroy JobServletContextListener");
	}

}
