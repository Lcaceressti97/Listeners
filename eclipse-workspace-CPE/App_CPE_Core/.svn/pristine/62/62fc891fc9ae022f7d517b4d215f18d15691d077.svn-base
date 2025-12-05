package hn.com.tigo.ocep.common.util;

import hn.com.tigo.ocep.common.ContextCache;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.w3c.dom.NodeList;

public class HttpConsumer extends HttpServiceInvoker {
	
	private static HttpBuilder httpBuilder = HttpBuilder.getInstance();

	private ContextCache _contextCache = ContextCache.getInstance();
	
	public HttpConsumer(final String url, final Map<String, String> properties) {
		super(url, httpBuilder, properties);
	}

	public String getResponseBody() throws NotificationEngineException {
		
        String result = null;
        
		try {
			final SOAPBody body = convertToSoapBody();
			result = body.toString();
			
		} catch (IOException | SOAPException e) {
			throw new NotificationEngineException(e.getMessage(), e);
		}

		return result;
	}

		
	public String getNodeElement(final String elementName) throws NotificationEngineException{
		String nodeElement = null;
		SOAPBody soapBody;
		try {
			soapBody = convertToSoapBody();
			final NodeList resHeader = soapBody.getElementsByTagName(elementName);
			if (resHeader.getLength() > 0) {
				nodeElement = resHeader.item(0).toString();
			}
		} catch (IOException | SOAPException e) {
			throw new NotificationEngineException(e.getMessage(), e);
		}
		
		return nodeElement;
	}
	
	
	private SOAPBody convertToSoapBody() throws IOException, SOAPException {
		final InputStream is = new ByteArrayInputStream(_resultMessage.getBytes(StandardCharsets.UTF_8));
		final SOAPMessage message = _contextCache.getMessageFactory().createMessage(null, is);
		SOAPBody body = message.getSOAPBody();
	    return body;
	}
}
