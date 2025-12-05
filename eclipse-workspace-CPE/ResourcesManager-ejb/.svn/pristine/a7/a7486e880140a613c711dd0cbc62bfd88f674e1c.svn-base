/*
 * Classname: EmailUtil
 * @version 3.4.1 2/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.mail;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.mail.EmailCarrier;
import com.millicom.rm.api.mail.EmailCarrierDTO;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The Class EmailUtil.
 */
public class EmailUtil {

	/**
	 * The Constant SEPARATOR.
	 */
	private static final String SEPARATOR = "_";
	
	/**
	 * The Constant TXT_STRING.
	 */
	private static final String TXT_STRING = ".txt";
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory
			.getLogger(EmailUtil.class);

	/**
	 * Send mail.
	 *
	 * @param dto
	 *            the dto
	 * @throws BaseException
	 *             the base exception
	 */
	public static void sendMail(EmailCarrierDTO dto) throws BaseException {
		
		LOGGER.debug("Start email send");

		SystemParameter fromParam = HandlerLookupEjb
				.getSystemParameterManager().getSystemParameter(
						EnumSystemParameterName.FROM_EMAIL);

		File file = null;

		if (StringUtils.isNotEmpty(dto.getTextTofile())) {
			file = buildTempFileToSend(dto.getTextTofile(), dto.getFileName());
		}

		sendMail(fromParam.getValue(), dto.getSubject(), dto.getText(),
				dto.getRecipients(), file, dto.getFileName());

	}

	/**
	 * Send mail.
	 *
	 * @param from
	 *            the from
	 * @param subject
	 *            the subject
	 * @param text
	 *            the text
	 * @param recipients
	 *            the recipients
	 * @param atached
	 *            the atached
	 * @param fileName
	 *            the file name
	 * @throws BaseException
	 *             the base exception
	 */
	public static void sendMail(String from, String subject, String text,
			String recipients, File atached, String fileName)
			throws BaseException {

		if (StringUtils.isEmpty(from) || StringUtils.isEmpty(subject)
				|| StringUtils.isEmpty(text) || StringUtils.isEmpty(recipients)) {
			throw new BaseException(
					"El from, subject, text y al menos un recipient es obligatorio");
		}

		SystemParameter usernameParameter = HandlerLookupEjb
				.getSystemParameterManager().getSystemParameter(
						EnumSystemParameterName.SMTP_USERNAME);
		SystemParameter passwordParameter = HandlerLookupEjb
				.getSystemParameterManager().getSystemParameter(
						EnumSystemParameterName.SMTP_PASSWORD);
		SystemParameter smtpProperties = HandlerLookupEjb
				.getSystemParameterManager().getSystemParameter(
						EnumSystemParameterName.SMTP_PROPERTIES);

		if (smtpProperties == null) {
			throw new BaseException(
					"Falta parámetros de configuración del correo, por favor parametrizar en SystemParameter (SMTP_PROPERTIES)");
		}

		final String userName = usernameParameter != null ? usernameParameter
				.getValue() : null;
		final String password = passwordParameter != null ? passwordParameter
				.getValue() : null;
		String smtpPropertiesString = smtpProperties.getValue();

		if (StringUtils.isEmpty(smtpPropertiesString)) {
			throw new BaseException(
					"Falta parámetros de configuración del correo, por favor parametrizar en SystemParameter (SMTP_PROPERTIES)");
		}

		try {
			EmailCarrier carrier = new EmailCarrier(userName, password,
					smtpPropertiesString, from);
			carrier.setRecipients(recipients);
			carrier.setSubject(subject);
			carrier.setText(text);
			carrier.setFile(atached);
			carrier.setFileName(fileName);
			carrier.run();
		} catch (Exception e) {
			LOGGER.error("Error al enviar el correo", e);
		}
	}

	/**
	 * Builds the temp file to send.
	 *
	 * @param textTofile
	 *            the text tofile
	 * @param fileName
	 *            the file name
	 * @return the file
	 */
	private static File buildTempFileToSend(String textTofile, String fileName) {

		try {
			String temporalFolder = FileUtil.getInstance().getTemporalFolder();
			long currentTimeMillis = System.currentTimeMillis();
			long currentThread = Thread.currentThread().getId();

			String tempFilename = FilenameUtils.concat(temporalFolder, fileName
					+ SEPARATOR + currentTimeMillis + SEPARATOR + currentThread
					+ TXT_STRING);

			File f = new File(tempFilename);
			f.createNewFile();

			FileUtils.writeStringToFile(f, textTofile);

			return f;

		} catch (IOException e) {
			LOGGER.warn("Error on create tmp file ", e);
		}

		return null;
	}

}
