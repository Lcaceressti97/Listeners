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
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang.StringUtils;
import org.jdom2.Element;
import org.jdom2.Namespace;
import org.jdom2.input.DOMBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.dto.TaskTypeCategoryDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.sync.util.SyncUtils;

public final class LaborTypeService implements ISyncService {

	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->MCLaboresType clic";
	private static final String START_LOG_TIME_DELETE = "call delete ExecuteMultipleOperations->MCLaboresType clic";
	private static final String START_LOG_TIME_EDIT = "call edit ExecuteMultipleOperations->MCLaboresType clic";
	private static final String START_LOG_TIME_CREATE = "call create ExecuteMultipleOperations->MCLaboresType clic";
	
	/**
	 * logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(LaborTypeService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(LaborTypeService.class);
	
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_CREATE);

		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());

		try {
			SOAPConnection connection = SOAPConnectionFactory.newInstance().createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
			
			String name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_NAME);
			String code = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_CODE);
			String country = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_COUNTRY);
			
			@SuppressWarnings("unchecked")
			List<TaskTypeCategoryDTO> taskTypeCategory = (ArrayList<TaskTypeCategoryDTO>) 
					SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY);
			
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
			
			for(TaskTypeCategoryDTO category : taskTypeCategory){
				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Create");
				request.append("</clic:Action>");
				request.append("<clic:Object>");
				request.append("<clic:MCLaboresType>");
				request.append("<clic:Name>");
				request.append(name);
				request.append("</clic:Name>");
				request.append("<clic:Code>");
				request.append(code);
				request.append("</clic:Code>");
				request.append("<clic:Country>");
				request.append(country);
				request.append("</clic:Country>");
				
				request.append("<clic:TaskTypeCategory>");
				request.append(category.getName());
				request.append("</clic:TaskTypeCategory>");
				
				request.append("<clic:ExternalRefID>");
				request.append(category.getExternalRefID());
				request.append("</clic:ExternalRefID>");
				request.append("</clic:MCLaboresType>");
				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}
			
			request.append("</clic:Operations>");
			request.append("<clic:OneTransaction>true</clic:OneTransaction>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			logger.debug("Create request to clic "+requestString);
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			
			NodeList result1 = (NodeList) xPath.evaluate("//*[local-name()='ObjectReference']/@Key",
					documentResponse, XPathConstants.NODESET);
			NodeList result2 = (NodeList) xPath.evaluate("//*[local-name()='ObjectReference']/text()",
					documentResponse, XPathConstants.NODESET);
			
			Map<String, String> keys = new HashMap<String, String>();
			String externalRefID, key;
			
			for(int i = 0; i < result1.getLength(); i++){
				key = result1.item(i).getNodeValue();
				externalRefID = result2.item(i).getNodeValue();
				
				keys.put(externalRefID, key);
			}
			
			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error creating the labor type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (!keys.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, keys);
				} else {
					throw new SyncActionException("Error creating the labor type. "
							+ "The key of the labor type was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the labor type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the labor type",e);
			throw new SyncConnectionException("SOAP error creating the labor type", e);
		} catch (Exception e) {
			logger.error("Error creating the labor type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	@Override
	public SyncResponseDTO edit(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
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

			String name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_NAME);
			String code = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_CODE);
			String country = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_COUNTRY);
			
			@SuppressWarnings("unchecked")
			List<TaskTypeCategoryDTO> taskTypeCategoryTmp = (ArrayList<TaskTypeCategoryDTO>) 
					SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY);
			
			logger.debug("TaskTypeToAddTemp "+ReflectionUtil.toStringList(taskTypeCategoryTmp));

			List<TaskTypeCategoryDTO> taskTypeCategoryToAdd = new ArrayList<TaskTypeCategoryDTO>();
			List<SyncResponseDTO> responseData = getData(parameters);
			logger.debug("SyncResponseDTOClick "+ReflectionUtil.toStringList(responseData));
			
			SyncResponseDTO currentSyncResponseDto = null;
			
			for (TaskTypeCategoryDTO taskTypeCategoryDTO : taskTypeCategoryTmp) {
				
				for (SyncResponseDTO syncResponseDTO : responseData) {
					
					String laborTypeCode = (String)syncResponseDTO.getParams().get(SyncParameterKey.RESPONSE_CODE);
					String laborTypeName = (String)syncResponseDTO.getParams().get(SyncParameterKey.RESPONSE_NAME);
					
					if(StringUtils.equals(laborTypeCode, code)){
						currentSyncResponseDto = syncResponseDTO;
						List<Map<String, Object>> categoriesClick = (List<Map<String, Object>>)
								currentSyncResponseDto.getParams().get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY);
						Boolean existInClick = Boolean.FALSE;
						
						for (Map<String, Object> map : categoriesClick) {
							
							String catName = (String)map.get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME);
							
							if(StringUtils.equals(taskTypeCategoryDTO.getName(), catName)){
								existInClick = Boolean.TRUE;
								break;
							}
						}
						
						if(!existInClick || (!StringUtils.equals(laborTypeName, name))){
							taskTypeCategoryToAdd.add(taskTypeCategoryDTO);
						}
						
						break;
					}
				}
				
			}
			
			logger.debug("TaskTypeToAddToClick "+ReflectionUtil.toStringList(taskTypeCategoryToAdd));

			
			@SuppressWarnings("unchecked")
			List<TaskTypeCategoryDTO> taskTypeCategoryDelete = (ArrayList<TaskTypeCategoryDTO>) 
					SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY_DELETE);
			
			
			
			if (currentSyncResponseDto != null) {
				
				List<Map<String, Object>> categoriesClick = (List<Map<String, Object>>) currentSyncResponseDto.getParams().get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY);
				
				for (TaskTypeCategoryDTO taskTypeCategoryDTO : taskTypeCategoryDelete) {

					for (Map<String, Object> map : categoriesClick) {

						String catName = (String) map
								.get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME);

						if (StringUtils.equals(taskTypeCategoryDTO.getName(),
								catName)) {
							taskTypeCategoryDTO.setKey((String) map
									.get(SyncParameterKey.RESPONSE_KEY));
							taskTypeCategoryDTO
									.setExternalRefID((String) map
											.get(SyncParameterKey.RESPONSE_EXTERNAL_REF_ID));
							break;
						}
					}
				}
			}
			
			
			if(taskTypeCategoryToAdd.isEmpty() && taskTypeCategoryDelete.isEmpty()){
				
				if (currentSyncResponseDto != null) {
					
					Map<String, String> keys = new HashMap<String, String>();
					
					List<Map<String, Object>> categoriesClickToValidate = (List<Map<String, Object>>) currentSyncResponseDto
							.getParams()
							.get(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY);
					
					for (Map<String, Object> map : categoriesClickToValidate) {
						String externalRefID = (String) map
								.get(SyncParameterKey.RESPONSE_EXTERNAL_REF_ID);
						String key = (String) map
								.get(SyncParameterKey.RESPONSE_KEY);

						keys.put(externalRefID, key);
					}
					
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, keys);
				}
				
				return response;
			}
			
			StringBuilder request = new StringBuilder();
			request.append("<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append("<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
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
			
			for(TaskTypeCategoryDTO category : taskTypeCategoryToAdd){
				if(category.getKey() == null || category.getKey().isEmpty()){
					request.append("<clic:Operation>");
					request.append("<clic:Action>");
					request.append("Create");
					request.append("</clic:Action>");
					request.append("<clic:Object>");
					request.append("<clic:MCLaboresType>");
					request.append("<clic:Name>");
					request.append(name);
					request.append("</clic:Name>");
					request.append("<clic:Code>");
					request.append(code);
					request.append("</clic:Code>");
					request.append("<clic:Country>");
					request.append(country);
					request.append("</clic:Country>");
					request.append("<clic:TaskTypeCategory>");
					request.append(category.getName());
					request.append("</clic:TaskTypeCategory>");
					request.append("<clic:ExternalRefID>");
					request.append(category.getExternalRefID());
					request.append("</clic:ExternalRefID>");
					request.append("</clic:MCLaboresType>");
					request.append("</clic:Object>");
					request.append("</clic:Operation>");
				} else{
					request.append("<clic:Operation>");
					request.append("<clic:Action>");
					request.append("Update");
					request.append("</clic:Action>");
					request.append("<clic:Object>");
					request.append("<clic:MCLaboresType>");
					request.append("<clic:Key>");
					request.append(category.getKey());
					request.append("</clic:Key>");
					request.append("<clic:Name>");
					request.append(name);
					request.append("</clic:Name>");
					request.append("</clic:MCLaboresType>");
					request.append("</clic:Object>");
					request.append("</clic:Operation>");
				}
			}
			
			for(TaskTypeCategoryDTO category : taskTypeCategoryDelete){
				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Delete");
				request.append("</clic:Action>");
				request.append("<clic:Object>");
				request.append("<clic:MCLaboresType>");
				request.append("<clic:Key>");
				request.append(category.getKey());
				request.append("</clic:Key>");
				request.append("</clic:MCLaboresType>");
				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}
			
			request.append("</clic:Operations>");
			request.append("<clic:OneTransaction>true</clic:OneTransaction>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			logger.debug("Edit request to clic "+requestString);
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml; charset=utf-8");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			XPath xPath = XPathFactory.newInstance().newXPath();
			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);

			NodeList result1 = (NodeList) xPath.evaluate("//*[local-name()='ObjectReference']/@Key",
					documentResponse, XPathConstants.NODESET);
			NodeList result2 = (NodeList) xPath.evaluate("//*[local-name()='ObjectReference']/text()",
					documentResponse, XPathConstants.NODESET);
			
			Map<String, String> keys = new HashMap<String, String>();
			String externalRefID, key;
			
			for(int i = 0; i < result1.getLength(); i++){
				key = result1.item(i).getNodeValue();
				externalRefID = result2.item(i).getNodeValue();
				
				keys.put(externalRefID, key);
			}

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the labor type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keys);
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the labor type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the labor type",e);
			throw new SyncConnectionException("SOAP error updating the labor type", e);
		} catch (Exception e) {
			logger.error("Error updating the labor type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	@Override
	public SyncResponseDTO delete(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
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
			
			@SuppressWarnings("unchecked")
			List<TaskTypeCategoryDTO> taskTypeCategoryDelete = (ArrayList<TaskTypeCategoryDTO>) 
					SyncUtils.getParameterValue(parameters, SyncParameterKey.LABOR_TYPE_TASK_TYPE_CATEGORY_DELETE);
			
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
			
			for(TaskTypeCategoryDTO category : taskTypeCategoryDelete){
				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Delete");
				request.append("</clic:Action>");
				request.append("<clic:Object>");
				request.append("<clic:MCLaboresType>");
				request.append("<clic:ExternalRefID>");
				request.append(category.getExternalRefID());
				request.append("</clic:ExternalRefID>");
				request.append("</clic:MCLaboresType>");
				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}
			
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			logger.debug("Delete request to clic "+requestString);
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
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
				throw new SyncActionException("Error deleting the labor type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyDeleted);
			}
		} catch (SyncActionException e) {
			logger.error("Error deleting the labor type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the labor type",e);
			throw new SyncConnectionException("SOAP error deleting the labor type", e);
		} catch (Exception e) {
			logger.error("Error deleting the labor type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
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
			request.append("MCLaboresType");
			request.append("\"/>");
			request.append("</clic:DictionaryTypes>");
			request.append("</clic:GetDictionaryItem>");			
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			logger.debug("Request getData "+requestString);
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);			
			
			if(logger.isDebugEnabled()){
				logger.debug("Response getData "+SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error getting the labor type. " + "faultCode = " + faultCode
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
				
				Element dictionaryItems = null;				
				
				for(Element e : getDictionaryItemResponse.getChildren()){
					dictionaryItems = e;
				}		
				
				for(Element e : dictionaryItems.getChildren()){
					SyncResponseDTO dto = new SyncResponseDTO();
					dto.setParams(new HashMap<String, Object>());
					Map<String, Object> category = new HashMap<String, Object>();
					String dtoName = null;
					
					for(Element object : e.getChildren()){
						if(object.getName().equals("Revision")){
							dto.getParams().put(SyncParameterKey.RESPONSE_REVISION, Integer.parseInt(String.valueOf(object.getValue())));
						}
						
						if(object.getName().equals("Name")){
							dtoName = String.valueOf(object.getValue());
							dto.getParams().put(SyncParameterKey.RESPONSE_NAME, dtoName);
						}
						
						if(object.getName().equals("Code")){
							dto.getParams().put(SyncParameterKey.RESPONSE_CODE, String.valueOf(object.getValue()));
						}
						
						if(object.getName().equals("Key")){
							category.put(SyncParameterKey.RESPONSE_KEY, String.valueOf(object.getValue()));
						}
						
						if(object.getName().equals("TaskTypeCategory")){
							category.put(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME, String.valueOf(object.getValue()));
						}
						
						if(object.getName().equals("ExternalRefID")){
							category.put(SyncParameterKey.RESPONSE_EXTERNAL_REF_ID, String.valueOf(object.getValue()));
						}
					}
					
					SyncResponseDTO exist = null;
					for(SyncResponseDTO syncResponseDTO : responseList){
						if(syncResponseDTO.getParams().get(SyncParameterKey.RESPONSE_NAME).equals(dtoName)){
							exist = syncResponseDTO;
							break;
						}
					}
					
					List<Map<String, Object>> categories;
					if(exist == null){
						responseList.add(dto);
						categories = new ArrayList<Map<String, Object>>();
						categories.add(category);
						dto.getParams().put(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY, categories);
					} else {
						categories = (ArrayList<Map<String, Object>>) exist.getParams().get(
								SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY);
						categories.add(category);
					}
				}			
			}

		} catch (SyncActionException e) {
			logger.error("Error getting the labor type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the skill",e);
			throw new SyncConnectionException("SOAP error getting the labor type", e);
		} catch (Exception e) {
			logger.error("Error getting the labor type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return responseList;
	}

	
	
}
