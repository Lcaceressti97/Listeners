package com.millicom.rm.web.beans.audit.reexecute;

import java.io.IOException;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.event.AjaxBehaviorEvent;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.millicom.rm.api.dto.WOutgoingMessagesListDTO;
import com.millicom.rm.api.dto.WOutgoingMessagesViewDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.SPNames;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.audit.IReExecuteRemote;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMRequest;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMResponse;
import com.millicom.rm.ws.reexecute.service.WOutgoingMessagesDTO;

/**
 * AdminReExecuteView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 02-may-2016 15:35:15 2016
 */
@ManagedBean(name = "adminReExecuteView")
@ViewScoped
public class AdminReExecuteView implements Serializable {

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine LOGGER. */
	private static RMLogger LOGGER = RMLoggerFactory.getLogger(AdminReExecuteView.class);

	private final static String SELECTED_MESSAGE_KEY = "messageSelected";

	/** Attribute that determine wOutgoingMessagesDTOList. */
	private List<WOutgoingMessagesListDTO> wOutgoingMessagesDTOList;

	/** Attribute that determine wOutgoingMessagesDTOSelected. */
	private Map<Integer, Integer> wOutgoingMessagesDTOSelected;

	/** Attribute that determine messageSelected. */
	private WOutgoingMessagesListDTO messageSelected;

	/** Attribute that determine wOutgoingMessagesViewDTO. */
	private WOutgoingMessagesViewDTO wOutgoingMessagesViewDTO;

	/** Attribute that determine outgoingMessagesList. */
	private OutgoingMessagesList outgoingMessagesList;

	/** Attribute that determine bodyDetail. */
	private String bodyDetail;

	/** Attribute that determine messagesSelected. */
	private Boolean outgoingMessagesSelected;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	/**
	 * Inits the.
	 */
	@PostConstruct
	public void init() {
		// variables initialization
		wOutgoingMessagesViewDTO = new WOutgoingMessagesViewDTO();
		wOutgoingMessagesDTOList = new ArrayList<WOutgoingMessagesListDTO>();
		wOutgoingMessagesDTOSelected = new HashMap<Integer, Integer>();
		messageSelected = new WOutgoingMessagesListDTO();
		outgoingMessagesList = new OutgoingMessagesList(wOutgoingMessagesDTOList);
		bodyDetail = "";
		outgoingMessagesSelected = Boolean.FALSE;
	}

	/**
	 * Search rejected messages.
	 */
	public void searchRejectedMessages() {

		ReExecuteOMResponse response;

		try {
			// Getting rejected status value from system parameter
			SystemParameter status = getManagerSystemParameterInterface().getSystemParameter(
					EnumSystemParameterName.SEARCH_RE_EXECUTE_OM_REJECTED_STATUS);
			// Getting re.execute service success code
			SystemParameter rexecuteServiceSuccesCode = getManagerSystemParameterInterface()
					.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_SERVICE_SUCCESS_CODE);

			// Validating system parameter
			Map<String, SystemParameter> systemParamMap = new HashMap<String, SystemParameter>();
			systemParamMap.put(SPNames.SEARCH_RE_EXECUTE_OM_REJECTED_STATUS, status);
			systemParamMap.put(SPNames.RE_EXECUTE_SERVICE_SUCCESS_CODE, rexecuteServiceSuccesCode);
			getReexecuteBeanInterface().validateSystemParameter(systemParamMap, null, null);

			// Setting message status
			wOutgoingMessagesViewDTO.setStatus(new Integer(status.getValue()));
			// Validate date filters
			Boolean validDateRange = validateDateRange();

			if (validDateRange) {
				// Build re-execute service request
				ReExecuteOMRequest request = buildRequest();
				// Calling re-execute service search messages method
				response = getReexecuteBeanInterface().searchRecords(request);

				if (response.getCode().equals(rexecuteServiceSuccesCode.getValue())) {
					// Build outgoing messages list to the view
					buildWoutgoinngMessagesList(response);
				} else {
					// Error message
					FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL,
							FacesMessage.SEVERITY_ERROR);
					LOGGER.error(response.getErrorMessage());
				}
			}

		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (UnexpectedException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

	}

