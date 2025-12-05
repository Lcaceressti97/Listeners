package com.millicom.rm.entity.security;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the user passwords
 *  
 * @author gquinones
 */
@Entity
@Table(name = "RM_PASSWORD")
public class Password extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PASSWORD_ID")
	@SequenceGenerator(name = "PASSWORD_ID", sequenceName = "SEQ_PASSWORD", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Date creation password
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_CREATION", nullable = false)
	private Date dateCreation;

	/**
	 * User password
	 */
	@Column(name = "PASSWORD", length = 64, nullable = false)
	private String password;

	/**
	 * Foreign Key user
	 */
	@ManyToOne(cascade = CascadeType.REFRESH, fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;

	/**
	 * Default constructor
	 */
	public Password() {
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
	public Date getDateCreation() {
		return dateCreation;
	}

	/**
	 * @param dateCreation
	 */
	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}

	/**
	 * @return
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return
	 */
	public User getUser() {
		return user;
	}

	/**
	 * @param user
	 */
	public void setUser(User user) {
		this.user = user;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Password [id=" + id + "]";
	}
}