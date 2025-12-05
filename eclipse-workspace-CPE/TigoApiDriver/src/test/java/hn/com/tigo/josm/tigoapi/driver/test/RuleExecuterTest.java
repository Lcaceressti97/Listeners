package hn.com.tigo.josm.tigoapi.driver.test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import hn.com.tigo.josm.tigoapi.dto.DataRow;
import hn.com.tigo.josm.tigoapi.rulesengine.GetRules;
import hn.com.tigo.josm.tigoapi.rulesengine.RuleExecuterRequest;
import hn.com.tigo.josm.tigoapi.rulesengine.RulesEngineExecuter;
import hn.com.tigo.josm.tigoapi.rulesengine.dto.Rule;
import hn.com.tigo.josm.tigoapi.rulesengine.links.LinkTypes;
import hn.com.tigo.josm.tigoapi.operations.RulesExecuterOperation;
import hn.com.tigo.josm.tigoapi.rulesengine.operators.OperationTypes;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Test;

/**
 * The Class AllTest.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 11/10/2018
 */
public class RuleExecuterTest extends AbstractTest{
	private static final transient Logger LOGGER = Logger.getLogger(RuleExecuterTest.class.getName());


	/**
	 * Instantiates a new driver test.
	 *
	 * @throws Exception the exception
	 */
	public RuleExecuterTest() throws Exception {
		super();
	}
	@Test
	public  void rulesExecuterSuccess() {
		try {

			RuleExecuterRequest request= new RuleExecuterRequest();
			request.setComponentId("4");
			request.setIdNumber("0501199855485");
			request.setProductId("3");
			request.setMsisdn("99886577");
			request.setProjectId("TAG_AND_TRIGGER");
			TaskRequestType taskType= new TaskRequestType();
			ParameterArray paramsTask= new ParameterArray();
			ParameterType projectId= new ParameterType();
			projectId.setName("PROJECTID");
			projectId.setValue("TAG_AND_TRIGGER");
			paramsTask.getParameter().add(projectId);
			
			ParameterType paramComponent= new ParameterType();
			paramComponent.setName("COMPONENTID");
			paramComponent.setValue("4");
			paramsTask.getParameter().add(paramComponent);
			
			ParameterType msisdn= new ParameterType();
			msisdn.setName("MSISDN");
			msisdn.setValue("99886577");
			paramsTask.getParameter().add(msisdn);
			
			ParameterType idNumber= new ParameterType();
			idNumber.setName("IDNUMBER");
			idNumber.setValue("0501199855485");
			paramsTask.getParameter().add(idNumber);
			
			ParameterType productId= new ParameterType();
			productId.setName("PRODUCTID");
			productId.setValue("3");
			paramsTask.getParameter().add(productId);
			
			taskType.setParameters(paramsTask);
			request.setParameters(sendParams(taskType));
			TaskResponseType response = driver.executeDriver(new  RulesExecuterOperation(request));
			System.out.println(response.getResponseDescription());
			Assert.assertTrue("NUMBER OF RULES EXECUTED (2)".equalsIgnoreCase(response.getResponseDescription()));
		} catch (AdapterException e) {
			System.out.println(e.getMessage());
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void callsubClass(){
		RuleExecuterRequest request= new RuleExecuterRequest();
		request.getIdNumber();
		request.getProductId();
		request.getMsisdn();
		request.setRuleId("test");
		request.setType("test");
		
		GetRules.obtenerQuery(request);
		request.setRuleId(null);
		request.setType("test");
		GetRules.obtenerQuery(request);
		
		DataRow dr= new DataRow();
		Map<String, Object> value= new HashMap<String, Object>();
		value.put("1", "1");
		dr.setValues(value);
		dr.toString();
		dr.setValues(null);
		dr.toString();
		
		Rule rule= new Rule();
		rule.setDescription(null);
		rule.getDescription();
		rule.setDatasource(null);
		rule.getDatasource();
		rule.getType();
		rule.setQueryRule(null);
		rule.getQueryRule();
		LinkTypes link = null;
		rule.setLink(link);
		OperationTypes op = null;
		rule.setOperator(op);
		rule.getIdRule();
		rule.getActive();
		rule.getErrorMessage();
		rule.getOkMessage();
		rule.getTimeout();
		rule.setQueryParameter(null);
		rule.setConstraintValue(null);
		rule.getQueryParameter();
		rule.getConstraintValue();
		
		try {
			GetRules.getListRules(request, null);
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		
		
	}

	@Test
	public  void badRequestError() {
		try {
			RuleExecuterRequest request= new RuleExecuterRequest();
			TaskResponseType response = driver.executeDriver(new RulesExecuterOperation(request));
		} catch (Exception e) {
			Assert.assertTrue("OPERATION NOT PROCESSED".equalsIgnoreCase(e.getMessage()));
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Send parameters. Convert a TaskRequestType parameters to a ParameterArray object.
	 * @param taskType is a object response with the necessary parameters what we need to send to driver
	 * @return ParameterArray a simplified array object with the parameters to consume
	 */
	protected ParameterArray sendParams(final TaskRequestType taskType){
		ParameterArray array = new ParameterArray();
		for(ParameterType param: taskType.getParameters().getParameter()){
			array.getParameter().add(param);
		}
		return array;
	}
	@Test
	public void constantsTest() {
		Constructor<ConstansRuleEngine> reflectionConstants;
		try {
			reflectionConstants = ConstansRuleEngine.class.getDeclaredConstructor();
			reflectionConstants.setAccessible(true);
			ConstansRuleEngine constantes;
			constantes = reflectionConstants.newInstance();
			constantes.getClass();
		}catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			Assert.assertTrue(false);
		} 
	 }


}
