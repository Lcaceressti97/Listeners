package com.hn.tigo.tigomoney.configuration.test;

import java.lang.reflect.Constructor;

import javax.ejb.EJB;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfiguration;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationConstants;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationRequest;
import hn.com.tigo.josm.tigomoneyconfiguration.database.DataBaseQuery;
import hn.com.tigo.josm.tigomoneyconfiguration.database.QueryData;
import hn.com.tigo.josm.tigomoneyconfiguration.database.QueryManagerEntity;
import hn.com.tigo.josm.tigomoneyconfiguration.database.QueryResult;
import hn.com.tigo.josm.tigomoneyconfiguration.database.QueryResultManager;
import hn.com.tigo.josm.tigomoneyconfiguration.utils.QueryFile;
import hn.com.tigo.josm.tigomoneyconfiguration.utils.ServiceUtils;

import org.apache.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;

/**
 * The class DriverTest contains the Unit Test Logic for TigoMoneyConfigurationDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 07, 2016
 */
public class DriverTest {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(DriverTest.class);

	/** The Constant MSISDN. */
	private static final long MSISDN = 99490070;

	/** The Constant PRODUCT_ID. */
	private static final long PRODUCT_ID = 999;

	/** The Constant KEYWORD. */
	private static final String KEYWORD = "TEST";

	/** The Constant PARAM1_NAME. */
	private static final String PARAM1_NAME = "PARAM1";

	/** The Constant PARAM2_NAME. */
	private static final String PARAM2_NAME = "TEST";

	/** The Constant PARAM3_NAME. */
	private static final String PARAM3_NAME = "OUT";

	/** The Constant PARAM1_VALUE. */
	private static final String PARAM1_VALUE = "94609426";

	/** The Constant PARAM2_VALUE. */
	private static final String PARAM2_VALUE = "prueba";

	/** The Constant PARAM3_VALUE. */
	private static final String PARAM3_VALUE = "salida";

	/** The old datasource. */
	private static String oldDatasource;

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	/** The test driver. */
	private static boolean testDriver;

	/** The test database query. */
	private static boolean testDatabaseQuery;

	/** The test service utils. */
	private static boolean testServiceUtils;

	/**
	 * Start the container.
	 */
	@BeforeClass
	public static void startTheContainer() {
		LOGGER.info("INICIANDO TEST GENERAL DEL DRIVER.");
		doSetup("tigomoney");
		testDriver = true;
		testDatabaseQuery = false;
		testServiceUtils = false;
	}

	/**
	 * Tear down after class.
	 */
	@AfterClass
	public static void tearDownAfterClass() {
		TigoMoneyConfigurationConstants.setDatasource(new String(oldDatasource));
		LOGGER.info("FINALIZANDO TEST DEL DRIVER. DESTROY COMPONENTS.");
	}

	/**
	 * Do setup.
	 *
	 * @param ds_name the ds_name
	 */
	private static void doSetup(String ds_name) {
		try {
			//System.setProperty(Context.INITIAL_CONTEXT_FACTORY, "org.apache.naming.java.javaURLContextFactory");
			//System.setProperty(Context.URL_PKG_PREFIXES, "org.apache.naming");
			//System.setProperty(Context.INITIAL_CONTEXT_FACTORY, "weblogic.jndi.WLInitialContextFactory");
			System.setProperty(Context.INITIAL_CONTEXT_FACTORY, "org.osjava.sj.SimpleContextFactory");
			System.setProperty("org.osjava.sj.root", "file://test/resources/config");
			InitialContext ctxt = new InitialContext();
			DataSource ds = (DataSource) ctxt.lookup(ds_name);
			// rebind for alias if needed
			if(ctxt.lookup(ds_name) != null){
				//ctxt.rebind("jdbc/"+ds_name, ds);
				ctxt.rebind(ds_name, ds);
			}else{
				//ctxt.bind("jdbc/"+ds_name, ds);
				ctxt.bind(ds_name, ds);
			}
			oldDatasource = new String(TigoMoneyConfigurationConstants.getDatasource());
			TigoMoneyConfigurationConstants.setDatasource(ds_name);
			//System.setProperty(Context.INITIAL_CONTEXT_FACTORY, "weblogic.jndi.WLInitialContextFactory");
			LOGGER.info("BIND DEL DATASOURCE CREADO EXITOSAMENTE!");
		} catch (Exception ex) {
			LOGGER.error("ERROR AL CONFIGURAR CONEXION A BASE DE DATOS.", ex);
		}
	}

