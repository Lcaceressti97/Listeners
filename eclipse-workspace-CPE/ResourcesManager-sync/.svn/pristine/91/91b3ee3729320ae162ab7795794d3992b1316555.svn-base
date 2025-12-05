package com.millicom.rm.sync.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.jdom2.Element;
import org.jdom2.Namespace;
import org.jdom2.input.DOMBuilder;
import org.w3c.dom.Document;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumClosingReasonType;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.sync.util.SyncUtils;

/**
 * @author stefanini
 *
 */
public final class ClosingReasonService implements ISyncService{
	
	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->ClosingReason clic";
	private static final String START_LOG_TIME_DELETE = "call delete ExecuteMultipleOperations->ClosingReason clic";
	private static final String START_LOG_TIME_EDIT = "call edit ExecuteMultipleOperations->ClosingReason clic";
	private static final String START_LOG_TIME_CREATE = "call create ExecuteMultipleOperations->ClosingReason clic";

	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ClosingReasonService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(ClosingReasonService.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.sync.ISyncService#create(java.util.HashMap)
	 */
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException,UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_CREATE);

		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());

		SOAPConnectionFactory sfc;
		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
			
			Long closingReasonType = (Long) SyncUtils.getParameterValue(parameters, SyncParameterKey.CLOSING_REASON_TYPE);
			
			String parentTaskTypeKey = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.PARENT_TASK_TYPE_KEY);
			
			String parentTaskTypeName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.PARENT_TASK_TYPE_NAME);

			String closingReasonName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.CLOSING_REASON_NAME);
			
			StringBuilder request = new StringBuilder();
			request.append("<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append("<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append("<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append("<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
			request.append(nonce);
			request.append("</wsse:Nonce>");
			request.append("<wsu:Created>");
			request.append(createdDate);
			request.append("</wsu:Created>");
			request.append("</wsse:UsernameToken>");
			request.append("</wsse:Security>");
			request.append("</soapenv:Header>");
			request.append("<soapenv:Body>");
			request.append("<clic:ExecuteMultipleOperations>");
			
			request.append("<clic:Operations>");
			request.append("<clic:Operation>");
			request.append("<clic:Action>");
			request.append("Create");
			request.append("</clic:Action>");
			request.append("<clic:Object>");
			
			String openObjectName = null;
			String closeObjectName = null;
			
			if(closingReasonType.longValue() == EnumClosingReasonType.CANCELLATION_REASON.getType().longValue()){
				openObjectName = "<clic:CancellationReason>";
				closeObjectName = "</clic:CancellationReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.REJECTION_REASON.getType().longValue()){
				openObjectName = "<clic:RejectionReason>";
				closeObjectName = "</clic:RejectionReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.INCOMPLETE_REASON.getType().longValue()){
				openObjectName = "<clic:IncompleteReason>";
				closeObjectName = "</clic:IncompleteReason>";
			} else if(closingReasonType.longValue() == EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				openObjectName = "<clic:MCCauseReasons>";
				closeObjectName = "</clic:MCCauseReasons>";
			}
			
			request.append(openObjectName);
			request.append("<clic:Name>");
			request.append(closingReasonName);
			request.append("</clic:Name>");
			
			
			if(parentTaskTypeKey.equals("-1") && closingReasonType.longValue() != EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				request.append("<clic:ParentTaskType Key=\"");
				request.append(parentTaskTypeKey);
				request.append("\">");				
				request.append("</clic:ParentTaskType>");
			}else if(closingReasonType.longValue() != EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				request.append("<clic:ParentTaskType>");
				request.append("<clic:Name>");
				request.append(parentTaskTypeName);
				request.append("</clic:Name>");
				request.append("</clic:ParentTaskType>");
			}
		
			request.append(closeObjectName);
			request.append("</clic:Object>");
			request.append("</clic:Operation>");
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			InputStream is = new ByteArrayInputStream(request.toString().getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error creating the closing reason. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error creating the closing reason. "
							+ "The key of the closing reason was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the closing reason",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the closing reason",e);
			throw new SyncConnectionException("SOAP error creating the closing reason", e);
		} catch (Exception e) {
			logger.error("Error creating the closing reason",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.sync.ISyncService#update(java.util.HashMap)
	 */
	@Override
	public SyncResponseDTO edit(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_EDIT);
		
		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());

		try {
			SOAPConnectionFactory sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);

			String key = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.KEY);

			String closingReasonName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.CLOSING_REASON_NAME);
			
			Long closingReasonType = (Long) SyncUtils.getParameterValue(parameters, SyncParameterKey.CLOSING_REASON_TYPE);
			
			String parentTaskTypeKey = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.PARENT_TASK_TYPE_KEY);
			
			String parentTaskTypeName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.PARENT_TASK_TYPE_NAME);

			StringBuilder request = new StringBuilder();

			request.append("<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append("<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append("<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append("<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
			request.append(nonce);
			request.append("</wsse:Nonce>");
			request.append("<wsu:Created>");
			request.append(createdDate);
			request.append("</wsu:Created>");
			request.append("</wsse:UsernameToken>");
			request.append("</wsse:Security>");
			request.append("</soapenv:Header>");
			request.append("<soapenv:Body>");
			request.append("<clic:ExecuteMultipleOperations>");
			request.append("<clic:Operations>");
			request.append("<clic:Operation>");
			request.append("<clic:Action>");
			request.append("Update");
			request.append("</clic:Action>");
			request.append("<clic:Object>");
			
			String openObjectName = null;
			String closeObjectName = null;
			
			if(closingReasonType.longValue() == EnumClosingReasonType.CANCELLATION_REASON.getType().longValue()){
				openObjectName = "<clic:CancellationReason>";
				closeObjectName = "</clic:CancellationReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.REJECTION_REASON.getType().longValue()){
				openObjectName = "<clic:RejectionReason>";
				closeObjectName = "</clic:RejectionReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.INCOMPLETE_REASON.getType().longValue()){
				openObjectName = "<clic:IncompleteReason>";
				closeObjectName = "</clic:IncompleteReason>";
			} else if(closingReasonType.longValue() == EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				openObjectName = "<clic:MCCauseReasons>";
				closeObjectName = "</clic:MCCauseReasons>";
			}			
			
			request.append(openObjectName);
			request.append("<clic:Key>");
			request.append(key);
			request.append("</clic:Key>");
			request.append("<clic:Name>");
			request.append(closingReasonName);
			request.append("</clic:Name>");
			
			if(parentTaskTypeKey.equals("-1")  && closingReasonType.longValue() != EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				request.append("<clic:ParentTaskType Key=\"");
				request.append(parentTaskTypeKey);
				request.append("\">");				
				request.append("</clic:ParentTaskType>");
			}else if(closingReasonType.longValue() != EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				request.append("<clic:ParentTaskType>");
				request.append("<clic:Name>");
				request.append(parentTaskTypeName);
				request.append("</clic:Name>");
				request.append("</clic:ParentTaskType>");
			}
			request.append(closeObjectName);
			request.append("</clic:Object>");
			request.append("</clic:Operation>");
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			InputStream is = new ByteArrayInputStream(request.toString().getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);
			
			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			XPath xPath = XPathFactory.newInstance().newXPath();
			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String keyUpdated = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error deleting the closing reason. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyUpdated);
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the closing reason",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the closing reason",e);
			throw new SyncConnectionException("SOAP error updating the closing reason", e);
		} catch (Exception e) {
			logger.error("Error updating the closing reason",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return response;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.sync.ISyncService#delete(java.util.HashMap)
	 */
	@Override
	public SyncResponseDTO delete(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_DELETE);
		
		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());
		try {
			SOAPConnectionFactory sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);

			Long closingReasonType = (Long) SyncUtils.getParameterValue(parameters, SyncParameterKey.CLOSING_REASON_TYPE);
			
			String name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CLOSING_REASON_NAME);
			

			StringBuilder request = new StringBuilder();

			request.append("<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append("<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append("<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append("<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
			request.append(nonce);
			request.append("</wsse:Nonce>");
			request.append("<wsu:Created>");
			request.append(createdDate);
			request.append("</wsu:Created>");
			request.append("</wsse:UsernameToken>");
			request.append("</wsse:Security>");
			request.append("</soapenv:Header>");
			request.append("<soapenv:Body>");
			request.append("<clic:ExecuteMultipleOperations>");
			request.append("<clic:Operations>");
			request.append("<clic:Operation>");
			request.append("<clic:Action>");
			request.append("Delete");
			request.append("</clic:Action>");
			request.append("<clic:Object>");
			
			String openObjectName = null;
			String closeObjectName = null;
			
			if(closingReasonType.longValue() == EnumClosingReasonType.CANCELLATION_REASON.getType().longValue()){
				openObjectName = "<clic:CancellationReason>";
				closeObjectName = "</clic:CancellationReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.REJECTION_REASON.getType().longValue()){
				openObjectName = "<clic:RejectionReason>";
				closeObjectName = "</clic:RejectionReason>"; 
			}else if(closingReasonType.longValue() == EnumClosingReasonType.INCOMPLETE_REASON.getType().longValue()){
				openObjectName = "<clic:IncompleteReason>";
				closeObjectName = "</clic:IncompleteReason>";
			} else if(closingReasonType.longValue() == EnumClosingReasonType.SOLUTION_REASON.getType().longValue()){
				openObjectName = "<clic:MCCauseReasons>";
				closeObjectName = "</clic:MCCauseReasons>";
			}			
			
			request.append(openObjectName);
			request.append("<clic:Name>");
			request.append(name);
			request.append("</clic:Name>");
			request.append(closeObjectName);
			request.append("</clic:Object>");
			request.append("</clic:Operation>");
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String string = request.toString();
			
			logger.debug("Request to click \n"+string);
			
			InputStream is = new ByteArrayInputStream(string.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);

			Document documentResponse = SyncUtils.getDocument(soapResponse);

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String keyDeleted = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error deleting the closing reason. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyDeleted);
			}
		} catch (SyncActionException e) {
			logger.error("Error deleting the closing reason",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the closing reason",e);
			throw new SyncConnectionException("SOAP error deleting the closing reason", e);
		} catch (Exception e) {
			logger.error("Error deleting the closing reason",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.sync.ISyncService#getData(java.util.HashMap)
	 */
	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException{
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_GET_DATA);
		
		logger.info("Getting the information of closing reason");
		
		List<SyncResponseDTO> responseList = new ArrayList<SyncResponseDTO>();
		
	
		try {
			List<SyncResponseDTO> cancellationList = executeClosingReason(parameters,SyncParameterKey.CANCELLATION_REASON);
			List<SyncResponseDTO> rejectionList = executeClosingReason(parameters,SyncParameterKey.REJECTION_REASON);
			List<SyncResponseDTO> incompleteList = executeClosingReason(parameters,SyncParameterKey.INCOMPLETE_REASON);
			List<SyncResponseDTO> solutionReason = executeClosingReason(parameters,SyncParameterKey.SOLUTION_REASON);
			
			responseList.addAll(cancellationList);
			responseList.addAll(rejectionList);
			responseList.addAll(incompleteList);
			responseList.addAll(solutionReason);
			

		} catch (SyncActionException e) {
			logger.error("Error getting the task type category",e);
			throw e;
		}catch (Exception e) {
			logger.error("Error getting the task type category",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return responseList;
	}
	
	/**
	 * 
	 * @param parameters
	 * @param type
	 * @return
	 * @throws SyncActionException
	 * @throws SyncConnectionException
	 * @throws UnexpectedException
	 */
	private List<SyncResponseDTO> executeClosingReason(Map<String, Object> parameters, String type) throws SyncActionException, SyncConnectionException, UnexpectedException{
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_GET_DATA);
		
		List<SyncResponseDTO> responseList = new ArrayList<SyncResponseDTO>();
		
		SOAPConnectionFactory sfc;
		
		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT_GET);	
			

			StringBuilder request = new StringBuilder();
			request.append("<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append("<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append("<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append("<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
			request.append(nonce);
			request.append("</wsse:Nonce>");
			request.append("<wsu:Created>");
			request.append(createdDate);
			request.append("</wsu:Created>");
			request.append("</wsse:UsernameToken>");
			request.append("</wsse:Security>");
			request.append("</soapenv:Header>");
			request.append("<soapenv:Body>");
			request.append("<clic:GetDictionaryItem>");
			request.append("<clic:DictionaryTypes>");
			request.append("<clic:Item Name=\"");
			request.append(type);
			request.append("\"/>");
			request.append("</clic:DictionaryTypes>");
			request.append("</clic:GetDictionaryItem>");			
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			InputStream is = new ByteArrayInputStream(request.toString().getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);			

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error getting the task type category. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				
				DOMBuilder in = new DOMBuilder();
				org.jdom2.Document jdomDoc = in.build(documentResponse);
				
				Element root = jdomDoc.getRootElement();  
				
				Namespace nameSpace = Namespace.getNamespace("s", "http://schemas.xmlsoap.org/soap/envelope/");
				Element body = root.getChild("Body",nameSpace);					
				Element getDictionaryItemResponse = null;				
				for(Element e : body.getChildren()){
					getDictionaryItemResponse = e;
				}				
				Element dictionaryItems =null;				
				for(Element e : getDictionaryItemResponse.getChildren()){
					dictionaryItems = e;
				}		
				for(Element e : dictionaryItems.getChildren()){					
					SyncResponseDTO dto = new SyncResponseDTO();
					dto.setParams(new HashMap<String, Object>());
					for(Element object : e.getChildren()){
						
						if(object.getName().equals("Key")){
							dto.getParams().put(SyncParameterKey.RESPONSE_KEY, Long.parseLong(String.valueOf(object.getValue())));
						}
						if(object.getName().equals("Revision")){
							dto.getParams().put(SyncParameterKey.RESPONSE_REVISION, Integer.parseInt(String.valueOf(object.getValue())));
						}
						if(object.getName().equals("Name")){
							dto.getParams().put(SyncParameterKey.RESPONSE_NAME, String.valueOf(object.getValue()));
						}
						if(object.getName().equals("ParentTaskType")){
							dto.getParams().put(SyncParameterKey.RESPONSE_PARENT_TASK_TYPE, Long.parseLong(String.valueOf(object.getAttributeValue("Key"))));
						}	
					}
					dto.getParams().put(SyncParameterKey.RESPONSE_CLOSING_REASON_TYPE, type);
					
					responseList.add(dto);
				}			
			}

		} catch (SyncActionException e) {
			logger.error("Error getting the task type category",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the task type category",e);
			throw new SyncConnectionException("SOAP error getting the task type category", e);
		} catch (Exception e) {
			logger.error("Error getting the task type category",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return responseList;
	}

}
