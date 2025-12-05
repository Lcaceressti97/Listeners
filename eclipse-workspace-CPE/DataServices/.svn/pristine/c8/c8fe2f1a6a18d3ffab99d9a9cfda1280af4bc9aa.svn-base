/**
 * Param.java
 * JOSM-jpa
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The persistent class for the PARAM database table.
 * 
 * @author Harold Castillo
 * @version 1.0
 * @since 19/01/2015 15:38:35 2015
 */
public class Param extends EntityBase<Param> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine paramId. */
	private long paramId;

	/** Attribute that determine datasource. */
	private String datasource;

	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new param.
	 */
	public Param() {
	}

	/**
	 * Instantiates a new param.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public Param(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/**
	 * Gets the param id.
	 * 
	 * @return the param id
	 */
	public long getParamId() {
		return this.paramId;
	}

	/**
	 * Sets the param id.
	 * 
	 * @param paramId
	 *            the new param id
	 */
	public void setParamId(final long paramId) {
		this.paramId = paramId;
	}

	/**
	 * Gets the datasource.
	 * 
	 * @return the datasource
	 */
	public String getDatasource() {
		return this.datasource;
	}

	/**
	 * Sets the datasource.
	 * 
	 * @param datasource
	 *            the new datasource
	 */
	public void setDatasource(final String datasource) {
		this.datasource = datasource;
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the value.
	 * 
	 * @return the value
	 */
	public String getValue() {
		return this.value;
	}

	/**
	 * Sets the value.
	 * 
	 * @param value
	 *            the new value
	 */
	public void setValue(final String value) {
		this.value = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<Param> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<Param> result = new ArrayList<Param>();

		try {
			while (resultSet.next()) {
				final Param param = new Param();
				param.setParamId(resultSet.getLong("PARAM_ID"));
				param.setName(resultSet.getString("NAME"));
				param.setValue(resultSet.getString("VALUE"));
				param.setDatasource(resultSet.getString("DATASOURCE"));
				result.add(param);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	
}