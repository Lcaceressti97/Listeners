package com.millicom.rm.api.entity;

import java.io.Serializable;
import java.util.Observable;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.MappedSuperclass;
import javax.persistence.PostPersist;
import javax.persistence.PostRemove;
import javax.persistence.PostUpdate;
import javax.persistence.Transient;
import javax.persistence.Version;

import com.millicom.rm.api.audit.CallbackHandlerAudit;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 * 
 */
@MappedSuperclass
public abstract class EntityBase extends Observable implements Cloneable, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(EntityBase.class);

	/**
	 * General status entities
	 */
	@Column(name = "STATUS", length = 10, nullable = false)
	@Enumerated(EnumType.STRING)
	protected EnumStatus status;

	/**
	 * Version
	 */
	@Column(name = "VERSION", columnDefinition = "NUMERIC(19,0) DEFAULT 1 NOT NULL")
	@Version
	protected Long version;

	/**
	 * Row
	 */
	@Transient
	private Short row;

	/**
	 * Selected
	 */
	@Transient
	private Boolean selected = Boolean.FALSE;

	/**
	 * hasErrors
	 */
	@Transient
	private Boolean hasErrors = Boolean.FALSE;

	/**
	 * Is last record in the table
	 */
	@Transient
	private Boolean isLastTable = Boolean.FALSE;

	/**
	 * PK Entity
	 * 
	 * @return
	 */
	public abstract Long getId();

	/**
	 * Status Entity
	 * 
	 * @return
	 */
	public EnumStatus getStatus() {
		return status;
	}

	/**
	 * @param status
	 */
	public void setStatus(EnumStatus status) {
		this.status = status;
	}

	/**
	 * @return
	 */
	public Long getVersion() {
		return version;
	}

	/**
	 * @param version
	 */
	public void setVersion(Long version) {
		this.version = version;
	}

	/**
	 * @return
	 */
	public Short getRow() {
		return row;
	}

	/**
	 * @param row
	 */
	public void setRow(Short row) {
		this.row = row;
	}

	/**
	 * @return
	 */
	public Boolean getSelected() {
		return selected;
	}

	/**
	 * @param selected
	 */
	public void setSelected(Boolean selected) {
		this.selected = selected;
	}

	/**
	 * @return
	 */
	public Boolean getHasErrors() {
		return hasErrors;
	}

	/**
	 * @param hasErrors
	 */
	public void setHasErrors(Boolean hasErrors) {
		this.hasErrors = hasErrors;
	}

	/**
	 * @return
	 */
	public Boolean getIsLastTable() {
		return isLastTable;
	}

	/**
	 * @param isLastTable
	 */
	public void setIsLastTable(Boolean isLastTable) {
		this.isLastTable = isLastTable;
	}

	/**
	 * Makes audit when a register was stored
	 * 
	 */
	@PostPersist
	public void callbackSave() {
		CallbackHandlerAudit.createAuditSave(this);
	}

	/**
	 * Makes audit when a register was updated
	 * 
	 */
	@PostUpdate
	public void callbackEdit() {
		CallbackHandlerAudit.createAuditEdit(this);
	}

	/**
	 * Makes audit when a register was deleted
	 * 
	 */
	@PostRemove
	public void callbackDelete() {
		CallbackHandlerAudit.createAuditDelete(this);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	@Override
	public Object clone() {
		try {
			return super.clone();
		} catch (Exception ex) {
			logger.error("Error cloning entity "+this.getClass().getName(), ex);
		}
		
		return this;
	}
	
	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		EntityBase other = (EntityBase) obj;
		
		if (getId() == null) {
			if (other.getId() != null) {
				return false;
			}
		} else if (!getId().equals(other.getId())) {
			return false;
		}
		return true;
	}
}