package com.millicom.rm.sync.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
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

import org.apache.commons.lang.StringEscapeUtils;
import org.w3c.dom.Document;

import com.millicom.rm.api.dto.DistrictDTO;
import com.millicom.rm.api.dto.EngineerDTO;
import com.millicom.rm.api.dto.SkillDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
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
 * 
 * @author mcepeda
 *
 */
public class EngineerService implements ISyncService{
	
	private static final String START_LOG_TIME_DELETE = "call delete EngineerManagement->Resource clic";
	private static final String START_LOG_TIME_EDIT = "call edit EngineerManagement->Resource clic";
	private static final String START_LOG_TIME_CREATE = "call create EngineerManagement->Resource clic";
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(EngineerService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(EngineerService.class);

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

			EngineerDTO engineer = (EngineerDTO) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENGINEER_INFO);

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
			
			request.append("<clic:CreateResource>");
			request.append("<clic:Resource>");			
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getName(), "name");
			
			request.append("<clic:Name>");
			request.append(engineer.getName());						
			request.append("</clic:Name>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getId(), "id");
			
			request.append("<clic:ID>");
			request.append(engineer.getId());						
			request.append("</clic:ID>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getRegionName(), "regionName");
			
			request.append("<clic:Region>");
			request.append(engineer.getRegionName());
			request.append("</clic:Region>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getDistrictName(), "districtName");
			
			request.append("<clic:District>");
			request.append(engineer.getDistrictName());
			request.append("</clic:District>");
			
			request.append("<clic:WorkingDistricts>");
			
			if(engineer != null && engineer.getWorkingDistricts()!= null && !engineer.getWorkingDistricts().isEmpty()){
				for(DistrictDTO district : engineer.getWorkingDistricts()){
					if(district.getName() != null && !district.getName().isEmpty()){
						request.append("<clic:Districts>");
						request.append(district.getName());
						request.append("</clic:Districts>");
					}else{
						throw new SyncActionException("Error getting the working districts. The district name is empty or null");
					}				
				}
			}else{
				throw new SyncActionException("Error getting the working districts. The list is empty or null");
			}
			
			request.append("</clic:WorkingDistricts>");
			
			request.append("<clic:Postcode>");
			if(engineer.getPostCode() != null){
				request.append(engineer.getPostCode());
			}
			request.append("</clic:Postcode>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCalendarName(), "calendarName");
			
			request.append("<clic:Calendar>");
			request.append(engineer.getCalendarName());
			request.append("</clic:Calendar>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getEngineerTypeName(), "engineerTypeName");
			
			request.append("<clic:EngineerType>");
			
			String formatEngineerType = engineer.getEngineerTypeName();
			request.append(StringEscapeUtils.escapeXml(formatEngineerType));
			request.append("</clic:EngineerType>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getActive(), "active");
			request.append("<clic:Active>");
			request.append(engineer.getActive());
			request.append("</clic:Active>");
			
			request.append("<clic:Skills>");
			if(engineer.getSkills() != null && !engineer.getSkills().isEmpty()){
				
				for(SkillDTO skill : engineer.getSkills()){
					
					request.append("<clic:EngineerSkill>");
					
					if(skill.getName()!= null && !skill.getName().isEmpty()){
						request.append("<clic:Key>");
						request.append(skill.getName());
						request.append("</clic:Key>");
					}else{
						throw new SyncActionException("Error getting the key of the skill. The key is empty or null");
					}
					
					request.append("</clic:EngineerSkill>");
				}						
				
			}
			request.append("</clic:Skills>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getInternal(), "internal");
			request.append("<clic:Internal>");
			request.append(engineer.getInternal());
			request.append("</clic:Internal>");
			
			
			
			if(engineer.getLatitude() != null && !engineer.getLatitude().isEmpty()){
				request.append("<clic:Latitude>");
				String latitudeCast = String.valueOf(engineer.getLatitude());
				latitudeCast = latitudeCast.replace(".","") ;
				request.append(latitudeCast);
				request.append("</clic:Latitude>");
			}
			
			if(engineer.getLongitude() != null && !engineer.getLongitude().isEmpty()){
				request.append("<clic:Longitude>");
				String longitudeCast = String.valueOf(engineer.getLongitude());
				longitudeCast = longitudeCast.replace(".","") ;
				request.append(longitudeCast);
				request.append("</clic:Longitude>");
			}
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getStreet(), "street");
			request.append("<clic:Street>");
			request.append(engineer.getStreet());
			request.append("</clic:Street>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCity(), "city");
			request.append("<clic:City>");
			request.append(engineer.getCity());
			request.append("</clic:City>");
			
			request.append("<clic:State></clic:State>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCountryName(), "countryName");
			request.append("<clic:CountryID>");
			request.append(engineer.getCountryName());
			request.append("</clic:CountryID>");
			
			if(engineer.getCrew() != null){
				request.append("<clic:Crew>");
				request.append(engineer.getCrew());
				request.append("</clic:Crew>");
			}			
			
			if(engineer.getCrewForExternalUse() != null){
				request.append("<clic:CrewForExternalUse>");
				request.append(engineer.getCrewForExternalUse());
				request.append("</clic:CrewForExternalUse>");
			}
			
			if(engineer.getCitySubdivision() != null){
				request.append("<clic:CitySubdivision>");
				request.append(engineer.getCitySubdivision());
				request.append("</clic:CitySubdivision>");
			}
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getsOLicenseInactive(), "sOLicenseInactive");
			request.append("<clic:SOLicenseInactive>");
			request.append(engineer.getsOLicenseInactive());
			request.append("</clic:SOLicenseInactive>");
			
			if(engineer.getMobilePhone() != null){
				request.append("<clic:MobilePhone>");
				request.append(engineer.getMobilePhone());
				request.append("</clic:MobilePhone>");
			}
			
			request.append("<clic:ExternalRefID></clic:ExternalRefID>");
			
			if(engineer.getEmail() != null){
				request.append("<clic:Email>");
				request.append(engineer.getEmail());
				request.append("</clic:Email>");
			}			
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getLoginName(), "loginName");
			request.append("<clic:LoginName>");
			request.append(engineer.getLoginName());
			request.append("</clic:LoginName>");
			
			request.append("<clic:MobileClient>true</clic:MobileClient>");
			request.append("<clic:MobileWebClientSettings>");
			request.append("<clic:Owner>[Millicom] Recurso</clic:Owner>");
			request.append("<clic:Category>ClickMobile Client</clic:Category>");
			request.append("<clic:SubCategory>Web Administrative Settings</clic:SubCategory>");
			request.append("</clic:MobileWebClientSettings>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getAreaName(), "areaName");
			request.append("<clic:Area>");
			request.append(engineer.getAreaName());
			request.append("</clic:Area>");
			
			if(engineer.getProviderName() != null){
				request.append("<clic:MCProvisioner>");
				request.append(engineer.getProviderName());
				request.append("</clic:MCProvisioner>");
			}
			
			request.append("</clic:Resource>");
			request.append("</clic:CreateResource>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			logger.debug("Request EnginerService.create:\n");
			logger.debug(request.toString());
			
			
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
			String key = xPath.evaluate("//*[local-name()='Key']/text()", documentResponse);
			String revision = xPath.evaluate("//*[local-name()='Revision']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error creating the engineer. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
					response.getParams().put(SyncParameterKey.RESPONSE_REVISION, revision);
				} else {
					throw new SyncActionException("Error creating the engineer. "
							+ "The key of the engineer was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the engineer",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the engineer",e);
			throw new SyncConnectionException("SOAP error creating the engineer", e);
		} catch (Exception e) {
			logger.error("Error creating the engineer",e);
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

		SOAPConnectionFactory sfc;
		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT);

			EngineerDTO engineer = (EngineerDTO) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENGINEER_INFO);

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
			
			request.append("<clic:UpdateResource>");
			request.append("<clic:Resource>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getKey(), "key");
			
			request.append("<clic:Key>");
			request.append(engineer.getKey());						
			request.append("</clic:Key>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getName(), "name");
			
			request.append("<clic:Name>");
			request.append(engineer.getName());						
			request.append("</clic:Name>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getId(), "id");
			
			request.append("<clic:ID>");
			request.append(engineer.getId());						
			request.append("</clic:ID>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getRegionName(), "regionName");
			
			request.append("<clic:Region>");
			request.append(engineer.getRegionName());
			request.append("</clic:Region>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getDistrictName(), "districtName");
			
			request.append("<clic:District>");
			request.append(engineer.getDistrictName());
			request.append("</clic:District>");
			
			request.append("<clic:WorkingDistricts>");
			
			if(engineer != null && engineer.getWorkingDistricts()!= null && !engineer.getWorkingDistricts().isEmpty()){
				for(DistrictDTO district : engineer.getWorkingDistricts()){
					if(district.getName() != null && !district.getName().isEmpty()){
						request.append("<clic:Districts>");
						request.append(district.getName());
						request.append("</clic:Districts>");
					}else{
						throw new SyncActionException("Error getting the working districts. The district name is empty or null");
					}				
				}
			}else{
				throw new SyncActionException("Error getting the working districts. The list is empty or null");
			}
			
			request.append("</clic:WorkingDistricts>");
			
			request.append("<clic:Postcode>");
			if(engineer.getPostCode() != null){
				request.append(engineer.getPostCode());
			}
			request.append("</clic:Postcode>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCalendarName(), "calendarName");
			
			request.append("<clic:Calendar>");
			request.append(engineer.getCalendarName());
			request.append("</clic:Calendar>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getEngineerTypeName(), "engineerTypeName");
			
			request.append("<clic:EngineerType>");
			String formatEngineerType = engineer.getEngineerTypeName();
			formatEngineerType = formatEngineerType.replaceAll("&", "&amp;");
			request.append(formatEngineerType);
			request.append("</clic:EngineerType>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getActive(), "active");
			request.append("<clic:Active>");
			request.append(engineer.getActive());
			request.append("</clic:Active>");
			
			request.append("<clic:Skills>");
			if(engineer.getSkills() != null && !engineer.getSkills().isEmpty()){
				
				for(SkillDTO skill : engineer.getSkills()){
					
					request.append("<clic:EngineerSkill>");
					
					if(skill.getName()!= null && !skill.getName().isEmpty()){
						request.append("<clic:Key>");
						request.append(skill.getName());
						request.append("</clic:Key>");
					}else{
						throw new SyncActionException("Error getting the key of the skill. The key is empty or null");
					}
					
					request.append("</clic:EngineerSkill>");
				}				
							
				
			}
			request.append("</clic:Skills>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getInternal(), "internal");
			request.append("<clic:Internal>");
			request.append(engineer.getInternal());
			request.append("</clic:Internal>");
			
			if(engineer.getLatitude() != null && !engineer.getLatitude().isEmpty()){
				request.append("<clic:Latitude>");
				String latitudeCast = String.valueOf(engineer.getLatitude());
				latitudeCast = latitudeCast.replace(".","") ;
				request.append(latitudeCast);
				request.append("</clic:Latitude>");
			}
			
			if(engineer.getLongitude() != null && !engineer.getLongitude().isEmpty()){
				request.append("<clic:Longitude>");
				String longitudeCast = String.valueOf(engineer.getLongitude());
				longitudeCast = longitudeCast.replace(".","") ;
				request.append(longitudeCast);
				request.append("</clic:Longitude>");
			}
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getStreet(), "street");
			request.append("<clic:Street>");
			request.append(engineer.getStreet());
			request.append("</clic:Street>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCity(), "city");
			request.append("<clic:City>");
			request.append(engineer.getCity());
			request.append("</clic:City>");
			
			request.append("<clic:State></clic:State>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getCountryName(), "countryName");
			request.append("<clic:CountryID >");
			request.append(engineer.getCountryName());
			request.append("</clic:CountryID>");
			
			if(engineer.getCrew() != null){
				request.append("<clic:Crew>");
				request.append(engineer.getCrew());
				request.append("</clic:Crew>");
			}			
			
			if(engineer.getCrewForExternalUse() != null){
				request.append("<clic:CrewForExternalUse>");
				request.append(engineer.getCrewForExternalUse());
				request.append("</clic:CrewForExternalUse>");
			}
			
			if(engineer.getCitySubdivision() != null){
				request.append("<clic:CitySubdivision>");
				request.append(engineer.getCitySubdivision());
				request.append("</clic:CitySubdivision>");
			}
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getsOLicenseInactive(), "sOLicenseInactive");
			request.append("<clic:SOLicenseInactive>");
			request.append(engineer.getsOLicenseInactive());
			request.append("</clic:SOLicenseInactive>");
			
			if(engineer.getMobilePhone() != null){
				request.append("<clic:MobilePhone>");
				request.append(engineer.getMobilePhone());
				request.append("</clic:MobilePhone>");
			}
			
			request.append("<clic:ExternalRefID></clic:ExternalRefID>");
			
			if(engineer.getEmail() != null){
				request.append("<clic:Email>");
				request.append(engineer.getEmail());
				request.append("</clic:Email>");
			}			
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getLoginName(), "loginName");
			request.append("<clic:LoginName>");
			request.append(engineer.getLoginName());
			request.append("</clic:LoginName>");
			
			request.append("<clic:MobileClient>true</clic:MobileClient>");
			request.append("<clic:MobileWebClientSettings>");
			request.append("<clic:Owner>[Millicom] Recurso</clic:Owner>");
			request.append("<clic:Category>ClickMobile Client</clic:Category>");
			request.append("<clic:SubCategory>Web Administrative Settings</clic:SubCategory>");
			request.append("</clic:MobileWebClientSettings>");
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getAreaName(), "areaName");
			request.append("<clic:Area>");
			request.append(engineer.getAreaName());
			request.append("</clic:Area>");
			
			if(engineer.getProviderName() != null){
				request.append("<clic:MCProvisioner>");
				request.append(engineer.getProviderName());
				request.append("</clic:MCProvisioner>");
			}
			
			request.append("</clic:Resource>");
			request.append("</clic:UpdateResource>");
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
			String key = xPath.evaluate("//*[local-name()='Key']/text()", documentResponse);
			String revision = xPath.evaluate("//*[local-name()='Revision']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the engineer. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
					response.getParams().put(SyncParameterKey.RESPONSE_REVISION, revision);
				} else {
					throw new SyncActionException("Error updating the engineer. "
							+ "The key of the engineer was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the engineer",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the engineer",e);
			throw new SyncConnectionException("SOAP error updating the engineer", e);
		} catch (Exception e) {
			logger.error("Error updating the engineer",e);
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
			
			EngineerDTO engineer = (EngineerDTO) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENGINEER_INFO);
			
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getId(), "id");
			SyncUtils.validateNotNullOrEmptyParameter(engineer.getDistrictName(), "districtName");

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
			
			
			request.append("<clic:UpdateResource>");
			request.append("<clic:Resource>");
			request.append("<clic:ID>");
			request.append(engineer.getId());
			request.append("</clic:ID>");
			request.append("<clic:District>");
			request.append(engineer.getDistrictName());
			request.append("</clic:District>");
			request.append("<clic:Active>false</clic:Active>");
			request.append("<clic:SOLicenseInactive>true</clic:SOLicenseInactive>");
			request.append("<clic:DeletionRequestDate>");
			request.append(SyncUtils.getCurrentDateInClickFormat());
			request.append("</clic:DeletionRequestDate>");
			request.append("</clic:Resource>");
			request.append("</clic:UpdateResource>");

			
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			String string = request.toString();
			
			if(logger.isDebugEnabled()){
				logger.debug("Request Enginer \n"+string);
			}
			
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
			String keyDeleted = xPath.evaluate("//*[local-name()='Calendar']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error deleting the engineer. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyDeleted);
			}
		} catch (SyncActionException e) {
			logger.error("Error deleting the engineer",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the engineer",e);
			throw new SyncConnectionException("SOAP error deleting the engineer", e);
		} catch (Exception e) {
			logger.error("Error deleting the calendar",e);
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
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) {
		
		return null;
	}
}
