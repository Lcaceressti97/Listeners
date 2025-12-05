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
 * Class to record fields entities be audited
 * 
 * @author gquinones
 */
@Entity
@Table(name = "RM_DETAIL_CONFIG_AUDIT")
public class DetailConfigAudit extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DETAIL_CONFIG_AUDIT_ID")
	@SequenceGenerator(name = "DETAIL_CONFIG_AUDIT_ID", sequenceName = "SEQ_DETAIL_CONFIG_AUDIT", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "FIELD_NAME", nullable = false, length = 50)
	private String fieldName;

	/**
	 * 
	 */
	@Column(name = "ENABLE_AUDIT", columnDefinition = "NUMBER(1,0) DEFAULT 0", nullable = false)
	private Boolean enableAudit;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH, optional = false)
	@JoinColumn(name = "CONFIGURATION_AUDIT_ID", nullable = false)
	private ConfigurationAudit configurationAudit;

	/* (non-Javadoc)
	 * @see com.millicom.rm.entity.EntityBase#getId()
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
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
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

	/**
	 * @return
	 */
	public ConfigurationAudit getConfigurationAudit() {
		return configurationAudit;
	}

	/**
	 * @param configurationAudit
	 */
	public void setConfigurationAudit(ConfigurationAudit configurationAudit) {
		this.configurationAudit = configurationAudit;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "DetailConfigAudit [id=" + id + ", fieldName=" + fieldName + ", enableAudit=" + enableAudit + "]";
	}
}