/*
 * Classname: EmailSender.java
 * @version 23/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.mail;

import com.millicom.rm.api.jms.Queue;
import com.millicom.rm.api.jms.SenderQueueMessage;
import com.millicom.rm.api.mail.EmailCarrierDTO;


/**
 * The Class EmailSender.
 */
public class EmailSender {
	
	/**
	 * Send async mail.
	 *
	 * @param subject
	 *            the subject
	 * @param text
	 *            the text
	 * @param recipients
	 *            the recipients
	 */
	public static void sendAsyncMail(String subject, String text, String recipients){
		EmailCarrierDTO email = new EmailCarrierDTO(subject, text, recipients);
		
		SenderQueueMessage.getInstance().sendMessage(email,
				Queue.QUEUE_NAME_EMAIL_CARRIER);
	}
	
	/**
	 * Send async mail.
	 *
	 * @param subject
	 *            the subject
	 * @param text
	 *            the text
	 * @param recipients
	 *            the recipients
	 * @param textTofile
	 *            the text tofile
	 * @param fileName
	 *            the file name
	 */
	public static void sendAsyncMail(String subject, String text, String recipients, String textTofile, String fileName) {
		EmailCarrierDTO email = new EmailCarrierDTO(subject, text, recipients, textTofile, fileName);
		
		SenderQueueMessage.getInstance().sendMessage(email,
				Queue.QUEUE_NAME_EMAIL_CARRIER);
	}

}
