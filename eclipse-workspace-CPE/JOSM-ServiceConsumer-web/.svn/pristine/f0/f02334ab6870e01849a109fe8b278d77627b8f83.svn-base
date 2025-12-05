/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.utils;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import hn.com.tigo.cccportal.services.TabServiceDTO;
import hn.com.tigo.cccportal.services.TabServiceResponse;
import hn.com.tigo.josm.service.consumer.constants.WebConsumerConstants;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;

import java.util.Objects;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.log4j.Logger;
import org.primefaces.context.RequestContext;

/**
 * Class that provide utility services to the managed beans of the service
 * consumer web.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 09/05/2016 11:14:26
 *
 */
public final class UtilServices {

	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(UtilServices.class);

	/**
	 * Private constructor.
	 */
	private UtilServices() {

	}

	/**
	 * Creates a message to show on screen. The errorCode parameter indicates if
	 * the message to show is an information message or an error messabe.
	 *
	 * @param context
	 *            The context of the message
	 * @param errorCode
	 *            the error code. the error code of the message. =0 : Success;
	 *            !=0 : Error.
	 *
	 * @param message
	 *            the message text. the message text to show on screen.
	 * @param detail
	 *            the detail of the message the details of the message to show
	 *            on screen.
	 * @param asociationTab
	 *            the tabs associated to the caller
	 * @param tabCode
	 *            the Code of the caller tab.
	 *
	 */
	public static void addMessage(final FacesContext context, final String errorCode, final String message, final String detail, final String asociationTab,
			final String tabCode) {
		FacesMessage.Severity severity;
		String errorCodeProperties = errorCode;
		String completeMessage = message;
		String completeDetail = "";
		final Properties txtProperties = new Properties();

		severity = null;
		completeMessage = "Error";

		final ClassLoader cl = Thread.currentThread().getContextClassLoader();
		try {
			txtProperties.load(cl.getResourceAsStream("hn/com/tigo/cpe/josm/textLabels/TextLabels_es.properties"));
			errorCodeProperties = WebConsumerConstants.ERR_CONSTANT.concat(WebConsumerConstants.STR_DOT).concat(errorCodeProperties);

			completeMessage = generateNewTitle(errorCode, txtProperties, detail);
			completeDetail = generateNewMessage(errorCode, txtProperties, errorCodeProperties, asociationTab, detail, tabCode);
			severity = generateNewSeverity(errorCode);

		} catch (IOException e) {
			LOGGER.error("Cant read the properties file", e);
		}

		final FacesMessage faceMessage = new FacesMessage(severity, completeMessage, completeDetail);
		context.addMessage(null, faceMessage);

	}

	/**
	 * Checks the authorizations for the given user and the given tab.
	 *
	 * @param currentUser
	 *            the user
	 * @param txid
	 *            the transaction id (sid)
	 * @param tabCompId
	 *            the name of the tab
	 * @param tabCompIdParen
	 *            the name of the parent tab for further authorizations
	 * @param nexus
	 *            the nexus service to use
	 * @return the list with all the authorizations
	 */
	public static List<String> checkPermissions(final ExternalContext context, final String currentUser, final String txid, final String tabCompId,
			final String tabCompIdParen, final NexusServiceEjb nexus) {

		final List<String> authorizations = new ArrayList<>();

		TabServiceResponse resp = null;
		try {
			resp = nexus.actionsByTab(context.getRequestParameterMap().get(WebConsumerConstants.IT_PARAM), currentUser, txid);
		} catch (CacheException e) {
			LOGGER.error(e.getMessage(), e);
			UtilServices.addMessage(FacesContext.getCurrentInstance(), WebConsumerConstants.CACHE_ERROR, "", "", null, null);
		}

		for (TabServiceDTO data : resp.getTab()) {
			if (data.getTabCompId().equals(tabCompId)) {
				authorizations.addAll(data.getActions());
				break;
			}
		}

		if (tabCompIdParen != null && !authorizations.isEmpty()) {
			for (TabServiceDTO data : resp.getTab()) {
				if (data.getTabCompId().equals(tabCompIdParen)) {
					authorizations.add(tabCompIdParen);

				}
			}
		}

		LOGGER.info("Loaded authorizations=> " + authorizations.toString() + " for the user=>" + currentUser);
		return authorizations;

	}

