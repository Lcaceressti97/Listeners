package com.millicom.rm.entity.security;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the menu role
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_ROLE_MENU")
public class RoleMenu extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ROLE_MENU_ID")
	@SequenceGenerator(name = "ROLE_MENU_ID", sequenceName = "SEQ_ROLE_MENU", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Foreign key Role
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ROLE_ID", nullable = false)
	private Role role;

	/**
	 * Foreign key Menu
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "MENU_ID", nullable = false)
	private Menu menu;

	/**
	 * Default constructor
	 */
	public RoleMenu() {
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
	public Role getRole() {
		return role;
	}

	/**
	 * @param role
	 */
	public void setRole(Role role) {
		this.role = role;
	}

	/**
	 * @return
	 */
	public Menu getMenu() {
		return menu;
	}

	/**
	 * @param menu
	 */
	public void setMenu(Menu menu) {
		this.menu = menu;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "RoleMenu [id=" + id + "]";
	}
}