package com.millicom.rm.ejb.manager.business.ws.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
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
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.business.ShippingTechnicianServiceInterface;
import com.millicom.rm.sync.util.SyncUtils;

/**
 * ShippingTechnicianService.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 09-ago-2016 17:06:05 2016
 */
@Stateless
public class ShippingTechnicianService implements ShippingTechnicianServiceInterface {
	
	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->MCPartsInStock clic";
	private static final String START_LOG_TIME_DELETE = "call delete ExecuteMultipleOperations->MCPartsInStock clic";
	private static final String START_LOG_TIME_EDIT = "call edit ExecuteMultipleOperations->MCPartsInStock clic";
	private static final String START_LOG_TIME_CREATE = "call create ExecuteMultipleOperations->MCPartsInStock clic";

	/** The logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(ShippingTechnicianService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(ShippingTechnicianService.class);

	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * Send materials to technician.
	 *
	 * @param parameters
	 *            the parameters
	 * @return the sync response dto
	 * @throws SyncActionException
	 *             the sync action exception
	 * @throws SyncConnectionException
	 *             the sync connection exception
	 * @throws UnexpectedException
	 *             the unexpected exception
	 */
	@SuppressWarnings("unchecked")
	public SyncResponseDTO updateQuantityInStock(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_EDIT);

		logger.info("Inside create sendMaterialsToTechnician");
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

			List<WarehouseMaterial> warehouseMaterialList = (List<WarehouseMaterial>) SyncUtils
					.getParameterValue(parameters, SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST);

			StringBuilder request = new StringBuilder();

