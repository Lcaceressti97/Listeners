package hn.com.tigo.ne.rest;

import java.util.Hashtable;

import javax.servlet.Servlet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.osgi.service.http.HttpService;

import com.sun.jersey.spi.container.servlet.ServletContainer;


public abstract class ScratchCards_SRAbstractRest {

	/** The Constant LOGGER. */
	protected static final Log LOGGER = LogFactory.getFactory().getInstance(ScratchCards_SRAbstractRest.class);

	/** Attribute that determine rootContext. */
	private String rootContext;

	/**
	 * Sets the http service.
	 *
	 * @param httpService
	 *            the new http service
	 */
	public void setHttpService(HttpService httpService) {

		try {
			final Hashtable<String, String> initParams = new Hashtable<String, String>();
			initParams.put("javax.ws.rs.Application", ScratchCards_SRRestApplication.class.getName());
			final Servlet jerseyServlet2 = new ServletContainer();
			httpService.registerServlet(rootContext, jerseyServlet2, initParams, null);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}

	}

	/**
	 * Sets the root context.
	 *
	 * @param ctx
	 *            the new root context
	 */
	public void setRootContext(String ctx) {
		rootContext = ctx;
	}

}
