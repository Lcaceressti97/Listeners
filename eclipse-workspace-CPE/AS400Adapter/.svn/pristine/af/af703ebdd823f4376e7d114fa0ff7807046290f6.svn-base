package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import java.util.UUID;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.orchestrator.adapter.as400.AS400Adapter;

public class AbstractAdapterTest {

	protected static final Logger LOGGER = Logger.getLogger(AbstractAdapterTest.class);

	protected static EJBContainer container;

	protected Task task;

	protected AS400Adapter as400Adapter;

	protected static final String transactionId = UUID.randomUUID().toString();

	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	public AbstractAdapterTest(final String jndi) throws NamingException {
		container = EjbContainerContext.INSTANCE.getContainer();
		task = (Task) container.getContext().lookup(jndi);
		as400Adapter = (AS400Adapter) container.getContext()
				.lookup("java:global/AS400Adapter/AS400Adapter!hn.com.tigo.josm.orchestrator.adapter.as400.AS400Adapter");

	}

	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType pt = new ParameterType();
		pt.setName(name);
		pt.setValue(value);
		return pt;
	}

	protected Task getTask() throws NamingException {
		return task;
	}
	
}
