/**
 * 
 */
package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Cacheable;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.entity.security.User;

/**
 * @author jdsoto@stefanini.com
 *
 */

@Entity
@Table(name="RM_ENGINEER_HISTORY")
@Cacheable(false)
public class EngineerHistory extends EntityBase implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name = "RM_ENGINEER_HISTORY_SEQ_GEN", sequenceName = "RM_ENGINEER_HISTORY_SEQ", allocationSize = 1)
	@GeneratedValue(generator = "RM_ENGINEER_HISTORY_SEQ_GEN", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name="ENGINEER_ID")
	private Engineer engineerId;
	
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name="ENGINEER_H_C_ID")
	private EngineerHistoryCategory engineerHCId;
	
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
	@JoinColumn(name="REGISTRY_CREATOR")
	private User registryCreator;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="REGISTRY_DATE")
	private Date registryDate;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="ASSIGMENT_DATE")
	private Date assigmentDate;
	
	@Column(name="DESCRIPTION")
	private String description;
	
	public EngineerHistory() {
		super.status = EnumStatus.ACTIVE;
	}
	
	
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * @return the engineerId
	 */
	public Engineer getEngineerId() {
		return engineerId;
	}

	/**
	 * @param engineerId the engineerId to set
	 */
	public void setEngineerId(Engineer engineerId) {
		this.engineerId = engineerId;
	}

	/**
	 * @return the engineerHCId
	 */
	public EngineerHistoryCategory getEngineerHCId() {
		return engineerHCId;
	}

	/**
	 * @param engineerHCId the engineerHCId to set
	 */
	public void setEngineerHCId(EngineerHistoryCategory engineerHCId) {
		this.engineerHCId = engineerHCId;
	}

	

	/**
	 * @return the assigmentDate
	 */
	public Date getAssigmentDate() {
		return assigmentDate;
	}

	/**
	 * @param assigmentDate the assigmentDate to set
	 */
	public void setAssigmentDate(Date assigmentDate) {
		this.assigmentDate = assigmentDate;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the registryCreator
	 */
	public User getRegistryCreator() {
		return registryCreator;
	}

	/**
	 * @param registryCreator the registryCreator to set
	 */
	public void setRegistryCreator(User registryCreator) {
		this.registryCreator = registryCreator;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}


	/**
	 * @return the registryDate
	 */
	public Date getRegistryDate() {
		return registryDate;
	}


	/**
	 * @param registryDate the registryDate to set
	 */
	public void setRegistryDate(Date registryDate) {
		this.registryDate = registryDate;
	}
	
	

}
