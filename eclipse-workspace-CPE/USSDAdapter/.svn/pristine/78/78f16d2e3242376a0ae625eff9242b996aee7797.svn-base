package hn.com.tigo.josm.orchestrator.adapter.ussd.test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import java.util.Properties;
import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class USSDPushTest {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(USSDPushTest.class);

	/** Attribute that determine the ejb container. */
	private static EJBContainer _ejbContainer;

	/** The Constant VALUE_QUEUEMODE_OTHER. */
	private static final String VALUE_MSISDN_VALID = "95002471";

	/** Attribute that determine the Constant MSISDN. */
	private static final String PARAM_MSISDN = "MSISDN";

//	/** Attribute that determine a Constant of COMMON_CONFIGURATION_JNDI_URL. */
//	private static final String COMMON_CONFIGURATION_JNDI_URL = 
//			"java:global/Common-Configuration/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
//
//	/** Attribute that determine a Constant of MONITORING_MANAGER_JNDI_URL. */
//	private static final String MONITORING_MANAGER_JNDI_URL = 
//			"java:global/MonitoringManager/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
//
//
	/** The Constant MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = 
			"java:global/MonitoringManager-1.0.0/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
	        
	/** Attribute that determine a Constant of COMMON_CONFIGURATION_JNDI_URL. */
	private static final String COMMON_CONFIGURATION_JNDI_URL = 
			"java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
	
	
	private static final String SERVICE_SESSION = "java:global/USSDAdapter/USSDPushTask!hn.com.tigo.josm.common.adapter.task.Task";

	
	/** The _as400 get subscriber info task. */
	@EJB
	private static Task _USSDPushTask;	

	/**
	 * Instantiates a new comission adapter test.
	 */
	public USSDPushTest() {

	}
	/**
	 * Method to add the parameters of the container and get the ejb context
	 * thereof.
	 *
	 * @throws NamingException the naming exception
	 */
	@BeforeClass
	public static void beforeClass() throws NamingException {
		InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;
		InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_CONFIGURATION_JNDI_URL;		
		final Properties prop = new Properties();	
		_ejbContainer = EJBContainer.createEJBContainer(prop);				
		_USSDPushTask = (Task) _ejbContainer.getContext().lookup(SERVICE_SESSION);
	}

	/**
	 * Method that allows operations after the class has finished executing any
	 * operation.
	 */
	@AfterClass
	public static void afterClass() {
		if (_ejbContainer != null) {
			_ejbContainer.close();
		}
	}

	/**
	 * Gets the subscriber basic info task.
	 */
	@Test
	public void USSDPushTaskFail() {
		LOGGER.info("Running USSDPush()");
		TaskResponseType response = null;
		try {
			response = _USSDPushTask.executeTask(createRequestFail());
			LOGGER.info("Code: " + response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}
	
	/**
	 * Gets the subscriber basic info task.
	 */
	@Test
	public void USSDPushTaskFailEmpty() {
		LOGGER.info("Running USSDPush()");
		TaskResponseType response = null;
		try {
			response = _USSDPushTask.executeTask(createRequestFailEmpty());
			LOGGER.info("Code: " + response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}
	
	private TaskRequestType createRequestFailEmpty() {
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FLAG");
		param.setValue("1");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("TITLE");
		param.setValue("TEST USSD");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SUBSCRIBER");
		param.setValue("95578364");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SHORTCODE");
		param.setValue("369");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("MESSAGE");
		param.setValue("HOLA");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("CORRELATIVO_1");
		param.setValue("");
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}
	
	
	private TaskRequestType createRequestFail() {
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FLAG");
		param.setValue("1");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("TITLE");
		param.setValue("TEST USSD");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SUBSCRIBER");
		param.setValue("95578364");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SHORTCODE");
		param.setValue("369");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("MESSAGE");
		param.setValue("HOLA");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("CORRELATIVO_1");
		param.setValue("1");
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}
	/**
	 * Gets the subscriber basic info task.
	 */
	@Test
	public void USSDPushTask() {
		LOGGER.info("Running USSDPush()");
		TaskResponseType response = null;
		try {
			response = _USSDPushTask.executeTask(createRequest());
			LOGGER.info("Code: " + response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}
	
	/**
	 * Gets the subscriber basic info task.
	 */
	@Test
	public void USSDPushNotificationTask() {
		LOGGER.info("Running USSDPushNotificationTask()");
		TaskResponseType response = null;
		try {
			response = _USSDPushTask.executeTask(createRequestNotification());
			LOGGER.info("Code USSDPushNotificationTask: " + response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}
	
	/**
	 * Gets the subscriber basic info task.
	 */
	@Test
	public void USSDPushNotificationFailTask() {
		LOGGER.info("Running USSDPushNotificationTask()");
		TaskResponseType response = null;
		try {
			response = _USSDPushTask.executeTask(createRequestNotificationfail());
			LOGGER.info("Code USSDPushNotificationTask: " + response.getResponseCode());
		} catch (AdapterException e) {
			LOGGER.info("AdapterException handled : " + e.getMessage());
		}
	}
	
	/**
	 * Creates the request.
	 *
	 * @return the task request type
	 */
	private TaskRequestType createRequestNotificationfail(){
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FLAG");
		param.setValue("3");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("TITLE");
		param.setValue("TEST USSD");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SUBSCRIBER");
		param.setValue("95578364");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SHORTCODE");
		param.setValue("369");
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}
	
	/**
	 * Creates the request.
	 *
	 * @return the task request type
	 */
	private TaskRequestType createRequestNotification(){
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FLAG");
		param.setValue("2");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("TITLE");
		param.setValue("TEST USSD");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SUBSCRIBER");
		param.setValue("95578364");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SHORTCODE");
		param.setValue("369");
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}
	

	/**
	 * Creates the request.
	 *
	 * @return the task request type
	 */
	private TaskRequestType createRequest(){
		final TaskRequestType request = new TaskRequestType();
		request.setTransactionId("123");
		final ParameterArray params = new ParameterArray();
		ParameterType param = new ParameterType();
		param.setName("FLAG");
		param.setValue("1");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("TITLE");
		param.setValue("TEST USSD");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SUBSCRIBER");
		param.setValue("95578364");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("SHORTCODE");
		param.setValue("369");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("MESSAGE");
		param.setValue("HOLA");
		params.getParameter().add(param);
		/////
		param = new ParameterType();
		param.setName("CORRELATIVO_1");
		param.setValue("1,10,lps100");
		params.getParameter().add(param);
		request.setParameters(params);
		return request;
	}
	

}
