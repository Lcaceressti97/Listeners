package hn.com.tigo.pia.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * The Class User.
 */
public class User extends GenericDTO implements Serializable{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -8190272593267557721L;

	/** The login. */
	private String login;

	/** The password. */
	private String password;

	/** The name. */
	private String name;

	/** The type. */
	private String type;

	/** The email. */
	private String email;

	/** The status. */
	private String status;

	/** The created. */
	private Date created;

	/** The last changed. */
	private Date lastChanged;

	/** The id doc. */
	private String idDoc;

	/** The administrator. */
	private String administrator;

	/** The id perfil. */
	private String idPerfil;

	/** The ip adress. */
	private String ipAdress;


	/**
	 * Instantiates a new user.
	 */
	public User() {
	}

	/**
	 * Gets the login.
	 *
	 * @return the login
	 */
	public String getLogin() {
		return login;
	}

	/**
	 * Sets the login.
	 *
	 * @param login the new login
	 */
	public void setLogin(final String login) {
		this.login = login;
	}

	/**
	 * Gets the email.
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets the email.
	 *
	 * @param email the new email
	 */
	public void setEmail(final String email) {
		this.email = email;
	}

	/**
	 * Gets the id doc.
	 *
	 * @return the id doc
	 */
	public String getIdDoc() {
		return idDoc;
	}

	/**
	 * Sets the id doc.
	 *
	 * @param idDoc the new id doc
	 */
	public void setIdDoc(final String idDoc) {
		this.idDoc = idDoc;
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
	 * @param password the new password
	 */
	public void setPassword(final String password) {
		this.password = password;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(final String type) {
		this.type = type;
	}

	/**
	 * Gets the administrator.
	 *
	 * @return the administrator
	 */
	public String getAdministrator() {
		return administrator;
	}

	/**
	 * Sets the administrator.
	 *
	 * @param administrator the new administrator
	 */
	public void setAdministrator(final String administrator) {
		this.administrator = administrator;
	}

	/**
	 * Gets the ip adress.
	 *
	 * @return the ip adress
	 */
	public String getIpAdress() {
		return ipAdress;
	}

	/**
	 * Sets the ip adress.
	 *
	 * @param ipAdress the new ip adress
	 */
	public void setIpAdress(final String ipAdress) {
		this.ipAdress = ipAdress;
	}

	/**
	 * Gets the id perfil.
	 *
	 * @return the id perfil
	 */
	public String getIdPerfil() {
		return idPerfil;
	}

	/**
	 * Sets the id perfil.
	 *
	 * @param idPerfil the new id perfil
	 */
	public void setIdPerfil(final String idPerfil) {
		this.idPerfil = idPerfil;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#getName()
	 */
	public String getName() {
		return name;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#setName(java.lang.String)
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#getStatus()
	 */
	public String getStatus() {
		return status;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#setStatus(java.lang.String)
	 */
	public void setStatus(final String status) {
		this.status = status;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#getCreated()
	 */
	public Date getCreated() {
		return created;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#setCreated(java.util.Date)
	 */
	public void setCreated(final Date created) {
		this.created = created;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#getLastChanged()
	 */
	public Date getLastChanged() {
		return lastChanged;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.eaf.dto.GenericDTO#setLastChanged(java.util.Date)
	 */
	public void setLastChanged(final Date lastChanged) {
		this.lastChanged = lastChanged;
	}
}
