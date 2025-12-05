package hn.com.tigo.ne.common.jms;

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

import hn.com.tigo.ne.common.cache.ObjectFactoryCache;

/**
 * JmsWritter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @param <T>
 *            the generic type
 * @see
 * @since 23/03/2018 09:11:11 AM 2018
 */
public class JmsWritter<T> implements InboundMessageConverter, OutboundMessageConverter {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(JmsWritter.class);

	/** Attribute that determine clazz. */
	private Class<T> clazz;

	/* (non-Javadoc)
	 * @see com.bea.wlevs.adapters.jms.api.OutboundMessageConverter#convert(javax.jms.Session, java.lang.Object)
	 */
	@Override
	public List<Message> convert(final Session session, final Object inputEvent)
			throws MessageConverterException, JMSException {
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();
		final List<Message> messages = new ArrayList<Message>();
		try {
			final TextMessage message = session.createTextMessage(mapper.writeValueAsString(inputEvent));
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
	public List<T> convert(final Message message) throws MessageConverterException, JMSException {
		final String mensaje = ((TextMessage) message).getText();
		final List<T> events = new ArrayList<>(1);
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();

		try {
			final T event = mapper.readValue(mensaje, this.clazz);
			events.add(event);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new MessageConverterException(e);
		}

		return events;
	}

	/**
	 * Sets the clazz.
	 *
	 * @param clazz
	 *            the new clazz
	 */
	public void setClazz(final Class<T> clazz) {
		this.clazz = clazz;
	}

}
