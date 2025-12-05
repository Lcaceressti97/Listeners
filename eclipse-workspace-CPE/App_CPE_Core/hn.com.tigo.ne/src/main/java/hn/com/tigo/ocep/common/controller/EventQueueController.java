package hn.com.tigo.ocep.common.controller;

import hn.com.tigo.ocep.client.queue.JmsQueueClient;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.interfaces.NEController;

import javax.jms.Connection;
import javax.jms.JMSException;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import weblogic.jms.extensions.WLMessageProducer;

import com.bea.wlevs.adapters.jms.JmsAdapter;

public class EventQueueController<I> implements NEController<I,Boolean> {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(EventQueueController.class);
    
	protected JmsAdapter _jmsAdapter;
	
	protected String _schedule;
	
	protected String _priority;
	
    @Override
    public Boolean invoke(final I input) throws NotificationEngineException {
        QueueSession qsession = null;
        QueueSender qsender = null;
        Connection connection = null;
        
        try {  

        	final JmsQueueClient jmsQueueClient = JmsQueueClient.getInstance();
        	connection = jmsQueueClient.getConnection(_jmsAdapter.getJndiProviderUrl(), _jmsAdapter.getConnectionJndiName());
        	final Queue queue = jmsQueueClient.getQueue(_jmsAdapter.getJndiProviderUrl(), _jmsAdapter.getDestinationJndiName());
        	qsession = ((QueueConnection) connection).createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
            qsender = qsession.createSender(queue);
            
            final TextMessage msg = qsession.createTextMessage();
            msg.setText(input.toString());
            
            if (_schedule != null){
            	final long timeToDeliver = Long.valueOf(_schedule);
            	WLMessageProducer msgProducer = (WLMessageProducer) qsender;
            	msgProducer.setTimeToDeliver(timeToDeliver);
            }
                        
            if (_priority != null){
            	final int priority = Integer.valueOf(_priority);
            	WLMessageProducer msgProducer = (WLMessageProducer) qsender;
            	msgProducer.setPriority(priority);
            }
            
            qsender.send(msg);
            
        } catch (JMSException e) {
            LOGGER.error(e.getMessage(), e);
            throw new NotificationEngineException(e.getMessage(), e);
       } finally{
            try {
                if (qsession != null){
                    qsession.close();                    
                }
                if (qsender != null){
                    qsender.close();
                }
                if(connection != null) {
                	connection.close();
                }
            } catch (JMSException e) {
                LOGGER.error(e.getMessage(), e);
                throw new NotificationEngineException(e.getMessage(), e);
            }
        }  

        return true;
    }

    public JmsAdapter getQueue() {
		return _jmsAdapter;
	}

	public void setQueue(JmsAdapter queue) {
		this._jmsAdapter = queue;
	}

}
