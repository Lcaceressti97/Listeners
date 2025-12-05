package hn.com.tigo.josm.tigomoneyconfiguration.core;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.tigomoneyconfiguration.database.DataBaseQuery;
import hn.com.tigo.josm.tigomoneyconfiguration.database.QueryData;
import hn.com.tigo.josm.tigomoneyconfiguration.database.WrongQueryExecutionException;
import hn.com.tigo.josm.tigomoneyconfiguration.utils.ServiceUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * The Class TigoMoneyConfiguration is a
 * Driver Project which contains objects based in
 * database operations like select over Tigo_Money schema.
 * @author Carlos Bejarano, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 2.0.0
 * @since Jul 08, 2015
 */
public class TigoMoneyConfiguration {

	/** Attribute that determine the LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(TigoMoneyConfiguration.class.getName());

	/** The database. */
	private DataBaseQuery database;

	/** Attribute that determine the messageQuery. */
	private String messageQuery;

	/** Attribute that determine the message. */
	private String message;

	/**
	 * Instantiates a new Object of the type TigoMoneyConfiguration driver.
	 */
	public TigoMoneyConfiguration() {
		//INICIALIZANDO LOS VALORES UTILIZADOS EN EL DRIVER
		database = new DataBaseQuery();
	}

	/**
	 * Method responsible to validate the  request and return the response of the driver execution.
	 * @param request The request of the adapter.
	 * @return TaskResponseType The response of the query's execution.
	 */
	public TaskResponseType executeQueries(final TigoMoneyConfigurationRequest request) {
		//METODO INVOCADO DESDE EL ADAPTADOR PARA COMENZAR EL PROCESAMIENTO
		//DE LOS QUERYS A EJECUTAR Y ENVIAR LA RESPUESTA NUEVAMENTE AL ADAPTADOR.
		TaskResponseType response = new TaskResponseType();
		StringBuilder buffer = new StringBuilder();
		try{
			//SE VALIDA EL REQUEST RECIBIDO.
			if (!isValidRequest(request)) {
				//EL REQUEST NO ES VALIDO
				response = ServiceUtils.createResponse(TigoMoneyConfigurationConstants.CODE_ERROR, message, null);
			}else{
				//CONTINUA YA QUE EL REQUEST SI ES VALIDO.
				ParameterArray array = processQueries(request);
				response = ServiceUtils.createResponse(TigoMoneyConfigurationConstants.CODE_OK, TigoMoneyConfigurationConstants.MESSAGE_OK, array);
				buffer.append(TigoMoneyConfigurationConstants.CODE_OK).append(TigoMoneyConfigurationConstants.SEPARATOR);
				message = buffer.append(TigoMoneyConfigurationConstants.MESSAGE_OK).toString();
			}
			//LOGGEANDO LO SUCEDIDO E INSERTANDOLO EN BASE DE DATOS.
			LOGGER.info(message);
			database.insertQueryLog(request, response);
		}catch(Exception ex){
			//SE HA PRODUCIDO UN ERROR AL PROCESAR LA EJECUCION DE LAS SENTENCIAS.
			response = ServiceUtils.createResponse(TigoMoneyConfigurationConstants.CODE_ERROR, ex.getMessage(), null);
			LOGGER.error(ex.getMessage(), ex);
			messageQuery = null;
			database.insertQueryLog(request, response);
		}finally{
			//CERRANDO LAS CONEXIONES A LA BASE DE DATOS SI AUN ESTAN ABIERTAS.
			database.closeConection();
		}
		return response;
	}

	/**
	 * Method responsible to validate the request parameters.
	 *
	 * @param request the request
	 * @return boolean
	 */
	private boolean isValidRequest(final TigoMoneyConfigurationRequest request) {
		//VALIDA SI EL REQUEST RECIBIDO ES VALIDO, PARA ESTO SE EVALUAN LOS PARAMETROS DE ENTRADA
		//COMO EL CELULAR, PRODUCTID Y KEYWORD.
		boolean isValid = true;
		String msisdn = Long.toString(request.getMsisdn());
		StringBuilder buffer = new StringBuilder();
		buffer.append(TigoMoneyConfigurationConstants.CODE_ERROR).append(TigoMoneyConfigurationConstants.SEPARATOR);
		messageQuery = null;
		if (ServiceUtils.isEmptyParameter(msisdn) || msisdn.length() != TigoMoneyConfigurationConstants.MAX_MSISDN_LENGTH) {
			//CELULAR ES INVALIDO
			message = buffer.append(TigoMoneyConfigurationConstants.MESSAGE_ERROR_MSISDN).toString();
			isValid = false;
		}else if (ServiceUtils.isEmptyParameter(request.getKeyword())) {
			//KEYWORD ES INVALIDO
			message = buffer.append(TigoMoneyConfigurationConstants.MESSAGE_ERROR_KEYWORD).toString();
			isValid = false;
		}
		return isValid;
	}

