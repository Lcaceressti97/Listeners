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

import org.w3c.dom.Document;

import com.millicom.rm.api.dto.CalendarDTO;
import com.millicom.rm.api.dto.CalendarIntervalDTO;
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
 * @author stefanini
 *
 */
public final class CalendarService implements ISyncService{
	
	private static final String START_LOG_TIME_GET_DATA = "call get data CalendarManagement->Calendar clic";
	private static final String START_LOG_TIME_DELETE = "call delete CalendarManagement->Calendar clic";
	private static final String START_LOG_TIME_EDIT = "call edit CalendarManagement->Calendar clic";
	private static final String START_LOG_TIME_CREATE = "call create CalendarManagement->Calendar clic";
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(CalendarService.class);
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(CalendarService.class);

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

			CalendarDTO calendar = (CalendarDTO) SyncUtils.getParameterValue(parameters, SyncParameterKey.CALENDAR_INFO);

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
			request.append("<clic:CreateCalendar>");
			request.append("<clic:UseCalendarTimeZone>");
			request.append(calendar.getUseCalendarTimeZone());
			request.append("</clic:UseCalendarTimeZone>");
			request.append("<clic:Calendar>");
			request.append("<clic:Name>");
			request.append(calendar.getName());
			request.append("</clic:Name>");
			
			if(calendar.getBaseCalendarName() != null && !calendar.getBaseCalendarName().isEmpty()){
				request.append("<clic:KeyOfBase>");
				request.append("<clic:Name>");
				request.append(calendar.getBaseCalendarName());
				request.append("</clic:Name>");			
				request.append("</clic:KeyOfBase>");
			}		
			
