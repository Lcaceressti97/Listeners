package hn.com.tigo.josm.orchestrator.adapter.rule.test;

import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.rule.RuleSessionFactory;
import hn.com.tigo.josm.rule.interceptor.RuleEngineInterceptor;

import java.util.List;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.NamingException;

import junit.framework.Assert;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * AdapterTest.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 3/05/2016 09:20:05 AM
 */
public class AdapterTest {
	
	
	/** The Constant MAVEN_VERSION. */
	private static final String MAVEN_VERSION = "-1.0.0";
	// private static final String MAVEN_VERSION = "";

	/** The Constant TASK_JNDI. */
	private static final String TASK_JNDI_VERIFY = "java:global/RuleEngineAdapter/RuleEngineVerifyTask!hn.com.tigo.josm.common.adapter.task.Task";
	
	/** The Constant TASK_JNDI. */
	private static final String TASK_JNDI = "java:global/RuleEngineAdapter/RuleEngineTask!hn.com.tigo.josm.common.adapter.task.Task";

	/** The Constant CONFIGURATION_JNDI. */
	private static final String CONFIGURATION_JNDI = "java:global/Common-Configuration" + MAVEN_VERSION
			+ "/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";

	/** The Constant MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = "java:global/MonitoringManager" + MAVEN_VERSION
			+ "/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";

	/** The Constant RULE_ENGINE_REMOTE. */
	private static final String RULE_ENGINE_REMOTE = "java:global/RuleEngine-1.0.0/RuleEngineImp!hn.com.tigo.josm.common.interfaces.RuleEngineRemote";
	
	/** The Constant MONITORING_MANAGER_LOCAL_JNDI_URL. */
	private static final String MONITORING_MANAGER_LOCAL_JNDI_URL = "java:global/MonitoringManager-1.0.0/MonitoringManager!hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal";

	/** The Constant CONTEXT_FACTORY. */
	private static final String CONTEXT_FACTORY = "org.apache.openejb.client.LocalInitialContextFactory";
	
	/** The Constant DATA_SOURCE. */
	private static final String DATA_SOURCE = "java:openejb/Resource/jdbc/josmRulesDS";

	/** The _ejb container. */
	private static EJBContainer _ejbContainer;

	/** The task. */
	private static Task task;
	
	/** The verify task. */
	private static Task verifyTask;
	
	
	
	
	/**
	 * Start the container.
	 */
	@BeforeClass
	public static void startTheContainer()  {
		
		AdapterConstants.CONFIGURATION_JDNI = CONFIGURATION_JNDI;
		InterfaceFactory.COMMON_CONFIGURATION_REMOTE = CONFIGURATION_JNDI;
		InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;
		InterfaceFactory.RULE_ENGINE_REMOTE = RULE_ENGINE_REMOTE;
		
		RuleEngineInterceptor.setMonitoringManagerLocal(MONITORING_MANAGER_LOCAL_JNDI_URL);

		

		//RuleSessionFactory.setRulesDs(DATA_SOURCE);
		
		//PersistenceConstants pc = PersistenceConstants.getInstance();
		Properties prop = new Properties();
		prop.put("jdbc/josmRulesDS", "new://Resource?type=DataSource");
		prop.put("jdbc/josmRulesDS.JdbcDriver", "oracle.jdbc.OracleDriver");
		prop.put("jdbc/josmRulesDS.JdbcUrl", "jdbc:oracle:thin:@192.168.159.52:1521/josmdb.celtel.net");
		prop.put("jdbc/josmRulesDS.UserName", "JOSM_RULES");
		prop.put("jdbc/josmRulesDS.Password", "j0sM");
		prop.put("jdbc/josmRulesDS.JtaManaged", "true");
		prop.put("openejb.embedded.remotable", "true");
		prop.put("openejb.localcopy", "false");
		prop.put("java.naming.factory.initial", CONTEXT_FACTORY);

		_ejbContainer = EJBContainer.createEJBContainer(prop);
		
		try {
			Context context = _ejbContainer.getContext();
			task =  (Task)context.lookup(TASK_JNDI);
			verifyTask =  (Task)context.lookup(TASK_JNDI_VERIFY);
		}
		catch (NamingException e) {
			e.printStackTrace();
		}
	
	}
	
	/**
	 * Destroy enviroment.
	 */
	@AfterClass
	public static void destroyEnviroment() {
		_ejbContainer.close();
	}
		
	
	
	/**
	 * Test rule.
	 * 
	 * @throws AdapterException
	 *             the adapter exception
	 */
//	@Test
	 public void testRule() throws AdapterException{
		 
		 final TaskRequestType request = new TaskRequestType();
		 request.setTransactionId("123");
		 
		 final ParameterArray array = new ParameterArray();
		 request.setParameters(array);
		 buildParameters(array); 
		 TaskResponseType response = task.executeTask(request);
		 Assert.assertTrue(response.getResponseCode() == 0);
		
		 
	 }
	
	/**
	 * Test rule verify.
	 */
//	@Test
	 public void testRuleVerify(){
		 
		 final TaskRequestType request = new TaskRequestType();
		 request.setTransactionId("123");
		 
		 final ParameterArray array = new ParameterArray();
		 request.setParameters(array);
		 buildParameters(array); 
		 TaskResponseType response;
		try {
			response = verifyTask.executeTask(request);
		} catch (AdapterException e) {
		}
		 
	 }

	/**
	 * Builds the parameters.
	 *
	 * @param array the array
	 */
	private void buildParameters(final ParameterArray array) {
		final List<ParameterType> lst = array.getParameter();
		 
		 ParameterType parameter = new ParameterType();
		 parameter.setName("SESSION");
		 parameter.setValue("PricingKS");
		 lst.add(parameter);
		 
		 parameter = new ParameterType();
		 parameter.setName("SUBSCRIBER_TYPE");
		 parameter.setValue("POS");
		 lst.add(parameter);
		 
		 parameter = new ParameterType();
		 parameter.setName("CHANNEL");
		 parameter.setValue("2");
		 lst.add(parameter);

		 parameter = new ParameterType();
		 parameter.setName("NAME");
		 parameter.setValue("test.drl");
		 lst.add(parameter);

		 parameter = new ParameterType();
		 parameter.setName("CHANNEL");
		 parameter.setValue("2");
		 lst.add(parameter);

		 parameter = new ParameterType();
		 parameter.setName("PACKAGE");
		 parameter.setValue("hn/com/tigo/josm/rule/test");
		 lst.add(parameter);
		 
		 parameter = new ParameterType();
		 parameter.setName("DEFINITION");
		 parameter.setValue("2");
		 lst.add(parameter);
}

}

