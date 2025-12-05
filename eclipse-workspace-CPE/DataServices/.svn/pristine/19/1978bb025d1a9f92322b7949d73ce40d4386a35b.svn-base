/**
 * SystemParameter.java
 * JOSM-jpa
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;



/**
 * The persistent class for the SYSTEM_PARAMETER database table.
 *
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version 
 * @since 25/11/2014 06:22:56 PM 2014
 */
public class SystemParameter  extends EntityBase<SystemParameter> implements Serializable {
	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
		/** Attribute that determine parameterId. */
	private long parameterId;
	
	/** Attribute that determine description. */
	private String description;
	
	/** Attribute that determine name. */
	private String name;

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new system parameter.
	 */
	public SystemParameter() {
	}
	
	/**
	 * Instantiates a new system parameter.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public SystemParameter(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the parameter id.
	 *
	 * @return the parameter id
	 */
	public long getParameterId() {
		return this.parameterId;
	}

	/**
	 * Sets the parameter id.
	 *
	 * @param parameterId the new parameter id
	 */
	public void setParameterId(final long parameterId) {
		this.parameterId = parameterId;
	}

	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * Sets the description.
	 *
	 * @param description the new description
	 */
	public void setDescription(final String description) {
		this.description = description;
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
	 * @param name the new name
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
	 * @param value the new value
	 */
	public void setValue(final  String value) {
		this.value = value;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<SystemParameter> fillList(final ResultSet resultSet) throws PersistenceException {

		return null;
	}

}