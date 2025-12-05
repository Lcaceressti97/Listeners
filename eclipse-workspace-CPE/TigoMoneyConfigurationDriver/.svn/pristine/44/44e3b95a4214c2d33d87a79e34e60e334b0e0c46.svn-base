package hn.com.tigo.josm.tigomoneyconfiguration.database;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationConstants;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationRequest;
import hn.com.tigo.josm.tigomoneyconfiguration.utils.QueryFile;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.ejb.EJB;

import org.apache.log4j.Logger;

import com.google.gson.Gson;

/**
 * The Class DataBaseQuery is used to retrieve queries over a file name.
 * @author Carlos Bejarano, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 2.0.0
 * @since Jul 08, 2015
 */
public class DataBaseQuery {

	/** Attribute that determine log. */
	private static final Logger LOGGER = Logger.getLogger(DataBaseQuery.class);

	/** The last schema. */
	private String lastSchema;

	/** The connection open. */
	private boolean connectionOpen;

	/** The queries. */
	private Map<String, String> queries;

	/** The session base. */
	private SessionBase sessionBase;

	/** The manager. */
	private QueryManagerEntity manager;

	/** The service session. */
	@EJB
	private ServiceSession serviceSession;

	/**
	 * Instantiates a new data base query.
	 */
	public DataBaseQuery(){
		queries = QueryFile.getSQL(TigoMoneyConfigurationConstants.QUERY_FILE, this);
		lastSchema = TigoMoneyConfigurationConstants.EMPTY_STRING;
		connectionOpen = false;
		sessionBase = null;
		serviceSession = new ServiceSession();
	}

	/**
	 * Method responsible to record the
	 * result of the process  in the table QueryLog.
	 *
	 * @param request the request from adapter.
	 * @param response the response to the adapter.
	 */
	public void insertQueryLog(final TigoMoneyConfigurationRequest request, final TaskResponseType response) {
		//INSERTA EN EL LOG DE BASE DE DATOS LO QUE HA SUCEDIDO EN EL PROCESAMIENTO DE LOS QUERYS.
		try {
			Gson gson = new Gson();
			String query = queries.get(TigoMoneyConfigurationConstants.INSERT_LOG_QUERY);
			//CREA UNA NUEVA CONEXION PARA EL INSERT EN EL LOG
			newConnection(TigoMoneyConfigurationConstants.getDatasource());
			//CONVIERTE A GSON EL REQUEST Y EL RESPONSE PARA GUARDARLO EN EL LOG.
			String requestStr = gson.toJson(request.getParameters());
			String responseStr = gson.toJson(response);
			Timestamp timestamp = new java.sql.Timestamp(Calendar.getInstance().getTime().getTime());
			manager.insertQueryLog(query, request.getProductID(), request.getMsisdn(), timestamp, requestStr, responseStr);
			manager.commit();
		} catch (Exception e) {
			//ERROR AL EJECUTAR EL INSERT AL LOG.
			LOGGER.error(TigoMoneyConfigurationConstants.ERROR_STATEMENT_EXECUTE, e);
			try {
				manager.rollback();
			}catch (PersistenceException e1) {
				LOGGER.error(TigoMoneyConfigurationConstants.ERROR_ROLLBACK, e1);
			}catch (Exception e1) {
				LOGGER.error(TigoMoneyConfigurationConstants.ERROR_ROLLBACK, e1);
			}
		}finally{
			//CIERRA LAS CONEXIONES ABIERTAS DEL STATEMENT UTILIZADO PARA EL INSERT EN EL LOG.
			closeConection();
		}
	}

	/**
	 * Method responsible process the execution of an select statement from query's table.
	 * @param datasource the dataSource of the database connection to the query execution. 
	 * @param flatQuery the query statement (Select) to be executed.
	 * @return the select result.
	 */
	public Map<String, Object> getSelectResult(final String datasource, final String flatQuery) {
		//EJECUTA UN SELECT QUE RETORNA FILAS, CADA FILA SE GUARDA EN EL RESULTADO FINAL.
		Map<String, Object> filas;
		try {
			//CREA UNA NUEVA CONEXION LA EJECUCION DEL SELECT
			newConnection(datasource);
			List<QueryResultManager> respuesta = manager.getSelectResult(flatQuery);
			filas = new HashMap<String, Object>();
			for (QueryResultManager queryResultManager : respuesta) {
				filas.put(queryResultManager.getQueryResult().getName(), queryResultManager.getQueryResult().getValue());
			}
		} catch (Exception e) {
			//ERROR AL EJECUTAR EL INSERT AL LOG.
			LOGGER.error(TigoMoneyConfigurationConstants.ERROR_STATEMENT_EXECUTE, e);
			filas = null;
		}
		return filas;
	}

