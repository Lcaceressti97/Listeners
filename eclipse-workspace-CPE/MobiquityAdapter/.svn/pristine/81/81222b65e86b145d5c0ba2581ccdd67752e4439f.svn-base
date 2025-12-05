package hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils;

import java.sql.ResultSet;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The class GenericEntity contains the EntityBase class inheritance 
 * with the selectRecords overloaded method for Mobiquity adapter project.
 *
 * @author Peter Galdamez,Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27-abr-2016
 */
public class GenericEntity extends EntityBase<DataRow> {

	/**
	 * Instantiates a new generic entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public GenericEntity(final SessionBase sessionBase) throws PersistenceException{
		  super(sessionBase);
	}

	/** Method responsible to Fills a list of entities from a result set.
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 * @param result the ResulSet
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected List<DataRow> fillList(ResultSet result) throws PersistenceException {
		return null;
	}
}
