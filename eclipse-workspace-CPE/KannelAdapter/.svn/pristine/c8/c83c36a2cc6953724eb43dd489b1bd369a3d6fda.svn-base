package hn.com.tigo.josm.orchestrator.adapter.kannel.test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.config.DriverConfig;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.configuration.dto.KannelDriverType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.InstanceType;
import hn.com.tigo.josm.orchestrator.adapter.kannel.driver.KannelAdapterConfiguration;

/**
 * The KannelSendSMSTaskTest class has in charge to test the Send sms and Send
 * sms prestamito task.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class KannelSendSMSTaskTest extends AbstractTest {

	/** Attribute that determine the Constant PARAM_NAME. */
	private static final String TO_PARAM_NAME = "TO";

	/** Attribute that determine the Constant PARAM_VALUE. */
	private static final String TO_PARAM_VALUE = "50496506000";

	/** Attribute that determine the Constant PARAM_NAME. */
	private static final String FROM_PARAM_NAME = "FROM";

	/** Attribute that determine the Constant PARAM_VALUE. */
	private static final String FROM_PARAM_VALUE = "Test";

	/** Attribute that determine the Constant PARAM_NAME. */
	private static final String MSG_PARAM_NAME = "MESSAGE";

	/** Attribute that determine the Constant PARAM_VALUE. */
	private static final String MSG_PARAM_VALUE = "Automated Test";

	/**
	 * Instantiates a new bdo get operator task test.
	 * 
	 * @throws Exception
	 */
	public KannelSendSMSTaskTest() throws Exception {
		super();
	}

	/**
	 * Method responsible to test the GetOperator task.
	 */
	@Test
	public void sendSMSTaskTest() {

		try {
			final TaskResponseType response = kannelSendSMSTask.executeTask(this.createRequest());
			System.out.println(response.getResponseCode());
			System.out.println(response.getResponseDescription());
		} catch (AdapterException e) {
			e.printStackTrace();
		}

	}

	/**
	 * Send sms mock task test.
	 */
	@Test
	public void sendSMSMockTaskTest() {
		try {
			final TaskResponseType response = kannelSendSMSMockTask.executeTask(this.createRequest());
			System.out.println(response.getResponseCode());
			System.out.println(response.getResponseDescription());
		} catch (AdapterException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Gets the configuration.
	 *
	 * @return the configuration
	 */
	// @Test
	public void getConfigTest() {
		final KannelAdapterConfiguration config = new KannelAdapterConfiguration();

		final DriverConfig driverType = new DriverConfig();
		driverType.setConnectTimeOut(95000);
		driverType.setEndPoint("");
		driverType.setPassword("");
		driverType.setRequestTimeOut(5000);
		driverType.setUserName("");

		config.setDriverConfig(driverType);
		config.setDriverPoolSize(100);
		config.setMaxThroughput(600);

		final List<MockTaskConfig> mockTaskDelayList = new ArrayList<>();
		final MockTaskConfig mockTaskConfig = new MockTaskConfig();
		mockTaskConfig.setTaskDelay(100);
		mockTaskConfig.setTaskName("KannelSendSMSMockTask");
		mockTaskDelayList.add(mockTaskConfig);
		config.setMockTaskDelayList(mockTaskDelayList);

		final InstanceType instanceType = new InstanceType();
		instanceType.setName("DEFAULT");
		final KannelDriverType kannelDriverType = new KannelDriverType();
		kannelDriverType.setEndPoint("http://192.168.161.4:13013/cgi-bin/sendsms");
		kannelDriverType.setUser("hngcms2");
		kannelDriverType.setPassword("Tigo2015");
		instanceType.getKannelDriverConfig().add(kannelDriverType);

		config.getInstances().add(instanceType);

		final ObjectMapper objectMapper = new ObjectMapper();
		String json = "";

		try {
			json = objectMapper.writeValueAsString(config);
			System.out.println(json);

			objectMapper.readValue(json, KannelAdapterConfiguration.class);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Method responsible to creates the task request for BdoGetOperatorTask.
	 *
	 * @param from
	 *            the from
	 * @param to
	 *            the to
	 * @param msg
	 *            the msg
	 * @return the task request type
	 */
	private TaskRequestType createRequest() {
		final TaskRequestType req = new TaskRequestType();
		final ParameterArray parr = new ParameterArray();
		req.setTransactionId("123");

		ParameterType pt = new ParameterType();
		pt.setName(TO_PARAM_NAME);
		pt.setValue(TO_PARAM_VALUE);
		parr.getParameter().add(pt);

		pt = new ParameterType();
		pt.setName(FROM_PARAM_NAME);
		pt.setValue(FROM_PARAM_VALUE);
		parr.getParameter().add(pt);

		pt = new ParameterType();
		pt.setName(MSG_PARAM_NAME);
		pt.setValue(MSG_PARAM_VALUE);
		parr.getParameter().add(pt);

		pt = new ParameterType();
		pt.setName("INSTANCE");
		pt.setValue("promotion");
		parr.getParameter().add(pt);

		req.setParameters(parr);
		return req;
	}

}
