/**
 * CountEntity.java
 * hn.com.tigo.josm.jdbc.entities
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * The helper class that uses EntityBase to get the count of a table with a given query.
 * This class does not represent a table in any database.
 * 
 * @author Saul Villasenor
 * @version 1.0
 * @since 16/03/2016 15:20:20
 *
 */
public class CountEntity extends EntityBase<CountEntity> implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The number of records in the database.
	 */
	private long count;	
	
	/**
	 * Default constructor.
	 */
	public CountEntity(){		
	}
	
	/**
	 * Default constructor.
	 * @param sessionBase 
	 * 			the session base
	 * @throws PersistenceException 
	 * 			the persistence exception
	 */
	public CountEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);		
	}
	
	
	/**
	 * Gets the count.
	 * @return the count
	 */
	public long getCount() {
		return count;
	}

	/**
	 * Sets the count.
	 * @param count the count to set
	 */
	public void setCount(final long count) {
		this.count = count;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	public List<CountEntity> fillList(final ResultSet resultSet)
			throws PersistenceException {
		final List<CountEntity> result = new ArrayList<CountEntity>();

		try {
			while (resultSet.next()) {
				final CountEntity countEntity = new CountEntity();
				countEntity.setCount(resultSet.getLong(1));				
				result.add(countEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

}
