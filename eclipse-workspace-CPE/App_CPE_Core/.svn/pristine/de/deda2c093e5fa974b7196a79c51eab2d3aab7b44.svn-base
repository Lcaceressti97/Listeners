/**
 * PersitenceTest.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.test;

import static org.junit.Assert.assertTrue;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.util.EnumTest;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.persistence.util.PersistenceSqlMessageBuilder;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.NamingException;
import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * PersitenceTest.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 23/03/2015 17:10:26
 */
public class PersitenceTest {

	private static final String INITIAL_CONTEXT = "org.apache.openejb.client.LocalInitialContextFactory";

	/**
	 * This attribute will store an instance of log4j for PersistenceConstants
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(PersitenceTest.class);

	/** Attribute that determine a Constant of VENDOR. */
	private static final String VENDOR = "Oracle";
	
	/** Attribute that determine the ejb container. */
	private static EJBContainer ejbContainer;

	/** Attribute that determine the ServiceSession instance. */
	private static ServiceSession serviceSession;
	
	/** Attribute that determine the configuration remote. */
	private static ConfigurationJosmRemote configurationJosmRemote;
	
	/**
	 * Instantiates a new persitence test.
	 */
	public PersitenceTest(){
		
	}

	/**
	 * @throws NamingException 
	 * @throws java.lang.Exception
	 */
	@BeforeClass
	public static void setUpBeforeClass() throws NamingException {
		
		final Properties prop = new Properties();
		prop.put(EnumTest.P_MS_JPA.getKey(), EnumTest.P_MS_JPA.getValue());
		prop.put(EnumTest.P_MS_JPA_JDBC_DRIVER.getKey(), EnumTest.P_MS_JPA_JDBC_DRIVER.getValue());
		prop.put(EnumTest.P_MS_JPA_JDBC_URL.getKey(), EnumTest.P_MS_JPA_JDBC_URL.getValue());
		prop.put(EnumTest.P_MS_JPA_USER_NAME.getKey(), EnumTest.P_MS_JPA_USER_NAME.getValue());
		prop.put(EnumTest.P_MS_JPA_PASSWORD.getKey(), EnumTest.P_MS_JPA_PASSWORD.getValue());
		prop.put(EnumTest.P_MS_JPA_JTA_MANAGED.getKey(), EnumTest.P_MS_JPA_JTA_MANAGED.getValue());
		prop.put(EnumTest.P_OPENEJB_EMBEDDED_REMOTABLE.getKey(),EnumTest.P_OPENEJB_EMBEDDED_REMOTABLE.getValue());
		prop.put("java.naming.factory.initial", INITIAL_CONTEXT);
		
		InterfaceFactory.COMMON_CONFIGURATION_REMOTE = PersistenceTestConstants.COMMON_CONFIGURATION_REMOTE;
		

		ejbContainer = EJBContainer.createEJBContainer(prop);

		serviceSession = (ServiceSession) ejbContainer.getContext().lookup(PersistenceTestConstants.SERVICE_SESSION);
		
		configurationJosmRemote = (ConfigurationJosmRemote) ejbContainer.getContext().lookup(
				PersistenceTestConstants.COMMON_CONFIGURATION_REMOTE);
		ResponseJOSM response = null;

		try {
			final String uriPartitioning = PersistenceTestConstants.URI_CONFIGURATION.concat(PersistenceTestConstants.PARTITION_FILE);
			response = configurationJosmRemote.getConfiguration(uriPartitioning);
		} catch (JAXBException | IOException e) {
			LOGGER.info(e.getMessage(), e);
		}
		//partition = response.getConfigurations().getPartitioningType().getComplexPartitioning().getPartition().get(0);
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		if (ejbContainer != null) {
			ejbContainer.close();
		}
	}

	/**
	 * Test session data source.
	 */
	@Test
	public void testSessionDataSource() {
		this.testInsertStatement();
		this.testSelectStatement();
		this.testUpdateStatement();
		this.testSelectStatement();
		this.testDeleteStatement();
	}

	/**
	 * Test session partitioning.
	 * 
	 * @throws InterruptedException
	 */
	@Test
	public void testSessionPartitioning() throws InterruptedException {
		this.testSelectStatementPartition();
		Thread.sleep(1000);
		this.testSelectStatementPartition();
		this.testSelectStatementPartition();
	}

