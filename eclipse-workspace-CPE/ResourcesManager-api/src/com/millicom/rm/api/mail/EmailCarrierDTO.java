/*
 * Classname: EmailDto.java
 * @version 23/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.mail;

import java.io.Serializable;

/**
 * The Class EmailDto.
 */
public class EmailCarrierDTO implements Serializable {
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The subject.
	 */
	private String subject; 
	
	/**
	 * The text.
	 */
	private String text; 
	
	/**
	 * The recipients.
	 */
	private String recipients; 
	
	/**
	 * The text tofile.
	 */
	private String textTofile; 
	
	/**
	 * The file name.
	 */
	private String fileName;
	
	
	/**
	 * Instantiates a new email dto.
	 *
	 * @param subject
	 *            the subject
	 * @param text
	 *            the text
	 * @param recipients
	 *            the recipients
	 */
	public EmailCarrierDTO(String subject, String text, String recipients) {
		super();
		this.subject = subject;
		this.text = text;
		this.recipients = recipients;
	}


	/**
	 * Instantiates a new email dto.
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
	public EmailCarrierDTO(String subject, String text, String recipients,
			String textTofile, String fileName) {
		super();
		this.subject = subject;
		this.text = text;
		this.recipients = recipients;
		this.textTofile = textTofile;
		this.fileName = fileName;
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
	 * Gets the text.
	 *
	 * @return the text
	 */
	public String getText() {
		return text;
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
	 * Gets the text tofile.
	 *
	 * @return the text tofile
	 */
	public String getTextTofile() {
		return textTofile;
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
	 * Sets the subject.
	 *
	 * @param subject
	 *            the new subject
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}


	/**
	 * Sets the text.
	 *
	 * @param text
	 *            the new text
	 */
	public void setText(String text) {
		this.text = text;
	}


	/**
	 * Sets the recipients.
	 *
	 * @param recipients
	 *            the new recipients
	 */
	public void setRecipients(String recipients) {
		this.recipients = recipients;
	}


	/**
	 * Sets the text tofile.
	 *
	 * @param textTofile
	 *            the new text tofile
	 */
	public void setTextTofile(String textTofile) {
		this.textTofile = textTofile;
	}


	/**
	 * Sets the file name.
	 *
	 * @param fileName
	 *            the new file name
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
