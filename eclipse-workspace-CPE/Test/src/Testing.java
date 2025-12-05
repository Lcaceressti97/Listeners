import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.json.JSONObject;
import org.json.XML;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;

import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ActionDescription;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ModifiedServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ParameterDesc;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Personalisation;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Request;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.RequiredServices;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceDescription;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceRequestResponse;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.Testeo;

public class Testing {

	public static final String HEADER_REQUEST = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:inp=\"http://InputMessageNamespace\" xmlns:typ=\"http://www.evolving.com/wsdl/sa/v1/types\"><soap:Header/>\r\n";

	public static final String BODY_REQUEST = "       <soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys>%s</ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request %s><ApplicationKeyValues>%s</ApplicationKeyValues><ServiceChangeRequest %s>%s</ServiceChangeRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	public static final String BODY_REQUEST_ACTION = "<soap:Body><ServiceRequestResponse><ServiceRequest><ServiceOrderType>%s</ServiceOrderType><TransactionId>%s</TransactionId><ApplicationKeys>%s</ApplicationKeys><Priority>%s</Priority><SuspendSeq>%s</SuspendSeq><Recovery>%s</Recovery><RegionName>%s</RegionName><ReceivedTimestamp>%s</ReceivedTimestamp><SOData><ServiceOrderRequests NumberOfRecords=\"%s\"><Request %s><ApplicationKeyValues>%s</ApplicationKeyValues><ActionRequest>%s</ActionRequest></Request></ServiceOrderRequests></SOData></ServiceRequest></ServiceRequestResponse></soap:Body></soap:Envelope>";