			request.append("</clic:Calendar>");
							
			
			if(calendar.getBaseCalendarName().isEmpty()){
				
				request.append("<clic:CalendarIntervals>");
				
				
				request.append("<clic:WeeklyLevel>");
				for(CalendarIntervalDTO dto : calendar.getIntervals()){
					request.append("<clic:WeeklyInterval>");
					
					request.append("<clic:WeeklyIntervalStart>");
					request.append("<clic:Day>");
					request.append(dto.getDay());
					request.append("</clic:Day>");
					request.append("<clic:Time>");
					request.append(dto.getStartHour());
					request.append("</clic:Time>");					
					request.append("</clic:WeeklyIntervalStart>");
					
					request.append("<clic:WeeklyIntervalFinish>");
					request.append("<clic:Day>");
					request.append(dto.getDay());
					request.append("</clic:Day>");
					request.append("<clic:Time>");
					request.append(dto.getFinishHour());
					request.append("</clic:Time>");					
					request.append("</clic:WeeklyIntervalFinish>");
					
					request.append("<clic:Status>");
					request.append(dto.getType());
					request.append("</clic:Status>");					
					request.append("</clic:WeeklyInterval>");
				}			
				request.append(" </clic:WeeklyLevel>");		
				request.append("</clic:CalendarIntervals>");
			}	
			
			
			request.append("</clic:CreateCalendar>");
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
				throw new SyncActionException("Error creating the calendar. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				if (key != null && !key.isEmpty()) {
					response.getParams().put(SyncParameterKey.RESPONSE_KEY, key);
					response.getParams().put(SyncParameterKey.RESPONSE_REVISION, revision);
				} else {
					throw new SyncActionException("Error creating the calendar. "
							+ "The key of the calendar was not returned ");
				}
			}

		} catch (SyncActionException e) {
			logger.error("Error creating the calendar",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error creating the calendar",e);
			throw new SyncConnectionException("SOAP error creating the calendar", e);
		} catch (Exception e) {
			logger.error("Error creating the calendar",e);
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

			CalendarDTO calendar = (CalendarDTO) SyncUtils.getParameterValue(parameters, SyncParameterKey.CALENDAR_INFO);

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
			request.append("<clic:UpdateCalendar>");
			request.append("<clic:UseCalendarTimeZone>");
			request.append(calendar.getUseCalendarTimeZone());
			request.append("</clic:UseCalendarTimeZone>");
			request.append("<clic:Calendar>");
			request.append("<clic:Key>");
			request.append(calendar.getKey());
			request.append("</clic:Key>");
			request.append("<clic:Name>");
			request.append(calendar.getName());
			request.append("</clic:Name>");
			
			if(calendar.getBaseCalendarName() != null && !calendar.getBaseCalendarName().isEmpty()){
				request.append("<clic:KeyOfBase>");
				request.append("<clic:Name>");
				request.append(calendar.getBaseCalendarName());
				request.append("</clic:Name>");			
				request.append("</clic:KeyOfBase>");
			}	
			
			request.append("</clic:Calendar>");

			
			if(calendar.getBaseCalendarName().isEmpty()){
				request.append("<clic:CalendarIntervals>");
				request.append("<clic:WeeklyLevel>");
				for(CalendarIntervalDTO dto : calendar.getIntervals()){
					request.append("<clic:WeeklyInterval>");
					
					request.append("<clic:WeeklyIntervalStart>");
					request.append("<clic:Day>");
					request.append(dto.getDay());
					request.append("</clic:Day>");
					request.append("<clic:Time>");
					request.append(dto.getStartHour());
					request.append("</clic:Time>");					
					request.append("</clic:WeeklyIntervalStart>");
					
					request.append("<clic:WeeklyIntervalFinish>");
					request.append("<clic:Day>");
					request.append(dto.getDay());
					request.append("</clic:Day>");
					request.append("<clic:Time>");
					request.append(dto.getFinishHour());
					request.append("</clic:Time>");					
					request.append("</clic:WeeklyIntervalFinish>");
					
					request.append("<clic:Status>");
					request.append(dto.getType());
					request.append("</clic:Status>");					
					request.append("</clic:WeeklyInterval>");
				}			
				request.append(" </clic:WeeklyLevel>");		
				request.append("</clic:CalendarIntervals>");
				
			}
			
			request.append("<clic:OverwriteExisting>");
			request.append("true");
			request.append("</clic:OverwriteExisting>");
			
			
			
			request.append("</clic:UpdateCalendar>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");
			
			InputStream is = new ByteArrayInputStream(request.toString().getBytes());
			
			MimeHeaders headers = new MimeHeaders();			
			headers.addHeader("content-type", "text/xml");
			
			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

//			SOAPMessage soapMessage = SyncUtils.getSoapMessageFromString(request.toString());

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse = SyncUtils.getDocument(soapResponse);
			XPath xPath = XPathFactory.newInstance().newXPath();
			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);
			String keyUpdated = xPath.evaluate("//*[local-name()='Key']/text()", documentResponse);
			String revision = xPath.evaluate("//*[local-name()='Revision']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error updating the calendar. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyUpdated);
				response.getParams().put(SyncParameterKey.RESPONSE_REVISION, revision);
			}

		} catch (SyncActionException e) {
			logger.error("Error updating the calendar",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error updating the calendar",e);
			throw new SyncConnectionException("SOAP error updating the calendar", e);
		} catch (Exception e) {
			logger.error("Error updating the calendar",e);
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
			
			String name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CALENDAR_NAME);	
			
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
			request.append("<clic:DeleteCalendar>");
			
			request.append("<clic:Calendar>");
			request.append("<clic:Name>");
			request.append(name);
			request.append("</clic:Name>");	
			request.append("</clic:Calendar>");
			
			
			request.append("</clic:DeleteCalendar>");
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
			String keyDeleted = xPath.evaluate("//*[local-name()='Calendar']/@Key", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error deleting the calendar. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {
				response.getParams().put(SyncParameterKey.RESPONSE_KEY, keyDeleted);
			}
		} catch (SyncActionException e) {
			logger.error("Error deleting the calendar",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error deleting the calendar",e);
			throw new SyncConnectionException("SOAP error deleting the calendar", e);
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
