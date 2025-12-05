package hn.com.tigo.ne.core.test;

import static org.junit.Assert.fail;
import hn.com.tigo.ocep.common.util.HttpConsumer;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.apache.http.client.ClientProtocolException;
import org.junit.Test;

public class FactoriesTest {
	
	private static final String REQUEST = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:v1=\"http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1\"> <soapenv:Header/> <soapenv:Body> <v1:complexOrderRequestInstance> <channelId>1</channelId> <externalTransacionId>777</externalTransacionId> <comment>Test CPE Cluster</comment> <allOrNothing>true</allOrNothing> <orderRequestDetail> <subscriberId>99569702</subscriberId> <productId>21</productId> <quantity>1</quantity> <orderType>PURCHASE</orderType> <additionalParameters> <parameter> <key>mensaje</key> <value>test</value> </parameter> <parameter> <key>FROM</key> <value>TIGO</value> </parameter> </additionalParameters> </orderRequestDetail> </v1:complexOrderRequestInstance> </soapenv:Body> </soapenv:Envelope>";

	private static final String REQUEST_2 = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"http://service.business.deezerapi.millicom.com/\"><soapenv:Header/><soapenv:Body><ser:getSubscriber><operatorId>15</operatorId><msisdnSubscriber>95464866</msisdnSubscriber></ser:getSubscriber></soapenv:Body></soapenv:Envelope>";
	
	@Test
	public void testServiceInvokerSchedule() throws  UnsupportedOperationException, SOAPException, ClientProtocolException, IOException {
		//final String url = "http://192.168.159.193:7003/ExecuteComplexOrder/ExecuteComplexOrderService?WSDL";
		final String url = "http://192.168.164.233:7003/Deezer/DeezerService?WSDL";
		
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "close");
		
		/*
		final HttpConsumer httpConsumer = new HttpConsumer(url, httpProperties);
		try {
			httpConsumer.invokeService(REQUEST_2);
			final String body = httpConsumer.getResponseBody();
			System.out.println("BODY: " + body);
			final String element = httpConsumer.getNodeElement("description");
			System.out.println("NODE ELEMENT: " + element);
			
		} catch (NotificationEngineException e) {
			fail();
		}*/
			
	}
	
}
