package com.millicom.rm.entity.security;

import java.io.Serializable;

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

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the user permissions
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_PERMISSION")
public class Permission extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PERMISSION_ID")
	@SequenceGenerator(name = "PERMISSION_ID", sequenceName = "SEQ_PERMISSION", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Foreign key role menu
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ROLE_MENU_ID", nullable = false)
	private RoleMenu roleMenu;

	/**
	 * Foreign key user
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;

	/**
	 * Indicates if the user can insert
	 */
	@Column(name = "ALLOW_INSERT", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean allowInsert;

	/**
	 * Indicates if the user can modify
	 */
	@Column(name = "ALLOW_MODIFY", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean allowModify;

	/**
	 * Indicates if the user can delete
	 */
	@Column(name = "ALLOW_DELETE", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean allowDelete;

	/**
	 * Indicates if the user can search
	 */
	@Column(name = "ALLOW_SEARCH", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean allowSearch;

	/**
	 * Default constructor
	 */
	public Permission() {
	}

	/**
	 * @return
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
	public RoleMenu getRoleMenu() {
		return roleMenu;
	}

	/**
	 * @param roleMenu
	 */
	public void setRoleMenu(RoleMenu roleMenu) {
		this.roleMenu = roleMenu;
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

	/**
	 * @return
	 */
	public Boolean getAllowInsert() {
		return allowInsert;
	}

	/**
	 * @param allowInsert
	 */
	public void setAllowInsert(Boolean allowInsert) {
		this.allowInsert = allowInsert;
	}

	/**
	 * @return
	 */
	public Boolean getAllowModify() {
		return allowModify;
	}

	/**
	 * @param allowModify
	 */
	public void setAllowModify(Boolean allowModify) {
		this.allowModify = allowModify;
	}

	/**
	 * @return
	 */
	public Boolean getAllowDelete() {
		return allowDelete;
	}

	/**
	 * @param allowDelete
	 */
	public void setAllowDelete(Boolean allowDelete) {
		this.allowDelete = allowDelete;
	}

	/**
	 * @return
	 */
	public Boolean getAllowSearch() {
		return allowSearch;
	}

	/**
	 * @param allowSearch
	 */
	public void setAllowSearch(Boolean allowSearch) {
		this.allowSearch = allowSearch;
	}

	/**
	 * @param allowAll
	 */
	public void setAllowAll(Boolean allowAll) {
		this.allowInsert = Boolean.TRUE;
		this.allowModify = Boolean.TRUE;
		this.allowDelete = Boolean.TRUE;
		this.allowSearch = Boolean.TRUE;
	}
	
	/**
	 * @return
	 */
	@Override
	public String toString() {
		return "Permission [id=" + id + "]";
	}
}