/*
 * Classname: EmailCarrierMessageDrivenBean.java
 * @version 23/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.async;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.mail.EmailCarrierDTO;
import com.millicom.rm.ejb.mail.EmailUtil;

/**
 * The Class EmailCarrierMessageDrivenBean.
 */
@MessageDriven(activationConfig = {
		@ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue"),
		@ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = Queue.QUEUE_NAME_EMAIL_CARRIER),
		@ActivationConfigProperty(propertyName = "DLQMaxResent", propertyValue = "0") })
public class EmailCarrierMessageDrivenBean implements MessageListener {
	
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(EmailCarrierMessageDrivenBean.class);

	/* (non-Javadoc)
	 * @see javax.jms.MessageListener#onMessage(javax.jms.Message)
	 */
	@Override
	public void onMessage(Message message) {
		
		LOGGER.debug("Start MDB send email");
		
		if (message != null && message instanceof ObjectMessage) {
			
			ObjectMessage objectMessage = (ObjectMessage) message;
			
			try {
				Object object = objectMessage.getObject();
				
				if (object != null && object instanceof EmailCarrierDTO) {
					
					EmailCarrierDTO email = (EmailCarrierDTO)object;
					EmailUtil.sendMail(email);
					
				}
			} catch (JMSException e) {
				LOGGER.error("Error JMS "+e.getMessage(), e);
				
			} catch (BaseException e) {
				LOGGER.error("Error en send mail "+e.getMessage(), e);
			}
		}

	}

}