	/**
	 * Checks if the given user, sid and it are valid in the current context.
	 *
	 * @param context
	 *            the context of the page.
	 * @return The list that contains the user, sid and it.
	 */
	public static List<String> checkUser(final ExternalContext context) {

		final List<String> data = new ArrayList<>();

		if (context.getRequestParameterMap().containsKey(WebConsumerConstants.USER_PARAM)) {
			data.add(context.getRequestParameterMap().get(WebConsumerConstants.USER_PARAM));
		} else {
			data.add(null);
		}

		if (context.getRequestParameterMap().containsKey(WebConsumerConstants.USER_TRANSACTION_PARAM)) {
			data.add(context.getRequestParameterMap().get(WebConsumerConstants.USER_TRANSACTION_PARAM));
		} else {
			data.add(null);
		}

		if (context.getRequestParameterMap().containsKey(WebConsumerConstants.IT_PARAM)) {
			data.add(context.getRequestParameterMap().get(WebConsumerConstants.IT_PARAM));
		} else {
			data.add(null);
		}

		LOGGER.info("Parameters found (user, sid, it) =>" + data.toString());
		return data;
	}

	/**
	 * Converts a XMLGregorianCalendar date to a java date.
	 *
	 * @param dateToConvert
	 *            the date to be converted.
	 * @return the converted date.
	 */
	public static String convertGregorianToString(final XMLGregorianCalendar dateToConvert) {
		Date dateToReturn = null;
		String strReturned = "";
		if (dateToConvert != null) {
			dateToReturn = dateToConvert.toGregorianCalendar().getTime();
			final DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			strReturned = df.format(dateToReturn);

		}

		return strReturned;

	}

