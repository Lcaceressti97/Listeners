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

import com.millicom.rm.api.dto.SkillDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.dto.TaskTypeDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.sync.util.SyncUtils;

/**
 * @author stefanini
 *
 */
public final class TaskTypeService implements ISyncService{
	
	private static final String SKILL_KEY = "SkillKey";
	private static final String REQUIRED_SKILLS = "RequiredSkills";
	private static final String PRIORITY = "Priority";
	private static final String DURATION = "Duration";
	private static final String TASK_TYPE_CATEGORY = "TaskTypeCategory";
	private static final String NAME = "Name";
	private static final String REVISION = "Revision";
	private static final String KEY = "Key";
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(TaskTypeService.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.sync.ISyncService#create(java.util.HashMap)
	 */
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException,UnexpectedException {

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
			
			Integer duration = (Integer) SyncUtils.getParameterValue(parameters, SyncParameterKey.DURATION); 
			
			Integer priority = (Integer) SyncUtils.getParameterValue(parameters, SyncParameterKey.PRIORITY); 

			String taskTypeName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.TASK_TYPE_NAME);
			
			String categoryName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.TASK_TYPE_CATEGORY_NAME);
			
			TaskTypeDTO taskTypeDTO = (TaskTypeDTO) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.TASK_TYPE_SKILLS);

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
			request.append("<clic:TaskType>");
			request.append("<clic:Name>");
			request.append(taskTypeName);
			request.append("</clic:Name>");
			
			request.append("<clic:Duration>");
			request.append(duration);
			request.append("</clic:Duration>");
			
			request.append("<clic:Priority>");
			request.append(priority);
			request.append("</clic:Priority>");
			
			request.append("<clic:RequiredSkills>");
			if(taskTypeDTO != null && taskTypeDTO.getSkills() != null && !taskTypeDTO.getSkills().isEmpty()){				
				for(SkillDTO dto : taskTypeDTO.getSkills()){
					
					request.append("<clic:TaskTypeSkill>");
					
					request.append("<clic:SkillKey>");
					request.append(dto.getName());					
					request.append("</clic:SkillKey>");
					
					request.append("</clic:TaskTypeSkill>");							
					
				}	
				
			}			
			
			request.append("</clic:RequiredSkills>");
			
			request.append("<clic:TaskTypeCategory>");
			request.append("<clic:Name>");
			request.append(categoryName);
			request.append("</clic:Name>");			
			request.append("</clic:TaskTypeCategory>");
			
			request.append("</clic:TaskType>");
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
				throw new SyncActionException("Error creating the task type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
				} else {
					throw new SyncActionException("Error creating the task type. "
							+ "The key of the task type was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the task type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the task type",e);
			throw new SyncConnectionException("SOAP error creating the task type", e);
		} catch (Exception e) {
			logger.error("Error creating the task type",e);
			throw new UnexpectedException("Unexpected exception",e);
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

			String categoryName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.TASK_TYPE_CATEGORY_NAME);
			
			String taskTypeName = (String) SyncUtils.getParameterValue(parameters,
					SyncParameterKey.TASK_TYPE_NAME);
			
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
			request.append("<clic:TaskType>");
			request.append("<clic:Name>");
			request.append(taskTypeName);
			request.append("</clic:Name>");

			request.append("<clic:TaskTypeCategory>");
			request.append("<clic:Name>");
			request.append(categoryName);
			request.append("</clic:Name>");			
			request.append("</clic:TaskTypeCategory>");
			
			request.append("</clic:TaskType>");
			request.append("</clic:Object>");
			request.append("</clic:Operation>");
			request.append("</clic:Operations>");
			request.append("</clic:ExecuteMultipleOperations>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			InputStream is = new ByteArrayInputStream(request.toString().getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml; charset=utf-8");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			XPath xPath = XPathFactory.newInstance().newXPath();
			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String keyUpdated = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the task type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyUpdated);
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the task type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the task type",e);
			throw new SyncConnectionException("SOAP error updating the task type", e);
		} catch (Exception e) {
			logger.error("Error updating the task type",e);
			throw new UnexpectedException("Unexpected exception",e);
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
			
			String name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.TASK_TYPE_NAME);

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
			request.append("<clic:TaskType>");
			request.append("<clic:Name>");
			request.append(name);
			request.append("</clic:Name>");
			request.append("</clic:TaskType>");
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
			String keyDeleted = xPath.evaluate("//*[local-name()='ObjectReference']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error deleting the task type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyDeleted);
			}
		} catch (SyncActionException e) {
			logger.error("Error deleting the task type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the task type",e);
			throw new SyncConnectionException("SOAP error deleting the task type", e);
		} catch (Exception e) {
			logger.error("Error deleting the task type",e);
			throw new UnexpectedException("Unexpected exception",e);
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.sync.ISyncService#getData(java.util.HashMap)
	 */
	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException{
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
			request.append("TaskType");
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
				throw new SyncActionException("Error getting the task type. " + "faultCode = " + faultCode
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
						
						if(object.getName().equals(KEY)){
							dto.getParams().put(SyncParameterKey.RESPONSE_KEY, Long.parseLong(String.valueOf(object.getValue())));
						}
						if(object.getName().equals(REVISION)){
							dto.getParams().put(SyncParameterKey.RESPONSE_REVISION, Integer.parseInt(String.valueOf(object.getValue())));
						}
						if(object.getName().equals(NAME)){
							dto.getParams().put(SyncParameterKey.RESPONSE_NAME, String.valueOf(object.getValue()));
						}
						
						if(object.getName().equals(TASK_TYPE_CATEGORY)){
							dto.getParams().put(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY, Long.parseLong(String.valueOf(object.getAttributeValue(KEY))));
							dto.getParams().put(SyncParameterKey.RESPONSE_TASK_TYPE_CATEGORY_NAME, String.valueOf(object.getValue()));
						}
						
						if(object.getName().equals(DURATION)){
							dto.getParams().put(SyncParameterKey.DURATION, Integer.parseInt(String.valueOf(object.getValue())));
						}						
						if(object.getName().equals(PRIORITY)){
							dto.getParams().put(SyncParameterKey.PRIORITY, Integer.parseInt(String.valueOf(object.getValue())));
						}
						if(object.getName().equals(REQUIRED_SKILLS)){
							List<SkillDTO> skills =  getSkillsOfTaskType(object.getChildren());
							if(skills != null && !skills.isEmpty()){
								dto.getParams().put(SyncParameterKey.TASK_TYPE_SKILLS, skills);
							}
						}
						
					}
					responseList.add(dto);
				}			
			}

		} catch (SyncActionException e) {
			logger.error("Error getting the task type",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the skill",e);
			throw new SyncConnectionException("SOAP error getting the task type", e);
		} catch (Exception e) {
			logger.error("Error getting the task type",e);
			throw new UnexpectedException("Unexpected exception",e);
		}		
		
		return responseList;
	}

	/**
	 * Gets the skill of the tasktype
	 * @param skillsElement
	 * @return
	 */
	private List<SkillDTO> getSkillsOfTaskType(List<Element> skillsElement) {
		List<SkillDTO> skills = new ArrayList<SkillDTO>();
		
		for(Element skillElement : skillsElement){
			SkillDTO dto = new SkillDTO();
			
			for(Element e : skillElement.getChildren()){
				if(e.getName().equals(SKILL_KEY)){
					String skillKey = e.getAttributeValue(KEY);
					if(skillKey != null && !skillKey.isEmpty()){
						dto.setKey(skillKey);
						dto.setName(e.getValue());
						skills.add(dto);
					}	
				}
			}			
		}		
		
		
		
		return skills;
	}
}
