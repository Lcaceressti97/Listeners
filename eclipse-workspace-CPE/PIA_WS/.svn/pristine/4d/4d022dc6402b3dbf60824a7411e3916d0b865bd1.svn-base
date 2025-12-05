package hn.com.tigo.pia.ws.conf;

import hn.com.tigo.pia.ws.util.AppConstants;
import hn.com.tigo.pia.ws.util.ContextProperties;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

/**
 * Application Lifecycle Listener implementation class EAFContextListener.
 * 
 * @see EAFContextEvent
 */
@WebListener
public class EAFContextListener implements ServletContextListener {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(EAFContextListener.class);

	private static final String PATH_SERVER="server.path";

	/** The scheduler. */
	private TokenDeleteScheduler scheduler;

	/**
	 * Default constructor.
	 */
	public EAFContextListener() {
		scheduler = new TokenDeleteScheduler();
	}

	/**
	 * Context destroyed.
	 * 
	 * @param arg0
	 *            the arg0
	 * @see ServletContextListener#contextDestroyed(ServletContextEvent)
	 */
	public void contextDestroyed(ServletContextEvent arg0) {
		scheduler.stopTokenDeletion();
	}

	/**
	 * Context initialized.
	 * 
	 * @param arg0
	 *            the arg0
	 * @see ServletContextListener#contextInitialized(ServletContextEvent)
	 */
	public void contextInitialized(ServletContextEvent arg0) {
		createServerPath(arg0.getServletContext().getRealPath("/"));
		loadPropertiesFile();
		loadLoggerProperties();
		scheduler.scheduleTokenDeletion();
	}

	/**
	 * Creates the server path.
	 * 
	 * @param contextPath
	 *            the context path
	 */
	private void createServerPath(String contextPath) {
		String separator = "/";
		if (System.getProperty("os.name").startsWith("Win")) {
			separator = "\\";
		}
		String serverPath = contextPath.substring(0,
				contextPath.lastIndexOf(separator));
		serverPath = serverPath.substring(0, serverPath.lastIndexOf(separator));
		serverPath = serverPath.substring(0, serverPath.lastIndexOf(separator));
		ContextProperties.putProperty(PATH_SERVER, serverPath);
	}

	/**
	 * Load properties file.
	 */
	private void loadPropertiesFile() {
		try {
			File catalinaBase = new File(System.getProperty("catalina.base"))
					.getAbsoluteFile();
			File propertyFile = new File(catalinaBase,
					AppConstants.PROPERTIES_FILE);
			FileReader in = new FileReader(propertyFile);
			Properties properties = new Properties();
			properties.load(in);
			Enumeration<Object> enu = properties.keys();
			while (enu.hasMoreElements()) {
				String key = (String) enu.nextElement();
				ContextProperties.putProperty(key, properties.getProperty(key));
			}
		} catch (FileNotFoundException e) {
			LOGGER.error("No se encontró el archivo de propiedades.", e);
		} catch (IOException e) {
			LOGGER.error("No fue posible cargar las propiedades desde el archivo.",e);
		}
	}

	/**
	 * Load logger properties.
	 */
	private void loadLoggerProperties() {
		System.setProperty(PATH_SERVER,ContextProperties.getProperty(PATH_SERVER));
		PropertyConfigurator.configure(ContextProperties.getProperty(PATH_SERVER) + AppConstants.LOG4J_PROPERTIES);
	}

}
