package hn.com.tigo.ne.cpe.worker;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.dom.DOMSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.Parameter;
import com.tigo.josm.gateway.services.order.complexorderrequest.v1.ComplexOrderRequest;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.cpe.controller.CpeEvents;
import hn.com.tigo.ne.cpe.controller.HttpConnector;

/**
 * AbstractWorker.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 14/05/2018 02:47:33 PM 2018
 */
public abstract class AbstractWorker {

	/** The Constant LOGGER. */
	protected static final Log LOGGER = LogFactory.getFactory().getInstance(AbstractWorker.class);

	/** Attribute that determine CHANNEL. */
	protected static final int CHANNEL = 32;

	/** The {@link ObjectFactoryCache} instance. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** The Constant contextResponse. */
	protected static JAXBContext context;

	/** The {@link HttpConnector} instance. */
	protected final HttpConnector httpConnector;

	/** Attribute that determine agentName. */
	protected final As400Event event;

	/** Attribute that determine conf. */
	protected final As400AgentConfiguration conf;

	/** Attribute that determine aS400Config. */
	protected final AS400Config aS400Config;

	static {
		try {
			AbstractWorker.context = JAXBContext.newInstance(ComplexOrderRequest.class, OrderResponse.class);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Instantiates a new abstract worker.
	 *
	 * @param conf
	 *            the conf
	 * @param event
	 *            the event
	 * @param httpConnector
	 *            the http connector
	 * @param aS400Config
	 *            the a S 400 config
	 */
	public AbstractWorker(final As400AgentConfiguration conf, final As400Event event, final HttpConnector httpConnector,
			final AS400Config aS400Config) {
		this.httpConnector = httpConnector;
		this.event = event;
		this.conf = conf;
		this.aS400Config = aS400Config;
	}

	/**
	 * Generate request.
	 *
	 * @param complexOrderRequest
	 *            the complex order request
	 * @return the string
	 * @throws NotificationEngineException
	 *             the ocep exception
	 */
	protected String generateRequest(final ComplexOrderRequest complexOrderRequest) throws NotificationEngineException {
		String response = null;
		String request = null;

		try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final Marshaller marshaller = context.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			final Document document = objectFactoryCache.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			final JAXBElement<ComplexOrderRequest> jaxbElement = new JAXBElement<ComplexOrderRequest>(
					new QName("http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1",
							"complexOrderRequestInstance"),
					ComplexOrderRequest.class, null, complexOrderRequest);
			marshaller.marshal(jaxbElement, document);
			final SOAPMessage soapMessage = objectFactoryCache.getMessageFactory().createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.writeTo(outputStream);
			response = new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
		    request = response.replace("&", "<![CDATA[&]]>");
		} catch (JAXBException | SOAPException | IOException | ParserConfigurationException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}

		return request;
	}

	/**
	 * Generate response.
	 *
	 * @param response
	 *            the response
	 * @return the order response
	 * @throws NotificationEngineException
	 *             the ocep exception
	 */
	protected OrderResponse getResult(final String response) throws NotificationEngineException {

		OrderResponse responseService = null;
		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final SOAPMessage message = objectFactoryCache.getMessageFactory().createMessage(null,
					byteArrayInputStream);
			final Unmarshaller unmarshaller = context.createUnmarshaller();

			final JAXBElement<OrderResponse> element = unmarshaller
					.unmarshal(new DOMSource(message.getSOAPBody().extractContentAsDocument()), OrderResponse.class);
			responseService = element.getValue();

		} catch (JAXBException | IOException | SOAPException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}
		return responseService;
	}

	/**
	 * Builds the new parameter for the ParameterArray class.
	 *
	 * @param key
	 *            the key
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected Parameter buildNewParameter(final String key, final String value) {
		final Parameter parameter = new Parameter();
		parameter.setKey(key);
		parameter.setValue(value);
		return parameter;
	}

	/**
	 * Gets the retries.
	 *
	 * @return the retries
	 * @throws NotificationEngineException
	 *             the notification engine exception
	 */
	protected int getRetries() throws NotificationEngineException {
		final List<AS400DTO> result = CassandraServices.getGetTransaction(this.event.getTransactionId());
		if (result != null && !result.isEmpty()) {
			return result.get(0).getRetries();
		}

		throw new NotificationEngineException(CpeEvents.RETRY_ERROR.getCode(), CpeEvents.RETRY_ERROR.getMessage(),
				null);
	}

}
