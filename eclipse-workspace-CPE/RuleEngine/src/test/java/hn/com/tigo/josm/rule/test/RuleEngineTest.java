package hn.com.tigo.josm.rule.test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.util.EnumTestRuleEngine;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.rule.RuleEngineImp;
import hn.com.tigo.josm.rule.RuleSessionFactory;
import hn.com.tigo.josm.rule.dto.FactData;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;
import hn.com.tigo.josm.rule.interceptor.RuleEngineInterceptor;

import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * RuleEngineTest is a class responsible to test the functionality component.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 29/07/2015 09:34:04 AM
 */
public class RuleEngineTest {
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleEngineTest.class);
	
	/** Attribute that determine a Constant of COMMON_CONFIGURATION_JNDI_URL. */
	private static final String COMMON_CONFIGURATION_JNDI_URL = "java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
	
	/** Attribute that determine a Constant of MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = "java:global/MonitoringManager-1.0.0/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";
	
	/** The Constant MONITORING_MANAGER_LOCAL_JNDI_URL. */
	private static final String MONITORING_MANAGER_LOCAL_JNDI_URL = "java:global/MonitoringManager-1.0.0/MonitoringManager!hn.com.tigo.josm.common.interfaces.MonitoringManagerLocal";
	
	/** The Constant CONTEXT_FACTORY. */
	private static final String CONTEXT_FACTORY = "org.apache.openejb.client.LocalInitialContextFactory";
	
	/** Attribute that determine the ejb container. */
	private static EJBContainer _ejbContainer;
	
	/** Attribute that determine the ejb context. */
	private static Context _context;
	
	/** Attribute that determine _ruleEngine. */
	private static RuleEngineImp _ruleEngine;
	
	private static String definition = "package hn.com.tigo.josm.rule.restrictpromo\n" + "dialect \"mvel\"\n" + "\n"
			+ "import hn.com.tigo.josm.rule.dto.FactRequest\n" + "import hn.com.tigo.josm.rule.dto.FactResponse\n"
			+ "import hn.com.tigo.josm.rule.dto.FactStatus\n" + "\n" + "global FactResponse response;\n" + "\n"
			+ "//**********************************Inicio Triple Saldo**********************************\n" + "\n" + "rule \"RestrictPromo_0\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"00\", input[\"DAY\"] == \"1\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"N/A\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_1\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"2\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"0,1\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_2\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"3\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"2,3\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_3\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"4\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"5,4\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_4\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"5\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"7,6\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_5\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"6\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"8\")\n" + "end\n" + "\n" + "rule \"RestrictPromo_6\"\n" + "when \n"
			+ "    f: FactRequest(input[\"PRODUCT_ID\"] == \"64\", input[\"DAY\"] == \"7\")\n" + "then\n" + "        response.setEntry(\"SUCCESS\", \"OK\")\n"
			+ "        response.setEntry(\"TERMINATIONS\", \"9\")\n" + "end\n" + "\n"
			+ "//***********************************Fin Triple Saldo************************************";
	
	/**
	 * Instantiates a new rule engine test.
	 */
	public RuleEngineTest() {
		LOGGER.info("New RuleEngineTest object has been created");
	}
	
	/**
	 * Method responsible to initialize the ejbContainer and ejbs before to instance class.
	 *
	 * @throws NamingException
	 *             the naming exception
	 */
	@BeforeClass
	public static void beforeClass() throws NamingException {
		InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;
		InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_CONFIGURATION_JNDI_URL;
		RuleEngineInterceptor.setMonitoringManagerLocal(MONITORING_MANAGER_LOCAL_JNDI_URL);
		// RuleSessionFactory.setRulesDs(DATA_SOURCE);
		final Properties prop = factoryDatabaseProperties();
		_ejbContainer = EJBContainer.createEJBContainer(prop);
		_context = _ejbContainer.getContext();
		_ruleEngine = (RuleEngineImp) _context.lookup("java:global/RuleEngine/RuleEngineImp!hn.com.tigo.josm.rule.RuleEngineImp");
		
	}
	
	/**
	 * Rule engine execute test.
	 */
	@Test
	public void ruleEngineExecuteTest() {
		RuleResponse response = null;
		try {
			response = _ruleEngine.validate(createRequestTest("cosKS"));
			assertTrue(response.getCode() == 0);
			LOGGER.info("RuleEngineTests has been executed succesful");
			
		} catch (RuleEngineFault e) {
			LOGGER.error("Failed execution RuleEngineTests: " + e);
		}
	}
	
	/**
	 * Rule engine failed test.
	 */
	@Test
	public void ruleEngineFailedTest() {
		try {
			_ruleEngine.validate(createRequestTest("cosKSFailed"));
			fail();
		} catch (RuleEngineFault e) {
			LOGGER.info("RuleEngineFaidelTest has been executed succesful");
		}
	}
	
	/**
	 * Rule engine execute test.
	 * 
	 * @throws AdapterException
	 */
	@Test
	public void ruleEngineCrudTest() throws AdapterException {
		try {
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest5KS", "restrictpromoTEST.drl", definition, "hn/com/tigo/josm/rule/restrictpromo"),
					"CREATE");
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest5KS", "restrictpromoTEST.drl", definition, "hn/com/tigo/josm/rule/restrictpromo"),
					"UPDATE");
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest5KS", "restrictpromoTEST.drl", "", ""), "DELETE");
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTestKS", "restrictpromoTEST.drl", "", ""), "GET");
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTestKS", "", "", ""), "GET");
		} catch (RuleEngineFault e) {
			LOGGER.info("RuleEngineTest has been executed succesful");
		}
	}
	
	/**
	 * Rule engine execute test.
	 * 
	 * @throws AdapterException
	 */
	@Test
	public void ruleEngineCrudTestError() throws AdapterException {
		try {
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest4KS", "restrictpromoTEST.drl", "", "hn/com/tigo/josm/rule/restrictpromo"), "TEST");
			
		} catch (RuleEngineFault e) {
			LOGGER.info("RuleEngineTestError1 has been executed succesful");
		}
		try {
			_ruleEngine.executeOperation(
					createRequestTest2("PromoPricingTest4KS", "restrictpromoTEST.drl", "definitionError", "hn/com/tigo/josm/rule/restrictpromo"), "CREATE");
		} catch (Exception e) {
			LOGGER.info("RuleEngineTestError2 has been executed succesful");
		}
		
		try {
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest5KS", "restrictpromoTEST.drl", definition, "hn/com/tigo/josm/rule/restrictpromo"),
					"UPDATE");
		} catch (Exception e) {
			LOGGER.info("RuleEngineTestError3 has been executed succesful");
		}
		try {
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTestKS", "", definition, "hn/com/tigo/josm/rule/restrictpromo"), "UPDATE");
		} catch (Exception e) {
			LOGGER.info("RuleEngineTestError4 has been executed succesful");
		}
		
		try {
			_ruleEngine.executeOperation(createRequestTest2("PromoPricingTest5KS", " ", "", ""), "DELETE");
		} catch (Exception e) {
			LOGGER.info("RuleEngineTestError5 has been executed succesful");
		}
		try {
			_ruleEngine.executeOperation(createRequestTest2("", "", "", ""), "GET");
		} catch (Exception e) {
			LOGGER.info("RuleEngineTestError6 has been executed succesful");
		}
		
	}
	
	/**
	 * Method responsible to creates the request test.
	 *
	 * @param sessionId
	 *            the session id
	 * @return the rule request
	 */
	private RuleRequest createRequestTest(final String sessionId) {
		final RuleRequest request = new RuleRequest();
		request.setSession(sessionId);
		final FactData data = new FactData();
		data.setName("PRODUCT_ID");
		data.setValue("8");
		request.getInput().add(data);
		return request;
	}
	
	/**
	 * Method responsible to creates the request test.
	 *
	 * @param sessionId
	 *            the session id
	 * @return the rule request
	 */
	private RuleRequest createRequestTest2(final String sessionId, final String name, final String definition, final String packages) {
		final RuleRequest request = new RuleRequest();
		request.setSession(sessionId);
		request.setDefinition(definition);
		request.setRuleName(name);
		request.setRulePackage(packages);
		return request;
	}
	
	/**
	 * Method that allows operations after the class has finished executing any operation. Closes the EJB container.
	 */
	@AfterClass
	public static void afterClass() {
		
		if (_ejbContainer != null) {
			_ejbContainer.close();
		}
		
	}
	
	/**
	 * Method responsible to creates the factory database properties.
	 *
	 * @return the properties
	 */
	private static Properties factoryDatabaseProperties() {
		final Properties prop = new Properties();
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA.getValue());
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JDBC_DRIVER.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JDBC_DRIVER.getValue());
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JDBC_URL.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JDBC_URL.getValue());
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_USER_NAME.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_USER_NAME.getValue());
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_PASSWORD.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_PASSWORD.getValue());
		prop.put(EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JTA_MANAGED.getKey(), EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JTA_MANAGED.getValue());
		prop.put("openejb.localcopy", "false");
		prop.put("openejb.embedded.remotable", "true");
		prop.put("openejb.localcopy", "false");
		prop.put("java.naming.factory.initial", CONTEXT_FACTORY);
		prop.put("JOSM_RULE_ENGINE_DS_2", "new://Resource?type=DataSource");
		prop.put("JOSM_RULE_ENGINE_DS_2.JdbcDriver", "oracle.jdbc.OracleDriver");
		prop.put("JOSM_RULE_ENGINE_DS_2.JdbcUrl", EnumTestRuleEngine.P_JOSM_RULE_ENGINE_JPA_JDBC_URL.getValue());
		prop.put("JOSM_RULE_ENGINE_DS_2.UserName", "JOSM_RULES_2");
		prop.put("JOSM_RULE_ENGINE_DS_2.Password", "Tigo2016");
		prop.put("JOSM_RULE_ENGINE_DS_2.JtaManaged", "true");
		return prop;
		
	}
}
