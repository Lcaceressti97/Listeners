/*
 * Classname: ShippingContractWarehouseMaterial
 * @version 3.4.1 2/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.annotation.FieldToExport;


/**
 * The Class ShippingContractWarehouseMaterial.
 */
@Entity
@Table(name = "RM_SHIPPING_CONT_WAR_MAT")
public class ShippingContractWarehouseMaterial extends EntityBase {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -5367437949044955L;

	/**
	 * The id.
	 */
	@Id
	@Column(name = "ID")
	@SequenceGenerator(name = "RM_SHI_CONT_WAR_MAT_ID", sequenceName = "SEQ_SHI_CONT_WAR_MAT", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_SHI_CONT_WAR_MAT_ID")
	private Long id;

	/**
	 * The shipping provider.
	 */
	@ManyToOne(targetEntity = ShippingProvider.class)
	@JoinColumn(name = "SHIPPING_PROVIDER_ID")
	private ShippingProvider shippingProvider;

	
	/** Attribute that determine warehouseMaterial. */
	@ManyToOne(targetEntity = WarehouseMaterial.class)
	@JoinColumn(name = "WAREHOUSE_MATERIAL_ID")
	@FieldToExport(label="", fields="warehouseMaterial.code-warehouseMaterial.type-warehouseMaterial.name-warehouseMaterial.description-warehouseMaterial.serial-warehouseMaterial.materialStatus",columnOrder="1,2,3,4,6,7",complexRelation=true)
	private WarehouseMaterial warehouseMaterial;

	/**
	 * The quantity.
	 */
	@Column(name = "QUANTITY")
    @FieldToExport(label="label_material_quantity",columnOrder="5")
	private Long quantity;
	
	/**
	 * The reject comment.
	 */
	@Column(name = "REJECT_COMMENT")
	private String rejectComment;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}
	
	/**
	 * Gets the shipping provider.
	 *
	 * @return the shipping provider
	 */
	public ShippingProvider getShippingProvider() {
		return shippingProvider;
	}
	
	/**
	 * Sets the shipping provider.
	 *
	 * @param shippingProvider the new shipping provider
	 */
	public void setShippingProvider(ShippingProvider shippingProvider) {
		this.shippingProvider = shippingProvider;
	}

	
	/**
	 * Gets the material cellar.
	 *
	 * @return the material cellar
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return warehouseMaterial;
	}

	
	/**
	 * Sets the material cellar.
	 *
	 * @param warehouseMaterial the new material cellar
	 */
	public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
		this.warehouseMaterial = warehouseMaterial;
	}

	/**
	 * Gets the quantity.
	 *
	 * @return the quantity
	 */
	public Long getQuantity() {
		return quantity;
	}

	/**
	 * Sets the quantity.
	 *
	 * @param quantity the new quantity
	 */
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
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
	 * Gets the reject comment.
	 *
	 * @return the reject comment
	 */
	public String getRejectComment() {
		return rejectComment;
	}

	
	/**
	 * Sets the reject comment.
	 *
	 * @param rejectComment the new reject comment
	 */
	public void setRejectComment(String rejectComment) {
		this.rejectComment = rejectComment;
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
		ShippingContractWarehouseMaterial other = (ShippingContractWarehouseMaterial) obj;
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
