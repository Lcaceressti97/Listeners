package com.millicom.rm.entity.security;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the menu
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_MENU")
public class Menu extends EntityBase implements Serializable {

	/**
	 *  Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MENU_ID")
	@SequenceGenerator(name = "MENU_ID", sequenceName = "SEQ_MENU", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_PARENT_MENU", nullable = true)
	private Menu parent;

	/**
	 * 
	 */
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "ACTION", nullable = true)
	private ActionMenu action;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 80, nullable = false)
	private String name;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name = "MODULE", nullable = false)
	private ModuleSystem module;

	/**
	 * 
	 */
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "parent")
	private Set<Menu> submenu;

	/**
	 * 
	 */
	@Transient
	private Integer amountChilds;

	/**
	 * Default constructor
	 */
	public Menu() {
		super();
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
	public Menu getParent() {
		return parent;
	}

	/**
	 * @param parent
	 */
	public void setParent(Menu parent) {
		this.parent = parent;
	}

	/**
	 * @return
	 */
	public ActionMenu getAction() {
		return action;
	}

	/**
	 * @param action
	 */
	public void setAction(ActionMenu action) {
		this.action = action;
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
	public ModuleSystem getModule() {
		return module;
	}

	/**
	 * @param module
	 */
	public void setModule(ModuleSystem module) {
		this.module = module;
	}

	/**
	 * @return
	 */
	public Set<Menu> getSubmenu() {
		return submenu;
	}

	/**
	 * @param submenu
	 */
	public void setSubmenu(Set<Menu> submenu) {
		this.submenu = submenu;
	}

	/**
	 * @return
	 */
	public Integer getAmountChilds() {
		return amountChilds;
	}

	/**
	 * @param amountChilds
	 */
	public void setAmountChilds(Integer amountChilds) {
		this.amountChilds = amountChilds;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Menu [id=" + id + "]";
	}
}