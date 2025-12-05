package hn.com.tigo.josm.tigoapi.session;


import java.util.List;
import javax.sql.DataSource;
import org.apache.log4j.Logger;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigoapi.dto.DataRow;
import hn.com.tigo.josm.tigoapi.entities.GenericEntity;
import hn.com.tigo.josm.tigoapi.entities.NamedParameterStatement;

/**
 * The class GenericSession contains  the Entity Generic for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class GenericSession extends SessionBase {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GenericSession.class);
	
	/**
	 * Instantiates a new generic session.
	 *
	 * @param dataSource the data source
	 * @throws PersistenceException the persistence exception
	 */
	public GenericSession(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
			
	}
	
	/**
	 * Overloaded method with 2 parameters responsible for selecting records and return them in a list of DataRow
	 *
	 * @param timeout the timeout
	 * @param statement the statement
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<DataRow> selectRecords(int timeout, NamedParameterStatement statement) throws PersistenceException{
		GenericEntity entity = new GenericEntity(this);
		return entity.selectRecords(timeout, statement.getQuery(), statement.getSortedList().toArray());
	}
	
	/**
	 * Overloaded method with a parameter responsible for selecting records and return them in a list of DataRow
	 *
	 * @param statement the statement
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<DataRow> selectRecords(NamedParameterStatement statement) throws PersistenceException {
        GenericEntity entity = new GenericEntity(this);
        return entity.selectRecords(statement.getQuery(), statement.getSortedList().toArray());
    }
	
	/**
	 *  Overloaded method with 3 parameters responsible for selecting records and return them in a list of DataRow
	 *
	 * @param statement the statement
	 * @param rownum the rownum
	 * @param maxrownum the maxrownum
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<DataRow> selectRecords(NamedParameterStatement statement, long rownum, long maxrownum) throws PersistenceException {
        GenericEntity entity = new GenericEntity(this);
        return entity.selectRecords(statement.getQuery(), rownum, maxrownum, statement.getSortedList().toArray());
    }
	
	 /**
 	 * Method responsible to execute the query
 	 * with parameters in an array and return an object GenericEntity.
 	 *
 	 * @param statement the statement
 	 * @return the int
 	 * @throws PersistenceException the persistence exception
 	 */
 	public int execute(NamedParameterStatement statement) throws PersistenceException {
	        GenericEntity entity = new GenericEntity(this);
	        return entity.execute(statement.getQuery(), statement.getSortedList().toArray());
	    }
	 
	 /** Method responsible to close all connections Class.
 	 * @see hn.com.tigo.josm.persistence.core.SessionBase#finalize()
 	 */
 	@Override
	    protected void finalize() throws Throwable {
	        this.close();
	        super.finalize();
	    }

}
