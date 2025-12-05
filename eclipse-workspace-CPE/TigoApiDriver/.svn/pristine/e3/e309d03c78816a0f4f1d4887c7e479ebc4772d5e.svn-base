package hn.com.tigo.josm.tigoapi.entities;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigoapi.dto.DataRow;

/**
 * The class GenericEntity contains the EntityBase class inheritance 
 * with the selectRecords overloaded method for TigoApiDriver project.
 *
 * @author Peter Galdamez,Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class GenericEntity extends EntityBase<DataRow> {
	
	/** Attribute that determine the LOGGER. */
	private static final  Logger LOGGER = Logger.getLogger(GenericEntity.class);
	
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
	protected List<DataRow> fillList(ResultSet result)
			throws PersistenceException {
		DataRow dto;
		List<DataRow> lista = new ArrayList<>();
		
		try {
			ResultSetMetaData metadata = result.getMetaData();
			while(result.next()){
				dto = new DataRow();
				
				for(int index = 1; index <= metadata.getColumnCount(); index++){
					try {
						Object value = result.getObject(index);
						if(value != null){
							dto.getValues().put(metadata.getColumnLabel(index), value.toString());
						}else{
							dto.getValues().put(metadata.getColumnLabel(index), "");
						}
					} catch (Exception e) {
					dto.getValues().put(metadata.getColumnLabel(index), "");
					LOGGER.error(e);
					}
				}
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
		
	}
	
	/**Overloaded method with 3 input parameters responsible for selecting 
	 * records obtained from the execution of the method 
	 * executeSelectStatement of class EntityBase.
  	 * 
  	 *
  	 * @param timeout the timeout
  	 * @param sql the sql
  	 * @param params the params
  	 * @return the list
  	 * @throws PersistenceException the persistence exception
  	 */
  	public List<DataRow> selectRecords(int timeout, String sql, Object... params) throws PersistenceException {
	        return executeSelectStatement(sql, params);
	    }

	  /**Overloaded method with 2 input parameters responsible for selecting 
	 * records obtained from the execution of the method 
	 * executeSelectStatement of class EntityBase.
  	 * 
  	 *
  	 * @param sql the sql
  	 * @param params the params
  	 * @return the list
  	 * @throws PersistenceException the persistence exception
  	 */
  	public List<DataRow> selectRecords(String sql, Object... params) throws PersistenceException {
	        return executeSelectStatement(sql, params);
	    }
	  
	  /**Overloaded method with 4 input parameters responsible for selecting 
	 * records obtained from the execution of the method 
	 * executeSelectStatement of class EntityBase.
  	 * 
  	 *
  	 * @param sql the sql
  	 * @param rownum the rownum
  	 * @param maxrownum the maxrownum
  	 * @param params the params
  	 * @return the list
  	 * @throws PersistenceException the persistence exception
  	 */
  	public List<DataRow> selectRecords(final String sql, long rownum, long maxrownum,  Object... params) throws PersistenceException {
	        String sqlfinal = "SELECT * FROM (SELECT rownum as RN_NUMBER, TT_INNER.* FROM (" + sql + ") TT_INNER) WHERE RN_NUMBER >= " + rownum + " AND RN_NUMBER <= " + maxrownum;
	        return executeSelectStatement(sqlfinal, params);
	    }
	  
	  /**Method responsible to Execute  update statement
  	 * of the class EntityBase
  	 *
  	 * @param sql the sql
  	 * @param params the params
  	 * @return the int
  	 * @throws PersistenceException the persistence exception
  	 */
  	public int execute(String sql, Object... params) throws PersistenceException {
	        return this.executeUpdateStatement(sql, params);
	    }
}
