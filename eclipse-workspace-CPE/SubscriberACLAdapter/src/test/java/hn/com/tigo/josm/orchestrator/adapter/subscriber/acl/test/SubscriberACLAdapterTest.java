package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.configuration.dto.BasicAdapterConfigType;
import hn.com.tigo.josm.common.configuration.dto.ConfigurationType;
import hn.com.tigo.josm.common.configuration.dto.DriverType;
import hn.com.tigo.josm.common.configuration.dto.ObjectFactory;
import hn.com.tigo.josm.common.configuration.dto.TaskMockDelayListType;
import hn.com.tigo.josm.common.configuration.dto.TaskMockDelayType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.util.EnumTestAclPolicy;
import hn.com.tigo.josm.common.util.TaskAdapterUtils;
import hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.SubscriberACLAdapter;
import hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.SubscriberACLAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.SubscriberACLManagerMockTask;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.NamingException;
import javax.xml.bind.JAXBElement;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

/**
 * The SubscriberACLAdapterTest class is a component responsible to execute test
 * that allow to add and remove subscribers to the access control list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 21/07/2015 04:56:59 PM 2015
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class SubscriberACLAdapterTest {
	/** The Constant MAVEN_VERSION. */
	//*
	private static final String MAVEN_VERSION= "-1.0.0";
	/*/
	private static final String MAVEN_VERSION= "";
	//*/
    private static final String SUBSCRIBER_ACL_ADAPTER_JNDI
            = "java:global/SubscriberACLAdapter/SubscriberACLAdapter!hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.SubscriberACLAdapter";

    /**
     * Attribute that determine a Constant of LOGGER.
     */
    private static final Logger LOGGER = Logger
            .getLogger(SubscriberACLAdapterTest.class);

    /**
     *
     */
    private static final String ADD = "ADD";

    /** The Constant GET_ALL_OPTION. */
    private static final String GET_ALL_OPTION = "GET_ALL";

    /**
     *
     */
    private static final String FAILED = "Failed execution test : ";

    /**
     * The Constant CONFIG_EXPIRATION.
     */
    private static final int CONFIG_EXPIRATION = 30000;

    /**
     * Attribute that determine the Constant DRIVER_POOL_SIZE.
     */
    private static final int DRIVER_POOL_SIZE = 1;

    /**
     * Attribute that determine the Constant DRIVER_POOL_SIZE.
     */
    private static final int REQUEST_TIMEOUT = 10000;

    /**
     * Attribute that determine the Constant MAX_THROUGHPUT.
     */
    private static final int MAX_THROUGHPUT = 3;

    /**
     * Attribute that determine a Constant of PERSISTENCE_JNDI.
     */
    private static final String PERSISTENCE_JNDI = "java:global/Persistence-1.0.0/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession";

	/** Attribute that determine a Constant of MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = "java:global/MonitoringManager" + MAVEN_VERSION +"/"
			+ "MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";

	/** Attribute that determine a constant of COMMON CONFIGURATION REMOTE. */
	private static final String COMMON_CONFIGURATION_JNDI = "java:global/Common-Configuration" + MAVEN_VERSION +"/"
			+ "ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";

    private static final String ACL_COMPONENT_JNDI = "java:global/SubscriberACLComponent"+MAVEN_VERSION+"/"
    		+ "SubscriberACLComponent!hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent";

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ID.
     */
    private static final long SUBSCRIBER_ID = 70000000;
    
    /**
     * Attribute that determine a Constant of SUBSCRIBER_ACL_ID.
     */
    private static final long SUBSCRIBER_ACL_ID = 3;

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ID.
     */
    private static final long EXISTING_SUBSCRIBER_ID = 60000000;

    /**
     * Attribute that determine a Constant of TRANSACTION_ID.
     */
    private static final String TRANSACTION_ID = "123";

    /**
     * Attribute that determine _adapter.
     */
    private static SubscriberACLAdapter adapter;

    /**
     * Attribute that determine _ejbContainer.
     */
    private static EJBContainer _ejbContainer;

    /**
     * Attribute that determine _context.
     */
    private static Context context;

    /**
     * Attribute that determine serviceSession.
     */
    @EJB
    private static ServiceSession serviceSession;

    /**
     * Attribute that determine _subscriberACLManagerTask.
     */
    @EJB
    private static Task subscriberACLManagerTask;

    /**
     * Attribute that determine _subscriberACLManagerMockTask.
     */
    @EJB
    private static Task _subscriberACLManagerMockTask;

    /**
     *
     */
    @EJB
    private static SubscriberACLComponent subscriberACLComponent;

    /**
     * Instantiates a new subscriber acl adapter test.
     */
    public SubscriberACLAdapterTest() {

    }

    /**
     * Method responsible to initialize the EJB container and Enterprise Java
     * Beans before class to be created.
     *
     * @throws NamingException the naming exception
     */
    @BeforeClass
    public static void beforeClass() throws NamingException {
        //ServiceLocator.setContextFactory("org.apache.openejb.client.LocalInitialContextFactory");
        InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;
        InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_CONFIGURATION_JNDI;
        InterfaceFactory.SUBSCRIBER_ACL_ADAPTER_PERSISTENCE_REMOTE = PERSISTENCE_JNDI;
        AdapterConstants.CONFIGURATION_JDNI = COMMON_CONFIGURATION_JNDI;

        final Properties prop = factoryDatabaseProperties();

        _ejbContainer = EJBContainer.createEJBContainer(prop);
        context = _ejbContainer.getContext();

        subscriberACLComponent = (SubscriberACLComponent) context
                .lookup(ACL_COMPONENT_JNDI);
        subscriberACLManagerTask = (Task) context
                .lookup("java:global/SubscriberACLAdapter/SubscriberACLManagerTask!hn.com.tigo.josm.common.adapter.task.Task");
        _subscriberACLManagerMockTask = (Task) context
                .lookup("java:global/SubscriberACLAdapter/SubscriberACLManagerMockTask!hn.com.tigo.josm.common.adapter.task.Task");

        BasicConfigurator.configure();
    }

    /**
     * Method responsible to execute test that allow to add and remove
     * subscriber to the access control list. Also tests the configuration load.
     *
     * @throws NamingException .
     */
    @Test
    public void subscriberACLManagerTest() throws NamingException {
        TaskRequestType request;
        TaskResponseType response;
        try {
            adapter = (SubscriberACLAdapter) context
                    .lookup(SUBSCRIBER_ACL_ADAPTER_JNDI);
            configurationTest();
            // ADD A SUBSCRIBER TO LIST
            request = createRequest(ADD, SUBSCRIBER_ID);
            response = subscriberACLManagerTask.executeTask(request);
            assertTrue(response.getResponseCode() == 0);
            // REMOVE A SUBSCRIBER TO LIST
            request = createRequest("REMOVE", SUBSCRIBER_ID);
            response = subscriberACLManagerTask.executeTask(request);
            assertTrue(response.getResponseCode() == 0);
            // CHECK EXIST SUBSCRIBER IN ACL
            request = createRequest("GET", EXISTING_SUBSCRIBER_ID);
            response = subscriberACLManagerTask.executeTask(request);
            assertTrue(response.getResponseCode() == 0);
        } catch (AdapterException e) {
            LOGGER.error(FAILED + e.getMessage());
        }
    }

    /**
     * Method responsible to execute test that allow to get all the
     * list of the subscriber.
     *
     */
    @Test
    public void subscriberACLManagerGetAll() {
        try {
            adapter = (SubscriberACLAdapter) context.lookup(SUBSCRIBER_ACL_ADAPTER_JNDI);
            configurationTest();
            // GET_ALL SUBSCRIBER LISTS
            TaskRequestType request = createRequestGetAll();
            TaskResponseType response = subscriberACLManagerTask.executeTask(request);
            assertTrue(response.getResponseCode() == 0);
            
            Constructor<SubscriberACLAdapterConstants> reflection = SubscriberACLAdapterConstants.class.getDeclaredConstructor();
			reflection.setAccessible(true);
			SubscriberACLAdapterConstants constantes = reflection.newInstance();
			constantes.getClass();
            
            
        } catch (AdapterException | NamingException | InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            LOGGER.error(FAILED + e.getMessage());
        }
    }

    /**
     *
     * @throws NamingException .
     */
    @Test
    public void subscriberACLManagerFailedTest() throws NamingException {
        final TaskRequestType request;
        try {
            adapter = (SubscriberACLAdapter) context
                    .lookup(SUBSCRIBER_ACL_ADAPTER_JNDI);
            configurationTest();
            request = createRequest("ADICIONAR", 1);
            subscriberACLManagerTask.executeTask(request);
            fail();
        } catch (AdapterException e) {
            LOGGER.error("Success execution failed test ");
        }
    }

    /**
     * Method responsible to execute test that allow to simulate the adapter
     * task.
     *
     * @throws NamingException .
     */
    @Test
    public void subscriberACLManagerMockTest() throws NamingException {
        try {
            adapter = (SubscriberACLAdapter) context
                    .lookup(SUBSCRIBER_ACL_ADAPTER_JNDI);
            configurationTest();
            final TaskRequestType request = createRequest(ADD, EXISTING_SUBSCRIBER_ID);
            final TaskResponseType response = _subscriberACLManagerMockTask
                    .executeTask(request);
            assertTrue(response.getResponseCode() == 0);
        } catch (AdapterException e) {
            LOGGER.error(FAILED + e.getMessage());
        }
    }
   
    /**
     * Method responsible to simulate the load the adapter configuration.
     */
    private void configurationTest() {
        LOGGER.info("Running configurationTest()");
        adapter.getProperties();
        final ConfigurationType configType = new ConfigurationType();
        configType.setConfigExpiration(CONFIG_EXPIRATION);
        final BasicAdapterConfigType adapterConfig = new BasicAdapterConfigType();
        adapterConfig.setMaxThroughput(MAX_THROUGHPUT);
        adapterConfig.setDriverPoolSize(DRIVER_POOL_SIZE);

        final DriverType driverConfig = new DriverType();
        driverConfig.setRequestTimeOut(REQUEST_TIMEOUT);

        adapterConfig.setDriverConfig(driverConfig);
        final TaskMockDelayListType mockList = new TaskMockDelayListType();

        final TaskMockDelayType mockType = new TaskMockDelayType();
        mockType.setTaskName(SubscriberACLManagerMockTask.class.getSimpleName());
        mockType.setTaskDelay(200L);
        mockList.getTaskList().add(mockType);

        adapterConfig.setTaskMockDelayList(mockList);
        adapter.setSubscriberACLConfig(adapterConfig);

        final ObjectFactory objFac = new ObjectFactory();
        final JAXBElement<BasicAdapterConfigType> adc = objFac
                .createBasicAdapterConfig(adapterConfig);
        configType.setAdapterConfig(adc);

        adapter.setProperties(configType);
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
     * Method responsible to create the factory database properties.
     *
     * @return the properties
     */
    private static Properties factoryDatabaseProperties() {
        final Properties prop = new Properties();
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA.getValue());
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_DRIVER.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_DRIVER.getValue());
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_URL.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JDBC_URL.getValue());
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_USER_NAME.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_USER_NAME.getValue());
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_PASSWORD.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_PASSWORD.getValue());
        prop.put(EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JTA_MANAGED.getKey(),
                EnumTestAclPolicy.P_JOSM_ACL_POLICY_JPA_JTA_MANAGED.getValue());
        prop.put("openejb.localcopy", "false");
        return prop;

    }

    /**
     * Method responsible to creates the request.
     *
     * @param action the action .
     * @param subscriberID the subscriber ID .
     * @return the task request type .
     */
    private TaskRequestType createRequest(final String action, final long subscriberID) {
        final TaskRequestType request = new TaskRequestType();
        request.setTransactionId(TRANSACTION_ID);

        final ParameterArray paramArray = new ParameterArray();
        paramArray.getParameter().add(
                TaskAdapterUtils.createParameterType("ACTION", action));
        paramArray.getParameter().add(
                TaskAdapterUtils.createParameterType("SUBSCRIBER_ID",
                        String.valueOf(subscriberID)));
        paramArray.getParameter().add(
                TaskAdapterUtils.createParameterType("SUBSCRIBER_ACL_ID",
                        String.valueOf(SUBSCRIBER_ACL_ID)));

        request.setParameters(paramArray);

        return request;
    }

    /**
     * Method responsible to creates the request for GetAl action.
     *
     * @return the task request type .
     */
    private TaskRequestType createRequestGetAll() {
        final TaskRequestType request = new TaskRequestType();
        request.setTransactionId(TRANSACTION_ID);
        final ParameterArray paramArray = new ParameterArray();
        paramArray.getParameter().add(TaskAdapterUtils.createParameterType("ACTION", SubscriberACLAdapterTest.GET_ALL_OPTION));
        paramArray.getParameter().add(TaskAdapterUtils.createParameterType("SUBSCRIBER_ID", String.valueOf(SubscriberACLAdapterTest.SUBSCRIBER_ID)));
        request.setParameters(paramArray);
        return request;
    }

}
