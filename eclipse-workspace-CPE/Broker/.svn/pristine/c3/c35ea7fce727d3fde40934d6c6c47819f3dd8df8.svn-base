package hn.com.tigo.josm.broker.common;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.stream.XMLInputFactory;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.bpmn.semantic.TDefinitions;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

/**
 * The class ObjectFactoryBroker contains the instance of JAXBContext,
 * XMLInputFactory and Unmarshaller to handle InputStream from compilation
 * service for Broker project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jul 10, 2017
 */
public final class ObjectFactoryBroker {
	/**
	 * This attribute will store an instance of log4j for ObjectFactoryCache
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ObjectFactoryBroker.class);

	/**
	 * Attribute that determine the object factory object and it´s loaded with
	 * the classloader.
	 */
	private static ObjectFactoryBroker objectFactory = new ObjectFactoryBroker();

	/** Attribute that determine _context. */
	private JAXBContext _context;

	/** The factory. */
	private XMLInputFactory factory;

	/**
	 * Instantiates a new object factory broker.
	 */
	private ObjectFactoryBroker() {
		try {
			_context = JAXBContext.newInstance(TDefinitions.class);
			factory = XMLInputFactory.newInstance();
		} catch (JAXBException e) {			
			LOGGER.error(OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getMessage(), e);
		}
	}

	/**
	 * Gets the single instance of ObjectFactoryCache.
	 *
	 * @return single instance of ObjectFactoryCache
	 */
	public static ObjectFactoryBroker getInstance() {
		return objectFactory;
	}

	/**
	 * Gets the context.
	 *
	 * @return the context
	 */
	public JAXBContext getContext() {
		return _context;
	}

	/**
	 * Gets the factory.
	 *
	 * @return the factory
	 */
	public XMLInputFactory getFactory() {
		return factory;
	}

}
