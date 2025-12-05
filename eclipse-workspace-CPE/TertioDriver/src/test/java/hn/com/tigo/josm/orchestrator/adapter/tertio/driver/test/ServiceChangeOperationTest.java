package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.google.gson.Gson;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.operations.ServiceChangeOperation;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;

public class ServiceChangeOperationTest extends AbstractTest{

	public ServiceChangeOperationTest() throws AdapterException {
		
	}

	@Test
	public void testAction()  {
		final ServiceChangeOperation operation = new ServiceChangeOperation(getActionRequest());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public ServiceChangeOperationRequest getActionRequest() {
	
		String json ="{\r\n" + 
				"	\"ServiceRequestResponse\": {\r\n" + 
				"		\"ServiceRequest\": {\r\n" + 
				"			\"ServiceOrderType\": \"SYNCHRONISE_NETWORK\",\r\n" + 
				"			\"TransactionId\": \"CRM0123\",\r\n" + 
				"			\"ApplicationKeys\": {\r\n" + 
				"				\"ApplicationKey\": [{\r\n" + 
				"						\"Name\": \"MSISDN\",\r\n" + 
				"						\"Value\": \"50496388085\"\r\n" + 
				"					}, {\r\n" + 
				"						\"Name\": \"IMSI\",\r\n" + 
				"						\"Value\": \"708020030922406\"\r\n" + 
				"					}\r\n" + 
				"				]\r\n" + 
				"			},\r\n" + 
				"			\"Priority\": \"5\",\r\n" + 
				"			\"SOData\": {\r\n" + 
				"				\"ServiceOrderRequests\": {\r\n" + 
				"					\"NumberOfRecords\": \"1\",\r\n" + 
				"					\"Request\": {\r\n" + 
				"						\"OrderType\": \"SYNCHRONISE\",\r\n" + 
				"						\"TransactionId\": \"CRM0123\",\r\n" + 
				"						\"SequenceNumber\": \"1\",\r\n" + 
				"						\"ApplicationKeyValues\": {\r\n" + 
				"							\"Key\": [{\r\n" + 
				"									\"KeyName\": \"MSISDN\",\r\n" + 
				"									\"KeyValue\": \"50496388085\"\r\n" + 
				"								}, {\r\n" + 
				"									\"KeyName\": \"IMSI\",\r\n" + 
				"									\"KeyValue\": \"708020030922406\"\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						},\r\n" + 
				"						\"ServiceChangeRequest\": {\r\n" + 
				"							\"Operation\": \"SYNC\",\r\n" + 
				"							\"Refresh\": \"true\",\r\n" + 
				"							\"SubscriberKey\": \"708020030922406\",\r\n" + 
				"							\"AlternateSubscriberKey\": \"50496388085\"\r\n" + 
				"						}\r\n" + 
				"					}\r\n" + 
				"				}\r\n" + 
				"			}\r\n" + 
				"		}\r\n" + 
				"	}\r\n" + 
				"}";
		
		ServiceChangeOperationRequest testeo = null;
		try {
            Gson gson = new Gson();
            testeo = gson.fromJson(json, ServiceChangeOperationRequest.class);
            return testeo;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return testeo;
	}
	
	
	@Test
	public void testActivation()  {
		final ServiceChangeOperation operation = new ServiceChangeOperation(getActivationRequest());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public ServiceChangeOperationRequest getActivationRequest() {
	
		String json ="{\r\n" + 
				"      \"ServiceRequestResponse\": {\r\n" + 
				"         \"ServiceRequest\": {\r\n" + 
				"            \"ServiceOrderType\": \"MOD_SUB\",\r\n" + 
				"            \"TransactionId\": \"CRM0170\",\r\n" + 
				"            \"ApplicationKeys\": {\r\n" + 
				"               \"ApplicationKey\": [\r\n" + 
				"                  {\r\n" + 
				"                     \"Name\": \"MSISDN\",\r\n" + 
				"                     \"Value\": \"50496388085\"\r\n" + 
				"                  },\r\n" + 
				"                  {\r\n" + 
				"                     \"Name\": \"IMSI\",\r\n" + 
				"                     \"Value\": \"708020030922406\"\r\n" + 
				"                  }\r\n" + 
				"               ]\r\n" + 
				"            },\r\n" + 
				"            \"Priority\": \"5\",\r\n" + 
				"            \"SOData\": {\r\n" + 
				"               \"ServiceOrderRequests\": {\r\n" + 
				"                  \"NumberOfRecords\": \"1\",\r\n" + 
				"                  \"Request\": {\r\n" + 
				"                     \"OrderType\": \"MOD_SUB\",\r\n" + 
				"                     \"TransactionId\": \"CRM0170\",\r\n" + 
				"                     \"ApplicationKeyValues\": {\r\n" + 
				"					 \"Key\": [{\r\n" + 
				"                           \"KeyName\": \"MSISDN\",\r\n" + 
				"                           \"KeyValue\": \"50496388085\"\r\n" + 
				"                        },\r\n" + 
				"                        {\r\n" + 
				"                           \"KeyName\": \"IMSI\",\r\n" + 
				"                           \"KeyValue\": \"708020030922406\"\r\n" + 
				"                        }\r\n" + 
				"                      ]\r\n" + 
				"					 },\r\n" + 
				"                     \"ServiceChangeRequest\": {\r\n" + 
				"                        \"AlternateSubscriberKey\": \"50496388085\",\r\n" + 
				"                        \"Operation\": \"Modify\",\r\n" + 
				"                        \"SubscriberKey\": \"708020030922406\",\r\n" + 
				"                        \"ModifiedServices\": {\r\n" + 
				"						   \"ServiceDescription\": [{\r\n" + 
				"                              \"ServiceTag\": \"GSMSUB\",\r\n" + 
				"                              \"ParameterDesc\": [\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"IMSI\",\r\n" + 
				"                                    \"ParameterValue\": \"708020030922406\"\r\n" + 
				"                                 },\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"MSISDN\",\r\n" + 
				"                                    \"ParameterValue\": \"50496388085\"\r\n" + 
				"                                 }\r\n" + 
				"                              ]\r\n" + 
				"                           },\r\n" + 
				"                           {\r\n" + 
				"                              \"ServiceTag\": \"VPN\",\r\n" + 
				"                              \"ParameterDesc\": [\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"STYPE\",\r\n" + 
				"                                    \"ParameterValue\": \"31\"\r\n" + 
				"                                 },\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"CSP\",\r\n" + 
				"                                    \"ParameterValue\": \"20\"\r\n" + 
				"                                 }\r\n" + 
				"                              ]\r\n" + 
				"                           }\r\n" + 
				"                        ]\r\n" + 
				"                     }}\r\n" + 
				"                  }\r\n" + 
				"               }\r\n" + 
				"            }\r\n" + 
				"         }\r\n" + 
				"      }\r\n" + 
				"  \r\n" + 
				"}";
		
		ServiceChangeOperationRequest testeo = null;
		try {
            Gson gson = new Gson();
            testeo = gson.fromJson(json, ServiceChangeOperationRequest.class);
            return testeo;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return testeo;
	}
	
	
	@Test
	public void testActivationPos()  {
		final ServiceChangeOperation operation = new ServiceChangeOperation(getActivationPosRequest());
		try {
			final TaskResponseType response = driver.executeDriver(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	public ServiceChangeOperationRequest getActivationPosRequest() {
	
		String json ="{\r\n" + 
				"      \"ServiceRequestResponse\": {\r\n" + 
				"         \"ServiceRequest\": {\r\n" + 
				"            \"ServiceOrderType\": \"ADD_SUB\",\r\n" + 
				"            \"TransactionId\": \"CRM0073\",\r\n" + 
				"            \"ApplicationKeys\": {\r\n" + 
				"               \"ApplicationKey\": [\r\n" + 
				"                  {\r\n" + 
				"                     \"Name\": \"MSISDN\",\r\n" + 
				"                     \"Value\": \"50499591562\"\r\n" + 
				"                  },\r\n" + 
				"                  {\r\n" + 
				"                     \"Name\": \"IMSI\",\r\n" + 
				"                     \"Value\": \"708020035580531\"\r\n" + 
				"                  }\r\n" + 
				"               ]\r\n" + 
				"            },\r\n" + 
				"            \"Priority\": \"5\",\r\n" + 
				"            \"SOData\": {\r\n" + 
				"               \"ServiceOrderRequests\": {\r\n" + 
				"                  \"NumberOfRecords\": \"1\",\r\n" + 
				"                  \"Request\": {\r\n" + 
				"                     \"OrderType\": \"ADD_SUB\",\r\n" + 
				"                     \"TransactionId\": \"CRM0073\",\r\n" + 
				"                     \"ApplicationKeyValues\": {						\r\n" + 
				"					      \"Key\": [{\r\n" + 
				"                           \"KeyName\": \"MSISDN\",\r\n" + 
				"                           \"KeyValue\": \"50499591562\"\r\n" + 
				"                        },\r\n" + 
				"                        {\r\n" + 
				"                           \"KeyName\": \"IMSI\",\r\n" + 
				"                           \"KeyValue\": \"708020035580531\"\r\n" + 
				"                        }\r\n" + 
				"                     ]\r\n" + 
				"					 },\r\n" + 
				"                     \"ServiceChangeRequest\": {\r\n" + 
				"                        \"AlternateSubscriberKey\": \"50422652718\",\r\n" + 
				"                        \"Operation\": \"Activate\",\r\n" + 
				"                        \"SubscriberKey\": \"708020035580531\",\r\n" + 
				"                        \"RequiredServices\": {\r\n" + 
				"						   \"ServiceDescription\": [{\r\n" + 
				"                              \"ServiceTag\": \"GSMSUB\",\r\n" + 
				"                              \"ParameterDesc\": [\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"IMSI\",\r\n" + 
				"                                    \"ParameterValue\": \"708020035580531\"\r\n" + 
				"                                 },\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"MSISDN\",\r\n" + 
				"                                    \"ParameterValue\": \"50499591562\"\r\n" + 
				"                                 }\r\n" + 
				"                              ]\r\n" + 
				"                           },\r\n" + 
				"                           {\r\n" + 
				"                              \"ServiceTag\": \"483_PREPAID_SERVICE\",\r\n" + 
				"                              \"ParameterDesc\": [\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"PROFILE\",\r\n" + 
				"                                    \"ParameterValue\": \"10\"\r\n" + 
				"                                 },\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"COS\",\r\n" + 
				"                                    \"ParameterValue\": \"P_GEN\"\r\n" + 
				"                                 },\r\n" + 
				"                                 {\r\n" + 
				"                                    \"ParameterTag\": \"SECONDS\",\r\n" + 
				"                                    \"ParameterValue\": \"10\"\r\n" + 
				"                                 }\r\n" + 
				"                              ]\r\n" + 
				"                           }\r\n" + 
				"                        ]\r\n" + 
				"                     }\r\n" + 
				"                  }\r\n" + 
				"                }\r\n" + 
				"               }\r\n" + 
				"            }\r\n" + 
				"        }\r\n" + 
				"	}\r\n" + 
				"}";
		
		ServiceChangeOperationRequest testeo = null;
		try {
            Gson gson = new Gson();
            testeo = gson.fromJson(json, ServiceChangeOperationRequest.class);
            return testeo;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return testeo;
	}
	
}
