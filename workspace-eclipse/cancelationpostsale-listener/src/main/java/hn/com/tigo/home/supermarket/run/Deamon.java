package hn.com.tigo.home.supermarket.run;

import java.util.Map;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.home.supermarket.component.ThreadRun;
import hn.com.tigo.home.supermarket.configapp.ConfigApp;
import hn.com.tigo.home.supermarket.repository.ServerManager;

public class Deamon implements ServletContextListener {

	private static final Logger LOGGER = LogManager.getLogger(Deamon.class.getName());
	private static final String ID_ADAPTER = "AdapterId";
	private static final String ENDPOINT_PARAMS = "urlParams";
	private ConfigApp configApp;
	private Manager changeOfferManager;

	public Deamon() {
		this.configApp = new ConfigApp();
	}

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		LOGGER.info(" ***************************  SE INICIO EL DAEMON ****************************");
		Map<String, String> params;
		try {
			params = configApp.getParameterService(sce.getServletContext().getInitParameter(ID_ADAPTER),
					sce.getServletContext().getInitParameter(ENDPOINT_PARAMS));

			LOGGER.info(" ***************************  CONSUMIO PARAMETROS ****************************");

			int idserver = ServerManager.obtainServerNumber(params.get("INSTALL_ENVIROMENT"),
					params.get("QUERY_ID_SERVER"), params.get("PERSISTENCE_NAME_DIGITAL"));
			
			

			LOGGER.info(" ***************************  OBTUVO ID DEL SERVER ****************************");

			ThreadRun runnable = new ThreadRun(params, idserver);

			LOGGER.info(" ***************************  INICIA HILO ****************************");

			Thread threadDeamon = new Thread(runnable);
			threadDeamon.start();

			changeOfferManager = new Manager(runnable, threadDeamon);

		} catch (Exception e) {
			LOGGER.error("Fallo al inicializar el context", e);
		}

	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		try {
			changeOfferManager.getChangeOfferThread().terminate();
			synchronized (changeOfferManager.getChangeOfferThread().getWaiting()) {
				changeOfferManager.getChangeOfferThread().getWaiting().notifyAll();
			}
			stopThread();
		} catch (Exception e) {
			LOGGER.error("Fallo al destruir el context", e);
		}
	}

	private void stopThread() {
		try {
			changeOfferManager.getThread().join();
		} catch (InterruptedException e) {
			LOGGER.error("Fallo en al detener el hilo", e);
			Thread.currentThread().interrupt();
		}

	}

}
