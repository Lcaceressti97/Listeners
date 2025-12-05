package hn.com.tigo.amsys.test;

import java.io.IOException;

import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.amsys.common.AmsysParameters;
import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.adapter.config.DriverConfig;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * AbstractTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @param <T>
 *            the generic type
 * @see
 * @since 8/05/2018 05:30:25 PM 2018
 */
public abstract class AbstractTest<T> {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine driver. */
	protected static AmsysDriver driver;

	/** Attribute that determine serviceSession. */
	private ServiceSession serviceSession;

	/** The container. */
	protected static EJBContainer container;

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine config. */
	protected AdapterConfig config;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public AbstractTest() throws AdapterException {
		container = EjbContainerContext.INSTANCE.getContainer();
		this.initServiceSession();
		this.intitConfiguration();
		AbstractTest.driver = new AmsysDriver(this.config, this.serviceSession);
	}

	/**
	 * Generate request.
	 *
	 * @return the t
	 */
	public abstract T generateRequest();

	/**
	 * Inits the service session.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void initServiceSession() throws AdapterException {

		try {
			final ServiceLocator serviceLocator = ServiceLocator.getInstance();
			this.serviceSession = serviceLocator.getService(EjbContainerContext.INSTANCE.getPersistenceJdni());
		} catch (ServiceLocatorException e) {
			LOGGER.error(AdapterErrorCode.SERVICE_NOT_FOUND, e);
			throw new AdapterException(AdapterErrorCode.SERVICE_NOT_FOUND, e.getMessage(), e);
		}
	}

	/**
	 * Intit configuration.
	 */
	private void intitConfiguration() {

		ConnectionConfig connectionConfig = new ConnectionConfig();
		connectionConfig.getParameters().put(AmsysParameters.ENDPOINT.getValue(),
				"http://192.168.161.61:8003/enterprise/amsysLowProcess/lowProcessService/v1");
		connectionConfig.getParameters().put(AmsysParameters.USER.getValue(), "mdwUser");
		connectionConfig.getParameters().put(AmsysParameters.PASS.getValue(), "Tigo2016!");

		final DriverConfig driverConfig = new DriverConfig();
		driverConfig.setTimeout(5000);
		driverConfig.getConnections().put(AmsysParameters.AMSYS_LOW_PROCESS.getValue(), connectionConfig);

		connectionConfig = new ConnectionConfig();
		connectionConfig.getParameters().put(AmsysParameters.ENDPOINT.getValue(),
				"http://192.168.161.61:8003/platform/activationsServices/getInactiveNumberByMSISDN/v1");
		connectionConfig.getParameters().put(AmsysParameters.USER.getValue(), "mdwUser");
		connectionConfig.getParameters().put(AmsysParameters.PASS.getValue(), "Tigo2016!");
		driverConfig.getConnections().put(AmsysParameters.ACTIVATIONS_SERVICES.getValue(), connectionConfig);

		connectionConfig = new ConnectionConfig();
		connectionConfig.getParameters().put(AmsysParameters.WITH_SCHEMA.getValue(), "false");
		driverConfig.getConnections().put(AmsysParameters.SCHEMA.getValue(), connectionConfig);

		final MockTaskConfig mockTaskConfig = new MockTaskConfig();
		mockTaskConfig.setTaskDelay(100);
		mockTaskConfig.setTaskName("AmsysLowProcessMockTask");

		config = new AdapterConfig();
		config.setConfigExpiration(604800000);
		config.setDriverConfig(driverConfig);
		config.setMaxThroughput(500);
		config.setDriverPoolSize(50);
		config.getMockTaskDelay().add(mockTaskConfig);

		try {
			final String json = objectFactoryCache.getObjectMapper().writeValueAsString(this.config);
			System.out.println(json);
			objectFactoryCache.getObjectMapper().readValue(json, AdapterConfig.class);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
