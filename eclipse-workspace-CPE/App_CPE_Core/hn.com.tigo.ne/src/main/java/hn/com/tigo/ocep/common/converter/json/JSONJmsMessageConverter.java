package hn.com.tigo.ocep.common.converter.json;

import java.util.ArrayList;
import java.util.List;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Session;
import javax.jms.TextMessage;

import com.bea.wlevs.adapters.jms.api.InboundMessageConverter;
import com.bea.wlevs.adapters.jms.api.MessageConverterException;
import com.bea.wlevs.adapters.jms.api.OutboundMessageConverter;

public class JSONJmsMessageConverter<T> extends JSONConverter<T> implements InboundMessageConverter, OutboundMessageConverter {
    
    protected Class<T> clase = null;
    
    @Override
    public List<T> convert(final Message message) throws MessageConverterException, JMSException {
        final String mensaje = ((TextMessage) message).getText();
        final List<T> events = convertFrom(mensaje, clase);
        return events;
    }
    
    @Override
    public List<Message> convert(final Session session, Object inputEvent) throws MessageConverterException, JMSException {

        final TextMessage message = session.createTextMessage(convertTo(inputEvent));
        List<Message> messages = new ArrayList<Message>();
        messages.add(message);
        return messages;
    }
}
