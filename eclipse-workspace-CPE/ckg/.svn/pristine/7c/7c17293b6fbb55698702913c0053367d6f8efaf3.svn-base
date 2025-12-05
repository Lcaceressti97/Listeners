package hn.com.tigo.josm.orchestrator.adapter.ckg;

import java.util.UUID;

import javax.ejb.embeddable.EJBContainer;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;

public class AbstractTest {
	
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	protected static EJBContainer container;

	protected Task task;

	protected CkgAdapter ckgAdapter;

	protected static final String transactionId = UUID.randomUUID().toString();
	
	public static JAXBContext context;
	
	static {
		try {
			context = objectFactoryCache.getJaxbContext(
					"com.tigo.enterprise.resources.parameters.simple.v1.schema:"
					+ "com.tigo.resource.ckg.v1.schema:"
					+ "hn.tigo.commons.resources.generalresponse:"
					+ "hn.tigo.commons.resources.parameters");
		} catch (JAXBException e) {
			LOGGER.error(CkgConstantsDriverResponse.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}
	
	public AbstractTest(final String jndi) throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		task = (Task) container.getContext().lookup(jndi);
	}
	
}
