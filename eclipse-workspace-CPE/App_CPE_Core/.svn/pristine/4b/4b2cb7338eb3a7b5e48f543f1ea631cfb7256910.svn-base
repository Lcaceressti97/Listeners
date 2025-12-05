/**
 * ProfileType.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.test;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * ProfileType.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 7/05/2015 17:39:11
 */
public class ProfileTypeTest extends EntityBase<ProfileTypeTest> {
	
	/** Attribute that determine the of the table. */
	private long idProfileType;
	
	/** Attribute that determine the name of the profile type. */
	private String nameProfileType;
	
	/** Attribute that determine the description profile type. */
	private String descriptionProfileType;

	/**
	 * Instantiates a new profile type.
	 */
	public ProfileTypeTest() {
		super();
	}

	/**
	 * Instantiates a new profile type.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ProfileTypeTest(SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected ArrayList<ProfileTypeTest> fillList(final ResultSet resultSet) throws PersistenceException {
		
		final ArrayList<ProfileTypeTest> result = new ArrayList<ProfileTypeTest>();
		try {
			while (resultSet.next()) {
				final ProfileTypeTest profileTypeTest = new ProfileTypeTest();
				profileTypeTest.setDescriptionProfileType(resultSet.getString("DESCRIPTION_PROFILE_TYPE"));
				profileTypeTest.setIdProfileType(resultSet.getLong("ID_PROFILE_TYPE"));
				profileTypeTest.setNameProfileType(resultSet.getString("NAME_PROFILE_TYPE"));
				result.add(profileTypeTest);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Gets the id profile type.
	 *
	 * @return the id profile type
	 */
	public long getIdProfileType() {
		return idProfileType;
	}

	/**
	 * Sets the id profile type.
	 *
	 * @param idProfileType the new id profile type
	 */
	public void setIdProfileType(long idProfileType) {
		this.idProfileType = idProfileType;
	}

	/**
	 * Gets the name profile type.
	 *
	 * @return the name profile type
	 */
	public String getNameProfileType() {
		return nameProfileType;
	}

	/**
	 * Sets the name profile type.
	 *
	 * @param nameProfileType the new name profile type
	 */
	public void setNameProfileType(String nameProfileType) {
		this.nameProfileType = nameProfileType;
	}

	/**
	 * Gets the description profile type.
	 *
	 * @return the description profile type
	 */
	public String getDescriptionProfileType() {
		return descriptionProfileType;
	}

	/**
	 * Sets the description profile type.
	 *
	 * @param descriptionProfileType the new description profile type
	 */
	public void setDescriptionProfileType(String descriptionProfileType) {
		this.descriptionProfileType = descriptionProfileType;
	}

}
