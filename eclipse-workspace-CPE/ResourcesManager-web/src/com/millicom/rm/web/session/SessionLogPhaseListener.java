/*
 * Classname: SessionLogFaceListener.java
 * @version Mar 30, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.session;

import javax.faces.component.UIViewRoot;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;
import javax.servlet.http.HttpServletRequest;

import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.util.PropertiesLoader;

/**
 * The listener interface for receiving sessionLogFace events.
 * The class that is interested in processing a sessionLogFace
 * event implements this interface, and the object created
 * with that class is registered with a component using the
 * component's <code>addSessionLogFaceListener<code> method. When
 * the sessionLogFace event occurs, that object's appropriate
 * method is invoked.
 *
 * @see SessionLogFaceEvent
 */
public class SessionLogPhaseListener implements PhaseListener {
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
    /** The Constant LOGGER. */
    private static final RMTimeLogger LOGGER = RMLoggerFactory.getTimeLogger(SessionLogPhaseListener.class);
    
    private static final String START_LOG_TIME = "SessionLogPhaseListener";
    
    private String page;
    private PhaseId phase;
    
    private TimerLogLatch latch;

    /* (non-Javadoc)
     * @see javax.faces.event.PhaseListener#afterPhase(javax.faces.event.PhaseEvent)
     */
    public void afterPhase(PhaseEvent event) {
    	final UIViewRoot viewRoot = FacesContext.getCurrentInstance().getViewRoot();
    	
    	if(isInvokeOrRender())
    		this.page = getPage(viewRoot.getViewId());
    	
    	if(latch != null)
    		LOGGER.stopPhaseTimeLog(latch, page, phase);
    }
 
	/* (non-Javadoc)
	 * @see javax.faces.event.PhaseListener#beforePhase(javax.faces.event.PhaseEvent)
	 */
	public void beforePhase(PhaseEvent event) {
		this.latch = null;
		final HttpServletRequest request;
		
		this.phase = event.getPhaseId();
		
		if(!isInvokeOrRender()){
			request = (HttpServletRequest) event.getFacesContext()
					.getExternalContext().getRequest();
			this.page = getPage(request.getRequestURL().toString());
		}
		
		if(isPageSubscribed(page))
			latch = LOGGER.startTimeLog(START_LOG_TIME);
    }
 
    /* (non-Javadoc)
     * @see javax.faces.event.PhaseListener#getPhaseId()
     */
    public PhaseId getPhaseId() {
        return PhaseId.ANY_PHASE;
    }
    
    /**
     * Checks if is page subscribed in properties file
     *
     * @param page the page
     * @return true, if is page subscribed
     */
    private boolean isPageSubscribed(String page) {
    	page = PropertiesLoader.getInstance().getPropertyKey(page);
    	
		return page != null && !page.isEmpty();
	}
    
    /**
     * Normalizer for url page
     * 
     * @param page
     * @return page name
     */
    private String getPage(String page){
    	return page.substring(page.lastIndexOf('/') + 1);
    }
    
    /**
     * Validate if actual phase is INVOKE_APPLICATION or RENDER_RESPONSE
     * 
     * @return
     */
    private boolean isInvokeOrRender(){
    	if(this.phase.equals(PhaseId.INVOKE_APPLICATION)
    			|| this.phase.equals(PhaseId.RENDER_RESPONSE))
    		return true;
    	
    	return false;
    }
    
}
