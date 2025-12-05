package com.millicom.rm.sync.client;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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

import org.apache.commons.lang.time.DateFormatUtils;
import org.jdom2.Element;
import org.jdom2.Namespace;
import org.jdom2.input.DOMBuilder;
import org.w3c.dom.Document;

import com.millicom.rm.api.dto.RequestGetAvailabilityAppointmentDTO;
import com.millicom.rm.api.dto.ResponseAvailabilityAppointmentDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.sync.util.SyncUtils;

public class AppointmentService {

	private static final String DATE_FORMAT = "yyyy-MM-dd'T'HH:mm':00'";

	/**
	 * 
	 */
	private static final String START_LOG_TIME_GET_DATA = "call get data GetDictionaryItem->MCMaterialType clic";

	/**
	 * 
	 */
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory.getTimeLogger(AppointmentService.class);

	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AppointmentService.class);

	/**
	 * @param parameters
	 * @return
	 * @throws SyncActionException
	 * @throws SyncConnectionException
	 * @throws UnexpectedException
	 */
	public List<ResponseAvailabilityAppointmentDTO> getAppointmentAvailability(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException {

		List<ResponseAvailabilityAppointmentDTO> responseList = new ArrayList<ResponseAvailabilityAppointmentDTO>();

		SOAPConnectionFactory sfc;

		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_TIME_GET_DATA);

		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);

			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);

			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);

			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);

			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT_GET);

			RequestGetAvailabilityAppointmentDTO requestAppointment = (RequestGetAvailabilityAppointmentDTO) parameters
					.get("APPOINTMENT_DTO");

			final TimeZone timeZone = TimeZone.getTimeZone(requestAppointment.getTimeZone());

			final String earlyStart = DateFormatUtils.format(requestAppointment.getEarlyStart(), DATE_FORMAT, timeZone);
			final String dueDate = DateFormatUtils.format(requestAppointment.getDueDate(), DATE_FORMAT, timeZone);
			final String openDate = DateFormatUtils.format(requestAppointment.getOpenDate(), DATE_FORMAT, timeZone);
			final String periodStart = DateFormatUtils.format(requestAppointment.getPeriodStart(), DATE_FORMAT,
					timeZone);
			final String periodFinish = DateFormatUtils.format(requestAppointment.getPeriodFinish(), DATE_FORMAT,
					timeZone);

			StringBuilder request = new StringBuilder();

			request.append(
					"<soapenv:Envelope xmlns:clic=\"http://www.clicksoftware.com\" xmlns:opt=\"http://www.clicksoftware.com/OptionalParameters\" xmlns:sch=\"http://xmlns.tigo.com/TigoFS/FiedlServiceProxy/ExtendedGetAppointmentsEx2MCRequest/V1/schema\" xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">");
			request.append("<soapenv:Header>");
			request.append(
					"<wsse:Security soapenv:mustUnderstand=\"1\" xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">");
			request.append("<wsse:UsernameToken wsu:Id=\"UsernameToken-39BE2EC633A1B2745314809693509932\">");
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
			request.append("<sch:ExtendedGetAppointmentsEx2MCRequest>");
			request.append("<nodo>");
			request.append(requestAppointment.getNodeName());
			request.append("</nodo>");
			request.append("<clic:ExtendedGetAppointmentsEx2>");
			request.append("<clic:Task>");
			request.append("<clic:CallID>");
			request.append(requestAppointment.getCallID());
			request.append("</clic:CallID>");
			request.append("<clic:Number>");
			request.append(requestAppointment.getNumber().toString());
			request.append("</clic:Number>");
			request.append("<clic:Priority>");
			request.append(requestAppointment.getPriority().toString());
			request.append("</clic:Priority>");
			request.append("<clic:Duration/>");
			request.append("<clic:EarlyStart>");
			request.append(earlyStart);
			request.append("</clic:EarlyStart>");
			request.append("<clic:LateStart/>");
			request.append("<clic:DueDate>");
			request.append(dueDate);
			request.append("</clic:DueDate>");
			request.append("<clic:OpenDate>");
			request.append(openDate);
			request.append("</clic:OpenDate>");
			request.append("<clic:Area>");
			request.append(requestAppointment.getArea());
			request.append("</clic:Area>");
			request.append("<clic:Region>");
			request.append("<clic:Name>");
			request.append(requestAppointment.getRegion());
			request.append("</clic:Name>");
			request.append("</clic:Region>");
			request.append("<clic:District>");
			request.append(requestAppointment.getDistrict());
			request.append("</clic:District>");
			request.append("<clic:Street>");
			request.append(requestAppointment.getMCBillingAccountInfo());
			request.append("</clic:Street>");
			request.append("<clic:City>");
			request.append(requestAppointment.getCity());
			request.append("</clic:City>");
			request.append("<clic:CountryID/>");
			request.append("<clic:NumberOfRequiredEngineers>");
			request.append(requestAppointment.getNumberOfRequiredEngineers().toString());
			request.append("</clic:NumberOfRequiredEngineers>");
			request.append("<clic:TaskTypeCategory>");
			request.append(requestAppointment.getTaskTypeCategory());
			request.append("</clic:TaskTypeCategory>");
			request.append("<clic:TaskType>");
			request.append(requestAppointment.getTaskType());
			request.append("</clic:TaskType>");
			request.append("<clic:Latitude>");
			request.append(requestAppointment.getLatitude());
			request.append("</clic:Latitude>");
			request.append("<clic:Longitude>");
			request.append(requestAppointment.getLongitude());
			request.append("</clic:Longitude>");
			request.append("</clic:Task>");
			request.append("<clic:Profile>");
			request.append(requestAppointment.getProfile());
			request.append("</clic:Profile>");
			request.append("<clic:Period>");
			request.append("<clic:Start>");
			request.append(periodStart);
			request.append("</clic:Start>");
			request.append("<clic:Finish>");
			request.append(periodFinish);
			request.append("</clic:Finish>");
			request.append("</clic:Period>");
			request.append("<clic:ExcludeCurrentAppointment>");
			request.append(String.valueOf(requestAppointment.isExcludeCurrentAppointment()));
			request.append("</clic:ExcludeCurrentAppointment>");
			request.append("</clic:ExtendedGetAppointmentsEx2>");
			request.append("</sch:ExtendedGetAppointmentsEx2MCRequest>");
			request.append("</soapenv:Body>");
			request.append("</soapenv:Envelope>");

			String requestString = request.toString();

			if (logger.isDebugEnabled()) {
				logger.debug("Request getData\n" + requestString);
			}

			InputStream is = new ByteArrayInputStream(requestString.getBytes());

			MimeHeaders headers = new MimeHeaders();
			headers.addHeader("content-type", "text/xml");

			SOAPMessage sm = MessageFactory.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL).createMessage(headers, is);

			URL endpoint = new URL(endPoint);
			SOAPMessage soapResponse = connection.call(sm, endpoint);
			Document documentResponse;
			documentResponse = SyncUtils.getDocument(soapResponse);

			if (logger.isDebugEnabled()) {
				logger.debug("Response getData\n" + SyncUtils.toString(soapResponse));
			}

			XPath xPath = XPathFactory.newInstance().newXPath();

			String faultCode = xPath.evaluate("//*[local-name()='faultcode']/text()", documentResponse);
			String faultString = xPath.evaluate("//*[local-name()='faultstring']/text()", documentResponse);

			if (faultCode != null && !faultCode.isEmpty()) {
				throw new SyncActionException("Error getting the material type. " + "faultCode = " + faultCode
						+ " faultString= " + faultString);
			} else {

				DOMBuilder in = new DOMBuilder();
				org.jdom2.Document jdomDoc = in.build(documentResponse);

				Element root = jdomDoc.getRootElement();

				Namespace nameSpace = Namespace.getNamespace("s", "http://schemas.xmlsoap.org/soap/envelope/");
				Element body = root.getChild("Body", nameSpace);

				Element getExtendedGetAppointmentsEx2Response = null;
				for (Element e : body.getChildren()) {
					getExtendedGetAppointmentsEx2Response = e;
				}

				Element getOptionalAppointments = null;
				if (getExtendedGetAppointmentsEx2Response != null) {

					for (Element e : getExtendedGetAppointmentsEx2Response.getChildren()) {
						getOptionalAppointments = e;
					}

				} else {
					responseList = null;
					return responseList;
				}

				List<Element> timeIntervalList = new ArrayList<Element>();

				if (getOptionalAppointments != null) {

					for (Element e : getOptionalAppointments.getChildren()) {
						timeIntervalList.add(e);
					}

				} else {
					responseList = null;
					return responseList;
				}

				if (!timeIntervalList.isEmpty()) {

					for (Element e : timeIntervalList) {
						ResponseAvailabilityAppointmentDTO dto = new ResponseAvailabilityAppointmentDTO();

						for (Element object : e.getChildren()) {

							SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");

							try {

								if (object.getName().equals("Start")) {
									String stringStart = String.valueOf(object.getValue());
									Date dateStart = formatter.parse(stringStart.replaceAll("Z$", "+0000"));

									dto.setStart(dateStart);

								}
								if (object.getName().equals("Finish")) {
									String stringFinish = String.valueOf(object.getValue());
									Date dateFinish = formatter.parse(stringFinish.replaceAll("Z$", "+0000"));

									dto.setFinish(dateFinish);

								}
								if (object.getName().equals("Grade")) {

									dto.setGrade(Integer.parseInt(String.valueOf(object.getValue())));

								}

							} catch (ParseException pe) {
								logger.error("Parse exception", pe);
							}
						}
						responseList.add(dto);
					}

				} else {
					responseList = null;
					return responseList;
				}

			}

		} catch (SyncActionException e) {
			logger.error("Error getting the contract type", e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the contract type", e);
			throw new SyncConnectionException("SOAP error getting the contract type", e);
		} catch (UnexpectedException e) {
			logger.error("Error getting the contract type", e);
			throw e;
		} catch (Exception e) {
			logger.error("Error getting the contract type", e);
			throw new UnexpectedException("Unexpected exception", e);
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}

		return responseList;
	}

}
