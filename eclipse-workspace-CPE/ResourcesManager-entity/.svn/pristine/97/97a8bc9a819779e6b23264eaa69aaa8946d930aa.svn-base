package com.millicom.rm.entity.audit;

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
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_CLASS_CONFIG_AUDIT", uniqueConstraints = @UniqueConstraint(columnNames = { "CLASS_ENTITY" }))
public class ClassConfigAudit extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CLASS_CONFIG_AUDIT_ID")
	@SequenceGenerator(name = "CLASS_CONFIG_AUDIT_ID", sequenceName = "SEQ_CLASS_CONFIG_AUDIT", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 100)
	private String name;

	/**
	 * 
	 */
	@Column(name = "CLASS_ENTITY", length = 500)
	private String classEntity;
	
	/**
	 * 
	 */
	@Column(name = "KEY_MESSAGE", length = 500)
	private String keyMessage;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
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
	public String getClassEntity() {
		return classEntity;
	}

	/**
	 * @param classEntity
	 */
	public void setClassEntity(String classEntity) {
		this.classEntity = classEntity;
	}

	/**
	 * @return the keyMessage
	 */
	public String getKeyMessage() {
		return keyMessage;
	}

	/**
	 * @param keyMessage the keyMessage to set
	 */
	public void setKeyMessage(String keyMessage) {
		this.keyMessage = keyMessage;
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ClassConfigurationAudit [id=" + id + ", name=" + name
				+ ", classEntity=" + classEntity + "]";
	}
}