	/**
	 * Method responsible process the execution of the CURD's statements from query's table.
	 * @param data the query execution related data. 
	 * @param flatQuery the query statement (Create, Update or Delete) to be executed.
	 * @return the select result.
	 */
	public Map<String, Object> getCrudResult(final QueryData data, final String flatQuery) {
		//EJECUTA UN SELECT QUE RETORNA FILAS, CADA FILA SE GUARDA EN EL RESULTADO FINAL.
		Map<String, Object> filas;
		try {
			//CREA UNA NUEVA CONEXION LA EJECUCION DEL SELECT
			newConnection(data.getDataSource());
			boolean isInsert = data.getOperacion()==TigoMoneyConfigurationConstants.OPERACION_INSERT;
			boolean useKeys = data.getRespuesta()==TigoMoneyConfigurationConstants.RESPUESTA_GENERATED_KEY;
			boolean generateKey = isInsert && useKeys;
			if(generateKey){
				List<Object> result = manager.getInsertResultWithKeys(flatQuery, data.getTokenRespuesta());
				filas = processGenerateKeys(data, result);
			}else{
				int result = manager.getCrudResultWithNoKeys(flatQuery);
				filas = processReturnKeys(data, result);
			}
			manager.commit();
		} catch (Exception e) {
			//ERROR AL EJECUTAR EL INSERT AL LOG.
			LOGGER.error(TigoMoneyConfigurationConstants.ERROR_STATEMENT_EXECUTE, e);
			try {
				manager.rollback();
			}catch (PersistenceException e1) {
				LOGGER.error(TigoMoneyConfigurationConstants.ERROR_ROLLBACK, e1);
			}
			filas = null;
		}
		return filas;
	}

	/**
	 * Obtain the generate keys from a query execution.
	 * @param data the query related data.
	 * @param result the result of the query execution.
	 * @return the rows with the parameters result.
	 * @throws SQLException the SQL exception
	 */
	private Map<String, Object> processGenerateKeys(final QueryData data, final List<Object> result) throws SQLException {
		//PROCESA EL RESULTADO DE LOS KEYS RECIBIDOS CUANDO EL QUERY RESPONDE LOS MISMOS.
		Map<String, Object> filas = new HashMap<String, Object>();
		long generatedValue = 0;
		//OBTENIENDO EL KEY.
		if(!result.isEmpty()){
			generatedValue = Long.valueOf(result.get(0).toString());
		}
		filas.put(data.getTokenRespuesta(), generatedValue);
		return filas;
	}

	/**
	 * Obtain the generate keys from a query execution.
	 * @param data the query related data.
	 * @param result the result of the query execution.
	 * @return the rows with the parameters result.
	 * @throws SQLException the SQL exception
	 */
	private Map<String, Object> processReturnKeys(final QueryData data, final int result) throws SQLException {
		//PROCESA EL RESULTADO DE LOS KEYS RECIBIDOS CUANDO EL QUERY RESPONDE LOS MISMOS.
		Map<String, Object> filas = new HashMap<String, Object>();
		//OBTENIENDO EL KEY.
		if (data.getRespuesta() != TigoMoneyConfigurationConstants.RESPUESTA_NO_INCLUIR){
			filas.put(data.getTokenRespuesta(), result);
		}
		return filas;
	}

	/**
	 * Method responsible to search queries to execute.
	 * @param request Object with request data.
	 * @return  List<QueryData> List of Query Data Object (Query and DataSource)
	 */
	public List<QueryData> extractQueries(final TigoMoneyConfigurationRequest request) {
		//SE OBTIENEN LOS QUERYS QUE SE DEBEN DE EJECUTAR, PARA ESTO
		//SE EJECUTA UN QUERY INICIAL SEGUN LA CONFIGURACION RECIBIDA EN EL REQUEST.
		List<QueryData> results = new ArrayList<QueryData>();
		try {
			String query = queries.get(TigoMoneyConfigurationConstants.CONFIGURATION_QUERY);
			newConnection(TigoMoneyConfigurationConstants.getDatasource());
			Locale locale = new Locale(TigoMoneyConfigurationConstants.LOCALE_LANGUAGE, TigoMoneyConfigurationConstants.LOCALE_COUNTRY);
			//OBTENIENDO TODOS LOS REGISTROS RECIBIDOS PARA LOS QUERYS ENCONTRADOS.
			List<QueryResultManager> result = manager.getQuerys(query, request.getKeyword().toUpperCase(locale), request.getProductID());
			for (QueryResultManager resultQuery : result) {
				results.add(resultQuery.getQueryData());
			}
		} catch (Exception e) {
			//SE PRODUJO UN ERROR AL OBTENER LOS QUERYS A EJECUTAR.
			LOGGER.error(TigoMoneyConfigurationConstants.ERROR_STATEMENT_EXECUTE, e);
		}
		return results;
	}

	/**
	 * Creates a new database connection for Select Statements.
	 *
	 * @param esquema the schema (JNDI) to the connection.
	 * @throws PersistenceException the persistence exception
	 * @throws SQLException the SQL exception
	 */
	public void newConnection(final String esquema) throws PersistenceException, SQLException {
		//CREA UNA NUEVA CONEXION A BASE DE DATOS PARA UN CRUD.
		if (sessionBase == null || !esquema.equalsIgnoreCase(lastSchema) || !connectionOpen){
			//ABRIR CONEXION
			if (sessionBase != null && connectionOpen){
				sessionBase.close();
				connectionOpen=false;
			}
			lastSchema = esquema;
			sessionBase = serviceSession.getSessionDataSource(esquema, null);
			sessionBase.setAutoCommit(false);
			manager = new QueryManagerEntity(sessionBase);
			connectionOpen=true;
		}
	}

	/**
	 * Close the actual database connection to the last schema opened.
	 */
	public final void closeConection(){
		try {
			if(connectionOpen && sessionBase != null){
				sessionBase.close();
				connectionOpen = false;
			}
		}catch (PersistenceException e) {
			LOGGER.error(TigoMoneyConfigurationConstants.MESSAGE_ERROR, e);
		}
	}
}