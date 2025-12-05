/*
 * Classname: EmailCarrier
 * @version 3.4.1 6/10/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.mail;

import java.io.File;
import java.util.Properties;
import java.util.StringTokenizer;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * The Class EmailCarrier.
 */
public class EmailCarrier implements Runnable {

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(EmailCarrier.class);

	/**
	 * The user name.
	 */
	private String userName;
	
	/**
	 * The password.
	 */
	private String password;
	
	/**
	 * The props.
	 */
	private Properties props;
	
	/**
	 * The from.
	 */
	private String from;
	
	/**
	 * The recipients.
	 */
	private String recipients;
	
	/**
	 * The subject.
	 */
	private String subject;
	
	/**
	 * The text.
	 */
	private String text;
	
	/**
	 * The file path.
	 */
	private String filePath;

	/**
	 * The file name.
	 */
	private String fileName;
	
	/**
	 * The file.
	 */
	private File file;
	


	/**
	 * Instantiates a new email carrier.
	 *
	 * @param smtpPropertiesString the smtp properties string
	 */
	public EmailCarrier(String smtpPropertiesString) {
		this(null, null, smtpPropertiesString, null);
	}



	/**
	 * Instantiates a new email carrier.
	 *
	 * @param userName the user name
	 * @param password the password
	 * @param smtpPropertiesString the smtp properties string
	 * @param from the from
	 */
	public EmailCarrier(String userName, String password, String smtpPropertiesString, String from) {

		super();
		this.userName = userName;
		this.password = password;
		this.from = from;
		
		StringTokenizer token = new StringTokenizer(smtpPropertiesString, ";");

		props = new Properties();
		
		while (token.hasMoreElements()) {
			String str = (String) token.nextElement();
			String[] split = str.split("=");

			props.put(split[0], split[1]);
		}
	}
	
	

	/**
	 * Send mail.
	 *
	 * @throws AddressException the address exception
	 * @throws MessagingException the messaging exception
	 */
	public void sendMail() throws AddressException, MessagingException {
		
		Session session = null;
		
		if(StringUtils.isNotEmpty(userName) && StringUtils.isNotEmpty(password)){
			session = Session.getInstance(props, new javax.mail.Authenticator() {
				
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(userName, password);
				}
			});			
		} else {
			props.put("mail.smtp.auth", "false");
		    session = Session.getInstance(props);
		}
		

		Message message = new MimeMessage(session);

		// Set From: header field of the header.
		message.setFrom(new InternetAddress(from));

		// Set To: header field of the header.
		message.setRecipients(Message.RecipientType.TO,
		   InternetAddress.parse(recipients));

		// Set Subject: header field
		message.setSubject(subject);

		// Create the message part
		BodyPart messageBodyPart = new MimeBodyPart();

		// Now set the actual message
		messageBodyPart.setContent(text, "text/html; charset=utf-8");

		// Create a multipar message
		Multipart multipart = new MimeMultipart();

		// Set text message part
		multipart.addBodyPart(messageBodyPart);

		// Part two is attachment

		if(StringUtils.isNotEmpty(filePath) || 
				file != null){
			DataSource source = StringUtils.isNotEmpty(filePath) ?  new FileDataSource(filePath) : new FileDataSource(file);
			messageBodyPart = new MimeBodyPart();
			messageBodyPart.setDataHandler(new DataHandler(source));
			messageBodyPart.setFileName(fileName);
			multipart.addBodyPart(messageBodyPart);
		}
		

		// Send the complete message parts
		message.setContent(multipart);


		Transport.send(message);


	}

	/* (non-Javadoc)
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {
		try {
			
			sendMail();
			
		} catch (AddressException e) {
			LOGGER.warn("Error en los correos de origen "+from+" o destino " + recipients + " con asunto " + subject + " "
							+ e.getMessage(), e);
		} catch (MessagingException e) {
			LOGGER.warn("Error enviando correo a los destinatarios "+recipients+" con asunto "+subject+" "+ e.getMessage(), e);

		}

	}

	
	/**
	 * Gets the user name.
	 *
	 * @return the user name
	 */
	public String getUserName() {
		return userName;
	}

	
	/**
	 * Sets the user name.
	 *
	 * @param userName the new user name
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	
	/**
	 * Gets the password.
	 *
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	
	/**
	 * Sets the password.
	 *
	 * @param password the new password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	
	/**
	 * Gets the props.
	 *
	 * @return the props
	 */
	public Properties getProps() {
		return props;
	}

	
	/**
	 * Sets the props.
	 *
	 * @param props the new props
	 */
	public void setProps(Properties props) {
		this.props = props;
	}

	
	/**
	 * Gets the from.
	 *
	 * @return the from
	 */
	public String getFrom() {
		return from;
	}

	
	/**
	 * Sets the from.
	 *
	 * @param from the new from
	 */
	public void setFrom(String from) {
		this.from = from;
	}

	
	/**
	 * Gets the recipients.
	 *
	 * @return the recipients
	 */
	public String getRecipients() {
		return recipients;
	}

	
	/**
	 * Sets the recipients.
	 *
	 * @param recipients the new recipients
	 */
	public void setRecipients(String recipients) {
		this.recipients = recipients;
	}

	
	/**
	 * Gets the subject.
	 *
	 * @return the subject
	 */
	public String getSubject() {
		return subject;
	}

	
	/**
	 * Sets the subject.
	 *
	 * @param subject the new subject
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	
	/**
	 * Gets the text.
	 *
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	
	/**
	 * Sets the text.
	 *
	 * @param text the new text
	 */
	public void setText(String text) {
		this.text = text;
	}



	
	/**
	 * Gets the file path.
	 *
	 * @return the file path
	 */
	public String getFilePath() {
		return filePath;
	}



	
	/**
	 * Sets the file path.
	 *
	 * @param filePath the new file path
	 */
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}



	
	/**
	 * Gets the file name.
	 *
	 * @return the file name
	 */
	public String getFileName() {
		return fileName;
	}



	
	/**
	 * Sets the file name.
	 *
	 * @param fileName the new file name
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}



	
	/**
	 * Gets the file.
	 *
	 * @return the file
	 */
	public File getFile() {
		return file;
	}



	
	/**
	 * Sets the file.
	 *
	 * @param file the new file
	 */
	public void setFile(File file) {
		this.file = file;
	}
	
	
	
	

}
