/*
 * Classname: ProcessTaskExService.java
 * @version 4/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.sync.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import org.w3c.dom.Document;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumActionTypeSyncPTE;
import com.millicom.rm.api.enums.EnumProcessTaskEx;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.dto.ProcessTaskExDTO;
import com.millicom.rm.sync.util.SyncUtils;

/**
 * The Class ProcessTaskExService.
 */
public class ProcessTaskExService {

    private static final String GMT_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:'00Z'";

    /**
     * The Constant DATE_FORMAT.
     */
    private static final String DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:'00'";

    /**
     * The logger
     */
    private static RMLogger logger = RMLoggerFactory.getLogger(ProcessTaskExService.class);

    /**
     * The parameters.
     */
    private Map<EnumProcessTaskEx, Object> parameters;

    /**
     * Consume web service ProcessTaskEx from FieldService
     * 
     * @param parameters
     * @param action
     * 
     * @return
     * 
     * @throws SyncActionException
     * @throws SyncConnectionException
     * @throws UnexpectedException
     */
    public SyncResponseDTO execute(Map<EnumProcessTaskEx, Object> parameters, EnumActionTypeSyncPTE action,
	    ProcessTaskExDTO task) throws SyncActionException, SyncConnectionException, UnexpectedException {

	this.parameters = parameters;
	logger.info("Inside " + action + " ProcessTaskEx");

	StringBuilder request = new StringBuilder();

	SyncResponseDTO response = new SyncResponseDTO();
	response.setParams(new HashMap<String, Object>());

	SOAPConnectionFactory sfc;
	try {

	    sfc = SOAPConnectionFactory.newInstance();
	    SOAPConnection connection = sfc.createConnection();

	    request.append(
		    "<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:sch=\"http://xmlns.tigo.com/TigoFS/FiedlServiceProxy/ProcessTaskExMCRequest/V1/schema\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
	    request.append("<soapenv:Header>");
	    request.append(
		    "<wsse:Security soapenv:mustUnderstand=\"1\" xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
	    request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-39BE2EC633A1B2745314809693509932\">");
	    request.append("<wsse:Username>");
	    request.append(getParameterValue(EnumProcessTaskEx.USER_NAME));
	    request.append("</wsse:Username>");
	    request.append(
		    "<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
	    request.append(getParameterValue(EnumProcessTaskEx.PASSWORD));
	    request.append("</wsse:Password>");
	    request.append(
		    "<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
	    request.append(getParameterValue(EnumProcessTaskEx.NONCE));
	    request.append("</wsse:Nonce>");
	    request.append("<wsu:Created>");
	    request.append(getParameterValue(EnumProcessTaskEx.CREATED_DATE));
	    request.append("</wsu:Created>");
	    request.append("</wsse:UsernameToken>");
	    request.append("</wsse:Security>");
	    request.append("</soapenv:Header>");

	    request.append("<soapenv:Body>");
	    request.append("<sch:ProcessTaskExMCRequest>");
	    request.append("<nodo>");
	    request.append(getParameterValue(EnumProcessTaskEx.NODO_NAME));
	    request.append("</nodo>");
	    request.append("<clic:ProcessTaskEx>");
	    request.append("<clic:Task>");

	    switch (action) {
	    case CREATE:
		addCreateTask(parameters, request, task);
		break;
	    case EDIT:
		addEditTask(parameters, request, task);
		break;
	    case CANCEL:
		addCancelTask(parameters, request);
		break;
	    default:
		break;
	    }

	    request.append("</clic:Task>");
	    request.append("<clic:ReturnAssignment>true</clic:ReturnAssignment>");
	    request.append("</clic:ProcessTaskEx>");
	    request.append("</sch:ProcessTaskExMCRequest>");
	    request.append("</soapenv:Body>");
	    request.append("</soapenv:Envelope>");

	    InputStream is = new ByteArrayInputStream(request.toString().getBytes("UTF-8"));

	    MimeHeaders headers = new MimeHeaders();
	    headers.addHeader("content-type", "text/xml;charset=UTF-8");

	    SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);
	    URL endpoint = new URL(getParameterValue(EnumProcessTaskEx.ENDPOINT));
	    SOAPMessage soapResponse = connection.call(sm, endpoint);
	    Document documentResponse;
	    documentResponse = SyncUtils.getDocument(soapResponse);

	    XPath xPath = XPathFactory.newInstance().newXPath();

	    String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
	    String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
	    String returnCode = xPath.evaluate("//*[local-name()='ReturnCode']", documentResponse);

	    if (faultCode != null && !faultCode.isEmpty()) {
		throw new SyncActionException(
			getErrorMessage(action) + "faultCode = " + faultCode + " faultString= " + faultString);
	    } else {
		if (returnCode != null && !returnCode.isEmpty()) {
		    response.getParams().put(SyncParameterKey.RESPONSE_RETURN_CODE, returnCode);
		} else {
		    throw new SyncActionException(
			    getErrorMessage(action) + " The ReturnCode of the ProcessTaskEx was not returned ");
		}
	    }

	} catch (SyncActionException e) {
	    logger.error(getErrorMessage(action), e);
	    throw e;
	} catch (SOAPException e) {
	    logger.error(getErrorMessage(action), e);
	    throw new SyncConnectionException("SOAP error in action " + action + " from ProcessTaskEx", e);
	} catch (Exception e) {
	    logger.error(getErrorMessage(action), e);
	    throw new UnexpectedException("Unexpected exception", e);
	}

	return response;
    }

    /**
     * Fill task attributes in request for create action
     * 
     * @param parameters
     * @param request
     */
    private void addCreateTask(Map<EnumProcessTaskEx, Object> parameters, StringBuilder request,
	    ProcessTaskExDTO task) {

	TimeZone localTimeZone = TimeZone.getTimeZone(parameters.get(EnumProcessTaskEx.TIME_ZONE).toString());
	String earlyDate = getParameterValue(EnumProcessTaskEx.EARLY_START, localTimeZone);
	String appointmentStart = getParameterValue(EnumProcessTaskEx.APPOINTMENT_START);
	String appointmentFinish = getParameterValue(EnumProcessTaskEx.APPOINTMENT_FINISH);

	String dueDate = null;

	if (StringUtils.isNotEmpty(appointmentFinish)) {
	    dueDate = appointmentFinish;
	} else {
	    dueDate = getParameterValue(EnumProcessTaskEx.DUE_DATE, localTimeZone);
	}

	request.append("<clic:CallID>");
	request.append(getParameterValue(EnumProcessTaskEx.CALL_ID));
	request.append("</clic:CallID>");
	request.append("<clic:Number>");
	request.append(getParameterValue(EnumProcessTaskEx.NUMBER));
	request.append("</clic:Number>");
	request.append("<clic:Priority>");
	request.append(getParameterValue(EnumProcessTaskEx.PRIORITY));
	request.append("</clic:Priority>");
	request.append("<clic:Duration>");
	request.append(getParameterValue(EnumProcessTaskEx.DURATION));
	request.append("</clic:Duration>");
	request.append("<clic:EarlyStart>");
	request.append(earlyDate);
	request.append("</clic:EarlyStart>");
	request.append("<clic:DueDate>");
	request.append(dueDate);
	request.append("</clic:DueDate>");
	request.append("<clic:OpenDate>");
	request.append(getParameterValue(EnumProcessTaskEx.OPEN_DATE, localTimeZone));
	request.append("</clic:OpenDate>");
	request.append("<clic:Area>");
	request.append(getParameterValue(EnumProcessTaskEx.AREA));
	request.append("</clic:Area>");
	request.append("<clic:Region>");
	request.append("<clic:Name>");
	request.append(getParameterValue(EnumProcessTaskEx.REGION_NAME));
	request.append("</clic:Name>");
	request.append("</clic:Region>");
	request.append("<clic:District>");
	request.append(getParameterValue(EnumProcessTaskEx.DISTRICT));
	request.append("</clic:District>");
	request.append("<clic:Street>");
	request.append(getParameterValue(EnumProcessTaskEx.STREET));
	request.append("</clic:Street>");
	request.append("<clic:City>");
	request.append(getParameterValue(EnumProcessTaskEx.CITY));
	request.append("</clic:City>");
	request.append("<clic:CountryID/>");
	request.append("<clic:TaskTypeCategory>");
	request.append(getParameterValue(EnumProcessTaskEx.TASK_TYPE_CATEGORY));
	request.append("</clic:TaskTypeCategory>");
	request.append("<clic:TaskType>");
	request.append(getParameterValue(EnumProcessTaskEx.TASK_TYPE));
	request.append("</clic:TaskType>");
	request.append("<clic:Latitude>");
	request.append(task.getNodo().getLatitude());
	request.append("</clic:Latitude>");
	request.append("<clic:Longitude>");
	request.append(task.getNodo().getLongitude());
	request.append("</clic:Longitude>");
	request.append("<clic:AppointmentStart>");

	request.append(appointmentStart);
	request.append("</clic:AppointmentStart>");
	request.append("<clic:AppointmentFinish>");

	request.append(appointmentFinish);
	request.append("</clic:AppointmentFinish>");
	request.append("<clic:Customer>");
	request.append(getParameterValue(EnumProcessTaskEx.CUSTOMER));
	request.append("</clic:Customer>");
	request.append("<clic:NumberOfRequiredEngineers>");
	request.append(getParameterValue(EnumProcessTaskEx.NUMBER_OF_REQ_ENGINEERS));
	request.append("</clic:NumberOfRequiredEngineers>");
	request.append("<clic:ContactPhoneNumber>");
	request.append(getParameterValue(EnumProcessTaskEx.CONTACT_PHONE_NUMBER));
	request.append("</clic:ContactPhoneNumber>");
	request.append("<clic:ContactName>");
	request.append(getParameterValue(EnumProcessTaskEx.CONTACT_NAME));
	request.append("</clic:ContactName>");
	request.append("<clic:MCContactEmail>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CONTACT_EMAIL));
	request.append("</clic:MCContactEmail>");
	request.append("<clic:RequiredCrewSize>");
	request.append(getParameterValue(EnumProcessTaskEx.REQUIRED_CREW_SIZE));
	request.append("</clic:RequiredCrewSize>");
	request.append("<clic:MCWorkPackageDescription>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_WORK_PACKAGE_DESCRIPTION));
	request.append("</clic:MCWorkPackageDescription>");
	request.append("<clic:MCComment>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_COMMENT));
	request.append("</clic:MCComment>");
	request.append("<clic:Comment>");
	request.append(getParameterValue(EnumProcessTaskEx.COMMENT));
	request.append("</clic:Comment>");
	request.append("<clic:MCCustomerCode>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CUSTOMER_CODE));
	request.append("</clic:MCCustomerCode>");
	request.append("<clic:MCCustomerPhoneNumber>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CUSTOMER_PHONE_NUMBER));
	request.append("</clic:MCCustomerPhoneNumber>");
	request.append("<clic:MCConnectionData>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CONNECTION_DATA));
	request.append("</clic:MCConnectionData>");
	request.append("<clic:ExternalRefID>");
	request.append(getParameterValue(EnumProcessTaskEx.EXTERNAL_REF_ID));
	request.append("</clic:ExternalRefID>");
	request.append("<clic:MCBillingAccountInfo>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_BILLING_ACCOUNT_INFO));
	request.append("</clic:MCBillingAccountInfo>");
	request.append("<clic:MCConnectionData>");
	request.append(task.getmCConnectionData());
	request.append("</clic:MCConnectionData>");
	if (task.getContractType() != null) {
	    request.append("<clic:ContractType>");
	    request.append(task.getContractType().getName());
	    request.append("</clic:ContractType>");
	}

	request.append("<clic:MCMVServices>");
	if (getParameterValue(EnumProcessTaskEx.MC_SERVICE_SIGN_CONTRACT) != null
		&& !getParameterValue(EnumProcessTaskEx.MC_SERVICE_SIGN_CONTRACT).isEmpty()) {
	    request.append("<clic:ExternalRefID>");
	    request.append(getParameterValue(EnumProcessTaskEx.MC_SERVICE_SIGN_CONTRACT));
	    request.append("</clic:ExternalRefID>");
	}
	request.append("</clic:MCMVServices>");

	if (task.getBuildingType() != null) {
	    request.append("<clic:MCBuildingType>");
	    request.append(task.getBuildingType());
	    request.append("</clic:MCBuildingType>");
	}
    }

    /**
     * Fill task attributes in request for edit action
     * 
     * @param parameters
     * @param request
     */
    private void addEditTask(Map<EnumProcessTaskEx, Object> params, StringBuilder request, ProcessTaskExDTO task) {

	TimeZone localTimeZone = TimeZone.getTimeZone(parameters.get(EnumProcessTaskEx.TIME_ZONE).toString());

	String earlyDate = getParameterValue(EnumProcessTaskEx.EARLY_START, localTimeZone);
	String appointmentStart = getParameterValue(EnumProcessTaskEx.APPOINTMENT_START);
	String appointmentFinish = getParameterValue(EnumProcessTaskEx.APPOINTMENT_FINISH);

	String dueDate = null;

	if (StringUtils.isNotEmpty(appointmentFinish)) {
	    dueDate = appointmentFinish;
	} else {
	    dueDate = earlyDate;
	}

	request.append("<clic:CallID>");
	request.append(getParameterValue(EnumProcessTaskEx.CALL_ID));
	request.append("</clic:CallID>");
	request.append("<clic:Number>");
	request.append(getParameterValue(EnumProcessTaskEx.NUMBER));
	request.append("</clic:Number>");
	request.append("<clic:Priority>");
	request.append(getParameterValue(EnumProcessTaskEx.PRIORITY));
	request.append("</clic:Priority>");
	request.append("<clic:Duration>");
	request.append(getParameterValue(EnumProcessTaskEx.DURATION));
	request.append("</clic:Duration>");
	request.append("<clic:EarlyStart>");
	request.append(earlyDate);
	request.append("</clic:EarlyStart>");
	request.append("<clic:DueDate>");
	request.append(dueDate);
	request.append("</clic:DueDate>");
	request.append("<clic:OpenDate>");
	request.append(getParameterValue(EnumProcessTaskEx.OPEN_DATE, localTimeZone));
	request.append("</clic:OpenDate>");
	request.append("<clic:Area>");
	request.append(getParameterValue(EnumProcessTaskEx.AREA));
	request.append("</clic:Area>");
	request.append("<clic:Region>");
	request.append("<clic:Name>");
	request.append(getParameterValue(EnumProcessTaskEx.REGION_NAME));
	request.append("</clic:Name>");
	request.append("</clic:Region>");
	request.append("<clic:District>");
	request.append(getParameterValue(EnumProcessTaskEx.DISTRICT));
	request.append("</clic:District>");
	request.append("<clic:Street>");
	request.append(getParameterValue(EnumProcessTaskEx.STREET));
	request.append("</clic:Street>");
	request.append("<clic:City>");
	request.append(getParameterValue(EnumProcessTaskEx.CITY));
	request.append("</clic:City>");
	request.append("<clic:CountryID/>");
	request.append("<clic:TaskTypeCategory>");
	request.append(getParameterValue(EnumProcessTaskEx.TASK_TYPE_CATEGORY));
	request.append("</clic:TaskTypeCategory>");
	request.append("<clic:TaskType>");
	request.append(getParameterValue(EnumProcessTaskEx.TASK_TYPE));
	request.append("</clic:TaskType>");
	request.append("<clic:Latitude>");
	request.append(task.getNodo().getLatitude());
	request.append("</clic:Latitude>");
	request.append("<clic:Longitude>");
	request.append(task.getNodo().getLongitude());
	request.append("</clic:Longitude>");
	request.append("<clic:AppointmentStart>");
	request.append(appointmentStart);
	request.append("</clic:AppointmentStart>");
	request.append("<clic:AppointmentFinish>");
	request.append(appointmentFinish);
	request.append("</clic:AppointmentFinish>");
	request.append("<clic:ExternalRefID>");
	request.append(getParameterValue(EnumProcessTaskEx.EXTERNAL_REF_ID));
	request.append("</clic:ExternalRefID>");
	request.append("<clic:Customer>");
	request.append(getParameterValue(EnumProcessTaskEx.CUSTOMER));
	request.append("</clic:Customer>");
	if (task.getContractType() != null) {
	    request.append("<clic:ContractType>");
	    request.append(task.getContractType().getName());
	    request.append("</clic:ContractType>");
	}
	request.append("<clic:NumberOfRequiredEngineers>");
	request.append(getParameterValue(EnumProcessTaskEx.NUMBER_OF_REQ_ENGINEERS));
	request.append("</clic:NumberOfRequiredEngineers>");
	request.append("<clic:ContactPhoneNumber>");
	request.append(getParameterValue(EnumProcessTaskEx.CONTACT_PHONE_NUMBER));
	request.append("</clic:ContactPhoneNumber>");
	request.append("<clic:ContactName>");
	request.append(getParameterValue(EnumProcessTaskEx.CONTACT_NAME));
	request.append("</clic:ContactName>");
	request.append("<clic:MCContactEmail>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CONTACT_EMAIL));
	request.append("</clic:MCContactEmail>");
	request.append("<clic:RequiredCrewSize>");
	request.append(getParameterValue(EnumProcessTaskEx.REQUIRED_CREW_SIZE));
	request.append("</clic:RequiredCrewSize>");
	request.append("<clic:MCWorkPackageDescription>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_WORK_PACKAGE_DESCRIPTION));
	request.append("</clic:MCWorkPackageDescription>");
	request.append("<clic:MCComment>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_COMMENT));
	request.append("</clic:MCComment>");
	request.append("<clic:MCCustomerCode>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CUSTOMER_CODE));
	request.append("</clic:MCCustomerCode>");
	request.append("<clic:MCCustomerPhoneNumber>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CUSTOMER_PHONE_NUMBER));
	request.append("</clic:MCCustomerPhoneNumber>");
	request.append("<clic:MCConnectionData>");
	request.append(getParameterValue(EnumProcessTaskEx.MC_CONNECTION_DATA));
	request.append("</clic:MCConnectionData>");
	request.append("<clic:Comment>");
	request.append(getParameterValue(EnumProcessTaskEx.COMMENT));
	request.append("</clic:Comment>");
	if (task.getBuildingType() != null) {
	    request.append("<clic:MCBuildingType>");
	    request.append(task.getBuildingType());
	    request.append("</clic:MCBuildingType>");
	}
    }

    /**
     * Fill task attributes in request for cancel action
     * 
     * @param parameters
     * @param request
     */
    private void addCancelTask(Map<EnumProcessTaskEx, Object> params, StringBuilder request) {
	request.append("<clic:CallID>");
	request.append(getParameterValue(EnumProcessTaskEx.CALL_ID));
	request.append("</clic:CallID>");
	request.append("<clic:Number>");
	request.append(getParameterValue(EnumProcessTaskEx.NUMBER));
	request.append("</clic:Number>");
	request.append("<clic:Area>");
	request.append(getParameterValue(EnumProcessTaskEx.AREA));
	request.append("</clic:Area>");
	request.append("<clic:Region>");
	request.append("<clic:Name>");
	request.append(getParameterValue(EnumProcessTaskEx.REGION_NAME));
	request.append("</clic:Name>");
	request.append("</clic:Region>");
	request.append("<clic:District>");
	request.append(getParameterValue(EnumProcessTaskEx.DISTRICT));
	request.append("</clic:District>");
	request.append("<clic:Street>");
	request.append(getParameterValue(EnumProcessTaskEx.STREET));
	request.append("</clic:Street>");
	request.append("<clic:City>");
	request.append(getParameterValue(EnumProcessTaskEx.CITY));
	request.append("</clic:City>");
	request.append("<clic:CountryID/>");
	request.append("<clic:Status>Cancelado</clic:Status>");
	request.append("<clic:CancellationReason>");
	request.append("<clic:Name>");
	request.append(getParameterValue(EnumProcessTaskEx.CANCELLATION_REASON));
	request.append("</clic:Name>");
	request.append("</clic:CancellationReason>");
    }

    /**
     * Gets parameter string value in parameters map
     * 
     * @param key
     * @return
     */
    private String getParameterValue(EnumProcessTaskEx key) {

	if (parameters.get(key) != null) {
	    if (parameters.get(key) instanceof String)
		return parameters.get(key).toString();

	    if (parameters.get(key) instanceof Long)
		return ((Long) parameters.get(key)).toString();

	    if (parameters.get(key) instanceof Date) {

		final Date d2 = (Date) parameters.get(key);
		logger.debug("Get Date Parameter Value");
		return DateFormatUtils.format(d2, DATE_FORMAT);
	    }
	}

	return "";
    }

    /**
     * Gets parameter string value in parameters map
     * 
     * @param key
     * @return
     */
    private String getParameterValue(EnumProcessTaskEx key, TimeZone localTimeZone) {

	if (parameters.get(key) != null) {

	    if (parameters.get(key) instanceof Date) {

		final Date d2 = (Date) parameters.get(key);
		logger.debug("Date local time zone " + d2.toString());

		if (EnumProcessTaskEx.OPEN_DATE.equals(key))
		    return DateFormatUtils.format(d2, GMT_DATE_FORMAT, localTimeZone);
		else
		    return DateFormatUtils.format(d2, DATE_FORMAT, localTimeZone);
	    }
	}

	return "";
    }

    /**
     * Gets the error message with action in progress
     * 
     * @param action
     * @return
     */
    private String getErrorMessage(EnumActionTypeSyncPTE action) {

	return "Error in action " + action + " from ProcessTaskEx.";
    }
}