	/**
	 * Test.
	 */
	@org.junit.Test
	public void test() {
		try{
			//setupDatasource();
			LOGGER.info("INICIANDO TEST DEL DRIVER Valido.");
			if(testDriver){
				TigoMoneyConfiguration driver = new TigoMoneyConfiguration();
				TigoMoneyConfigurationRequest request = generateValidRequest();
				driver.executeQueries(request);
			}
			LOGGER.info("FINALIZANDO TEST DEL DRIVER Valido.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DRIVER Valido CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DEL DRIVER Invalido.");
			TigoMoneyConfiguration driver = new TigoMoneyConfiguration();
			TigoMoneyConfigurationRequest request = generateValidRequest();
			request.setMsisdn(1);
			driver.executeQueries(request);
			LOGGER.info("FINALIZANDO TEST DEL DRIVER Invalido.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DRIVER Invalido CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DEL DRIVER Invalido.");
			TigoMoneyConfiguration driver = new TigoMoneyConfiguration();
			TigoMoneyConfigurationRequest request = generateValidRequest();
			request.setProductID(0);
			driver.executeQueries(request);
			LOGGER.info("FINALIZANDO TEST DEL DRIVER Invalido.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DRIVER Invalido CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DEL DRIVER Invalido.");
			TigoMoneyConfiguration driver = new TigoMoneyConfiguration();
			TigoMoneyConfigurationRequest request = generateValidRequest();
			request.setKeyword("");
			driver.executeQueries(request);
			LOGGER.info("FINALIZANDO TEST DEL DRIVER Invalido.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DRIVER Invalido CON ERROR:", ex);
		}
		testDatabaseQuery=true;
		testDataBaseQuery();
		testServiceUtils = true;
		testServiceUtils();
	}

	/**
	 * Generate valid request.
	 *
	 * @return the tigo money configuration request
	 */
	private TigoMoneyConfigurationRequest generateValidRequest() {
		TigoMoneyConfigurationRequest request = new TigoMoneyConfigurationRequest();
		request.setMsisdn(MSISDN);
		request.setProductID(PRODUCT_ID);
		request.setKeyword(KEYWORD);
		ParameterArray parameters = new ParameterArray();
		ParameterType param1 = new ParameterType();
		ParameterType param2 = new ParameterType();
		ParameterType param3 = new ParameterType();
		param1.setName(PARAM1_NAME);
		param1.setValue(PARAM1_VALUE);
		param2.setName(PARAM2_NAME);
		param2.setValue(PARAM2_VALUE);
		param3.setName(PARAM3_NAME);
		param3.setValue(PARAM3_VALUE);
		parameters.getParameter().add(param1);
		parameters.getParameter().add(param2);
		parameters.getParameter().add(param3);
		request.setParameters(parameters);
		return request;
	}

	/**
	 * Test data base query.
	 */
	@org.junit.Test
	public void testDataBaseQuery() {
		TigoMoneyConfigurationRequest request = generateValidRequest();
		try{
			LOGGER.info("INICIANDO TEST DE DATABASEQUERY insertQueryLog.");
			Constructor<TigoMoneyConfigurationConstants> reflection = TigoMoneyConfigurationConstants.class.getDeclaredConstructor();
			reflection.setAccessible(true);
			TigoMoneyConfigurationConstants constantes = reflection.newInstance();
			constantes.getClass();
			DataBaseQuery database = new DataBaseQuery();
			if(testDatabaseQuery){
				database.insertQueryLog(request, null);
			}
			LOGGER.info("FINALIZANDO TEST DEL DATABASEQUERY insertQueryLog.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DATABASEQUERY insertQueryLog CON ERROR:", ex);
		}
		try{
			if(testDatabaseQuery){
				LOGGER.info("INICIANDO TEST DE DATABASEQUERY extractQueries.");
				DataBaseQuery database = new DataBaseQuery();
				database.extractQueries(request);
				LOGGER.info("FINALIZANDO TEST DEL DATABASEQUERY extractQueries.");
			}
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DATABASEQUERY extractQueries CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DE DATABASEQUERY getCrudResult.");
			DataBaseQuery database = new DataBaseQuery();
			QueryData data = new QueryData();
			data.setDataSource("");
			data.setEstado(0);
			data.setOperacion(0);
			data.setQuery("");
			data.setRespuesta(0);
			data.setTokenRespuesta("");
			data.getDataSource();
			data.getEstado();
			data.getOperacion();
			data.getQuery();
			data.getRespuesta();
			data.getTokenRespuesta();
			if(testDatabaseQuery){
				database.getCrudResult(data, "");
			}
			LOGGER.info("FINALIZANDO TEST DEL DATABASEQUERY getCrudResult.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DATABASEQUERY getCrudResult CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DE DATABASEQUERY QueryResultManager.");
			QueryResultManager manager = new QueryResultManager();
			QueryData queryData = new QueryData();
			QueryResult queryResult = new QueryResult();
			queryResult.setName("");
			queryResult.setValue("");
			queryResult.getName();
			queryResult.getValue();
			manager.setQueryData(queryData);
			manager.setQueryResult(queryResult);
			manager.getQueryData();
			manager.getQueryResult();
			LOGGER.info("FINALIZANDO TEST DEL DATABASEQUERY QueryResultManager.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL DATABASEQUERY QueryResultManager CON ERROR:", ex);
		}
		if(testDatabaseQuery){
			serviceSession = new ServiceSession();
			try{
				LOGGER.info("INICIANDO TEST DE DATABASEQUERY QueryManagerEntity insertQueryLog.");
				SessionBase sessionBase = serviceSession.getSessionDataSource("tigomoney", null);
				Object parameters = new Object();
				new QueryManagerEntity(sessionBase).insertQueryLog("", parameters);
				LOGGER.info("FINALIZANDO TEST DEL DATABASEQUERY QueryManagerEntity insertQueryLog.");
			}catch(Exception ex){
				LOGGER.error("FINALIZANDO TEST DEL DATABASEQUERY QueryManagerEntity insertQueryLog CON ERROR:", ex);
			}
		}
	}

