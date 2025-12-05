package hn.com.tigo.josm.tigomoneyconfiguration.database;

import hn.com.tigo.josm.persistence.core.Entity;

/**
 * The class QueryResultManager contains the Query Results logic for TigoMoneyConfigurationDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 6, 2016
 */
public class QueryResultManager implements Entity{

	/** The query result. */
	private QueryResult queryResult;

	/** The query data. */
	private QueryData queryData;

	/**
	 * Gets the Query result for a Select Statement execution.
	 * @return the queryResult
	 */
	public final QueryResult getQueryResult() {
		return queryResult;
	}

	/**
	 * Sets the Query result for a Select Statement execution.
	 * @param queryResult the queryResult to set
	 */
	public final void setQueryResult(final QueryResult queryResult) {
		this.queryResult = queryResult;
	}

	/**
	 * Gets the Query Data for the query list statement execution.
	 * @return the queryData
	 */
	public final QueryData getQueryData() {
		return queryData;
	}

	/**
	 * Sets the Query Data for the query list statement execution.
	 * @param queryData the queryData to set
	 */
	public final void setQueryData(final QueryData queryData) {
		this.queryData = queryData;
	}
}