	/**
	 * Search messages.
	 */
	public void searchMessages() {

		ReExecuteOMResponse response;

		try {
			SystemParameter rexecuteServiceSuccesCode = getReExecuteServiceSucces();

			// Validating system parameter
			getReexecuteBeanInterface().validateSystemParameter(null, rexecuteServiceSuccesCode,
					EnumSystemParameterName.RE_EXECUTE_SERVICE_SUCCESS_CODE.toString());

			// Validate date filters
			Boolean validDateRange = validateDateRange();

			if (validDateRange) {
				// Build re-execute service request
				ReExecuteOMRequest request = buildRequest();
				// Calling re-execute service search messages method
				response = getReexecuteBeanInterface().searchRecords(request);

				if (response.getCode().equals(rexecuteServiceSuccesCode.getValue())) {
					// Build outgoing messages list to the view
					buildWoutgoinngMessagesList(response);
				} else {
					// Error message
					FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL,
							FacesMessage.SEVERITY_ERROR);
					LOGGER.error(response.getErrorMessage());
				}
			}

		} catch (UnexpectedException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

	}

	/**
	 * Update messages status.
	 */
	public void updateMessagesStatus() {

		ReExecuteOMResponse response;
		try {

			// Getting re.execute service success code
			SystemParameter rexecuteServiceSuccesCode = getReExecuteServiceSucces();

			// Getting rejected status value from system parameter
			SystemParameter status = getManagerSystemParameterInterface().getSystemParameter(
					EnumSystemParameterName.SEARCH_RE_EXECUTE_OM_PENDING_STATUS);

			// Validating system parameter
			Map<String, SystemParameter> systemParamMap = new HashMap<String, SystemParameter>();
			systemParamMap.put(SPNames.RE_EXECUTE_SERVICE_SUCCESS_CODE,rexecuteServiceSuccesCode);
			systemParamMap.put(SPNames.SEARCH_RE_EXECUTE_OM_PENDING_STATUS, status);
			getReexecuteBeanInterface().validateSystemParameter(systemParamMap, null, null);

			// Setting pending message status
			wOutgoingMessagesViewDTO.setStatus(new Integer(status.getValue()));
			// Build re-execute service request
			ReExecuteOMRequest request = buildRequest();
			// Calling re-execute service update message status method
			response = getReexecuteBeanInterface().reExecuteRegisters(request);

			if (response.getCode().equals(rexecuteServiceSuccesCode.getValue())) {
				// Refreshing message status table
				searchRejectedMessages();
				outgoingMessagesSelected = Boolean.FALSE;
				FacesMessages.printMessageBundle(null, KeyMessages.RE_EXCUTE_UPDATE_MESSAGE_SATATUS_SUCCES,
						FacesMessage.SEVERITY_INFO, response.getReponseMessage());
				LOGGER.error(response.getReponseMessage());
			} else {
				// Error message
				FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
				LOGGER.error(response.getErrorMessage());
			}

		} catch (UnexpectedException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

	}

	private SystemParameter getReExecuteServiceSucces()
			throws BasePersistenceException {
		SystemParameter rexecuteServiceSuccesCode = getManagerSystemParameterInterface()
				.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_SERVICE_SUCCESS_CODE);
		return rexecuteServiceSuccesCode;
	}

	/**
	 * Inits the show body detail.
	 */
	public void initShowBodyDetail() {
		// Validating if body is empty
		if (!bodyDetail.isEmpty()) {
			try {
				// Formatting the body
				bodyDetail = formatXml(bodyDetail);
			} catch (Exception e) {
				FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
				LOGGER.error(e.getMessage(), e);
			}
		}
	}

	/**
	 * Cancel view detail.
	 */
	public void cancelViewDetail() {
		bodyDetail = "";
	}