	public static void main(String[] args){
		
		
		/*String request = "<?xml version='1.0' encoding='UTF-8'?><S:Envelope xmlns:S=\"http://schemas.xmlsoap.org/soap/envelope/\"><S:Header><WorkContext xmlns=\"http://oracle.com/weblogic/soap/workarea/\">rO0ABXdHABF3ZWJsb2dpYy5hcHAuSk9TTQAAANYAAAAjd2VibG9naWMud29ya2FyZWEuU3RyaW5nV29ya0NvbnRleHQABTIuMC4zAAA=</WorkContext></S:Header><S:Body><ns0:complexProductResponseOrder xmlns:ns3=\"http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1\" xmlns:ns0=\"http://tigo.com/josm/gateway/services/order/ComplexOrderRequest/V1\"><transactionID>a21b7e3b-782b-4acc-bf87-ddd075098ff3</transactionID><code>0</code><message>Operation Successful</message><orderResponseDetail><ns3:productId>738</ns3:productId><ns3:responseCode>0</ns3:responseCode><ns3:responseDescription>sun.org.mozilla.javascript.internal.EcmaError: ReferenceError: \"TRANSACTIONID\" is not defined. (&lt;Unknown source>#12) in &lt;Unknown source> at line number 12</ns3:responseDescription><ns3:parameters><parameter><name>BPMN_RESPONSE_CODE</name><value>201</value></parameter><parameter><name>BPMN_RESPONSE_MESSAGE</name><value>FAILED</value></parameter></ns3:parameters></orderResponseDetail></ns0:complexProductResponseOrder></S:Body></S:Envelope>";
		
	
		int length = request.length();
		String[] partsResponse = request.split("BPMN_RESPONSE_MESSAGEss");
		System.out.println(request.length());
		String part2 = partsResponse[0];
		if(part2.length() != length) {
			System.out.println(part2.length());
		}
		String[] parts3 = part2.split("value");
		String part4 = parts3[1];
		String[] part5 = part4.split("<");
		String part6 = part5[0];
		String partFinal = part6.substring(1, part6.length());
		System.out.println(partFinal);
		
		String[] parts1 = request.split("BPMN_RESPONSE_CODE");
		String part21 = parts1[1];
		String[] parts31 = part21.split("value");
		String part41 = parts31[1];
		String[] part51 = part41.split("<");
		String part61 = part51[0];
		String partFinal1 = part61.substring(1, part61.length());
		System.out.println(partFinal1);
		
		/*String[] parts1 = request.split("BPMN_RESPONSE_CODE");
		String part2 = parts1[1];
		String[] parts3 = part2.split("value");
		String part4 = parts3[1];
		String[] part5 = part4.split("<");
		String part6 = part5[0];
		String partFinal = part6.substring(1, part6.length());
		
		if (validateResponseCode.equals("0") && partFinal.equals("201")) {
			System.out.println("si");
		}
		
		/*int charPosition = request.length()-1;
		char lastChar = request.charAt(charPosition);	
		String requestProcess;
		
		if(!String.valueOf(lastChar).contains(">")) {
			requestProcess = request.substring(0,request.length()-1);
			System.out.println("si");
		}else {
			requestProcess = request;
			System.out.println("si no");
		}
		
		System.out.println(requestProcess);
		/*int uno = 1;
		if(uno<1) {
			System.out.println("si no");
		}*/
		
		
		
/*
			Date date = new Date();
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			System.out.println(date);
			calendar.add(Calendar.SECOND, 10);
			Date dateOut = calendar.getTime();
			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String fechaFinal = dateFormat.format(dateOut);
			String timeAlive = fechaFinal;
			
			System.out.println(timeAlive);
			*/
		
		String json ="{\r\n" + 
				"	\"ServiceRequestResponse\": {\r\n" + 
				"		\"ServiceRequest\": {\r\n" + 
				"			\"ServiceOrderType\": \"MOD_SUB\",\r\n" + 
				"			\"TransactionId\": \"CRM0161\",\r\n" + 
				"			\"ApplicationKeys\": {\r\n" + 
				"				\"ApplicationKey\": [{\r\n" + 
				"						\"Name\": \"MSISDN\",\r\n" + 
				"						\"Value\": \"50496388085\"\r\n" + 
				"					}, {\r\n" + 
				"						\"Name\": \"IMSI\",\r\n" + 
				"						\"Value\": \"708020027810672\"\r\n" + 
				"					}\r\n" + 
				"				]\r\n" + 
				"			},\r\n" + 
				"			\"Priority\": \"5\",\r\n" + 
				"			\"SuspendSeq\": null,\r\n" + 
				"			\"Recovery\": null,\r\n" + 
				"			\"RegionName\": null,\r\n" + 
				"			\"ReceivedTimestamp\": null,\r\n" + 
				"			\"SOData\": {\r\n" + 
				"				\"ServiceOrderRequests\": {\r\n" + 
				"					\"NumberOfRecords\": \"1\",\r\n" + 
				"					\"Request\": {\r\n" + 
				"						\"OrderType\": \"CHANGE_IMSI\",\r\n" + 
				"						\"TransactionId\": \"CRM0161\",\r\n" + 
				"						\"ApplicationKeyValues\": {\r\n" + 
				"							\"Key\": [{\r\n" + 
				"									\"KeyName\": \"MSISDN\",\r\n" + 
				"									\"KeyValue\": \"50496388085\"\r\n" + 
				"								}, {\r\n" + 
				"									\"KeyName\": \"IMSI\",\r\n" + 
				"									\"KeyValue\": \"708020027810672\"\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						},\r\n" + 
				"						\"ServiceChangeRequest\": {\r\n" + 
				"							\"AlternateSubscriberKey\": \"50496388085\",\r\n" + 
				"							\"Operation\": \"Modify\",\r\n" + 
				"							\"SubscriberKey\": \"708020027810672\",\r\n" + 
				"							\"NewSubscriberKey\": \"708020030922406\",\r\n" + 
				"							\"ModifiedServices\": {\r\n" + 
				"								\"ServiceDescription\": [{\r\n" + 
				"										\"ServiceTag\": \"GSMSUB\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"IMSI\",\r\n" + 
				"												\"ParameterValue\": \"708020030922406\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"MSISDN\",\r\n" + 
				"												\"ParameterValue\": \"50496388085\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}\r\n" + 
				"								]\r\n" + 
				"							}\r\n" + 
				"						}\r\n" + 
				"					}\r\n" + 
				"				}\r\n" + 
				"			}\r\n" + 
				"		}\r\n" + 
				"	}\r\n" + 
				"}";
		
		
		
		
		/*if (json.contains(TertioConstantsDriver.FAULT)) {
			String valueResponse = getChain(json, TertioConstantsDriver.ERROR_START_TAG,
					TertioConstantsDriver.ERROR_END_TAG);
			String valueInfo = getChain(valueResponse, TertioConstantsDriver.INFO_START_TAG,
					TertioConstantsDriver.INFO_END_TAG);
			String errorMessage = String.format(TertioConstantsDriver.ERROR_MESSAGE, valueInfo);
			
			System.out.println(errorMessage);
		} 
		*/
		
		
		
		
		try {
            Gson gson = new Gson();
            Testeo testeo = gson.fromJson(json, Testeo.class);

			//String jsonss = gson.toJson(testeo);
			//final ObjectMapper mapper = new ObjectMapper();
			//Testeo testeo = mapper.readValue(json, Testeo.class);
			//System.out.println(jsonss);
			//System.out.println(testeo.getServiceRequestResponse().getServiceRequest().getPriority());
			//System.out.println(testeo.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests().getRequest().getServiceChangeRequest().getRequiredServices().getServiceDescriptionc().get(0).getServiceTag());
			System.out.println(generateRequest(testeo).replaceAll("null", ""));
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("fallo");
		}
	}
	
	public static String generateRequest(Testeo request) throws Exception{

		if (request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests().getRequest()
				.getActionRequest() != null) {

			return ActionRequestUtil.getActionRequest(request);
		} else if (request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
				.getRequest().getServiceChangeRequest().getRequiredServices() != null) {

			return RequiredServiceUtil.getRequiredService(request);
		} else {

			return ModifiedServicesUtil.getModifiedServices(request);
		}

	}
	

	private static String getChain(final String result, final String start, final String end) {

		int chainStart = result.indexOf(start);
		chainStart = chainStart + start.length();
		int chainEnd = result.indexOf(end);
		String valueChain = result.substring(chainStart, chainEnd);

		return valueChain;
	}

	
	
	}
