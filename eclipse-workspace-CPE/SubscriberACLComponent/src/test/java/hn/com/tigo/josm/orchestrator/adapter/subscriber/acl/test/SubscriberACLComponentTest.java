package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl.test;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.util.EnumTestAclPolicy;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent;
import hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponentConstants;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLListEntity;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest.Actions;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLResponse;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * The SubscriberACLAdapterTest class is a component responsible to execute test
 * that allow to add and remove subscribers to the access control list.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 21/07/2015 04:56:59 PM 2015
 */
public class SubscriberACLComponentTest {
    /**
     * Attribute that determine a Constant of LOGGER.
     */
    private static final Logger LOGGER = Logger.getLogger(SubscriberACLComponentTest.class);
	/** The Constant MAVEN_VERSION. */
	//*
	private static final String MAVEN_VERSION= "-1.0.0";
	/*/
	private static final String MAVEN_VERSION= "";
	//*/
    /**
     * Attribute that determine a Constant of SUBSCRIBER_ID.
     */
    private static final String NOT_EXISTING_SUBSCRIBER_ID = "80000000";

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ID.
     */
    private static final String SUBSCRIBER_ID = "70000000";

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ID.
     */
    private static final String EXISTING_SUBSCRIBER_ID = "60000000";

    /**
     * Attribute that determine a Constant of SUBSCRIBER_ACL_ID.
     */
    private static final long SUBSCRIBER_ACL_ID = 3;

    /**
     * Attribute that determine a Constant of JNDI.
     */
    private static final String PERSISTENCE_JNDI = "java:global/Persistence-1.0.0/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession";

	/** Attribute that determine a Constant of MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = "java:global/MonitoringManager" + MAVEN_VERSION +"/"
			+ "MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";

	/** Attribute that determine a constant of COMMON CONFIGURATION REMOTE. */
	private static final String COMMON_CONFIGURATION_JNDI = "java:global/Common-Configuration" + MAVEN_VERSION +"/"
			+ "ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";

    /**
     *
     */
    private static final String ACLCOMPONENT_JDNI
            = "java:global/SubscriberACLComponent/SubscriberACLComponent!hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent";

    /**
     *
     */
    private static final String ADD_FAILED = "Add SubscriberACL test is failed";

    /**
     *
     */
    private static final String DELETE_FAILED = "Remove SubscriberACL test is failed";

    /**
     *
     */
    private static final String GET_FAILED = "GET SubscriberACL error test is successful";

    /**
     * Attribute that determine the configuration remote.
     */
    @EJB
    private static ConfigurationJosmRemote configurationJosmRemote;

    /**
     * Attribute that determine the service session.
     */
    @EJB
    private static ServiceSession serviceSession;

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer _ejbContainer;

    /**
     *
     */
    private static SubscriberACLComponent subscriberACLComponent;

    /**
     * Instantiates a new subscriber acl adapter test.
     */
    public SubscriberACLComponentTest() {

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
        final Properties properties = factoryDatabaseProperties();

        InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;
        InterfaceFactory.COMMON_CONFIGURATION_REMOTE = COMMON_CONFIGURATION_JNDI;

        _ejbContainer = EJBContainer.createEJBContainer(properties);

        subscriberACLComponent = (SubscriberACLComponent) _ejbContainer.getContext().lookup(ACLCOMPONENT_JDNI);
        serviceSession = (ServiceSession) _ejbContainer.getContext().lookup(PERSISTENCE_JNDI);
        configurationJosmRemote = (ConfigurationJosmRemote) _ejbContainer.getContext().lookup(COMMON_CONFIGURATION_JNDI);

        BasicConfigurator.configure();
    }

    private SubscriberACLRequest createRequestTest(Actions action, String subscriberId, long subscriberAclId){
    	SubscriberACLRequest request = new SubscriberACLRequest();
    	SubscriberACLListEntity entity = new SubscriberACLListEntity();
    	request.setAction(action);
    	entity.setSubscriberId(subscriberId);
    	entity.setSubscriberACLId(subscriberAclId);
    	request.setEntity(entity);
    	return request;
    }

    private SubscriberACLRequest createRequestTestGetAll(Actions action, String subscriberId){
    	SubscriberACLRequest request = new SubscriberACLRequest();
    	SubscriberACLListEntity entity = new SubscriberACLListEntity();
    	request.setAction(action);
    	entity.setSubscriberId(subscriberId);
    	request.setEntity(entity);
    	return request;
    }

    /**
     * Method responsible to adds the subscriber to access control list.
     */
    @Test
    public void addSubscriberACL() {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.ADD, SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(ADD_FAILED, e);
        }
    }

    /**
     * Method responsible to adds the subscriber to access control list.
     */
    @Test
    public void getAllSubscriberACL() {
        try {
        	SubscriberACLRequest request = createRequestTestGetAll(Actions.GET_ALL, SUBSCRIBER_ID);
            SubscriberACLResponse respuesta = subscriberACLComponent.executeSQLSubscriberACL(request);
            respuesta.getEntity();
            respuesta.getExists();
            if(!respuesta.getEntity().isEmpty()){
            	respuesta.getEntity().iterator().next().getSubscriberACLId();
            	respuesta.getEntity().iterator().next().getSubscriberACLListId();
            	respuesta.getEntity().iterator().next().getCreated();
            }
            Constructor<SubscriberACLComponentConstants> reflection = SubscriberACLComponentConstants.class.getDeclaredConstructor();
			reflection.setAccessible(true);
			SubscriberACLComponentConstants constantes = reflection.newInstance();
			constantes.getClass();
			SubscriberACLRequest requestAcl = new SubscriberACLRequest();
			requestAcl.setAction(SubscriberACLRequest.Actions.GET_ALL);
			requestAcl.getAction();
        } catch (AdapterException | NoSuchMethodException | SecurityException | InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            LOGGER.error(ADD_FAILED, e);
            e.printStackTrace();
        }
    }

    /**s
     * Method responsible to adds the existing subscriber to access control list.
     */
    @Test
    public void addSubscriberACLFail() {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.ADD, EXISTING_SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(ADD_FAILED, e);
        }
    }

    /**
     * Method responsible to removes the subscriber of access control list.
     */
    @Test
    public void removeSubscriberACL() {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.REMOVE, SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(DELETE_FAILED, e);
        }
    }

    /**
     * Method responsible to removes the not existing subscriber of access control list.
     */
    @Test
    public void removeSubscriberACLFail() {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.REMOVE, NOT_EXISTING_SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(DELETE_FAILED, e);
        }
    }

    /**
     * Method responsible to check if the subscriber exist into Access Control
     * List.
     *
     * @throws PersistenceException the persistence exception
     */
    @Test
    public void getSubscriberACLTest() throws PersistenceException {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.GET, EXISTING_SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(GET_FAILED, e);
        }
    }

    /**
     * Method responsible to check if a not existing subscriber exist into Access Control
     * List.
     *
     * @throws PersistenceException the persistence exception
     */
    @Test
    public void getSubscriberACLTestFail() throws PersistenceException {
        try {
        	SubscriberACLRequest request = createRequestTest(Actions.GET, NOT_EXISTING_SUBSCRIBER_ID, SUBSCRIBER_ACL_ID);
            subscriberACLComponent.executeSQLSubscriberACL(request);
        } catch (AdapterException e) {
            LOGGER.error(GET_FAILED, e);
        }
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
