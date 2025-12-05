/**
 * ServiceSession.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.core;

import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.persistence.partitioning.FactoryConnection;
import hn.com.tigo.josm.persistence.util.PersistenceConfigurationUtil;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.log4j.Logger;

/**
 * ServiceSession.
 * 
 * Class that allows to create connection sessions a data source.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 27/03/2015 15:45:56
 */
@Stateless
@LocalBean
public class ServiceSession {

	/** This attribute will store an instance of log4j for ServiceSession class. */
	private static final Logger LOGGER = Logger.getLogger(ServiceSession.class);

	/** Attribute that determine the session container. */
	private static SessionContainer sessionContainer = SessionContainer.getInstance();

	/** Attribute that determine the factory connection. */
	@EJB
	private FactoryConnection factoryConnection;
	
	/**
	 * Instantiates a new service session.
	 */
	public ServiceSession(){
		
	}
	
	/**
	 * Gets the session with data source associated.
	 *
	 * @param dataSource the data source
	 * @return the session data source
	 * @throws PersistenceException the persistence exception
	 */
	public SessionBase getSessionDataSource(final String dataSource) throws PersistenceException {

		SessionBase sessionBase = null;

		if (!sessionContainer.getDataSourceMap().containsKey(dataSource)) {
			final DataSource ds = this.createDataSource(dataSource);
			sessionBase = new SessionBase(ds);
			sessionContainer.getDataSourceMap().put(dataSource, ds);			
			LOGGER.info("The datasource ".concat(dataSource).concat(" has been created"));
		} else {
			sessionBase = new SessionBase(sessionContainer.getDataSourceMap().get(dataSource));
		}

		return sessionBase;
	}

	/**
	 * Gets the session with multiple partition of the data base. It also loads the error map code cache.
	 *
	 * @param id the table id
	 * @param namePartitioning the partition name and the error code map name.
	 * @return the session base
	 * @throws PersistenceException the persistence exception
	 */
	public SessionBase getSessionPartitioning(final long id, final String namePartitioning) throws PersistenceException {

		final String dataSource = factoryConnection.getDataSource(id, namePartitioning);
		final SessionBase sessionBase = getSessionDataSource(dataSource);
		//factoryConnection.getDatabaseErrorCodes(namePartitioning);
		

		return sessionBase;
	}
	
	/**
	 * Method responsible to gets the SessionBase list. It loads the map in the cache for the error codes.
	 *
	 * @param partitioningName the partitioning name and the error codes map name.
	 * @return the session data source list
	 * @throws PersistenceException the persistence exception
	 */
	public List<SessionBase> getSessionBaseList(final String partitioningName) throws PersistenceException{
		final List<SessionBase> sessionList = new ArrayList<SessionBase>();
		final List<String> dataSources = factoryConnection.getDataSourceList(partitioningName);
		
		
		for(String dataSource : dataSources){
			sessionList.add(getSessionDataSource(dataSource));
		}
		
		//factoryConnection.getDatabaseErrorCodes(partitioningName);
		return sessionList;
	}
	
	/**
	 * Method that allow creates the connection.
	 *
	 * @param dataSourceName the data source name
	 * @return the data source
	 * @throws PersistenceException the persistence exception
	 */
	private DataSource createDataSource(final String dataSourceName) throws PersistenceException {

		DataSource dataSource = null;
		
		try {
			final Context context = new InitialContext(PersistenceConfigurationUtil.getInitialContext());
			dataSource = (DataSource) context.lookup(dataSourceName);
		} catch (NamingException e) {
			throw new PersistenceException(PersistenceError.NAMING.getErrorCode(),PersistenceError.NAMING.name(), e);
		}
		
		return dataSource;
	}

}
