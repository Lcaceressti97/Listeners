package hn.com.tigo.ne.common.cache;

import java.util.Hashtable;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;
import javax.xml.transform.TransformerFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * ObjectFactoryCache.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 12:25:58 PM 2018
 */
public class ObjectFactoryCache {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ObjectFactoryCache.class);

	/**
	 * Attribute that determine the object factory object and itÂ´s loaded with the
	 * classloader.
	 */
	private static ObjectFactoryCache objectFactory = new ObjectFactoryCache();

	/** Attribute that determine transformerFactory. */
	private final TransformerFactory transformerFactory;

	/**
	 * Attribute that determine the instance of the {@link JAXBContext} objects.
	 */
	private final Map<String, JAXBContext> jaxbContexts;

	/**
	 * Attribute that determine the instance of the {@link DocumentBuilderFactory}
	 * object.
	 */
	private final DocumentBuilderFactory documentBuilderFactory;

	/** Attribute that determine a Constant of MAPPER. */
	private final ObjectMapper mapper;

	/**
	 * Attribute that determine the instance of the {@link MessageFactory} object.
	 */
	private MessageFactory messageFactory;

	/**
	 * Instantiates a new object factory cache.
	 */
	private ObjectFactoryCache() {
		this.jaxbContexts = new Hashtable<>();
		this.documentBuilderFactory = DocumentBuilderFactory.newInstance();
		this.transformerFactory = TransformerFactory.newInstance();
		this.mapper = new ObjectMapper();
	}

	/**
	 * Gets the single instance of ObjectFactoryCache.
	 *
	 * @return single instance of ObjectFactoryCache
	 */
	public static ObjectFactoryCache getInstance() {
		return objectFactory;
	}

	/**
	 * Gets the message factory.
	 *
	 * @return {@link MessageFactory} unique instance.
	 */
	public MessageFactory getMessageFactory() {

		if (this.messageFactory == null) {

			try {
				this.messageFactory = MessageFactory.newInstance();
			} catch (SOAPException e) {
				LOGGER.error(e.getCause().getMessage(), e);
			}

		}

		return this.messageFactory;
	}

	/**
	 * Gets the message factory.
	 *
	 * @param protocol
	 *            the protocol
	 * @return the message factory
	 */
	public MessageFactory getMessageFactory(final String protocol) {

		if (this.messageFactory == null) {

			try {
				this.messageFactory = MessageFactory.newInstance(protocol);
			} catch (SOAPException e) {
				LOGGER.error(e.getCause().getMessage(), e);
			}

		}

		return this.messageFactory;
	}

	/**
	 * Gets the jaxb context.
	 *
	 * @param contextName
	 *            the context name
	 * @return the jaxb context
	 * @throws JAXBException
	 *             the JAXB exception
	 */
	public JAXBContext getJaxbContext(final String contextName) throws JAXBException {

		if (!jaxbContexts.containsKey(contextName)) {
			final JAXBContext context = JAXBContext.newInstance(contextName);
			jaxbContexts.put(contextName, context);
		}

		return jaxbContexts.get(contextName);
	}

	/**
	 * Gets the document builder factory.
	 *
	 * @return the document builder factory
	 */
	public DocumentBuilderFactory getDocumentBuilderFactory() {
		return documentBuilderFactory;
	}

	/**
	 * Gets the transformer factory.
	 *
	 * @return the transformer factory
	 */
	public TransformerFactory getTransformerFactory() {
		return transformerFactory;
	}

	/**
	 * Gets the jaxb contexts.
	 *
	 * @return the jaxb contexts
	 */
	public Map<String, JAXBContext> getJaxbContexts() {
		return jaxbContexts;
	}

	/**
	 * Gets the mapper.
	 *
	 * @return the mapper
	 */
	public ObjectMapper getMapper() {
		return mapper;
	}

}
