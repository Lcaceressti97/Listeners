package hn.com.tigo.ne.rest;

import java.util.Hashtable;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.osgi.service.http.HttpService;
import org.osgi.service.http.NamespaceException;

import com.sun.jersey.spi.container.servlet.ServletContainer;

/**
 * As400AbstractRest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/05/2018 09:56:11 AM 2018
 */
public abstract class As400AbstractRest {

	/** The Constant LOGGER. */
	protected static final Log LOGGER = LogFactory.getFactory().getInstance(As400AbstractRest.class);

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
			initParams.put("javax.ws.rs.Application", As400RestApplication.class.getName());
			final Servlet jerseyServlet2 = new ServletContainer();
			httpService.registerServlet(rootContext, jerseyServlet2, initParams, null);
		} catch (ServletException | NamespaceException e) {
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
