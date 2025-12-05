/**
 * 
 */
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

/**
 * The persistent class for the RM_ENGINEER_DISTRICT database table.
 * 
 * @author stefanini
 *
 */
@Entity
@Table(name = "RM_ENGINEER_DISTRICT", uniqueConstraints = @UniqueConstraint(columnNames = {
		"ENGINEER_ID", "DISTRICT_ID" }))
public class EngineerDistrict extends EntityBase implements Serializable {
	
	/**
	 * Serial version number
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "ENGINEER_DISTRICT_ID", sequenceName = "SEQ_ENGINEER_DISTRICT", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ENGINEER_DISTRICT_ID")
	private Long id;

	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ENGINEER_ID",nullable=false)
	private Engineer engineer;
	
	/**
	 * 
	 */
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "DISTRICT_ID",nullable=false)
	private District district;

	/**
	 * Default constructor 
	 */
	public EngineerDistrict() {
		super();
	}

	/**
	 * @return the id
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the engineer
	 */
	public Engineer getEngineer() {
		return engineer;
	}

	/**
	 * @param engineer the engineer to set
	 */
	public void setEngineer(Engineer engineer) {
		this.engineer = engineer;
	}

	/**
	 * @return the district
	 */
	public District getDistrict() {
		return district;
	}

	/**
	 * @param district the district to set
	 */
	public void setDistrict(District district) {
		this.district = district;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EngineerDistrict [id=" + id + ", engineer=" + engineer
				+ ", district=" + district + "]";
	}
}