	/**
	 * Adds the message to update.
	 *
	 * @param event
	 *            the event
	 */
	public void addMessageToUpdate(AjaxBehaviorEvent event) {

		// Getting the selected message
		UIComponent component = event.getComponent();
		if (component.getAttributes().get(SELECTED_MESSAGE_KEY) != null) {

			messageSelected = (WOutgoingMessagesListDTO) component.getAttributes().get(SELECTED_MESSAGE_KEY);
			// Add or remove a selected message
			if (!wOutgoingMessagesDTOSelected.containsKey(messageSelected.getwKey())) {
				wOutgoingMessagesDTOSelected.put(messageSelected.getwKey(), messageSelected.getwKey());
			} else if (wOutgoingMessagesDTOSelected.containsKey(messageSelected.getwKey())) {
				wOutgoingMessagesDTOSelected.remove(messageSelected.getwKey());
			}

			if (!wOutgoingMessagesDTOSelected.isEmpty()) {
				outgoingMessagesSelected = Boolean.TRUE;
			} else {
				outgoingMessagesSelected = Boolean.FALSE;
			}
		}

	}

	/**
	 * Clean filter of view.
	 */
	public void cleanFilter() {
		init();
	}

	/**
	 * Date to xml gregorian calendar.
	 *
	 * @param date
	 *            the date
	 * @return the XML gregorian calendar
	 */
	private XMLGregorianCalendar dateToXMLGregorianCalendar(Date date) {

		GregorianCalendar c = new GregorianCalendar();
		XMLGregorianCalendar xmlGregorianCalendar = null;
		try {
			c.setTime(date);
			xmlGregorianCalendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
		} catch (DatatypeConfigurationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

		return xmlGregorianCalendar;
	}

	/**
	 * Builds the request.
	 *
	 * @return the re execute om request
	 */
	private ReExecuteOMRequest buildRequest() {

		ReExecuteOMRequest request = new ReExecuteOMRequest();

		// Date range
		Date initialDate = wOutgoingMessagesViewDTO.getInitialDate();
		Date finalDate = wOutgoingMessagesViewDTO.getFinalDate();

		request.setInitialDate(dateToXMLGregorianCalendar(initialDate));
		request.setFinalDate(dateToXMLGregorianCalendar(finalDate));
		//Server time zone to don't modify the range of dates
		//into the re-execute web service server
		request.setTimezoneCode(TimeZone.getDefault().getID());

		// Setting messages key to update
		if (wOutgoingMessagesDTOSelected != null && !wOutgoingMessagesDTOSelected.isEmpty()) {
			request.getMessageListKey().addAll(wOutgoingMessagesDTOSelected.keySet());
		}

		try {
			SystemParameter operation = getManagerSystemParameterInterface().getSystemParameter(EnumSystemParameterName.COUNTRY_NAME);
			// Validating system parameter
			getReexecuteBeanInterface().validateSystemParameter(null, operation, EnumSystemParameterName.COUNTRY_NAME.toString());
			// Setting the country name
			request.setOperation(operation.getValue());
		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

		// Setting the message status parameter
		if (wOutgoingMessagesViewDTO.getStatus() != null) {
			request.setStatus(wOutgoingMessagesViewDTO.getStatus());
		}

		return request;
	}

	/**
	 * Validate date range.
	 *
	 * @return the boolean
	 */
	private Boolean validateDateRange() {

		// Date range
		Date initialDate = wOutgoingMessagesViewDTO.getInitialDate();
		Date finalDate = wOutgoingMessagesViewDTO.getFinalDate();

		// Validating if the initial date is less or equals than the final date
		if (initialDate.after(finalDate)) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_RE_EXCUTE_INVALID_DATE_RANGE,
					FacesMessage.SEVERITY_ERROR);
			return Boolean.FALSE;
		}
		return Boolean.TRUE;
	}