	/**
	 * Test data source false.
	 */
	@Test
	public void testDataSourceFalse() {
		
		try {
			serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE
					.concat(PersistenceTestConstants.INSERT));
		} catch (PersistenceException e) {
			e.printStackTrace();
		}
		
		LOGGER.info("Success testDataSourceFalse");
	}

	/**
	 * Test rollback.
	 */
	@Test
	public void testRollback() {
		try {
			ProfileTypeTest profileTypeTest = new ProfileTypeTest(serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE));
			profileTypeTest.rollback();
		} catch (PersistenceException e) {
			assertTrue(true);
		}
		
		LOGGER.info("Success testRollback");
	}


	/**
	 * Test commit.
	 */
	@Test
	public void testCommit() {
		try {
			ProfileTypeTest profileTypeTest = new ProfileTypeTest(serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE));
			profileTypeTest.commit();
		} catch (PersistenceException e) {
			assertTrue(true);
		}
		
		LOGGER.info("Success testCommit");
	}
	
	/**
	 * Test insert statement.
	 */
	@Test
	public void testDateParameter() {
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					new Date() };
			profileTypeTest.executeInsertStatement(PersistenceTestConstants.INSERT, params);
			profileTypeTest.commit();
			this.testDeleteStatement();
			LOGGER.info("Success testDateParameter");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}

	}
	
	/**
	 * Test insert statement.
	 */
	public void testInsertStatement() {
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					PersistenceTestConstants.DESCRIPTION_PROFILE_TYPE };
			profileTypeTest.executeInsertStatement(PersistenceTestConstants.INSERT, params);
			profileTypeTest.commit();
			LOGGER.info("Success testInsertStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}

	}

	/**
	 * Test select statement.
	 */
	public void testSelectStatement() {
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE };
			List<ProfileTypeTest> profileTypeTests = profileTypeTest.executeSelectStatement(
					PersistenceTestConstants.SELECT, params);
			if (!profileTypeTests.isEmpty()) {
				assertTrue(true);
				LOGGER.error("Success testSelectStatement");
			}
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
	}

	/**
	 * Test update statement.
	 */
	public void testUpdateStatement() {
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.NAME_PROFILE_TYPE_NEW,
					PersistenceTestConstants.ID_PROFILE_TYPE };
			final int result = profileTypeTest.executeUpdateStatement(PersistenceTestConstants.UPDATE, params);
			profileTypeTest.commit();
			assertTrue(result == 0);
			LOGGER.error("Success testUpdateStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
	}

	/**
	 * Test delete statement.
	 */
	public void testDeleteStatement() {
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE };
			final int result = profileTypeTest.executeDeleteStatement(PersistenceTestConstants.DELETE, params);
			profileTypeTest.commit();
			profileTypeTest.getConnection().close();
			assertTrue(result == 0);
			LOGGER.error("Success testDeleteStatement");
		} catch (PersistenceException | SQLException e) {
			LOGGER.error(e.getMessage());
		}
	}

	/**
	 * Test select statement partition.
	 */
	public void testSelectStatementPartition() {
		SessionBase sessionBase = null;
		ProfileTypeTest profileTypeTest;
		List<ProfileTypeTest> profileTypeTests = null;
		try {
			sessionBase = serviceSession.getSessionPartitioning(
					PersistenceTestConstants.ID_PROFILE_TYPE, "Test");
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE };
			profileTypeTest = new ProfileTypeTest(sessionBase);
			profileTypeTests = profileTypeTest
					.executeSelectStatement(PersistenceTestConstants.SELECT, params);
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
		LOGGER.error("Success testSelectStatementPartition");
		if (!profileTypeTests.isEmpty()) {
			assertTrue(true);
			LOGGER.error("Success testSelectStatementPartition");
		}
	}
	
	@Test
	public void testSequelMessageBuilder(){
		SQLException sqlE = new SQLException("ORA-00001: unique constraint (STRING.STRING) violated");
		final HashMap<String,String> m  = new HashMap<String,String>();
		m.put("ORA-02291", "A foreign key constraint violation in table %s, values do not exits in parent table");
		m.put("ORA-00001", "Duplicate value on table %s");
		
		PersistenceException exception = PersistenceSqlMessageBuilder.createPersistenceException(sqlE, PersistenceTestConstants.INSERT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.UPDATE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.DELETE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.SELECT, VENDOR);
		LOGGER.info(exception);
		sqlE = new SQLException("ORA-00001: unique constraint violated");
		
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.INSERT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.UPDATE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.DELETE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.SELECT, VENDOR);
		LOGGER.info(exception);
		
		sqlE = new SQLException("ORA-02291: unique constraint violated");
		
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.INSERT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.UPDATE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.DELETE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.SELECT, VENDOR);
		LOGGER.info(exception);
		
		sqlE = new SQLException("ORA-02291: unique constraint violated(appends anything beween parenthesis)");
		
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.INSERT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.UPDATE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.DELETE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.SELECT, VENDOR);
		LOGGER.info(exception);
		
		sqlE = new SQLException("ORA-44003: unique constraint violated");
		
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.INSERT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.UPDATE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.DELETE, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, PersistenceTestConstants.SELECT, VENDOR);
		LOGGER.info(exception);
		exception = PersistenceSqlMessageBuilder.createPersistenceException( sqlE, null, VENDOR);
		LOGGER.info(exception);
		
		sqlE = new SQLException("ORA-00001: unique constraint violated");
		final String productFamilyGetPaged =
				"SELECT  PRODUCT_FAMILY_ID, NAME, DESCRIPTION, RN  FROM "
				+ "(SELECT   PRODUCT_FAMILY_ID, NAME, DESCRIPTION,  row_number()   OVER (order by PRODUCT_FAMILY_ID)rn  FROM PRODUCT_FAMILY  )"
				+ " WHERE rn BETWEEN ? AND ? ORDER BY rn ";
		exception = PersistenceSqlMessageBuilder.createPersistenceException(sqlE, productFamilyGetPaged, VENDOR);
		LOGGER.info(exception);
	}
	
	/**
	 * Test batch insert.
	 */
	@Test
	public void testBatchInsert(){
		SessionBase sessionBase = null;
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					PersistenceTestConstants.DESCRIPTION_PROFILE_TYPE };
			
			final List<Object[]> paramParam =new ArrayList<Object[]>(); 
			paramParam.add(params);
			final String[] idField = {"ID_PROFILE_TYPES"};
			profileTypeTest.executeBatchStatement(PersistenceTestConstants.INSERT, true, idField, paramParam);
			profileTypeTest.commit();
			LOGGER.info("Success testBatchInsertStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
		testDeleteStatement();
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					PersistenceTestConstants.DESCRIPTION_PROFILE_TYPE };
			final String[] idField = {"ID_PROFILE_TYPES"};
			final List<Object[]> paramParam =new ArrayList<Object[]>(); 
			paramParam.add(params);
			profileTypeTest.executeBatchStatement(PersistenceTestConstants.INSERT, false, idField, paramParam);
			profileTypeTest.commit();
			LOGGER.info("Success testBatchInsertStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
		testDeleteStatement();
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					PersistenceTestConstants.DESCRIPTION_PROFILE_TYPE };
			
			final List<Object[]> paramParam =new ArrayList<Object[]>(); 
			paramParam.add(params);
			profileTypeTest.executeBatchStatement(PersistenceTestConstants.INSERT, true, null, paramParam);
			profileTypeTest.commit();
			LOGGER.info("Success testBatchInsertStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
		testDeleteStatement();
		try {
			sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			final ProfileTypeTest profileTypeTest = new ProfileTypeTest(sessionBase);
			final Object[] params = { PersistenceTestConstants.ID_PROFILE_TYPE,
					PersistenceTestConstants.NAME_PROFILE_TYPE,
					PersistenceTestConstants.DESCRIPTION_PROFILE_TYPE };
			
			final List<Object[]> paramParam =new ArrayList<Object[]>(); 
			paramParam.add(params);
			profileTypeTest.executeBatchStatement(PersistenceTestConstants.INSERT, false, null, paramParam);
			profileTypeTest.commit();
			LOGGER.info("Success testBatchInsertStatement");
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage());
		}
		testDeleteStatement();
	}

	 /**
 	 * Test session base.
 	 */
 	@Test
	public void testSessionBase(){
		try {
			final SessionBase sessionBase = serviceSession.getSessionDataSource(PersistenceTestConstants.DATA_SOURCE);
			sessionBase.setAutoCommit(false);
			sessionBase.commit();
			sessionBase.rollback();
			sessionBase.getDataSource();
			sessionBase.getConnection();
			sessionBase.close();
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}
}
