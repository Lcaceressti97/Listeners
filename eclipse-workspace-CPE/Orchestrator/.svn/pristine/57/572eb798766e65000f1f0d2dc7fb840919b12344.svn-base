/**
 * GatewayTest.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.test;

import hn.com.tigo.josm.common.util.EnumTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;

import org.junit.AfterClass;
import org.junit.BeforeClass;

/**
 * OrchestratorJpaTest.
 *
 * @author Alexis Berrio
 * @version 1.0
 * @since 12/12/2014 10:50:57 AM 2014
 */
public final class OrchestratorJpaTest {

	/** Attribute that determine _helper. */
	private static OrchestratorJpaTestHelper _helper;

	/** Attribute that determine ejbContainer. */
	private static EJBContainer _ejbContainer;

	/** Attribute that determine a Constant of JNDI_HELPER. */
	private static final String JNDI_HELPER = "java:global/Orchestrator/OrchestratorJpaTestHelper";

	/** Attribute that determine a Constant of INSERT_SQL_SCRIPT_NAME. */
	private static final String INSERT_SQL_SCRIPT_NAME = "InsertTestEnviroment_OrchestratorJpaTest.sql";

	/** Attribute that determine a Constant of DELETE_SQL_SCRIPT_NAME. */
	private static final String DELETE_SQL_SCRIPT_NAME = "DeleteTestEnviroment_OrchestratorJpaTest.sql";

	/** Attribute that determine enviromentScript. */
	private static StringBuilder enviromentScript;

	/** Attribute that determine removeEnviromentScript. */
	private static StringBuilder removeEnviromentScript;
	
	/** Attribute that determine a Constant of DOT. */
	private static final String DOT = ".";
	
	/** Attribute that determine a Constant of SIZE. */
	private static final Integer SIZE  =1024;
	
	/**
	 * Instantiates a new orchestrator jpa test.
	 */
	private OrchestratorJpaTest(){
	}
		
	
	/**
	 *  Attribute that determine a Constant of ID_ONE.
	 *
	 * @throws NamingException the naming exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 *//*
	private static final Long ID_ONE = 18001L;
	
	*//** Attribute that determine a Constant of ID_TWO. *//*
	private static final Long ID_TWO = 18002L;
	
	*//** Attribute that determine a Constant of ID_THREE. *//*
	private static final Long ID_THREE = 17001L;
	
	*//** Attribute that determine a Constant of ID_FOUR. *//*
	private static final Long ID_FOUR = 19001L;
	
	*//** Attribute that determine a Constant of ID_FIVE. *//*
	private static final Long ID_FIVE = 16001L;
	
	*//** Attribute that determine a Constant of TASK_EXECUTION_ID. *//*
	private static final String TASK_EXECUTION_ID= "taskExecutionId"; 
	
	*//** Attribute that determine a Constant of STATUS. *//*
	private static final String STATUS = "status";
	
	*//** Attribute that determine a Constant of YEAR. *//*
	private static final Integer YEAR = 2014;
	
	*//** Attribute that determine a Constant of DAY1. *//*
	private static final Integer DAY1 = 10;
	
	*//** Attribute that determine a Constant of DAY2. *//*
	private static final Integer DAY2 = 13;
*/
	
	/**
	 * Start the container.
	 *
	 * @throws NamingException
	 *             the naming exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@BeforeClass
	public void startTheContainer() throws NamingException, IOException {
		//load data base properties
		final Properties prop = factoryDatabaseProperties();
		//Create EJB container
		_ejbContainer = EJBContainer.createEJBContainer(prop);
		//Lookup orchestratorJpaTestHelper EJB
		final Object object1 = _ejbContainer.getContext().lookup(JNDI_HELPER);
		_helper = (OrchestratorJpaTestHelper) object1;

		final String pathSeparator = System.getProperty("file.separator");
		final String path = "src" + pathSeparator + "test" + pathSeparator
				+ "java" + pathSeparator + "resources";

		//Load test parameters script
		final FileInputStream enviromentInput = new FileInputStream(new File(
				DOT, path + pathSeparator + INSERT_SQL_SCRIPT_NAME));
		final FileInputStream removeEnviromentInput = new FileInputStream(
				new File(DOT, path + pathSeparator + DELETE_SQL_SCRIPT_NAME));

		int i = -1;
		byte[] bytes = new byte[SIZE];
		enviromentScript = new StringBuilder();
		removeEnviromentScript = new StringBuilder();

		while ((i = enviromentInput.read(bytes)) != -1) {
			enviromentScript.append(new String(bytes, 0, i));
		}

		i = -1;
		bytes = new byte[SIZE];
		while ((i = removeEnviromentInput.read(bytes)) != -1) {
			removeEnviromentScript.append(new String(bytes, 0, i));
		}

		//Execute test parameters script
		_helper.executeNativeQuery(enviromentScript.toString());

		enviromentInput.close();
		removeEnviromentInput.close();

	}

	/**
	 * Destroy enviroment.
	 */
	@AfterClass
	public void destroyEnviroment() {
		_helper.executeNativeQuery(removeEnviromentScript.toString());
		_ejbContainer.close();
	}

	/**
	 * Factory database properties.
	 *
	 * @return the properties
	 */
	private Properties factoryDatabaseProperties() {
		final Properties prop = new Properties();
		prop.put(EnumTest.P_JOSM_JPA.getKey(), EnumTest.P_JOSM_JPA.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JDBC_DRIVER.getKey(),
				EnumTest.P_JOSM_JPA_JDBC_DRIVER.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JDBC_URL.getKey(),
				EnumTest.P_JOSM_JPA_JDBC_URL.getValue());
		prop.put(EnumTest.P_JOSM_JPA_USER_NAME.getKey(),
				EnumTest.P_JOSM_JPA_USER_NAME.getValue());
		prop.put(EnumTest.P_JOSM_JPA_PASSWORD.getKey(),
				EnumTest.P_JOSM_JPA_PASSWORD.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JTA_MANAGED.getKey(),
				EnumTest.P_JOSM_JPA_JTA_MANAGED.getValue());
		return prop;
	}

}