	/**
	 * Method responsible to execute the query from parameters.
	 * @param request type TigoMoneyConfigurationRequest
	 * @return ParameterArray with the response of the query execution.
	 * @throws WrongQueryExecutionException Error executing the database statement.
	 */
	private ParameterArray processQueries(final TigoMoneyConfigurationRequest request) throws WrongQueryExecutionException {
		//SE COMIENZAN A PROCESAR CADA QUERY QUE SE ENCUENTRE PARA LA CONFIGURACION RECIBIDA.
		List<QueryData> results = database.extractQueries(request);
		StringBuilder buffer = new StringBuilder();
		ParameterArray arrayValues = new ParameterArray();
		try {
			if (results.isEmpty()) {
				//NO EXISTEN QUERYS DISPONIBLES.
				buffer.append(TigoMoneyConfigurationConstants.ERROR_KEY).append(TigoMoneyConfigurationConstants.SEPARATOR);
				message = buffer.append(TigoMoneyConfigurationConstants.MESSAGE_ERROR_CONFIGURATION_EMPTY).toString();
				messageQuery = TigoMoneyConfigurationConstants.MESSAGE_ERROR_CONFIGURATION_EMPTY;
				throw new WrongQueryExecutionException(message);
			}else{
				//SI HAY QUERYS DISPONIBLES.
				//SE RECORREN TODOS LOS QUERYS PARA OBTENER EL RESULTADO DE CADA UNO.
				arrayValues = recorrerQuerys(request, results);
			}
		}catch (Exception e) {
			//ERROR AL EJECUTAR UN QUERY, RECIBIENDO EL ERROR Y LOGEANDOLO.
			buffer.append(TigoMoneyConfigurationConstants.CODE_ERROR).append(TigoMoneyConfigurationConstants.SEPARATOR);
			message = buffer.append(TigoMoneyConfigurationConstants.MESSAGE_ERROR).toString();
			messageQuery = TigoMoneyConfigurationConstants.MESSAGE_ERROR;
			throw new WrongQueryExecutionException(e.getMessage(), e);
		}finally{
			//CERRANDO LAS CONEXIONES QUE YA NO SE NECESITAN.
			database.closeConection();
		}
		return arrayValues;
	}

	/**
	 * Through all the query's to process each and store your answers.
	 * @param request the request from Adapter.
	 * @param results the query list to execute.
	 * @return the parameter array with the query results.
	 * @throws WrongQueryExecutionException the wrong query execution exception
	 */
	private ParameterArray recorrerQuerys(final TigoMoneyConfigurationRequest request, List<QueryData> results) throws WrongQueryExecutionException {
		//SE RECORRE CADA QUERY A EJECUTAR Y SE OBTIENE LA RESPUESTA DE CADA UNO DE ELLOS.
		ParameterArray arrayValues = new ParameterArray();
		StringBuilder buffer = new StringBuilder();
		for (int index = 0; index < results.size(); index++) {
			buffer.setLength(0);
			Map<String, Object> resultsQuery = executeQuery(results.get(index), request);
			//EVALUANDO SI HAY RESPUESTA PARA EL QUERY
			if (resultsQuery == null) {
				//NO HAY RESPUESTA PARA EL QUERY, GENERANDO UN ERROR.
				buffer.append(TigoMoneyConfigurationConstants.CODE_ERROR).append(TigoMoneyConfigurationConstants.SEPARATOR);
				message = buffer.append(messageQuery).toString();
				throw new WrongQueryExecutionException(message);
			}
			//RECORRIENDO LA RESPUESTA DEL QUERY EJECUTADO.
			ParameterType param;
			for (String key : resultsQuery.keySet()) {
				param = new ParameterType();
				Object valor = resultsQuery.get(key);
				param.setName(key);
				param.setValue(valor==null?TigoMoneyConfigurationConstants.EMPTY_STRING:valor.toString());
				arrayValues.getParameter().add(param);
			}
		}
		return arrayValues;
	}

	/**
	 * Method responsible to executes
	 * the queries obtained from the database.
	 *
	 * @param data the data
	 * @param request to send to the query.
	 * @return Map<String, Object> with the result.
	 */
	private Map<String, Object> executeQuery(final QueryData data, final TigoMoneyConfigurationRequest request) {
		//EJECUTA UN QUERY INDIVIDUALMENTE DE LA LISTA DE QUERYS OBTENIDOS AL INICIO.
		Map<String, Object> filas = new HashMap<String, Object>();
		String flatQuery = ServiceUtils.replaceParamsInString(data.getQuery(), request);
		//SE EVALUA QUE OPERACION ES LA QUE SE DEBE DE EJECUTAR.
		Map<String, Object> nuevaFila;
		if (data.getOperacion() == TigoMoneyConfigurationConstants.OPERACION_SELECT) {
			//OPREACION SELECT
			nuevaFila = database.getSelectResult(data.getDataSource(), flatQuery);
		}else{
			//OPREACION INSERT, UPDATE, DELETE
			nuevaFila = database.getCrudResult(data, flatQuery);
		}
		if(nuevaFila!=null){
			filas.putAll(nuevaFila);
		}
		return filas;
	}
}