	/**
	 * Test service utils.
	 */
	@org.junit.Test
	public void testServiceUtils() {
		try{
			LOGGER.info("INICIANDO TEST DE SERVICEUTILS createResponse.");
			ParameterArray param = new ParameterArray();
			ParameterType parameter1 = new ParameterType();
			parameter1.setName("UNO");
			parameter1.setValue("1");
			ParameterType parameter2 = new ParameterType();
			parameter2.setName("DOS");
			parameter2.setValue("2");
			param.getParameter().add(parameter1);
			param.getParameter().add(parameter2);
			ServiceUtils.createResponse(0, "", param);
			LOGGER.info("FINALIZANDO TEST DEL SERVICEUTILS createResponse.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL SERVICEUTILS createResponse CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DE SERVICEUTILS isEmptyParameter.");
			String parameter = "";
			ServiceUtils.isEmptyParameter(parameter);
			ServiceUtils.isEmptyParameter(null);
			LOGGER.info("FINALIZANDO TEST DEL SERVICEUTILS isEmptyParameter.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL SERVICEUTILS isEmptyParameter CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DE SERVICEUTILS replaceParamsInString.");
			TigoMoneyConfigurationRequest request = generateValidRequest();
			ServiceUtils.replaceParamsInString("", request);
			request.setParameters(null);
			ServiceUtils.replaceParamsInString("", request);
			ServiceUtils.replaceParamsInString("", null);
			LOGGER.info("FINALIZANDO TEST DEL SERVICEUTILS replaceParamsInString.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL SERVICEUTILS replaceParamsInString CON ERROR:", ex);
		}
		try{
			LOGGER.info("INICIANDO TEST DE SERVICEUTILS QueryFile.");
			Constructor<ServiceUtils> reflection = ServiceUtils.class.getDeclaredConstructor();
			reflection.setAccessible(true);
			ServiceUtils file = reflection.newInstance();
			file.getClass();
			LOGGER.info("FINALIZANDO TEST DEL SERVICEUTILS QueryFile.");
		}catch(Exception ex){
			LOGGER.error("FINALIZANDO TEST DEL SERVICEUTILS QueryFile CON ERROR:", ex);
		}
		if(testServiceUtils){
			try{
				LOGGER.info("INICIANDO TEST DE SERVICEUTILS QueryFile.");
				Constructor<QueryFile> reflection = QueryFile.class.getDeclaredConstructor();
				reflection.setAccessible(true);
				QueryFile file = reflection.newInstance();
				file.getClass();
				QueryFile.getSQL("", null);
				LOGGER.info("FINALIZANDO TEST DEL SERVICEUTILS QueryFile.");
			}catch(Exception ex){
				LOGGER.error("FINALIZANDO TEST DEL SERVICEUTILS QueryFile CON ERROR:", ex);
			}
		}
	}
}