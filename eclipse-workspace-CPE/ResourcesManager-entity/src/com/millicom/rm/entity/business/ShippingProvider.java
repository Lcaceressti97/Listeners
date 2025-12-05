/*
 * Classname: ShippingProvider
 * @version 3.4.1 26/07/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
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
import com.millicom.rm.entity.annotation.Bundle;

/**
 * The Class ShippingProvider.
 */
@Entity
@Table(name = "RM_SHIPPING_PROVIDER")
public class ShippingProvider extends EntityBase {
	

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 7947476998288095456L;

	/**
	 * The id.
	 */
	@Id
	@SequenceGenerator(name = "RM_SHIPPING_PROVIDER_ID", sequenceName = "SEQ_SHIPPING_PROVIDER", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_SHIPPING_PROVIDER_ID")
	@Bundle(label = "bundle.shippingProvider.id")
	private Long id;

	/**
	 * The date shipping.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_SHIPPING")
	@Bundle(label = "bundle.shippingProvider.dateShipping")
	private Date dateShipping;

	/**
	 * The user name provider.
	 */
	@Column(name = "USER_NAME_PROVIDER")
	@Bundle(label = "bundle.shippingProvider.userNameProvider")
	private String userNameProvider;

	/**
	 * The provider contractor.
	 */
	@ManyToOne(targetEntity = Provider.class)
	@JoinColumn(name = "PROVIDER_CONTRACTOR_ID")
	@Bundle(label = "bundle.shippingProvider.providerContractor",field ="name")
	private Provider providerContractor;

	/**
	 * The warehouse supervisor.
	 */
	@ManyToOne(targetEntity = Provider.class)
	@JoinColumn(name = "WAREHOUSE_SUPERVISOR_ID")
	@Bundle(label = "bundle.shippingProvider.warehouseSupervisor",field ="name")
	private Provider warehouseSupervisor;
	
	/**
	 * The comment.
	 */
	@Column(name="SHIPPING_COMMENT")
	@Bundle(label = "bundle.shippingProvider.comment")
	private String comment;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}

	/**
	 * Gets the provider contractor.
	 *
	 * @return the provider contractor
	 */
	public Provider getProviderContractor() {
		return providerContractor;
	}

	/**
	 * Sets the provider contractor.
	 *
	 * @param providerContractor the new provider contractor
	 */
	public void setProviderContractor(Provider providerContractor) {
		this.providerContractor = providerContractor;
	}

	/**
	 * Gets the warehouse supervisor.
	 *
	 * @return the warehouse supervisor
	 */
	public Provider getWarehouseSupervisor() {
		return warehouseSupervisor;
	}

	/**
	 * Sets the warehouse supervisor.
	 *
	 * @param warehouseSupervisor the new warehouse supervisor
	 */
	public void setWarehouseSupervisor(Provider warehouseSupervisor) {
		this.warehouseSupervisor = warehouseSupervisor;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	
	/**
	 * Gets the date shipping.
	 *
	 * @return the date shipping
	 */
	public Date getDateShipping() {
		return dateShipping;
	}

	
	/**
	 * Sets the date shipping.
	 *
	 * @param dateShipping the new date shipping
	 */
	public void setDateShipping(Date dateShipping) {
		this.dateShipping = dateShipping;
	}

	/**
	 * Gets the user name provider.
	 *
	 * @return the user name provider
	 */
	public String getUserNameProvider() {
		return userNameProvider;
	}

	/**
	 * Sets the user name provider.
	 *
	 * @param userNameProvider the new user name provider
	 */
	public void setUserNameProvider(String userNameProvider) {
		this.userNameProvider = userNameProvider;
	}
	
	
	/**
	 * Gets the comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	
	/**
	 * Sets the comment.
	 *
	 * @param comment the new comment
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (obj == null || getClass() != obj.getClass())
			return false;
		ShippingProvider other = (ShippingProvider) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		}
		else
			if (!id.equals(other.id))
				return false;
		return true;
	}

}
