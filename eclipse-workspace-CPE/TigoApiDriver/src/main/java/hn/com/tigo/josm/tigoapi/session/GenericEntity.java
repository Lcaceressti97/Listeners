package hn.com.tigo.josm.tigoapi.session;

import java.sql.ResultSet;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The class GenericEntity contains the Entity Generic for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class GenericEntity extends EntityBase<GenericEntity> {

	 /**
 	 * Instantiates a new generic entity.
 	 *
 	 * @param sessionBase the session base
 	 * @throws PersistenceException the persistence exception
 	 */
 	public GenericEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
 	/** Method responsible to Fills a list of entities from a result set.
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 * @param resultSet the ResulSet
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected List<GenericEntity> fillList(ResultSet resultSet)
			throws PersistenceException {
		return null;
	}
}