package hn.com.tigo.josm.orchestrator.adapter.cbs.test;

import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.eclipse.persistence.jaxb.MarshallerProperties;
import org.eclipse.persistence.oxm.MediaType;

import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;

/**
 * The class AbstractTest contains the <Usage of this class> for CBSAdapter
 * project.
 *
 * @author Hector Sabillon
 * @version 1.0.0
 * @since 19/06/2017
 */
public abstract class AbstractTest {
	
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	protected static final Logger LOGGER = Logger.getLogger(AbstractTest.class);

	protected static EJBContainer container;

	protected Task task;

	protected CbsAdapter cbsAdapter;

	protected static final String transactionId = UUID.randomUUID().toString();
	
	public static JAXBContext context;
	
	static {
		try {
			context = objectFactoryCache.getJaxbContext(CbsDriverConstants.JAXBCONTEXT);
		} catch (JAXBException e) {
			throw new IllegalArgumentException(e);
		}
	}

	public AbstractTest(final String jndi) throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		task = (Task) container.getContext().lookup(jndi);
		cbsAdapter = (CbsAdapter) container.getContext()
				.lookup("java:global/CBSAdapter/CbsAdapter!hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter");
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
	
	protected String getJson(final String file) throws IOException {
		final byte[] encoded = Files
				.readAllBytes(Paths.get(String.format("./src/test/resources/%s.json", file)));
		return new String(encoded, StandardCharsets.UTF_8);
	}
	
	protected String marshall(final Object request) throws JAXBException {
		final StringWriter writer = new StringWriter();
		Marshaller marshaller = context.createMarshaller();
		marshaller.setProperty(MarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
        marshaller.setProperty(MarshallerProperties.JSON_INCLUDE_ROOT, false);
		marshaller.marshal(request, new StreamResult(writer));
		System.out.println(writer.toString());
		return writer.toString();
	}
	
	protected TaskRequestType getTaskRequestType(final String json) {
		final ParameterArray parameterArray = new ParameterArray();
		parameterArray.getParameter().add(getParameterType(CbsAdapterConstants.JSON, json));

		final TaskRequestType response = new TaskRequestType();
		response.setParameters(parameterArray);
		response.setTransactionId(transactionId);

		return response;
	}


}
