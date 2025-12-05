package hn.com.tigo.ne.cpe.controller;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;

import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.configuration.EventAgent;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.cpe.worker.CpeWorker;

/**
 * Driver.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 10:31:42 AM 2018
 */
public class Driver {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(Driver.class);

	/** Attribute that determine agentName. */
	private final As400Event event;

	/** Attribute that determine conf. */
	private final As400AgentConfiguration conf;
	
	/** Attribute that determine aS400Config. */
	private final AS400Config aS400Config;
	
	/** The {@link HttpConnector} instance. */
	private HttpConnector httpConnector;

	/**
	 * Instantiates a new driver.
	 *
	 * @param conf
	 *            the conf
	 * @param event
	 *            the event
	 */
	public Driver(final As400AgentConfiguration conf, final As400Event event) {

		for (final EventAgent element : conf.getEvents()) {
			if (element.getName().equals(event.getEventType())) {
				this.httpConnector = new HttpConnector(element.getEndpoint());
				break;
			}
		}

		this.event = event;
		this.conf = conf;
		this.aS400Config = ConfigurationService.getAS400Config();
	}

	/**
	 * Execute driver.
	 *
	 * @return the order response
	 * @throws NotificationEngineException
	 *             the ocep exception
	 */
	public void executeDriver() throws NotificationEngineException {
		final ExecutorService exService = Executors.newSingleThreadExecutor();
		final Future<OrderResponse> result = exService.submit(new CpeWorker(this.conf, this.event, this.httpConnector, this.aS400Config));
		exService.shutdown();

		try {
			if (!exService.awaitTermination(60000L, TimeUnit.MILLISECONDS)) {
				result.cancel(true);
			}
		} catch (InterruptedException e) {
			LOGGER.error(e.getMessage());
			throw new NotificationEngineException(e.getMessage(), e);
		}
		LOGGER.info("Order processed.");
	}
	
	/**
	 * Execute single driver.
	 *
	 * @return the order response
	 * @throws NotificationEngineException the notification engine exception
	 */
	public OrderResponse executeSingleDriver() throws NotificationEngineException {
		
		OrderResponse response = null;
		final ExecutorService exService = Executors.newSingleThreadExecutor();
		final Future<OrderResponse> result = exService.submit(new CpeWorker(this.conf, this.event, this.httpConnector, this.aS400Config));
		exService.shutdown();

		try {
			if (!exService.awaitTermination(60000L, TimeUnit.MILLISECONDS)) {
				result.cancel(true);
			}
			response = result.get();
		} catch (InterruptedException | ExecutionException e) {
			LOGGER.error(e.getMessage());
			throw new NotificationEngineException(e.getMessage(), e);
		}
		LOGGER.info("Order processed.");
		return response;
	}

}
