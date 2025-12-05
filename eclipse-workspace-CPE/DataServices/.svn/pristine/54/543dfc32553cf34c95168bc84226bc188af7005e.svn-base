/**
 * AdapterBpmFileVersion.java
 * Common
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * AdapterBpmFileVersion.
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version
 * @since 22-dic-2014 17:49:17 2014
 */
public class AdapterBpmFileVersion extends EntityBase<AdapterBpmFileVersion> {

	/** The Constant SELECT_STATEMENT. */
	public static final String SELECT_STATEMENT = "SELECT bv.BPM_VERSION_ID, bv.BPM_XML, bv.BPM_COMPILED FROM Bpm_Version bv "
			+ "LEFT JOIN product_Bpm_Version pbv ON bv.bpm_version_id = pbv.bpm_version_id "
			+ "WHERE pbv.bpm_Status=1 and pbv.product_Family_Id = ? and pbv.order_Type = ?";
	
	
	/** Attribute that determine a Constant of UPDATE_BPMN_COMPILED. */
	public static final String UPDATE_BPMN_COMPILED = "UPDATE BPM_VERSION SET BPM_COMPILED = ? WHERE BPM_VERSION_ID = ?";

	/** Attribute that determine key. */
	private long _key;

	/** Attribute that determine sKey. */
	private String _sKey;

	/** Attribute that determine value. */
	private String _value;

	/** The name. */
	private String _name;
	
	/** Attribute that containts the bmpn compiled. */
	private byte[] _compiled;

	/**
	 * Instantiates a new adapter bpm file version.
	 */
	public AdapterBpmFileVersion() {
		super();
	}

	/**
	 * Instantiates a new adapter bpm file version.
	 * 
	 * @param key
	 *            the key
	 * @param value
	 *            the value
	 * @param name
	 *            the name
	 */
	public AdapterBpmFileVersion(final long key, final String value, final String name) {
		super();
		this._key = key;
		this._value = value.toString();
		this._sKey = String.valueOf(key);
		this._name = name;
	}

	/**
	 * Instantiates a new adapter bpm file version.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public AdapterBpmFileVersion(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the key.
	 * 
	 * @return the key
	 */
	public long getKey() {
		return _key;
	}

	/**
	 * Gets the s key.
	 * 
	 * @return the s key
	 */
	public String getsKey() {
		return _sKey;
	}

	/**
	 * Gets the value.
	 * 
	 * @return the value
	 */
	public String getValue() {
		return _value;
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName() {
		return _name;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this._name = name;
	}

	/**
	 * Sets the value.
	 * 
	 * @param value
	 *            the new value
	 */
	public void setValue(final String value) {
		this._value = value;
	}
	
	/**
	 * Sets the key.
	 *
	 * @param key the new key
	 */
	public void setKey(long key) {
		this._key = key;
	}

	/**
	 * Method responsible to gets the bpmn compiled.
	 *
	 * @return the compiled
	 */
	public byte[] getCompiled() {
		return _compiled;
	}

	/**
	 * Method responsible to sets the bpmn compiled.
	 *
	 * @param compiled the new compiled
	 */
	public void setCompiled(byte[] compiled) {
		this._compiled = compiled;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<AdapterBpmFileVersion> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<AdapterBpmFileVersion> result = new ArrayList<AdapterBpmFileVersion>();

		try {
			while (resultSet.next()) {
				final AdapterBpmFileVersion fileBpmnVersion = new AdapterBpmFileVersion();
				fileBpmnVersion.setValue(resultSet.getString("BPM_XML"));
				fileBpmnVersion.setKey(resultSet.getLong("BPM_VERSION_ID"));
				fileBpmnVersion.setCompiled(resultSet.getBytes("BPM_COMPILED"));
				result.add(fileBpmnVersion);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

}
