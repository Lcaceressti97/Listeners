package hn.com.tigo.josm.tigomoneyconfiguration.database;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationConstants;

/**
 * The class QueryManagerEntity contains the Query execution logic implementing Persistence for TigoMoneyConfigurationDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 6, 2016
 */
public class QueryManagerEntity extends EntityBase<QueryResultManager>{

	/** The is query data. */
	private boolean isQueryData;

	/**
	 * Instantiates a new query manager entity implementing Persistence logic.
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public QueryManagerEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		isQueryData = false;
	}

	/**
	 * Fill the result object with the result of the query's execution. 
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<QueryResultManager> fillList(final ResultSet resultSet) throws PersistenceException {
		List<QueryResultManager> list = new ArrayList<QueryResultManager>();
		try {
			QueryResultManager dataManager;
			if(isQueryData){
				while (resultSet.next()) {
					final QueryData data = new QueryData();
					dataManager = new QueryResultManager();
					data.setQuery(resultSet.getString(TigoMoneyConfigurationConstants.COLUMN_QUERY));
					data.setDataSource(resultSet.getString(TigoMoneyConfigurationConstants.COLUMN_DATASOURCE));
					data.setOperacion(resultSet.getInt(TigoMoneyConfigurationConstants.COLUMN_OPERACION));
					data.setRespuesta(resultSet.getInt(TigoMoneyConfigurationConstants.COLUMN_RESPUESTA));
					data.setTokenRespuesta(resultSet.getString(TigoMoneyConfigurationConstants.COLUMN_TOKENRESPUESTA));
					dataManager.setQueryData(data);
					list.add(dataManager);
				}
			}else{
				int registryCount = 0;
				while (resultSet.next()) {
					ResultSetMetaData metadata = resultSet.getMetaData();
					for (int i = 0; i < metadata.getColumnCount(); i++) {
						final QueryResult data = new QueryResult();
						dataManager = new QueryResultManager();
						if(registryCount==0){
							data.setName(metadata.getColumnLabel(i+TigoMoneyConfigurationConstants.COLUMN_ADD));
						}else{
							data.setName(metadata.getColumnLabel(i+TigoMoneyConfigurationConstants.COLUMN_ADD)+TigoMoneyConfigurationConstants.COLUMN_SEPARATOR+registryCount);
						}
						data.setValue(resultSet.getString(i+TigoMoneyConfigurationConstants.COLUMN_ADD));
						dataManager.setQueryResult(data);
						list.add(dataManager);
					}
					registryCount++;
				}
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return list;
	}

	/**
	 * Insert a new row on the query log table.
	 * @param sql the statement to execute.
	 * @param parameters the parameters to insert on the table.
	 * @throws PersistenceException the persistence exception
	 */
	public void insertQueryLog(final String sql, final Object ...parameters) throws PersistenceException{
		this.executeInsertStatement(sql, parameters);
	}

	/**
	 * Gets the available query's for the current execution and the parameters sent to the adapter.
	 * @param sql the statement to get the query's.
	 * @param parameters the parameters sent on the request to get the query's.
	 * @return the query's list to be executed.
	 * @throws PersistenceException the persistence exception
	 */
	public List<QueryResultManager> getQuerys(final String sql, final Object ...parameters) throws PersistenceException {
		this.isQueryData = true;
		return this.executeSelectStatement(sql, parameters);
	}

	/**
	 * Gets the result for an select statement mapped to a QueryResultManager class.
	 * @param sql the statement to be executed.
	 * @param parameters the parameters from the adapter request.
	 * @return the select result like a QueryResultManager list class.
	 * @throws PersistenceException the persistence exception
	 */
	public List<QueryResultManager> getSelectResult(final String sql, final Object ...parameters) throws PersistenceException {
		this.isQueryData = false;
		return this.executeSelectStatement(sql, parameters);
	}

	/**
	 * Gets the CRUD (Create, Update, Delete) result for a query execution with no keys results.
	 * @param sql the statement to be executed.
	 * @return the CRUD result with no keys.
	 * @throws PersistenceException the persistence exception
	 */
	public int getCrudResultWithNoKeys(final String sql) throws PersistenceException {
		return this.executeUpdateStatement(sql);
	}

	/**
	 * Gets the insert statement execution result with the generated keys values.
	 *
	 * @param sql the statement to be executed.
	 * @param keyName the name of the key to return.
	 * @return the insert statement result with generated keys.
	 * @throws PersistenceException the persistence exception
	 */
	public List<Object> getInsertResultWithKeys(final String sql, final String keyName) throws PersistenceException {
		String[] keys = new String[] { keyName };
		Object[] params = new Object[0];
		return this.executeInsertStatement(sql, keys, params);
	}
}