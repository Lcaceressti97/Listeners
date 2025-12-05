package com.millicom.rm.web.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.millicom.rm.web.util.PagesRedirect;
import com.millicom.rm.web.util.SessionVariable;

/**
 * Validate if the session exists
 * 
 * @author gquinones
 *
 */
public class SecurityFilter implements Filter {
	
	
	/**
	 * 
	 */
	private final static String ACTION_LOGOUT = "logout";
	
	
	/* (non-Javadoc)
	 * @see javax.servlet.Filter#init(javax.servlet.FilterConfig)
	 */
	public void init(FilterConfig config) throws ServletException {
	}

	
	/* (non-Javadoc)
	 * @see javax.servlet.Filter#doFilter(javax.servlet.ServletRequest, javax.servlet.ServletResponse, javax.servlet.FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

		HttpServletResponse httpResponse = (HttpServletResponse) response;
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		
		String action = httpRequest.getParameter("action");
		
		if(action != null && ACTION_LOGOUT.equals(action)){
			chain.doFilter(request, response);
			
		}else{
			
			HttpSession session = httpRequest.getSession(false);			
			boolean sessionInvalidate = httpRequest.getRequestedSessionId() != null && !httpRequest.isRequestedSessionIdValid();
			
			if(session == null || sessionInvalidate){
				
				httpResponse.sendRedirect(httpRequest.getContextPath() + PagesRedirect.PAGE_HTML_INDEX);
				
			}else{			
				Boolean loginSucceeded = (Boolean)session.getAttribute(SessionVariable.LOGGED_IN);	
				
				if (loginSucceeded == null || !loginSucceeded){			
					httpResponse.sendRedirect(httpRequest.getContextPath() + PagesRedirect.PAGE_HTML_INDEX);
				}else{
					chain.doFilter(request, response);
				}
			}
		}
		
	}

	
	/* (non-Javadoc)
	 * @see javax.servlet.Filter#destroy()
	 */
	public void destroy() {
	}
}
