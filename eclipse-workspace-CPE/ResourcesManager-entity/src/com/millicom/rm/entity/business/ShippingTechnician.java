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
 * ShippingTechnician.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 07-ago-2016 20:39:56 2016
 */
@Entity
@Table(name = "RM_SHIPPING_TECHNICIAN")
public class ShippingTechnician extends EntityBase {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = -2178936598773374332L;

	/**
	 * The id.
	 */
	@Id
	@SequenceGenerator(name = "TASK_SHIPPING_TECHNICIAN_ID", sequenceName = "SEQ_SHIPPING_TECHNICIAN", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_SHIPPING_TECHNICIAN_ID")
	@Bundle(label = "bundle.shippingTechnician.id")
	private Long id;

	/**
	 * The date shipping.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DATE_SHIPPING")
	@Bundle(label = "bundle.shippingTechnician.dateShipping")
	private Date dateShipping;

	/**
	 * The user name provider.
	 */
	@Column(name = "USER_NAME_PROVIDER")
	@Bundle(label = "bundle.shippingTechnician.userNameProvider")
	private String userNameProvider;

	/**
	 * The warehouse supervisor.
	 */
	@ManyToOne(targetEntity = Provider.class)
	@JoinColumn(name = "PROVIDER_ID")
	@Bundle(label = "bundle.shippingTechnician.warehouseSupervisor",field="name")
	private Provider warehouseSupervisor;

	/** Attribute that determine technician. */
	@ManyToOne(targetEntity = Engineer.class)
	@JoinColumn(name = "WAREHOUSE_TECHNICIAN_ID")
	@Bundle(label = "bundle.shippingTechnician.technician",field="name")
	private Engineer technician;
	
	/** Attribute that determine key. */
	@Column(name = "KEY")
	@Bundle(label = "bundle.shippingTechnician.key")
	private Long key;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	public Long getId() {
		return id;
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
	 * Gets the technician.
	 *
	 * @return the technician
	 */
	public Engineer getTechnician() {
		return technician;
	}

	/**
	 * Sets the technician.
	 *
	 * @param technician
	 *            the new technician
	 */
	public void setTechnician(Engineer technician) {
		this.technician = technician;
	}

	/**
	 * Gets the key.
	 *
	 * @return the key
	 */
	public Long getKey() {
		return key;
	}

	/**
	 * Sets the key.
	 *
	 * @param key the new key
	 */
	public void setKey(Long key) {
		this.key = key;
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
		ShippingTechnician other = (ShippingTechnician) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ShippingTechnician [id=" + id + ", dateShipping=" + dateShipping + ", userNameProvider="
				+ userNameProvider + ", warehouseSupervisor=" + warehouseSupervisor + ", technician="
				+ technician + ", key=" + key + "]";
	}
}
