package com.millicom.rm.entity.audit;

import java.io.Serializable;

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

import com.millicom.rm.api.entity.EntityBase;

/**
 * Class to register the entities to be audited
 * 
 * @author gquinones
 */
@Entity
@Table(name="RM_CONFIGURATION_AUDIT")
public class ConfigurationAudit extends EntityBase implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CONFIGURATION_AUDIT_ID")
	@SequenceGenerator(name="CONFIGURATION_AUDIT_ID", sequenceName="SEQ_CONFIGURATION_AUDIT", initialValue=1, allocationSize=1)
	private Long id;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER,cascade=CascadeType.REFRESH)
	@JoinColumn(name = "ENTITY")
	private ClassConfigAudit entity;
	
	/**
	 * 
	 */
	@Column(name = "ENABLE_AUDIT", columnDefinition="NUMBER(1,0) DEFAULT 0", nullable=false)
	private Boolean enableAudit;

	/* (non-Javadoc)
	 * @see com.millicom.rm.commons.entity.EntityBase#getId()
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
	public ClassConfigAudit getEntity() {
		return entity;
	}

	/**
	 * @param entity
	 */
	public void setEntity(ClassConfigAudit entity) {
		this.entity = entity;
	}

	/**
	 * @return
	 */
	public Boolean getEnableAudit() {
		return enableAudit;
	}

	/**
	 * @param enableAudit
	 */
	public void setEnableAudit(Boolean enableAudit) {
		this.enableAudit = enableAudit;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ConfigurationAudit [id=" + id + "]";
	}
}