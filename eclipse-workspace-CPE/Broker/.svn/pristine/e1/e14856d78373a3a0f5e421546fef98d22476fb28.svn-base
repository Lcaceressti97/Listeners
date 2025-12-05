/**
 * TaskFactory.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.business;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.ejb.ConcurrencyManagement;
import javax.ejb.LocalBean;
import javax.ejb.Singleton;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.management.Query;
import javax.management.QueryExp;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.broker.common.AbstractTaskFactory;
import hn.com.tigo.josm.common.cache.GenericCache;
import hn.com.tigo.josm.common.configuration.dto.BrokerConfig;
import hn.com.tigo.josm.common.configuration.dto.ConfigurationType;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.configuration.dto.ServiceTaskAttributes;
import hn.com.tigo.josm.common.configuration.dto.ServiceTaskType;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;

/**
 * A factory for creating Task objects using JMX.
 */
@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class TaskFactory extends AbstractTaskFactory {

	/** Attribute that determine configurationJOSM. */	
	private ConfigurationJosmRemote configurationJOSM;

	/** Attribute that determine a Constant of LOGGER. */
	private final static Logger LOGGER = Logger.getLogger(TaskFactory.class);

	/** Attribute that determine server. */
	@Resource(lookup = "java:comp/env/jmx/runtime")
	private MBeanServer server;

	/** Attribute that determine a Constant of BASE_JNDI. */
	private final static String BASE_JNDI = "java:global/%s/%s/%s!hn.com.tigo.josm.common.adapter.task.Task";

	/** The cache. */
	private GenericCache<String, String> cache;

	/**
	 * Inits the cache.
	 */
	@PostConstruct
	public void initCache() {
		Integer ttl = 300;
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			configurationJOSM = locator.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
			ttl = this.getExpirationTime();
		} catch (BPMNCompilerException e) {
			LOGGER.warn("Setting ttl to default value.", e);
			ttl = 300;
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		} finally {
			cache = new GenericCache<>(ttl, Calendar.SECOND);
		}

	}

	/**
	 * Gets the service task jndi.
	 *
	 * @param taskName
	 *            the task name
	 * @return the service task jndi
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	@Override
	public String getServiceTaskJNDI(final String taskName) throws BPMNCompilerException {

		String jndi = cache.getCacheItem(taskName);
		if (jndi == null) {
			jndi = loadJNDI(taskName);
			cache.putCacheItem(taskName, jndi);
		}

		return jndi;

	}

	/**
	 * Load jndi.
	 *
	 * @param taskName
	 *            the task name
	 * @return the cache data
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private String loadJNDI(final String taskName) throws BPMNCompilerException {

		final QueryExp query = Query.and(Query.eq(Query.attr("Name"), Query.value(taskName)), Query.eq(Query.attr("Type"), Query.value("StatelessEJBRuntime")));

		LOGGER.info("Task Name : ".concat(taskName));

		final Set<ObjectName> mbeans = server.queryNames(null, query);

		if (mbeans.isEmpty()) {
			throw new BPMNCompilerException(EnumValidateResponse.JNDI_NAME_NOT_FOUND.getCode(),
					MessageFormat.format(EnumValidateResponse.JNDI_NAME_NOT_FOUND.getMessage(), taskName));
		} else if (mbeans.size() > 1) {
			throw new BPMNCompilerException(EnumValidateResponse.AMBIGUOUS_JNDI_NAME.getCode(),
					MessageFormat.format(EnumValidateResponse.AMBIGUOUS_JNDI_NAME.getMessage(), mbeans.size(), taskName).concat(taskName));
		}

		final Iterator<ObjectName> iter = mbeans.iterator();
		final ObjectName mbean = iter.next();

		String application = mbean.getKeyProperty("ApplicationRuntime");
		final int versionIndex = application.lastIndexOf("_");
		if (versionIndex != -1) {
			application = application.substring(0, versionIndex);
		}

		String component = mbean.getKeyProperty("EJBComponentRuntime");
		component = component.replaceAll(".jar", "");

		final String jndi = String.format(BASE_JNDI, application, component, taskName);

		return jndi;

	}

	/**
	 * Gets the expiration time.
	 *
	 * @return the expiration time
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private Integer getExpirationTime() throws BPMNCompilerException {
		try {

			final ResponseJOSM responseJOSM = configurationJOSM.getConfiguration(Broker.class.getName());
			final BrokerConfig brokerConfig = responseJOSM.getConfigurations().getBrokerType();
			final Integer expirationTime = brokerConfig.getCacheTaskFactory();

			return expirationTime;

		} catch (JAXBException | IOException e) {
			throw new BPMNCompilerException(EnumValidateResponse.CONFIGURATION_ERROR.getCode(),
					MessageFormat.format(EnumValidateResponse.CONFIGURATION_ERROR.getMessage(), TaskFactory.class.getName()));
		}

	}

	/**
	 * Load configuration.
	 */
	protected void loadConfiguration() {
		try {
			final ResponseJOSM response = configurationJOSM.getConfiguration("hn.com.tigo.josm.broker.business.ServiceTaskListName");
			final ConfigurationType configurationType = response.getConfigurations();
			final ServiceTaskType serviceType = configurationType.getServiceTaskType();
			List<ServiceTaskAttributes> serAttributesList = serviceType.getServiceTask();
			Map<String, String> serviceTaskMap = new HashMap<String, String>();
			for (ServiceTaskAttributes serTaskAttributesItem : serAttributesList) {
				serviceTaskMap.put(serTaskAttributesItem.getServiceName(), serTaskAttributesItem.getServiceJndi());
			}
		} catch (JAXBException | IOException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

}
