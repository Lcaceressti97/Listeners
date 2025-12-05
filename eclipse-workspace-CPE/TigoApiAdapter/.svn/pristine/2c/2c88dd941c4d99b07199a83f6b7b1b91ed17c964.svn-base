package hn.com.tigo.test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;


import hn.com.tigo.josm.tigoapi.constants.TigoApiAdapterConstants;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;
/**
 * The class AdapterTest contains the <Usage of this class> for
 * TagAndTriggerTask task.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 10/10/2018
 */
public class TaskTest extends AbstractTest {
	private static Task tagAndTriggerTask;
	private static Task ruleExecuterTask;
	private static Task existOnTheFlyTask;
	private static Task gotoMarketExecuterTask;
	private static Task tigoApiqueryTask;
	private static Task tigoApiqueryMockTask;
	private static final transient Logger LOGGER = Logger.getLogger(TaskTest.class.getName());



	public TaskTest() throws Exception {
		super();
		tagAndTriggerTask=(Task)	container.getContext().lookup("java:global/TigoApiAdapter/TagAndTriggerTask!hn.com.tigo.josm.common.adapter.task.Task");
		ruleExecuterTask=(Task)container.getContext().lookup("java:global/TigoApiAdapter/RulesExecuterTigoMoneyTask!hn.com.tigo.josm.common.adapter.task.Task");
		existOnTheFlyTask=(Task)container.getContext().lookup("java:global/TigoApiAdapter/TigoApiExistsOnTheFlyTask!hn.com.tigo.josm.common.adapter.task.Task");
		gotoMarketExecuterTask=(Task)container.getContext().lookup("java:global/TigoApiAdapter/TigoApiGotoMarketExecuterTask!hn.com.tigo.josm.common.adapter.task.Task");
		tigoApiqueryTask=(Task)container.getContext().lookup("java:global/TigoApiAdapter/TigoApiQueryTask!hn.com.tigo.josm.common.adapter.task.Task");
		tigoApiqueryMockTask=(Task)container.getContext().lookup("java:global/TigoApiAdapter/TigoApiQueryMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	/**
	 * Success test.
	 */
	@Test
	public void successTestTagTrigger() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestTagTrigger");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("TRANSACTION_ID", "123"));
			param.getParameter().add(buildParameterArray("SUBSCRIBER_ID", "90000000"));
			param.getParameter().add(buildParameterArray("PRODUCT_ID", "550"));
			param.getParameter().add(buildParameterArray("CHANNEL_ID", "1"));
			param.getParameter().add(buildParameterArray("AMOUNT", "1"));
			param.getParameter().add(buildParameterArray("SERVICE_TYPE", "RC"));
			taskRequestType.setParameters(param);
			TaskResponseType response = tagAndTriggerTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("Operation Successful"));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void successTestexistOnTheFly() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestexistOnTheFly");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("SUBSCRIBER_ACCOUNT", "97446931"));
			param.getParameter().add(buildParameterArray("USER_ID", "PT121201.1341.E000012"));
			taskRequestType.setParameters(param);
			TaskResponseType response = existOnTheFlyTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("success"));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void successTestGotoMarketExecuterTask() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestGotoMarketExecuterTask");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("SUBSCRIBER_ID", "97446931"));
			param.getParameter().add(buildParameterArray("CHANNEL_ID", "1"));
			param.getParameter().add(buildParameterArray("EXTERNAL_TRANSACTION", "1"));
			param.getParameter().add(buildParameterArray("PRODUCT_ID", "1"));
			param.getParameter().add(buildParameterArray("PARAM_VALUES", "1,5"));
			taskRequestType.setParameters(param);
			TaskResponseType response = gotoMarketExecuterTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("success"));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void successTestRuleExecuter() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestRuleExecuter");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("PROJECTID", "TAG_AND_TRIGGER"));
			param.getParameter().add(buildParameterArray("COMPONENTID", "4"));
			param.getParameter().add(buildParameterArray("MSISDN", "99886577"));
			param.getParameter().add(buildParameterArray("IDNUMBER", "0501199855485"));
			param.getParameter().add(buildParameterArray("PRODUCTID", "3"));
			taskRequestType.setParameters(param);
			TaskResponseType response = ruleExecuterTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("NUMBER OF RULES EXECUTED (2)"));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void successTestTigoApiqueryTask() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestTigoApiqueryTask");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("SUBSCRIBER_ACCOUNT", "97446931"));
			taskRequestType.setParameters(param);
			TaskResponseType response = tigoApiqueryTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("The request has been processed successfully."));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void successTestTigoApiqueryMockTask() {
		ParameterArray param= new ParameterArray();
		try {
			LOGGER.error("Execute successTestTigoApiqueryMockTask");
			TaskRequestType taskRequestType= new TaskRequestType();
			taskRequestType.setTransactionId("123");
			param.getParameter().add(buildParameterArray("SUBSCRIBER_ACCOUNT", "97446931"));
			taskRequestType.setParameters(param);
			TaskResponseType response = tigoApiqueryMockTask.executeTask(taskRequestType);
			Assert.assertTrue(response.getResponseDescription().equalsIgnoreCase("Operation successfully."));
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage(), e);
			Assert.assertTrue(false);
		}
	}

	@Test
	public void constantsTest() {
		Constructor<TigoApiAdapterConstants> reflectionConstants;
		try {
			reflectionConstants = TigoApiAdapterConstants.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			TigoApiAdapterConstants constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }

	/**
	 * Builds the parameter array.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the parameter type
	 */
	private  ParameterType buildParameterArray(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

}
