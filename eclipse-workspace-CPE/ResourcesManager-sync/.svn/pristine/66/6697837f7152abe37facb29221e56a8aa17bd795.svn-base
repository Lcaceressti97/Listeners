package com.millicom.rm.sync.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.dto.TaskTypeMaterialSyncDTO;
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
 * TaskTypeMaterialService.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 15-jul-2016 0:57:40 2016
 */
public class TaskTypeMaterialService implements ISyncService {
	
	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->MCPartsRequired clic";
	private static final String START_LOG_TIME_DELETE = "call delete ExecuteMultipleOperations->MCPartsRequired clic";
	private static final String START_LOG_TIME_EDIT = "call edit ExecuteMultipleOperations->MCPartsRequired clic";
	private static final String START_LOG_TIME_CREATE = "call create ExecuteMultipleOperations->MCPartsRequired clic";

	/** The logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(TaskTypeService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(TaskStatusService.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.sync.ISyncService#create(java.util.Map)
	 */
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		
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

			String createdDate = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);

		

			TaskTypeMaterialSyncDTO taskTypeMaterialSyncDTO = (TaskTypeMaterialSyncDTO) SyncUtils
					.getParameterValue(parameters, SyncParameterKey.TASK_TYPE_MATERIAL);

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

			request.append("<clic:MCPartsRequired>");

			request.append("<clic:ExternalRefID>");
			request.append(taskTypeMaterialSyncDTO.getExternalRefId());
			request.append("</clic:ExternalRefID>");

			request.append("<clic:ID>");
			request.append(taskTypeMaterialSyncDTO.getMaterialCode());
			request.append("</clic:ID>");

			request.append("<clic:Description>");
			request.append(taskTypeMaterialSyncDTO.getDescription());
			request.append("</clic:Description>");

			request.append("<clic:Quantity>");
			request.append(taskTypeMaterialSyncDTO.getQuantity());
			request.append("</clic:Quantity>");

			request.append("<clic:Unit>");
			request.append(taskTypeMaterialSyncDTO.getUnit());
			request.append("</clic:Unit>");

			request.append("<clic:PartType>");
			request.append("<clic:Name>");
			request.append(taskTypeMaterialSyncDTO.getPartType());
			request.append("</clic:Name>");
			request.append("</clic:PartType>");

			request.append("</clic:MCPartsRequired>");

			request.append("</clic:Object>");

			request.append("</clic:Operation>");

			request.append("</clic:Operations>");
			request.append("<clic:OneTransaction>true</clic:OneTransaction>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			InputStream is = new ByteArrayInputStream(request.toString().getBytes());

			MimeHeaders headers = new MimeHeaders();
			headers.addHeader("content-type", "text/xml");

			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(
					headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error creating the task type material. " + "faultCode = "
						+ faultCode + " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error creating the task type material. "
							+ "The key of the task type material was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the task type material", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the task type material", e);
			throw new SyncConnectionException("SOAP error creating the task type material", e);
		} catch (Exception e) {
			logger.error("Error creating the task type material", e);
			throw new UnexpectedException("Unexpected exception", e);
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.sync.ISyncService#edit(java.util.Map)
	 */
	@Override
	public SyncResponseDTO edit(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_EDIT);
		
		SOAPConnectionFactory sfc;

		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());

		try {

			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);

			StringBuilder uuid = new StringBuilder().append(Calendar.getInstance().getTimeInMillis()).append(
					UUID.randomUUID().toString());

			TaskTypeMaterialSyncDTO taskTypeMaterialSyncDTO = (TaskTypeMaterialSyncDTO) SyncUtils
					.getParameterValue(parameters, SyncParameterKey.TASK_TYPE_MATERIAL);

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

			request.append("<clic:MCPartsRequired>");

			request.append("<clic:ExternalRefID>");
			request.append(taskTypeMaterialSyncDTO.getTaskTypeId() + uuid.toString());
			request.append("</clic:ExternalRefID>");

			request.append("<clic:ID>");
			request.append(taskTypeMaterialSyncDTO.getMaterialCode());
			request.append("</clic:ID>");

			request.append("<clic:Description>");
			request.append(taskTypeMaterialSyncDTO.getDescription());
			request.append("</clic:Description>");

			request.append("<clic:Quantity>");
			request.append(taskTypeMaterialSyncDTO.getQuantity());
			request.append("</clic:Quantity>");

			request.append("<clic:Unit>");
			request.append(taskTypeMaterialSyncDTO.getUnit());
			request.append("</clic:Unit>");

			request.append("<clic:PartType>");
			request.append("<clic:Name>");
			request.append(taskTypeMaterialSyncDTO.getPartType());
			request.append("</clic:Name>");
			request.append("</clic:PartType>");

			request.append("</clic:MCPartsRequired>");

			request.append("</clic:Object>");

			request.append("</clic:Operation>");

			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			InputStream is = new ByteArrayInputStream(request.toString().getBytes());

			MimeHeaders headers = new MimeHeaders();
			headers.addHeader("content-type", "text/xml");

			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(
					headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the task type material. " + "faultCode = "
						+ faultCode + " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error updating the task type material. "
							+ "The key of the task type material was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the task type material", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the task type material", e);
			throw new SyncConnectionException("SOAP error updating the task type material", e);
		} catch (Exception e) {
			logger.error("Error updating the task type material", e);
			throw new UnexpectedException("Unexpected exception", e);
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.sync.ISyncService#delete(java.util.Map)
	 */
	@Override
	public SyncResponseDTO delete(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.sync.ISyncService#getData(java.util.Map)
	 */
	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		
		return null;
	}

}
