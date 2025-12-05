package hn.com.tigo.josm.orchestrator.adapter.tertio.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;


import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.tertio.utils.TertioAdapterConstants;

public class ServiceChangeMockTaskTest extends AbstractTest{

	public ServiceChangeMockTaskTest() throws Exception {
		super("java:global/TertioAdapter/ServiceChangeMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void testAction()  {
		
		try {
			final TaskResponseType response = task.executeTask(buildTaskRequestAction());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType buildTaskRequestAction() {
		final ParameterArray parameterArray = new ParameterArray();
		
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(TertioAdapterConstants.JSON);
		parameterTypeReq.setValue("{\r\n" + 
				"	\"ServiceRequestResponse\": {\r\n" + 
				"		\"ServiceRequest\": {\r\n" + 
				"			\"ServiceOrderType\": \"MOD_SUB\",\r\n" + 
				"			\"TransactionId\": \"CRM0119\",\r\n" + 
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
				"						\"OrderType\": \"CONFIGURE_GPRS\",\r\n" + 
				"						\"TransactionId\": \"CRM0119\",\r\n" + 
				"						\"ApplicationKeyValues\": {\r\n" + 
				"							\"Key\": [{\r\n" + 
				"									\"KeyName\": \"MSISDN\",\r\n" + 
				"									\"KeyValue\": \"50496388085\"\r\n" + 
				"								}, {\r\n" + 
				"									\"KeyName\": \"IMSI\",\r\n" + 
				"									\"KeyValue\": \"708020030922406708020030922406\"\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						},\r\n" + 
				"						\"ActionRequest\": {\r\n" + 
				"							\"ActionDescription\": [{\r\n" + 
				"									\"ActionTag\": \"CONFIGURE_GPRS\",\r\n" + 
				"									\"Operation\": \"MODIFY\",\r\n" + 
				"									\"SequenceNumber\": \"1\",\r\n" + 
				"									\"ParameterDesc\": [{\r\n" + 
				"											\"ParameterTag\": \"EQOSID\",\r\n" + 
				"											\"ParameterValue\": \"401\"\r\n" + 
				"										}, {\r\n" + 
				"											\"ParameterTag\": \"APNID\",\r\n" + 
				"											\"ParameterValue\": \"1\"\r\n" + 
				"										}, {\r\n" + 
				"											\"ParameterTag\": \"MSISDN\",\r\n" + 
				"											\"ParameterValue\": \"50496388085\"\r\n" + 
				"										}\r\n" + 
				"									]\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						}\r\n" + 
				"					}\r\n" + 
				"				}\r\n" + 
				"			}\r\n" + 
				"		}\r\n" + 
				"	}\r\n" + 
				"}");
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
	
	
	@Test
	public void testActivation()  {
		
		try {
			final TaskResponseType response = task.executeTask(buildTaskRequestActivation());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType buildTaskRequestActivation() {
		final ParameterArray parameterArray = new ParameterArray();
		
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(TertioAdapterConstants.JSON);
		parameterTypeReq.setValue("{\r\n" + 
				"	\"ServiceRequestResponse\": {\r\n" + 
				"		\"ServiceRequest\": {\r\n" + 
				"			\"ServiceOrderType\": \"ADD_SUB\",\r\n" + 
				"			\"TransactionId\": \"123411777901\",\r\n" + 
				"			\"ApplicationKeys\": {\r\n" + 
				"				\"ApplicationKey\": [{\r\n" + 
				"						\"Name\": \"MSISDN\",\r\n" + 
				"						\"Value\": \"50494502399\"\r\n" + 
				"					}, {\r\n" + 
				"						\"Name\": \"IMSI\",\r\n" + 
				"						\"Value\": \"708020031297191\"\r\n" + 
				"					}\r\n" + 
				"				]\r\n" + 
				"			},\r\n" + 
				"			\"Priority\": \"5\",\r\n" + 
				"			\"SOData\": {\r\n" + 
				"				\"ServiceOrderRequests\": {\r\n" + 
				"					\"NumberOfRecords\": \"1\",\r\n" + 
				"					\"Request\": {\r\n" + 
				"						\"OrderType\": \"ADD_SUB\",\r\n" + 
				"						\"ApplicationKeyValues\": {\r\n" + 
				"							\"Key\": [{\r\n" + 
				"									\"KeyName\": \"MSISDN\",\r\n" + 
				"									\"KeyValue\": \"50494502399\"\r\n" + 
				"								}, {\r\n" + 
				"									\"KeyName\": \"IMSI\",\r\n" + 
				"									\"KeyValue\": \"708020031297191\"\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						},\r\n" + 
				"						\"ServiceChangeRequest\": {\r\n" + 
				"							\"AlternateSubscriberKey\": \"50494502399\",\r\n" + 
				"							\"Operation\": \"Activate\",\r\n" + 
				"							\"SubscriberKey\": \"708020031297191\",\r\n" + 
				"							\"ModifiedServices\": {\r\n" + 
				"								\"ServiceDescription\": [{\r\n" + 
				"										\"ServiceTag\": \"GSMSUB\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"IMSI\",\r\n" + 
				"												\"ParameterValue\": \"708020031297191\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"MSISDN\",\r\n" + 
				"												\"ParameterValue\": \"50494502399\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"483_PREPAID_SERVICE\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"PROFILE\",\r\n" + 
				"												\"ParameterValue\": \"11\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"COS\",\r\n" + 
				"												\"ParameterValue\": \"P_GEN\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"SECONDS\",\r\n" + 
				"												\"ParameterValue\": \"10000\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"64_LONGDISTANCE_INTERNATIONAL\",\r\n" + 
				"										\"ParameterDesc\": [{}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"382_GPRS\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"EQOSID\",\r\n" + 
				"												\"ParameterValue\": \"110\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"GPRS_WILDCARD\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"PDPID\",\r\n" + 
				"												\"ParameterValue\": \"10\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"EQOSID\",\r\n" + 
				"												\"ParameterValue\": \"110\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"ROAMING\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"OBR\",\r\n" + 
				"												\"ParameterValue\": \"0\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"RSA\",\r\n" + 
				"												\"ParameterValue\": \"2\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"484_3G_SERVICE\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"358_SMS_SERVICE\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"368_WEB_MESSAGING\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"VOICEMAIL\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"COS\",\r\n" + 
				"												\"ParameterValue\": \"PREPAID MOF\"\r\n" + 
				"											}\r\n" + 
				"										],\r\n" + 
				"										\"Personalisation\": [{\r\n" + 
				"												\"PersonalisationTag\": \"RESETPASSWORD\",\r\n" + 
				"												\"ParameterDesc\": [{\r\n" + 
				"														\"ParameterTag\": \"ACTION\",\r\n" + 
				"														\"ParameterValue\": \"SET\"\r\n" + 
				"													}, {\r\n" + 
				"														\"ParameterTag\": \"PSWD\",\r\n" + 
				"														\"ParameterValue\": \"2013\"\r\n" + 
				"													}\r\n" + 
				"												]\r\n" + 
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
				"}");
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
	
	
	
	
	@Test
	public void testActivationPos()  {
		
		try {
			final TaskResponseType response = task.executeTask(buildTaskRequestActivationPos());
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	private TaskRequestType buildTaskRequestActivationPos() {
		final ParameterArray parameterArray = new ParameterArray();
		
		ParameterType parameterTypeReq = new ParameterType();
		parameterTypeReq.setName(TertioAdapterConstants.JSON);
		parameterTypeReq.setValue("{\r\n" + 
				"	\"ServiceRequestResponse\": {\r\n" + 
				"		\"ServiceRequest\": {\r\n" + 
				"			\"ServiceOrderType\": \"ADD_SUB\",\r\n" + 
				"			\"TransactionId\": \"123411777901\",\r\n" + 
				"			\"ApplicationKeys\": {\r\n" + 
				"				\"ApplicationKey\": [{\r\n" + 
				"						\"Name\": \"MSISDN\",\r\n" + 
				"						\"Value\": \"50494502399\"\r\n" + 
				"					}, {\r\n" + 
				"						\"Name\": \"IMSI\",\r\n" + 
				"						\"Value\": \"708020031297191\"\r\n" + 
				"					}\r\n" + 
				"				]\r\n" + 
				"			},\r\n" + 
				"			\"Priority\": \"5\",\r\n" + 
				"			\"SOData\": {\r\n" + 
				"				\"ServiceOrderRequests\": {\r\n" + 
				"					\"NumberOfRecords\": \"1\",\r\n" + 
				"					\"Request\": {\r\n" + 
				"						\"OrderType\": \"ADD_SUB\",\r\n" + 
				"						\"ApplicationKeyValues\": {\r\n" + 
				"							\"Key\": [{\r\n" + 
				"									\"KeyName\": \"MSISDN\",\r\n" + 
				"									\"KeyValue\": \"50494502399\"\r\n" + 
				"								}, {\r\n" + 
				"									\"KeyName\": \"IMSI\",\r\n" + 
				"									\"KeyValue\": \"708020031297191\"\r\n" + 
				"								}\r\n" + 
				"							]\r\n" + 
				"						},\r\n" + 
				"						\"ServiceChangeRequest\": {\r\n" + 
				"							\"AlternateSubscriberKey\": \"50494502399\",\r\n" + 
				"							\"Operation\": \"Activate\",\r\n" + 
				"							\"SubscriberKey\": \"708020031297191\",\r\n" + 
				"							\"RequiredServices\": {\r\n" + 
				"								\"ServiceDescription\": [{\r\n" + 
				"										\"ServiceTag\": \"GSMSUB\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"IMSI\",\r\n" + 
				"												\"ParameterValue\": \"708020031297191\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"MSISDN\",\r\n" + 
				"												\"ParameterValue\": \"50494502399\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"483_PREPAID_SERVICE\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"PROFILE\",\r\n" + 
				"												\"ParameterValue\": \"11\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"COS\",\r\n" + 
				"												\"ParameterValue\": \"P_GEN\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"SECONDS\",\r\n" + 
				"												\"ParameterValue\": \"10000\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"64_LONGDISTANCE_INTERNATIONAL\",\r\n" + 
				"										\"ParameterDesc\": [{}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"382_GPRS\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"EQOSID\",\r\n" + 
				"												\"ParameterValue\": \"110\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"GPRS_WILDCARD\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"PDPID\",\r\n" + 
				"												\"ParameterValue\": \"10\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"EQOSID\",\r\n" + 
				"												\"ParameterValue\": \"110\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"ROAMING\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"OBR\",\r\n" + 
				"												\"ParameterValue\": \"0\"\r\n" + 
				"											}, {\r\n" + 
				"												\"ParameterTag\": \"RSA\",\r\n" + 
				"												\"ParameterValue\": \"2\"\r\n" + 
				"											}\r\n" + 
				"										]\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"484_3G_SERVICE\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"358_SMS_SERVICE\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"368_WEB_MESSAGING\"\r\n" + 
				"									}, {\r\n" + 
				"										\"ServiceTag\": \"VOICEMAIL\",\r\n" + 
				"										\"ParameterDesc\": [{\r\n" + 
				"												\"ParameterTag\": \"COS\",\r\n" + 
				"												\"ParameterValue\": \"PREPAID MOF\"\r\n" + 
				"											}\r\n" + 
				"										],\r\n" + 
				"										\"Personalisation\": [{\r\n" + 
				"												\"PersonalisationTag\": \"RESETPASSWORD\",\r\n" + 
				"												\"ParameterDesc\": [{\r\n" + 
				"														\"ParameterTag\": \"ACTION\",\r\n" + 
				"														\"ParameterValue\": \"SET\"\r\n" + 
				"													}, {\r\n" + 
				"														\"ParameterTag\": \"PSWD\",\r\n" + 
				"														\"ParameterValue\": \"2013\"\r\n" + 
				"													}\r\n" + 
				"												]\r\n" + 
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
				"}");
		parameterArray.getParameter().add(parameterTypeReq);

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameterArray);
		return taskRequestType;
	}
	
	
}
