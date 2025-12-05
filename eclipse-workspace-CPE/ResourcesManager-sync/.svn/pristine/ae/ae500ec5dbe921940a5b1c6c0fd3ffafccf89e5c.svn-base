/*
 * Classname: MaterialTypeService.java
 * @version 28/04/2017
 * Copyright (c) Millicom
 */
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

import org.apache.commons.lang.StringUtils;
import org.jdom2.Element;
import org.jdom2.Namespace;
import org.jdom2.input.DOMBuilder;
import org.w3c.dom.Document;

import com.millicom.rm.api.dto.MaterialTypeSyncDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.MaterialTypeCategory;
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
 * The Class MaterialTypeService.
 */
public class MaterialTypeService implements ISyncService {

	/**
	 * The Constant FALSE_STRING.
	 */
	private static final String FALSE_STRING = "false";

	/**
	 * The Constant TRUE_STRING.
	 */
	private static final String TRUE_STRING = "true";

	/**
	 * The Constant START_LOG_TIME_GET_DATA.
	 */
	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->MCMaterialType clic";

	/**
	 * The Constant START_LOG_TIME_DELETE.
	 */
	private static final String START_LOG_TIME_DELETE = "call delete ExecuteMultipleOperations->MCMaterialType clic";

	/**
	 * The Constant START_LOG_TIME_EDIT.
	 */
	private static final String START_LOG_TIME_EDIT = "call edit ExecuteMultipleOperations->MCMaterialType clic";

	/**
	 * The Constant START_LOG_TIME_CREATE.
	 */
	private static final String START_LOG_TIME_CREATE = "call create ExecuteMultipleOperations->MCMaterialType clic";

