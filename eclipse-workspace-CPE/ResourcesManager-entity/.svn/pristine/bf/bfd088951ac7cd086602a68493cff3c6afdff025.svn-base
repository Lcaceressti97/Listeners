package com.millicom.rm.entity.security;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * Entity to store the menu actions
 * 
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_ACTION_MENU", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME" }))

public class ActionMenu extends EntityBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Primary Key Entity
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ACTION_MENU_ID")
	@SequenceGenerator(name = "ACTION_MENU_ID", sequenceName = "SEQ_ACTION_MENU", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * Name action menu
	 */
	@Column(name = "NAME", length = 100, nullable = false)
	private String name;

	/**
	 * Code message in propeties of messages (lang)
	 */
	@Column(name = "CODE_MESSAGE", length = 250, nullable = false)
	private String codeMessage;

	/**
	 * Default constructor 
	 */
	public ActionMenu() {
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
	public String getCodeMessage() {
		return codeMessage;
	}

	/**
	 * @param codeMessage
	 */
	public void setCodeMessage(String codeMessage) {
		this.codeMessage = codeMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ActionMenu [id=" + id + ", name=" + name + "]";
	}
}
