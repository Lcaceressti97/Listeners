package hn.com.tigo.ne.as400.jms;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.adapters.jms.api.InboundMessageConverter;
import com.bea.wlevs.adapters.jms.api.MessageConverterException;
import com.bea.wlevs.adapters.jms.api.OutboundMessageConverter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;

/**
 * JmsWritter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 20/03/2018 10:26:59 AM 2018
 */
public class JmsAs400Writter implements InboundMessageConverter, OutboundMessageConverter {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(JmsAs400Writter.class);

	/**
	 * Instantiates a new jms as 400 writter.
	 */
	public JmsAs400Writter() {
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.adapters.jms.api.OutboundMessageConverter#convert(javax.jms.Session, java.lang.Object)
	 */
	@Override
	public List<Message> convert(final Session session, final Object inputEvent)
			throws MessageConverterException, JMSException {
		final As400Event event = (As400Event) inputEvent;
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();
		final List<Message> messages = new ArrayList<Message>();
		try {
			final TextMessage message = session.createTextMessage(mapper.writeValueAsString(event));
			messages.add(message);
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new MessageConverterException(e);
		}

		return messages;
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.adapters.jms.api.InboundMessageConverter#convert(javax.jms.Message)
	 */
	@Override
	public List<As400Event> convert(final Message message) throws MessageConverterException, JMSException {

		final String mensaje = ((TextMessage) message).getText();
		final List<As400Event> events = new ArrayList<>(1);
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();

		try {
			final As400Event event = mapper.readValue(mensaje, As400Event.class);
			events.add(event);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new MessageConverterException(e);
		}

		return events;
	}

}
