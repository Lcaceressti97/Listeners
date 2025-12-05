package com.millicom.rm.entity.sync;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_SERVICE_SYNC", uniqueConstraints = @UniqueConstraint(columnNames = { "IMPL_SYNC" }))
public class ServiceSync extends EntityBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@Id
	private Long id; 
	
	/**
	 * 
	 */
	@Column(name = "IMPL_SYNC", length = 100, nullable = false)
	private String implSync;
	
	/**
	 * 
	 */
	@Column(name = "DESCRIPTION", length = 100, nullable = true)
	private String description;

	/* (non-Javadoc)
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
	public String getImplSync() {
		return implSync;
	}

	/**
	 * @param implSync
	 */
	public void setImplSync(String implSync) {
		this.implSync = implSync;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ServiceSync [id=" + id + "]";
	}	
}