			request.append(
					"<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append(
					"<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append(
					"<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append(
					"<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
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

			for (WarehouseMaterial warehouseMaterial : warehouseMaterialList) {

				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				request.append("Update");
				request.append("</clic:Action>");
				request.append("<clic:Object>");

				request.append("<clic:MCPartsInStock>");
				request.append("<clic:ExternalRefID>");
				request.append(warehouseMaterial.getExternalRefId());
				request.append("</clic:ExternalRefID>");
				request.append("<clic:QuantityInStock>");
				request.append(warehouseMaterial.getAvailable());
				request.append("</clic:QuantityInStock>");
				request.append("</clic:MCPartsInStock>");

				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}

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
				throw new SyncActionException("Error sending technician shipping. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error sending technician shipping. " + "The key not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the shipping technician", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the shipping technician", e);
			throw new SyncConnectionException("SOAP error creating the shipping technician "+e.getMessage(), e);
		} catch (Exception e) {
			logger.error("Error creating the shipping technician material", e);
			throw new UnexpectedException("Unexpected exception "+e.getMessage(), e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return response;

	}
	
	
	/**
	 * Send materials to technician.
	 *
	 * @param parameters
	 *            the parameters
	 * @return the sync response dto
	 * @throws SyncActionException
	 *             the sync action exception
	 * @throws SyncConnectionException
	 *             the sync connection exception
	 * @throws UnexpectedException
	 *             the unexpected exception
	 */
	@SuppressWarnings("unchecked")
	public SyncResponseDTO sendMaterialsToTechnician(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_CREATE);

		logger.info("Inside create sendMaterialsToTechnician");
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
			
			final String areaName = (String)parameters.get(SyncParameterKey.AREA_NAME);

			List<WarehouseMaterial> warehouseMaterialList = (List<WarehouseMaterial>) SyncUtils.getParameterValue(parameters, SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST);

			StringBuilder request = new StringBuilder();

			request.append(
					"<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append(
					"<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append(
					"<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append(
					"<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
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

			String categoryName;
			for (WarehouseMaterial warehouseMaterial : warehouseMaterialList) {
				categoryName = MessagesProperties.getProperty(warehouseMaterial.getMaterialTypeCategory().getMaterialTypeCategory());

				request.append("<clic:Operation>");
				request.append("<clic:Action>");
				if (!warehouseMaterial.getExist()) {
					request.append("Create");
				} else {
					request.append("Update");
				}
				request.append("</clic:Action>");
				request.append("<clic:Object>");

				request.append("<clic:MCPartsInStock>");

				request.append("<clic:ExternalRefID>");
				request.append(warehouseMaterial.getExternalRefId());
				request.append("</clic:ExternalRefID>");

				request.append("<clic:ID>");
				request.append(warehouseMaterial.getCode());
				request.append("</clic:ID>");

				request.append("<clic:Description>");
				request.append(warehouseMaterial.getDescription());
				request.append("</clic:Description>");

				if (warehouseMaterial.getType().equals(EnumMaterialType.SERIAL)) {
					request.append("<clic:Serial>");
					request.append(warehouseMaterial.getSerial());
					request.append("</clic:Serial>");
				}

				request.append("<clic:MaterialTypeCategory>");
				request.append(categoryName);
				request.append("</clic:MaterialTypeCategory>");

				request.append("<clic:MaterialType>");
				request.append(warehouseMaterial.getName());
				request.append("</clic:MaterialType>");

				request.append("<clic:EngineerID>");
				request.append(warehouseMaterial.getTechnicianOwner().getTechnicalCode());
				request.append("</clic:EngineerID>");

				request.append("<clic:PartType>");
				request.append("<clic:Name>");
				request.append(warehouseMaterial.getType().getValue());
				request.append("</clic:Name>");
				request.append("</clic:PartType>");

				request.append("<clic:QuantityInStock>");
				request.append(warehouseMaterial.getAvailable());
				request.append("</clic:QuantityInStock>");

				request.append("<clic:Unit>");
				request.append(warehouseMaterial.getMeasure().getValue());
				request.append("</clic:Unit>");
				request.append("<Area>");
				
				request.append(areaName);
				request.append("</Area>");
				request.append("</clic:MCPartsInStock>");

				request.append("</clic:Object>");
				request.append("</clic:Operation>");
			}

			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			final String resquestString = request.toString();
			
			if(logger.isDebugEnabled()){
				logger.debug("Request MCPartsInStock\n"+resquestString);
			}
			
			InputStream is = new ByteArrayInputStream(resquestString.getBytes());

			MimeHeaders headers = new MimeHeaders();
			headers.addHeader("content-type", "text/xml");

			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			
			if (logger.isDebugEnabled()) {
				logger.debug("Response getData\n" + SyncUtils.toString(soapResponse));
			}
			
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);
			
			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error sending technician shipping. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error sending technician shipping. " + "The key not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the shipping technician", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the shipping technician", e);
			throw new SyncConnectionException("SOAP error creating the shipping technician "+e.getMessage(), e);
		} catch (Exception e) {
			logger.error("Error creating the shipping technician", e);
			throw new UnexpectedException("Unexpected exception "+e.getMessage(), e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		return response;

	}

	/**
	 * 
	 * @param parameters
	 * @param materialType
	 * @return
	 * @throws SyncActionException
	 * @throws SyncConnectionException
	 * @throws UnexpectedException
	 */
	private boolean getMaterialTypeExistance(Map<String, Object> parameters, String materialType)
			throws SyncActionException, SyncConnectionException, UnexpectedException {
		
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
			request.append(
					"<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append(
					"<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\">");
			request.append("<wsse:Username>");
			request.append(userName);
			request.append("</wsse:Username>");
			request.append(
					"<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">");
			request.append(password);
			request.append("</wsse:Password>");
			request.append(
					"<wsse:Nonce EncodingType=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary\">");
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
			request.append("MCMaterialType");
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
				throw new SyncActionException("Error getting the contract type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {

				DOMBuilder in = new DOMBuilder();
				org.jdom2.Document jdomDoc = in.build(documentResponse);

				Element root = jdomDoc.getRootElement();

				Namespace nameSpace = Namespace.getNamespace("s", "http://schemas.xmlsoap.org/soap/envelope/");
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
							dto.getParams().put(SyncParameterKey.RESPONSE_NAME, String.valueOf(object.getValue()));
						}
						if (object.getName().equals("Profile")) {
							dto.getParams().put(SyncParameterKey.RESPONSE_PROFILE, String.valueOf(object.getValue()));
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

		for (SyncResponseDTO x : responseList) {
			if (x.getParams().get(SyncParameterKey.RESPONSE_NAME).equals(materialType)) {
				return true;
			}
		}
		return false;
	}
	
	
	public void deleteMaterialType(WarehouseMaterial warehouseMaterial,Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException {
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_DELETE);

		logger.info("Inside deleteMaterialType");
		//validate if material type exist on click 
		if (!getMaterialTypeExistance(parameters, warehouseMaterial.getName())) {
			
			SyncResponseDTO response = new SyncResponseDTO();
			response.setParams(new HashMap<String, Object>());
			
			SOAPConnectionFactory sfc;
			SOAPConnection connection;
			try {
				sfc = SOAPConnectionFactory.newInstance();
				connection = sfc.createConnection();
				
				String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
				
				String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
				
				String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
				
				String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
				
				String endPointURL = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);
				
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
				request.append("<clic:MCMaterialType>");
				request.append("<clic:Name>");
				request.append(warehouseMaterial.getName());
				request.append("</clic:Name>");
				request.append("<clic:MaterialTypeCategory>");
				request.append("<clic:Name>");
				request.append("No Serializado");
				request.append("</clic:Name>");
				request.append("</clic:MaterialTypeCategory>");
				
				request.append("<clic:ExternalRefID>");
				request.append(warehouseMaterial.getName() + "ERI");
				request.append("</clic:ExternalRefID>");
				
				request.append("<clic:ShowMeterStartFinish>");
				if (!warehouseMaterial.getMeasure().getValue()
						.equals(EnumMeasure.UNITS.getValue()))
					request.append("true");
				else
					request.append("false");
				request.append("</clic:ShowMeterStartFinish>");
				
				request.append("<clic:ID>");
				request.append(warehouseMaterial.getCode());
				request.append("</clic:ID>");
				
				request.append("<clic:Description>");
				request.append(warehouseMaterial.getName() + "DESC");
				request.append("</clic:Description>");
				
				request.append("<clic:Unit>");
				request.append(warehouseMaterial.getMeasure().getValue());
				request.append("</clic:Unit>");
				
				request.append("</clic:MCMaterialType>");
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
				
				URL endpoint = new URL(endPointURL);
				SOAPMessage soapResponse = connection.call(sm, endpoint);
				
				Document documentResponse;
				documentResponse = SyncUtils.getDocument(soapResponse);
				
				XPath xPath = XPathFactory.newInstance().newXPath();
				
				String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
				String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
				String key = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);
				
				if (faultCode != null && !faultCode.isEmpty()) {
					throw new SyncActionException("Error deleting the material type. " + "faultCode = " + faultCode
							+ " faultString= " + faultString);
				} else {
					
					Boolean validaKey = key != null && !key.isEmpty();
					if (!validaKey) {
						throw new SyncActionException("Error deleting the material type. " + "Key not returned ");
					}
				}
			} catch (Exception e) {
				logger.error("Error deleting the material type", e);
				throw new UnexpectedException("Unexpected exception", e);
			} finally {
				TIME_LOGGER.stoptTimeLog(latch);
			}
			
		}else{
			logger.info("Material type to delete does not exist on click");
		}
	}
}