	/**
	 * Builds the woutgoinng messages list.
	 *
	 * @param response
	 *            the response
	 */
	private void buildWoutgoinngMessagesList(ReExecuteOMResponse response) {
		wOutgoingMessagesDTOList = new ArrayList<WOutgoingMessagesListDTO>();
		if (response.getOutgoingMessageList() != null) {
			for (WOutgoingMessagesDTO wom : response.getOutgoingMessageList()) {
				wOutgoingMessagesDTOList.add(new WOutgoingMessagesListDTO(wom, getBodyDestination(wom
						.getBody())));
			}
			outgoingMessagesList = new OutgoingMessagesList(wOutgoingMessagesDTOList);
		}
	}

	/**
	 * Gets the body destination.
	 *
	 * @param body
	 *            the body
	 * @return the body destination
	 */
	private String getBodyDestination(String body) {
		SystemParameter destinationTagParam;
		String destination = "";
		try {
			// Getting the regular expression for catch the destination value
			// from the message body
			destinationTagParam = getManagerSystemParameterInterface()
					.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_DESTINATION_REGEX);
			// Validating system parameter
			getReexecuteBeanInterface().validateSystemParameter(null, destinationTagParam,
					EnumSystemParameterName.RE_EXECUTE_DESTINATION_REGEX.toString());

			String regexString = destinationTagParam.getValue();

			// Catching the destination value
			if (regexString != null && !regexString.trim().isEmpty()) {

				if (body != null && !body.isEmpty()) {
					Pattern findDestination = Pattern.compile(regexString.toLowerCase());
					Matcher matcher = findDestination.matcher(body.toLowerCase());
					while (matcher.find()) {
						destination = matcher.group(1);

					}
				}

			}

		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}
		return destination;
	}

	/**
	 * Format xml.
	 *
	 * @param messageBody
	 *            the message body
	 * @return the string
	 */
	private String formatXml(String messageBody) {

		String xmlString = "";
		try {
			// Getting CDATA initial tag from system parameter
			SystemParameter cdataStartTag = getManagerSystemParameterInterface()
					.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_OM_CDATA_START_TAG);
			// Getting CDATA end tag from system parameter
			SystemParameter cdataEndTag = getManagerSystemParameterInterface()
					.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_OM_CDATA_END_TAG);
			// Validating system parameters
			Map<String, SystemParameter> systemParamMap = new HashMap<String, SystemParameter>();
			systemParamMap.put(SPNames.RE_EXECUTE_OM_CDATA_START_TAG, cdataStartTag);
			systemParamMap.put(SPNames.RE_EXECUTE_OM_CDATA_END_TAG, cdataEndTag);
			getReexecuteBeanInterface().validateSystemParameter(systemParamMap, null, null);

			String xml = "";
			// If body contains CDATA tag
			if (messageBody.trim().startsWith(cdataStartTag.getValue())) {
				// Deleting CDATA tag
				xml = messageBody.trim().substring(cdataStartTag.getValue().length(),
						messageBody.length() - cdataEndTag.getValue().length());
			} else {
				xml = messageBody.trim();
			}

			// Transform the body string into formatting XML document
			Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
					.parse(new InputSource(new StringReader(xml)));
			doc.getDocumentElement().normalize();

			Transformer transformer = TransformerFactory.newInstance().newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			// initialize StreamResult with File object to save to file
			StreamResult result = new StreamResult(new StringWriter());
			DOMSource source = new DOMSource(doc);
			transformer.transform(source, result);
			// Formatted XML like string
			xmlString = result.getWriter().toString();

		} catch (SAXException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (IOException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ParserConfigurationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (FactoryConfigurationError e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (TransformerException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (BasePersistenceException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		} catch (ValidationException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			LOGGER.error(e.getMessage(), e);
		}

		return xmlString;
	}

	/**
	 * Gets the reexecute bean interface.
	 *
	 * @return the reexecute bean interface
	 */
	private IReExecuteRemote getReexecuteBeanInterface() {
		IReExecuteRemote managerEeExecute = HandlerLookupEjb.getReExecuteRemote();
		return managerEeExecute;
	}

	/**
	 * Gets the manager system parameter interface.
	 *
	 * @return the manager system parameter interface
	 */
	private IManagerSystemParameterRemote getManagerSystemParameterInterface() {
		IManagerSystemParameterRemote managerSystemParameter = HandlerLookupEjb.getSystemParameterManager();
		return managerSystemParameter;
	}

	/**
	 * Gets the outgoing messages list.
	 *
	 * @return the outgoing messages list
	 */
	public OutgoingMessagesList getOutgoingMessagesList() {
		return outgoingMessagesList;
	}

	/**
	 * Sets the outgoing messages list.
	 *
	 * @param outgoingMessagesList
	 *            the new outgoing messages list
	 */
	public void setOutgoingMessagesList(OutgoingMessagesList outgoingMessagesList) {
		this.outgoingMessagesList = outgoingMessagesList;
	}

	/**
	 * Gets the message selected.
	 *
	 * @return the message selected
	 */
	public WOutgoingMessagesListDTO getMessageSelected() {
		return messageSelected;
	}

	/**
	 * Sets the message selected.
	 *
	 * @param messageSelected
	 *            the new message selected
	 */
	public void setMessageSelected(WOutgoingMessagesListDTO messageSelected) {
		this.messageSelected = messageSelected;
	}

	/**
	 * Gets the w outgoing messages view dto.
	 *
	 * @return the w outgoing messages view dto
	 */
	public WOutgoingMessagesViewDTO getwOutgoingMessagesViewDTO() {
		return wOutgoingMessagesViewDTO;
	}

	/**
	 * Sets the w outgoing messages view dto.
	 *
	 * @param wOutgoingMessagesViewDTO
	 *            the new w outgoing messages view dto
	 */
	public void setwOutgoingMessagesViewDTO(WOutgoingMessagesViewDTO wOutgoingMessagesViewDTO) {
		this.wOutgoingMessagesViewDTO = wOutgoingMessagesViewDTO;
	}

	/**
	 * Gets the w outgoing messages dto list.
	 *
	 * @return the w outgoing messages dto list
	 */
	public List<WOutgoingMessagesListDTO> getwOutgoingMessagesDTOList() {
		return wOutgoingMessagesDTOList;
	}

	/**
	 * Sets the w outgoing messages dto list.
	 *
	 * @param wOutgoingMessagesDTOList
	 *            the new w outgoing messages dto list
	 */
	public void setwOutgoingMessagesDTOList(List<WOutgoingMessagesListDTO> wOutgoingMessagesDTOList) {
		this.wOutgoingMessagesDTOList = wOutgoingMessagesDTOList;
	}

	/**
	 * Gets the body detail.
	 *
	 * @return the body detail
	 */
	public String getBodyDetail() {
		return bodyDetail;
	}

	/**
	 * Sets the body detail.
	 *
	 * @param bodyDetail
	 *            the new body detail
	 */
	public void setBodyDetail(String bodyDetail) {
		this.bodyDetail = bodyDetail;
	}

	/**
	 * Gets the w outgoing messages dto selected.
	 *
	 * @return the w outgoing messages dto selected
	 */
	public Map<Integer, Integer> getwOutgoingMessagesDTOSelected() {
		return wOutgoingMessagesDTOSelected;
	}

	/**
	 * Setw outgoing messages dto selected.
	 *
	 * @param wOutgoingMessagesDTOSelected
	 *            the w outgoing messages dto selected
	 */
	public void setwOutgoingMessagesDTOSelected(Map<Integer, Integer> wOutgoingMessagesDTOSelected) {
		this.wOutgoingMessagesDTOSelected = wOutgoingMessagesDTOSelected;
	}

	/**
	 * Gets the outgoing messages selected.
	 *
	 * @return the outgoing messages selected
	 */
	public Boolean getOutgoingMessagesSelected() {
		return outgoingMessagesSelected;
	}

	/**
	 * Sets the outgoing messages selected.
	 *
	 * @param outgoingMessagesSelected
	 *            the new outgoing messages selected
	 */
	public void setOutgoingMessagesSelected(Boolean outgoingMessagesSelected) {
		this.outgoingMessagesSelected = outgoingMessagesSelected;
	}
}
