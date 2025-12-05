package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.millicom.rm.api.entity.EntityBase;

@Entity
@Table(name = "RM_LABOR_TYPE_PROVIDER", uniqueConstraints = @UniqueConstraint(columnNames = {
		"LABOR_TYPE_ID", "PROVIDER_ID" }))
public class LaborTypeProvider extends EntityBase implements Serializable {

	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "LABOR_TYPE_PROVIDER_ID", sequenceName = "SEQ_LABOR_TYPE_PROVIDER",
		allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LABOR_TYPE_PROVIDER_ID")
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "LABOR_TYPE_ID",nullable=false)
	private LaborType laborType;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "PROVIDER_ID",nullable=false)
	private Provider provider;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LaborType getLaborType() {
		return laborType;
	}

	public void setLaborType(LaborType laborType) {
		this.laborType = laborType;
	}

	public Provider getProvider() {
		return provider;
	}

	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "LaborTypeProvider [id=" + id + ", laborType=" + laborType
				+ ", provider=" + provider + "]";
	}
	
}
