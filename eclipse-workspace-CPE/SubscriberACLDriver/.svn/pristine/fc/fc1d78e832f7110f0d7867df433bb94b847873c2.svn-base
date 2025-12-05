package hn.com.tigo.josm.driver.subscriber.acl.test;

import static org.junit.Assert.fail;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.util.EnumTestAclPolicy;
import hn.com.tigo.josm.driver.subscriber.acl.SubscriberACLDriver;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.util.Properties;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * The SubscriberACLDriverTest is a class responsible to test the driver functionality.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 21/07/2015 02:48:50 PM 2015
 */
public class SubscriberACLDriverTest {

	/** Attribute that determine a Constant of GET_CASe. */
	private static final String GET_CASE = "GET";

	/** Attribute that determine a Constant of ADD_CASE. */
	private static final String ADD_CASE = "ADD";

	/** Attribute that determine a Constant of REMOVE_CASE. */
	private static final String REMOVE_CASE = "REMOVE";

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(SubscriberACLDriverTest.class);
	
	/** Attribute that determine a Constant of JNDI. */
	private static final String JNDI = "java:global/Persistence-1.0.0/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession";
	
	/** Attribute that determine a Constant of COMMON_CONFIGURATION_JNDI_URL. */
	private static final String COMMON_CONFIGURATION_JNDI_URL = "java:global/Common-Configuration-1.0.0/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
	
	/** Attribute that determine a Constant of SUBSCRIBER_ID. */
	private static final long SUBSCRIBER_ID = 99999999;

	/** Attribute that determine a Constant of SUBSCRIBER_ACL_ID. */
	private static final long SUBSCRIBER_ACL_ID = 4;
	
	/** Attribute that determine a Constant of SUBSCRIBER_ACL_ID_ERROR. */
	private static final long SUBSCRIBER_ACL_ID_ERROR = 0;
	
	/** Attribute that determine the ejb container. */
	private static EJBContainer _ejbContainer;
	
	/** Attribute that determine serviceSession. */
	@EJB
	private ServiceSession serviceSession;
	
	/** Attribute that determine _driver. */
	private SubscriberACLDriver _driver;
	
	
	/**
	 * Method responsible to initialize the  ejbContainer and ejbs before to instance class.
	 *
	 * @throws NamingException the naming exception
	 */
	@BeforeClass
	public static void beforeClass() throws NamingException {
		InterfaceFactory.SUBSCRIBER_ACL_ADAPTER_PERSISTENCE_REMOTE = JNDI;
		InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_CONFIGURATION_JNDI_URL;
		
		Properties prop = factoryDatabaseProperties();
		_ejbContainer = EJBContainer.createEJBContainer(prop);
		_ejbContainer.getContext();
	}
	
	/**
	 * Instantiates a new subscriber acl driver test.
	 */
	public SubscriberACLDriverTest(){
	}
	
	/**
	 * Method responsible to adds the subscriber to access control list.
	 */
	@Test
	public void addSubscriberACL() {
		try {
			_driver = new SubscriberACLDriver();
			_driver.executeSQLSubscriberACL(SUBSCRIBER_ID, SUBSCRIBER_ACL_ID, ADD_CASE);
		} catch (AdapterException | PersistenceException e) {
			LOGGER.error("Add SubscriberACL test is failed");
			fail();
		}
	}
	
	/**
	 * Method responsible to removes the subscriber of access control list.
	 */
	@Test
	public void removeSubscriberACL(){
		try {
			_driver = new SubscriberACLDriver();
			_driver.executeSQLSubscriberACL(SUBSCRIBER_ID, SUBSCRIBER_ACL_ID, REMOVE_CASE);
		} catch (AdapterException | PersistenceException e) {
			LOGGER.error("Remove SubscriberACL test is failed");
			fail();
		}
	}
	
	/**
	 * Method responsible to execute error transaction in addSubscriberACL.
	 *
	 * @throws PersistenceException the persistence exception
	 */
	@Test
	public void addSubscriberACLErrorTest() throws PersistenceException{
		try {
			_driver = new SubscriberACLDriver();
			_driver.executeSQLSubscriberACL(SUBSCRIBER_ID, SUBSCRIBER_ACL_ID_ERROR, ADD_CASE);
			fail();
		} catch (AdapterException e) {
			LOGGER.error("Add SubscriberACL error test is successful");
		}
	}
	
	/**
	 * Method responsible to execute error transaction in removeSubscriberACL.
	 *
	 * @throws PersistenceException the persistence exception
	 */
	@Test
	public void removeSubscriberACLErrorTest() throws PersistenceException{
		try {
			_driver = new SubscriberACLDriver();
			_driver.executeSQLSubscriberACL(SUBSCRIBER_ID, SUBSCRIBER_ACL_ID_ERROR, REMOVE_CASE);
			fail();
		} catch (AdapterException e) {
			LOGGER.error("Add SubscriberACL error test is successful");
		}
	}
	
	/**
	 * Method responsible to check if the subscriber exist into Access Control
	 * List.
	 * 
	 * @return the subscriber acl test
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public void getSubscriberACLTest() throws PersistenceException{
		try {
			_driver = new SubscriberACLDriver();
			_driver.executeSQLSubscriberACL(SUBSCRIBER_ID, SUBSCRIBER_ACL_ID_ERROR, GET_CASE);
			fail();
		} catch (AdapterException e) {
			LOGGER.error("Add SubscriberACL error test is successful");
		}
	}
	
	/**
	 * Method that allows operations after the class has finished executing any
	 * operation.
	 * Closes the EJB container.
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
		Properties prop = new Properties();
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA.getKey(), EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA.getValue());
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_DRIVER.getKey(),
				EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_DRIVER.getValue());
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_URL.getKey(), EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_URL.getValue());
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_USER_NAME.getKey(), EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_USER_NAME.getValue());
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_PASSWORD.getKey(), EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_PASSWORD.getValue());
		prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JTA_MANAGED.getKey(),
				EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JTA_MANAGED.getValue());
		prop.put("openejb.localcopy", "false");
		return prop;

	}

}
