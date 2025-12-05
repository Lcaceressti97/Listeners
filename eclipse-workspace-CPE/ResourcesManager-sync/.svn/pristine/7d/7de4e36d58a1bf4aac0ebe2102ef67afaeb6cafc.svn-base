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

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISyncService;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.sync.util.SyncUtils;

/**
 * 
 * @author mcepeda
 *
 */
public final class AreaService implements ISyncService{
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AreaService.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#create(java.util.Map)
	 */
	@Override
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#edit(java.util.Map)
	 */
	@Override
	public SyncResponseDTO edit(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#delete(java.util.Map)
	 */
	@Override
	public SyncResponseDTO delete(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException,
			UnexpectedException {
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.api.sync.ISyncService#getData(java.util.Map)
	 */
	@Override
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException {
		logger.info("Getting the information of area");
		
		List<SyncResponseDTO> responseList = new ArrayList<SyncResponseDTO>();	
		
		SOAPConnectionFactory sfc;
		String name = null;
		
		try {
			sfc = SOAPConnectionFactory.newInstance();
			SOAPConnection connection = sfc.createConnection();

			String userName = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.USER_NAME);
			String password = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CONT);
			String nonce = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.NONCE);
			String createdDate = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.CREATED_DATE);
			String endPoint = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.ENDPOINT_GET);
			
			name = (String) SyncUtils.getParameterValue(parameters, SyncParameterKey.AREA_NAME);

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
			request.append("Area");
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
				throw new SyncActionException("Error getting the area. " + "faultCode = " + faultCode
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
				
				if(dictionaryItems != null){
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
						}
						
						if(StringUtils.isEmpty(name))
							responseList.add(dto);
						else if(name.equalsIgnoreCase((String) dto.getParams().get(SyncParameterKey.RESPONSE_NAME))) 
							responseList.add(dto);
					}		
				}
				
			}

		} catch (SyncActionException e) {
			logger.error("Error getting the area",e);
			throw e;
		} catch (SOAPException e) {
			logger.error("SOAP error getting the area",e);
			throw new SyncConnectionException("SOAP error getting the area", e);
		} catch (Exception e) {
			logger.error("Error getting the area",e);
			throw new UnexpectedException("Unexpected exception",e);
		}		
		
		return responseList;
	}

}
