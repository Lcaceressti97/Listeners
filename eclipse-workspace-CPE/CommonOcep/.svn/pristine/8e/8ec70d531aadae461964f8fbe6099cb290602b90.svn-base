package hn.com.tigo.ne.common.jms;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.adapters.jms.api.InboundMessageConverter;
import com.bea.wlevs.adapters.jms.api.MessageConverterException;
import com.bea.wlevs.adapters.jms.api.OutboundMessageConverter;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.cassandra.ConnectionFactory;
import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;
import hn.com.tigo.ne.common.nevents.EirEvent;

/**
 * EirWirtter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/10/2018 10:59:10 AM 2018
 */
public class EirWirtter implements InboundMessageConverter, OutboundMessageConverter {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(EirWirtter.class);

	/**
	 * Instantiates a new jms as 400 writter.
	 */
	public EirWirtter() {
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.adapters.jms.api.OutboundMessageConverter#convert(javax.jms.Session, java.lang.Object)
	 */
	@Override
	public List<Message> convert(final Session session, final Object inputEvent)
			throws MessageConverterException, JMSException {
		final EirEvent event = (EirEvent) inputEvent;
		event.setTransactionId(UUID.randomUUID().toString());
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();
		final List<Message> messages = new ArrayList<Message>();
		try {
			final String json = mapper.writeValueAsString(event);
			final TextMessage message = session.createTextMessage(json);
			messages.add(message);
			this.updateCassandraTransaction(json, event);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			throw new MessageConverterException(e);
		}

		return messages;
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.adapters.jms.api.InboundMessageConverter#convert(javax.jms.Message)
	 */
	@Override
	public List<EirEvent> convert(final Message message) throws MessageConverterException, JMSException {

		final String mensaje = ((TextMessage) message).getText();
		final List<EirEvent> events = new ArrayList<>(1);
		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getMapper();

		try {
			final EirEvent event = mapper.readValue(mensaje, EirEvent.class);
			events.add(event);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new MessageConverterException(e);
		}

		return events;
	}

	/**
	 * Update cassandra transaction.
	 *
	 * @param json the json
	 * @param event the event
	 * @throws UnknownHostException the unknown host exception
	 */
	private void updateCassandraTransaction(final String json, final EirEvent event) throws UnknownHostException {
		final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
		entity.setAdditionalsParams(json);
		entity.setAnnex("");
		entity.setEvent("EIREVENT");
		entity.setExternalTransaction("");
		entity.setHostIp(InetAddress.getLocalHost().getHostAddress());
		entity.setResponseCode(-1);
		entity.setResponseDescription("");
		entity.setRetries(0);
		entity.setSubevent("");
		entity.setSubscirber(event.getMsisdn());
		entity.setSubscriberType("");
		entity.setTransaction(event.getTransactionId());
		entity.setTypePlan("");
		CassandraServices.createTransaction(entity);
	}

}
