package com.millicom.rm.entity.security;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the roles
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_ROLE")
public class Role extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ROLE_ID")
	@SequenceGenerator(name = "ROLE_ID", sequenceName = "SEQ_ROLE", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Role name
	 */
	@Column(name = "NAME", length = 50, nullable = false)
	private String name;

	/**
	 * Description role
	 */
	@Column(name = "DESCRIPTION", length = 250, nullable = true)
	private String description;

	/**
	 * List RoleMenu
	 */
	@OneToMany(cascade = CascadeType.REFRESH, fetch = FetchType.LAZY, mappedBy = "role")
	private List<RoleMenu> roleMenu;

	/**
	 * Default constructor
	 */
	public Role() {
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
	public String getName() {
		return name;
	}

	/**
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return
	 */
	public List<RoleMenu> getRoleMenu() {
		return roleMenu;
	}

	/**
	 * @param roleMenu
	 */
	public void setRoleMenu(List<RoleMenu> roleMenu) {
		this.roleMenu = roleMenu;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Role [id=" + id + "]";
	}
}