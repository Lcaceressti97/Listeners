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

import com.millicom.rm.api.entity.EntityBase;

@Entity
@Table(name = "RM_RELATION_SUP_PRO")
public class SupervisorProvider extends EntityBase implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@SequenceGenerator(name = "RELATION_SUP_PRO_ID", sequenceName = "SEQ_RELATION_SUP_PRO", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RELATION_SUP_PRO_ID")
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SUPERVISOR_ID", nullable = false)
	private Provider supervisor;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "PROVIDER_ID", nullable = false)
	private Provider provider;
	
	public SupervisorProvider() {}
	
	public SupervisorProvider(Long id, Provider supervisor, Provider provider){
		this.id = id;
		this.provider = provider;
		this.supervisor = supervisor;
	}
	
	public SupervisorProvider(Provider supervisor, Provider provider){
		this.supervisor = supervisor;
		this.provider = provider;
	}

	@Override
	public Long getId() {
		return id;
	}
	
	/**
	 * Gets supervisor of provider
	 * 
	 * @return supervisor
	 */
	public Provider getSupervisor() {
		return supervisor;
	}
	
	/**
	 * Sets supervisor of provider
	 * 
	 * @param supervisor
	 */
	public void setSupervisor(Provider supervisor) {
		this.supervisor = supervisor;
	}
	
	/**
	 * Gets provider of supervisor
	 * 
	 * @return provider
	 */
	public Provider getProvider() {
		return provider;
	}
	
	/**
	 * Sets provider of supervisor
	 * 
	 * @param provider
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}
	
}
