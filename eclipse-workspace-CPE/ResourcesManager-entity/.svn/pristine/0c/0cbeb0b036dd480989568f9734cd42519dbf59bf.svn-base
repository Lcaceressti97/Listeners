package com.millicom.rm.entity.security;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumAuthMode;
import com.millicom.rm.entity.business.Provider;

/**
 * Entity to store the users data
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_USER")
public class User extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "USER_ID")
	@SequenceGenerator(name = "USER_ID", sequenceName = "SEQ_USER", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Username
	 */
	@Column(name = "USERNAME", length = 50, nullable = false)
	private String username;

	/**
	 * First name
	 */
	@Column(name = "FIRST_NAME", length = 50, nullable = false)
	private String firstName;

	/**
	 * Middle name
	 */
	@Column(name = "MIDDLE_NAME", length = 50, nullable = true)
	private String middleName;

	/**
	 * Last name
	 */
	@Column(name = "LAST_NAME", length = 50, nullable = false)
	private String lastName;

	/**
	 * Surname
	 */
	@Column(name = "SURNAME", length = 50, nullable = true)
	private String surname;

	/**
	 * User email 
	 */
	@Column(name = "EMAIL", length = 50, nullable = false)
	private String email;

	/**
	 * Last date login
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "LAST_LOGIN", nullable = true)
	private Date lastLogin;

	/**
	 * Failed attempts login
	 */
	@Column(name = "FAILED_ATTEMPTS", nullable = true)
	private Integer failedAttempts;

	/**
	 * Last date password change
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "LAST_PASSWORD_CHANGE", nullable = true)
	private Date lastPasswordChange;

	/**
	 * Date expiration password
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_EXPIRATION_PASSWORD", nullable = true)
	private Date dateExpirationPassword;

	/**
	 * Indicates if is first login
	 */
	@Column(name = "IS_FIRST_LOGIN", columnDefinition = "NUMBER(1,0) DEFAULT 1", nullable = true)
	private Boolean isFirstLogin;

	/**
	 * Date lock login
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_LOCK", nullable = true)
	private Date dateLock;
	
	/**
	 * Mode authentication
	 */
	@Column(name = "AUTH_MODE", nullable = true, length=20)
	@Enumerated(EnumType.STRING)
	private EnumAuthMode authMode;

	/**
	 * List passwords user
	 */
	@OneToMany(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY, mappedBy = "user")
	private List<Password> passwords;
	
	@ManyToOne(fetch = FetchType.EAGER, targetEntity = Provider.class)
	@JoinColumn(name = "PROVIDER_ID")
	private Provider provider;

	/**
	 * Default constructor
	 */
	public User() {
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.util.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return
	 */
	public String getMiddleName() {
		return middleName;
	}

	/**
	 * @param middleName
	 */
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	/**
	 * @return
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * @param surname
	 */
	public void setSurname(String surname) {
		this.surname = surname;
	}

	/**
	 * @return
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return
	 */
	public Date getLastLogin() {
		return lastLogin;
	}

	/**
	 * @param lastLogin
	 */
	public void setLastLogin(Date lastLogin) {
		this.lastLogin = lastLogin;
	}

	/**
	 * @return
	 */
	public Integer getFailedAttempts() {
		return failedAttempts;
	}

	/**
	 * @param failedAttempts
	 */
	public void setFailedAttempts(Integer failedAttempts) {
		this.failedAttempts = failedAttempts;
	}

	/**
	 * @return
	 */
	public Date getLastPasswordChange() {
		return lastPasswordChange;
	}

	/**
	 * @param lastPasswordChange
	 */
	public void setLastPasswordChange(Date lastPasswordChange) {
		this.lastPasswordChange = lastPasswordChange;
	}

	/**
	 * @return
	 */
	public Date getDateExpirationPassword() {
		return dateExpirationPassword;
	}

	/**
	 * @param dateExpirationPassword
	 */
	public void setDateExpirationPassword(Date dateExpirationPassword) {
		this.dateExpirationPassword = dateExpirationPassword;
	}

	/**
	 * @return
	 */
	public Boolean getIsFirstLogin() {
		return isFirstLogin;
	}

	/**
	 * @param isFirstLogin
	 */
	public void setIsFirstLogin(Boolean isFirstLogin) {
		this.isFirstLogin = isFirstLogin;
	}

	/**
	 * @return
	 */
	public Date getDateLock() {
		return dateLock;
	}

	/**
	 * @param dateLock
	 */
	public void setDateLock(Date dateLock) {
		this.dateLock = dateLock;
	}

	/**
	 * @return
	 */
	public List<Password> getPasswords() {
		return passwords;
	}

	/**
	 * @param passwords
	 */
	public void setPasswords(List<Password> passwords) {
		this.passwords = passwords;
	}

	/**
	 * @return
	 */
	public EnumAuthMode getAuthMode() {
		return authMode;
	}

	/**
	 * @param authMode
	 */
	public void setAuthMode(EnumAuthMode authMode) {
		this.authMode = authMode;
	}
	
	/**
	 * Gets provider of user relationship
	 * 
	 * @return provider
	 */
	public Provider getProvider() {
		return provider;
	}
	
	/**
	 * Sets provider of user relationship
	 * 
	 * @param provider
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "User [id=" + id + "]";
	}
}