	/**
	 * Generates a new message according to the given error code.
	 *
	 * @param errorCode
	 *            the given error code
	 * @param txtProperties
	 *            the properties with the messages.
	 * @param errorCodeProperties
	 *            the name of the properties file
	 * @param asociationTab
	 *            the tabs associated to the caller tab
	 * @param detail
	 *            the original detail of the error
	 * @param tabCode
	 *            the caller tab
	 * @return the new message as a string.
	 */
	private static String generateNewMessage(final String errorCode, final Properties txtProperties, final String errorCodeProperties,
			final String asociationTab, final String detail, final String tabCode) {
		String newMessage = "";

		if (Long.parseLong(errorCode) >= WebConsumerConstants.CODE_NINEHUNDREDONE && Long.parseLong(errorCode) <= WebConsumerConstants.CODE_NINEHUNDREDFIVE) {

			newMessage = convertValidationMessage(errorCode, detail, txtProperties, errorCodeProperties);
		}

		if (Objects.equals(Integer.parseInt(errorCode), WebConsumerConstants.CODE_FIFTEEN)) {

			newMessage = convertJosmMessage(detail, txtProperties, errorCodeProperties, asociationTab, tabCode);
		}

		if (checkCompilerError(errorCode)) {

			newMessage = txtProperties.getProperty(errorCodeProperties, detail);

		}

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_SEVEN_THOUSAND
				&& Integer.parseInt(errorCode) <= WebConsumerConstants.CODE_EIGHT_THOUSAND) {

			newMessage = txtProperties.getProperty(errorCodeProperties, detail);
		}

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_EIGHT_THOUSAND) {

			newMessage = txtProperties.getProperty(errorCodeProperties, detail);
		}

		final int newMessageLength = newMessage.length();
		if (newMessageLength == WebConsumerConstants.CODE_CERO) {

			newMessage = txtProperties.getProperty(errorCodeProperties, detail);
		}

		return newMessage;
	}

	/**
	 * Converts the JOSM message technical description to a human readable
	 * description.
	 *
	 * @param message
	 *            the technical message
	 * @param propMessages
	 *            the properties from which convert the message
	 * @param completeErrorCode
	 *            the complete error code to search in the properties file
	 * @param asociationTab
	 *            the associated tab in case there is a FK error detected
	 * @param tabCode
	 *            the called tab code.
	 * @return the converted message.
	 */
	private static String convertJosmMessage(final String message, final Properties propMessages, final String completeErrorCode, final String asociationTab,
			final String tabCode) {
		String returnMessage = message;
		String oraErrorCode = "";
		String completeErrorCodeOra = completeErrorCode;

		if (message.contains("ORA-")) {
			oraErrorCode = message.substring(WebConsumerConstants.CODE_CERO, WebConsumerConstants.CODE_NINE);
			completeErrorCodeOra = completeErrorCode.concat(WebConsumerConstants.STR_DOT).concat(oraErrorCode);

			returnMessage = propMessages.getProperty(completeErrorCodeOra, message);
			if (returnMessage.contains("%s")) {
				final String currTab = propMessages.getProperty(completeErrorCodeOra.concat(WebConsumerConstants.STR_DOT).concat(tabCode), "");
				final String assocTab = translateAssociationTab(completeErrorCodeOra, asociationTab, propMessages);
				returnMessage = String.format(returnMessage, currTab, assocTab);
			}
		}

		return returnMessage;

	}

	/**
	 * Converts the validation technical message into a human readable message.
	 *
	 * @param errorCode
	 *            the specific error code of the validation error.
	 * @param message
	 *            the technical message
	 * @param propMessages
	 *            the properties from which convert the message
	 * @param completeErrorCode
	 *            the complete error code to search in the properties file
	 * @return the converted message
	 */
	private static String convertValidationMessage(final String errorCode, final String message, final Properties propMessages,
			final String completeErrorCode) {
		String returnMessage = message;
		final List<String> data = new ArrayList<>();
		String[] messageDto = new String[WebConsumerConstants.CODE_TWO];

		String currMessage = message;

		if ("901".equals(errorCode)) {
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			returnMessage = String.format(propMessages.getProperty(completeErrorCode), data.get(WebConsumerConstants.CODE_CERO));
		} else if ("902".equals(errorCode)) {
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			returnMessage = String.format(propMessages.getProperty(completeErrorCode), data.get(0), data.get(WebConsumerConstants.CODE_ONE));
		} else if ("903".equals(errorCode)) {
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			returnMessage = String.format(propMessages.getProperty(completeErrorCode), data.get(WebConsumerConstants.CODE_CERO),
					data.get(WebConsumerConstants.CODE_ONE), data.get(WebConsumerConstants.CODE_TWO), data.get(WebConsumerConstants.CODE_THREE));
		} else if ("904".equals(errorCode)) {
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			returnMessage = String.format(propMessages.getProperty(completeErrorCode), data.get(WebConsumerConstants.CODE_CERO));
		} else if ("905".equals(errorCode)) {
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			currMessage = currMessage.substring(Integer.parseInt(messageDto[WebConsumerConstants.CODE_ONE]));
			messageDto = getNextSubString(currMessage);
			data.add(messageDto[WebConsumerConstants.CODE_CERO]);
			returnMessage = String.format(propMessages.getProperty(completeErrorCode), data.get(WebConsumerConstants.CODE_CERO),
					data.get(WebConsumerConstants.CODE_ONE), data.get(WebConsumerConstants.CODE_TWO));
		} else {
			returnMessage = message;
		}
		return returnMessage;
	}

	/**
	 * Creates a new severity according to the given error code.
	 *
	 * @param errorCode
	 *            the original error code
	 * @return the severity of the message.
	 */
	private static FacesMessage.Severity generateNewSeverity(final String errorCode) {

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_EIGHT_THOUSAND) {

			return FacesMessage.SEVERITY_INFO;
		} else {

			return FacesMessage.SEVERITY_ERROR;

		}

	}

	/**
	 * Generates a new title according to the given error code.
	 *
	 * @param errorCode
	 *            the error code
	 * @param txtProperties
	 *            the properties with the tittles
	 * @param completeMessage
	 *            the original tittle
	 * @return the new tittle as a string.
	 */
	private static String generateNewTitle(final String errorCode, final Properties txtProperties, final String completeMessage) {
		String newTitle = "";

		if (Objects.equals(Integer.parseInt(errorCode), WebConsumerConstants.CODE_FIFTEEN)) {
			newTitle = txtProperties.getProperty(WebConsumerConstants.ORA_ERROR_MESSAGE, completeMessage);
		}

		if (checkCompilerError(errorCode)) {

			newTitle = txtProperties.getProperty(WebConsumerConstants.CODE_ERROR_COMPILE_MESSAGE, completeMessage);

		}

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_SEVEN_THOUSAND
				&& Integer.parseInt(errorCode) <= WebConsumerConstants.CODE_EIGHT_THOUSAND) {

			newTitle = getCustomTitle(errorCode, txtProperties, completeMessage);

		}

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_EIGHT_THOUSAND) {

			newTitle = txtProperties.getProperty(WebConsumerConstants.CODE_SUCCESS_ERROR_MESSAGE, completeMessage);

		}

		final int newTitleLength = newTitle.length();
		if (newTitleLength == WebConsumerConstants.CODE_CERO) {
			newTitle = txtProperties.getProperty(WebConsumerConstants.COMPONENT_ERROR_MESSAGE, completeMessage);
		}

		return newTitle;
	}

	/**
	 * Checks if the error is a compiler error.
	 *
	 * @param errorCode
	 *            the original error code
	 * @return true if the error is an error code.
	 */
	private static boolean checkCompilerError(final String errorCode) {
		boolean retVal = false;

		if (Integer.parseInt(errorCode) >= WebConsumerConstants.CODE_FOUR_HUNDRED_ONE
				&& Integer.parseInt(errorCode) <= WebConsumerConstants.CODE_FOUR_HUNDRED_ELEVEN
				&& Objects.equals(Integer.parseInt(errorCode), WebConsumerConstants.CODE_ONE_HUNDRED_TEN)) {
			retVal = true;
		}

		return retVal;
	}

	/**
	 * Gets a custom error title.
	 *
	 * @param errorCode
	 *            the error code
	 * @param txtProperties
	 *            the properties
	 * @param completeMessage
	 *            the complete message
	 * @return the custom title as a string.
	 */
	private static String getCustomTitle(final String errorCode, final Properties txtProperties, final String completeMessage) {
		String title = "";

		if (Integer.parseInt(errorCode) < WebConsumerConstants.CODE_SEVEN_THOUSAND_FIVE_HUNDRED) {
			title = txtProperties.getProperty(WebConsumerConstants.CODE_NULL_ERROR_MESSAGE, completeMessage);
		} else {
			title = txtProperties.getProperty(WebConsumerConstants.CODE_CUSTOM_ERROR_MESSAGE, completeMessage);
		}

		return title;
	}

	/**
	 * Helper method used to get the parameter sent by the validation technical
	 * message to convert.
	 *
	 * @param str
	 *            the current string of the message
	 * @return the value of the parameter.
	 */
	private static String[] getNextSubString(final String str) {
		final int indexOf = str.indexOf(WebConsumerConstants.STR_SEPARATOR);
		final int endIndexOf = indexOf + str.substring(indexOf + WebConsumerConstants.CODE_ONE).indexOf(WebConsumerConstants.STR_SEPARATOR);

		final String[] data = new String[WebConsumerConstants.CODE_TWO];
		data[WebConsumerConstants.CODE_CERO] = str.substring(indexOf + WebConsumerConstants.CODE_ONE, endIndexOf + WebConsumerConstants.CODE_ONE);
		data[WebConsumerConstants.CODE_ONE] = String.valueOf(endIndexOf + WebConsumerConstants.CODE_TWO);

		return data;
	}

	/**
	 * Creates a translated message with the associated tabs.
	 *
	 * @param completeErrorCodeOra
	 *            the complete error code that includes the ORA code.
	 * @param associationTabs
	 *            the associated tabs
	 * @param propMessages
	 *            the properties that stores the messages
	 * @return the translated string.
	 */
	private static String translateAssociationTab(final String completeErrorCodeOra, final String associationTabs, final Properties propMessages) {
		String translatedTabs = "";
		String currMessage = associationTabs;
		String separator = " | ";

		while (currMessage.length() > 0) {

			int finalIndex = 0;
			String singleMessage = "";

			finalIndex = currMessage.indexOf(",");

			if (finalIndex > 0) {
				singleMessage = currMessage.substring(0, finalIndex).trim();
				currMessage = currMessage.substring(finalIndex + 1).trim();
			} else {
				singleMessage = currMessage.trim();
				currMessage = "";
				separator = "";
			}

			translatedTabs = translatedTabs.concat(propMessages.getProperty(completeErrorCodeOra + WebConsumerConstants.STR_DOT + singleMessage, ""))
					+ separator;

		}

		return translatedTabs;

	}

	/**
	 * Edits the css of an element of the page with a red border. This marks the
	 * field as in the JSF default validation.
	 *
	 * @param id
	 *            . the id of the element
	 * @param requestContext
	 *            . the request context to use.
	 * @param parent
	 *            . the parent id of the element.
	 */
	public static void cssValidatorProductPolicyInstance(final String id, final RequestContext requestContext, final String parent) {

		if (WebConsumerConstants.PRODUCTFAMILY_PARENT.equals(parent)) {
			requestContext.execute(WebConsumerConstants.ELEMENT_ID + parent + ":accordionPanel" + id + WebConsumerConstants.ELEMENT_STYLE_BORDER_RED);
		} else {
			requestContext.execute(WebConsumerConstants.ELEMENT_ID + parent + id + WebConsumerConstants.ELEMENT_STYLE_BORDER_RED);
		}
	}

}
