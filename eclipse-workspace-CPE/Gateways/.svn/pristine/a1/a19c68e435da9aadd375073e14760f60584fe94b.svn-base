package hn.com.tigo.ne.rest;

import com.sun.jersey.spi.container.servlet.ServletContainer;

import java.util.Hashtable;

import javax.servlet.Servlet;
import javax.servlet.ServletException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.osgi.service.http.HttpService;
import org.osgi.service.http.NamespaceException;

public class SysLogController{
    public SysLogController() {
        super();
    }
    
    private static final Log LOGGER = LogFactory.getFactory().getInstance(SysLogController.class);
    private String rootContext;

    public void setRootContext(String ctx) {
        rootContext = ctx;
    }

    public void setHttpService(HttpService httpService) {
        Hashtable<String, String> initParams = new Hashtable<String, String>();
        initParams.put("javax.ws.rs.Application", RestSysLogApplication.class.getName());
        Servlet jerseyServlet = new ServletContainer();
        try {
            httpService.registerServlet(rootContext, jerseyServlet, initParams, null);
        } catch (NamespaceException | ServletException e) {
            LOGGER.error("NamespaceException | ServletException :: " +e.getMessage()+" - CAUSE : "+e.getCause(), e);
        }
    }
}
