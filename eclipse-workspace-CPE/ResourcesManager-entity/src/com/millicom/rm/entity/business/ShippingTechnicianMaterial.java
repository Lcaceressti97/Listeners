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
 * ShippingTechnicianMaterial.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 08-ago-2016 14:47:49 2016
 */
@Entity
@Table(name = "RM_SHIP_TECHNICIAN_MATERIAL")
public class ShippingTechnicianMaterial extends EntityBase {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8347813305455573198L;

	/**
	 * The id.
	 */
	@Id
	@SequenceGenerator(name = "SHIPPING_TECHNICIAN_MATERIAL_ID", sequenceName = "SEQ_SHIP_TECHNICIAN_MATERIAL", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SHIPPING_TECHNICIAN_MATERIAL_ID")
	private Long id;
	
	/** Attribute that determine warehouseMaterial. */
	@ManyToOne(targetEntity = WarehouseMaterial.class)
	@JoinColumn(name = "WAREHOUSE_MATERIAL_ID")
	@FieldToExport(label="", fields="warehouseMaterial.code-warehouseMaterial.type-warehouseMaterial.name-warehouseMaterial.description-warehouseMaterial.serial-warehouseMaterial.materialStatus",columnOrder="1,2,3,4,6,7",complexRelation=true)
	private WarehouseMaterial warehouseMaterial;

	/** Attribute that determine technician. */
	@ManyToOne(targetEntity = ShippingTechnician.class)
	@JoinColumn(name = "SHIPPING_TECHNICIAN_ID")
	private ShippingTechnician shippingTechnician;
	
	@Column(name = "SHIPPING_QUANTITY")
	@FieldToExport(label="label_material_quantity",columnOrder="5")
	private Long shippingQuantity;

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
	 * Gets the warehouse material.
	 *
	 * @return the warehouse material
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return warehouseMaterial;
	}

	/**
	 * Sets the warehouse material.
	 *
	 * @param warehouseMaterial the new warehouse material
	 */
	public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
		this.warehouseMaterial = warehouseMaterial;
	}

	/**
	 * Gets the shipping technician.
	 *
	 * @return the shipping technician
	 */
	public ShippingTechnician getShippingTechnician() {
		return shippingTechnician;
	}

	/**
	 * Sets the shipping technician.
	 *
	 * @param shippingTechnician the new shipping technician
	 */
	public void setShippingTechnician(ShippingTechnician shippingTechnician) {
		this.shippingTechnician = shippingTechnician;
	}	

	/**
	 * Gets the shipping quantity.
	 *
	 * @return the shipping quantity
	 */
	public Long getShippingQuantity() {
		return shippingQuantity;
	}

	/**
	 * Sets the shipping quantity.
	 *
	 * @param shippingQuantity the new shipping quantity
	 */
	public void setShippingQuantity(Long shippingQuantity) {
		this.shippingQuantity = shippingQuantity;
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
		ShippingTechnicianMaterial other = (ShippingTechnicianMaterial) obj;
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
		return "ShippingTechnicianMaterial [id=" + id + ", warehouseMaterial=" + warehouseMaterial
				+ ", shippingTechnician=" + shippingTechnician + ", shippingQuantity=" + shippingQuantity
				+ "]";
	}	
}
