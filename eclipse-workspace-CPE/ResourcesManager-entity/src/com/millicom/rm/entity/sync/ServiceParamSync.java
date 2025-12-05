package com.millicom.rm.entity.sync;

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
 * @author gquinones
 *
 */
@Entity
@Table(name = "RM_SERVICE_PARAM_SYNC")
public class ServiceParamSync extends EntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SERVICE_PARAM_SYNC_ID")
	@SequenceGenerator(name = "SERVICE_PARAM_SYNC_ID", sequenceName = "SEQ_SERVICE_PARAM_SYNC", initialValue = 1, allocationSize = 1)
	private Long id;

	/**
	 * 
	 */
	@Column(name = "NAME", length = 50, nullable = false)
	private String name;

	/**
	 * 
	 */
	@Column(name = "VALUE", length = 150, nullable = false)
	private String value;
	
	/**
	 * 
	 */
	@Column(name = "DESCRIPTION", length = 50)
	private String description;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH, optional = false)
	@JoinColumn(name = "SERVICE_SYNC_ID", nullable = false)
	private ServiceSync serviceSync;

	/**
	 * 
	 */
	public ServiceParamSync() {
	}

	/* (non-Javadoc)
	 * @see com.stefanini.core.api.entity.EntityBase#getId()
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
	public String getValue() {
		return value;
	}

	/**
	 * @param value
	 */
	public void setValue(String value) {
		this.value = value;
	}

	/**
	 * @return
	 */
	public ServiceSync getServiceSync() {
		return serviceSync;
	}

	/**
	 * @param serviceSync
	 */
	public void setServiceSync(ServiceSync serviceSync) {
		this.serviceSync = serviceSync;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ServiceParamSync [id=" + id + ", name=" + name + ", value=" + value + "]";
	}
}