package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;

/**
 * UserSystem.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version
 * @since 18/03/2015 10:12:52 AM 2015
 */
public class UserSystem extends EntityBase<UserSystem> implements Serializable {

	/** Attribute that determine the Constant FINDBY_USER_PASSWORD. */
	public static final String FINDBY_USER_PASSWORD = "UserSystem.findbyUserPassword";

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine the id field. */
	private Long id;

	/** Attribute that determine the _username field. */

	private String username;

	/** Attribute that determine the password field. */

	private String password;
	
	/**
	 * Instantiates a new user system.
	 */
	public UserSystem(){
		
	}
	
	/**
	 * Instantiates a new user system.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public UserSystem(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/**
	 * Gets the id.
	 * 
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the id.
	 * 
	 * @param id
	 *            the new id
	 */
	public void setId(final Long id) {
		this.id = id;
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Sets the name.
	 *
	 * @param username the new username
	 */
	public void setUsername(final String username) {
		this.username = username;
	}

	/**
	 * Gets the password.
	 * 
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Sets the password.
	 * 
	 * @param password
	 *            the new password
	 */
	public void setPassword(final String password) {
		this.password = password;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<UserSystem> fillList(final ResultSet resultSet) throws PersistenceException {

		return null;
	}

}