	/** The logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(MaterialTypeService.class);
	
	/**
	 * The time logger.
	 */
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(MaterialTypeService.class);

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#create(java.util.Map)
	 */
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException {

		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_CREATE);
		
		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());

		try {
			SOAPConnection connection = SOAPConnectionFactory.newInstance().createConnection();

			String userName    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
			String password    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
			String nonce       = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
			String endPoint    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
			
			String code         = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_CODE);
			String name         = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_NAME);
			String categoryName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_CATEGORY_NAME);
			Boolean showMeter   = (Boolean) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_SHOW_METER);
			EnumMeasure units   = (EnumMeasure) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_UNITS);
			String description  = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_DESCRIPTION);
			String externalRefId  = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.MATERIAL_TYPE_EXTERNAL_REF_ID);
			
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
			request.append("<clic:MCMaterialType>");
			
			request.append("<clic:Name>");
			request.append(name);
			request.append("</clic:Name>");
			
			request.append("<clic:MaterialTypeCategory>");
			request.append("<clic:Name>");
			request.append(categoryName);
			request.append("</clic:Name>");
			
			request.append("<clic:ExternalRefID>");
			request.append(categoryName+MaterialTypeCategory.EXTERNAL_REF_ID_SUFFIX);
			request.append("</clic:ExternalRefID>");
			
			request.append("</clic:MaterialTypeCategory>");

			request.append("<clic:ExternalRefID>");
			request.append(externalRefId);
			request.append("</clic:ExternalRefID>");

			request.append("<clic:ShowMeterStartFinish>");
			request.append(showMeter ? TRUE_STRING : FALSE_STRING);
			request.append("</clic:ShowMeterStartFinish>");

			request.append("<clic:ID>");
			request.append(StringUtils.substring(code, 0, 20));
			request.append("</clic:ID>");
			
			request.append("<clic:Description>");
			request.append(description);
			request.append("</clic:Description>");

			request.append("<clic:Unit>");
			request.append(units.getValue());
			request.append("</clic:Unit>");

			request.append("</clic:MCMaterialType>");
			request.append("</clic:Object>");
			request.append("</clic:Operation>");
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			
			if(logger.isDebugEnabled()){
				logger.debug("Create Request\n"+requestString);
			}
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			
			
			if(logger.isDebugEnabled()){
				logger.debug("Response create\n"+SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error creating the material type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error creating the material type. "
							+ "The key of the material type was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the material type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the material type",e);
			throw new SyncConnectionException("SOAP error creating the material type", e);
		} catch (Exception e) {
			logger.error("Error creating the material type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#edit(java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public SyncResponseDTO edit(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_EDIT);
		
		List<MaterialTypeSyncDTO> materialTypeList = (List<MaterialTypeSyncDTO>)parameters.get(SyncParameterKey.MATERIAL_LIST);

		try {
			SOAPConnection connection = SOAPConnectionFactory.newInstance().createConnection();

			String userName    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
			String password    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
			String nonce       = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
			String endPoint    = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
			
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
			
			for (MaterialTypeSyncDTO materialList : materialTypeList) {
				
				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Update");
				request.append("</clic:Action>");
				request.append("<clic:Object>");
				request.append("<clic:MCMaterialType>");
				
				request.append("<clic:ExternalRefID>");
				request.append(materialList.getExternalRefId());
				request.append("</clic:ExternalRefID>");
				
				request.append("<clic:Name>");
				request.append(materialList.getName());
				request.append("</clic:Name>");
				
				request.append("<clic:MaterialTypeCategory>");
				request.append("<clic:Name>");
				request.append(materialList.getMaterialTypeCategory());
				request.append("</clic:Name>");
				request.append("</clic:MaterialTypeCategory>");
				
				request.append("<clic:ShowMeterStartFinish>");
				request.append(materialList.getShowMeterStartFinish());
				request.append("</clic:ShowMeterStartFinish>");
				
				request.append("<clic:ID>");
				request.append(StringUtils.substring(materialList.getCode(), 0, 20));
				request.append("</clic:ID>");
				
				request.append("<clic:Description>");
				request.append(materialList.getDescription());
				request.append("</clic:Description>");
				
				request.append("<clic:Unit>");
				request.append(materialList.getMeasure());
				request.append("</clic:Unit>");

				request.append("</clic:MCMaterialType>");
				request.append("</clic:Object>");
				request.append("</clic:Operation>");
				
			}
			
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			
			if(logger.isDebugEnabled()){
				logger.debug("Edit Request\n"+requestString);
			}
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			
			
			if(logger.isDebugEnabled()){
				logger.debug("Response edit\n"+SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the material type. " + "faultCode = " + faultCode + " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error updating the material type. " + "The key of the material type was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the material type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the material type",e);
			throw new SyncConnectionException("SOAP error updating the material type", e);
		} catch (Exception e) {
			logger.error("Error updating the material type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#delete(java.util.Map)
	 */
	@Override
	public SyncResponseDTO delete(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {

		SyncResponseDTO response = new SyncResponseDTO();
		response.setParams(new HashMap<String, Object>());
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_DELETE);

		try {
			SOAPConnection connection = SOAPConnectionFactory.newInstance().createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
			
			@SuppressWarnings("unchecked")
			List<Long> keys = (ArrayList<Long>) SyncUtils.getParameterValue(parameters, SyncParameterKey.KEY);
			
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
			
			for(Long key : keys){
				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Delete");
				request.append("</clic:Action>");
				request.append("<clic:Object>");
				request.append("<clic:MCMaterialType>");
				
				request.append("<clic:Key>");
				request.append(key);
				request.append("</clic:Key>");

				request.append("</clic:MCMaterialType>");
				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}

			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String requestString = request.toString();
			
			if(logger.isDebugEnabled()){
				logger.debug("Delete Request\n"+requestString);
			}
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			
			if(logger.isDebugEnabled()){
				logger.debug("Response delete\n"+SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error delete the material type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error deleting the material type. "
							+ "The key of the material type was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error deleting the material type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the material type",e);
			throw new SyncConnectionException("SOAP error creating the material type", e);
		} catch (Exception e) {
			logger.error("Error deleting the material type",e);
			throw new UnexpectedException("Unexpected exception",e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return response;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#getData(java.util.Map)
	 */
	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		
		List<SyncResponseDTO> responseList = new ArrayList<SyncResponseDTO>();

		SOAPConnectionFactory sfc;
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_GET_DATA);

		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.CREATED_DATE);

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
			request.append("MCMaterialTypeCategory");
			request.append("\"/>");
			request.append("</clic:DictionaryTypes>");
			request.append("</clic:GetDictionaryItem>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			String requestString = request.toString();
			
			if(logger.isDebugEnabled()){
				logger.debug("Request getData\n"+requestString);
			}
			
			InputStream is = new ByteArrayInputStream(requestString.getBytes());

			MimeHeaders headers = new MimeHeaders();
			headers.addHeader("content-type", "text/xml");

			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(
					headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);
			
			
			if(logger.isDebugEnabled()){
				logger.debug("Response getData\n"+SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error getting the material type. " + "faultCode = "
						+ faultCode + " faultString= " + faultString);
			} else {

				DOMBuilder in = new DOMBuilder();
				org.jdom2.Document jdomDoc = in.build(documentResponse);

				Element root = jdomDoc.getRootElement();

				Namespace nameSpace = Namespace
						.getNamespace("s", "http://schemas.xmlsoap.org/soap/envelope/");
				Element body = root.getChild("Body", nameSpace);
				Element getDictionaryItemResponse = null;
				for (Element e : body.getChildren()) {
					getDictionaryItemResponse = e;
				}
				Element dictionaryItems = null;
				for (Element e : getDictionaryItemResponse.getChildren()) {
					dictionaryItems = e;
				}
				for (Element e : dictionaryItems.getChildren()) {
					SyncResponseDTO dto = new SyncResponseDTO();
					dto.setParams(new HashMap<String, Object>());
					for (Element object : e.getChildren()) {

						if (object.getName().equals("Key")) {
							dto.getParams().put(SyncParameterKey.RESPONSE_KEY,
									Long.parseLong(String.valueOf(object.getValue())));
						}
						if (object.getName().equals("Revision")) {
							dto.getParams().put(SyncParameterKey.RESPONSE_REVISION,
									Integer.parseInt(String.valueOf(object.getValue())));
						}
						if (object.getName().equals("Name")) {
							dto.getParams().put(SyncParameterKey.RESPONSE_NAME,
									String.valueOf(object.getValue()));
						}
						if (object.getName().equals("Profile")) {
							dto.getParams().put(SyncParameterKey.RESPONSE_PROFILE,
									String.valueOf(object.getValue()));
						}
					}
					responseList.add(dto);
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error getting the contract type", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the contract type", e);
			throw new SyncConnectionException("SOAP error getting the contract type", e);
		} catch (Exception e) {
			logger.error("Error getting the contract type", e);
			throw new UnexpectedException("Unexpected exception", e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return responseList;
	}

}
