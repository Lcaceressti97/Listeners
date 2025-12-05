package com.millicom.rm.entity.dto;

import java.io.Serializable;

import com.millicom.rm.entity.business.Material;

/**
 * TaskTypeMaterialDTO.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 11-jul-2016 17:32:05 2016
 */
public class TaskTypeMaterialDTO implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine material. */
	private Material material;

	/** Attribute that determine quantity. */
	private Integer quantity;

	/** Attribute that determine rowIndex. */
	private Integer rowIndex;

	
	
	public TaskTypeMaterialDTO() {
		super();
	}

	/**
	 * Instantiates a new task type material dto.
	 *
	 * @param material the material
	 * @param quantity the quantity
	 * @param rowIndex the row index
	 */
	public TaskTypeMaterialDTO(Material material, Integer quantity, Integer rowIndex) {
		super();
		this.material = material;
		this.quantity = quantity;
		this.rowIndex = rowIndex;
	}

	/**
	 * Gets the material.
	 *
	 * @return the material
	 */
	public Material getMaterial() {
		return material;
	}

	/**
	 * Sets the material.
	 *
	 * @param material the new material
	 */
	public void setMaterial(Material material) {
		this.material = material;
	}


	/**
	 * Gets the quantity.
	 *
	 * @return the quantity
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * Sets the quantity.
	 *
	 * @param quantity the new quantity
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * Gets the row index.
	 *
	 * @return the row index
	 */
	public Integer getRowIndex() {
		return rowIndex;
	}

	/**
	 * Sets the row index.
	 *
	 * @param rowIndex the new row index
	 */
	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((rowIndex == null) ? 0 : rowIndex.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TaskTypeMaterialDTO other = (TaskTypeMaterialDTO) obj;
		if (rowIndex == null) {
			if (other.rowIndex != null)
				return false;
		} else if (!rowIndex.equals(other.rowIndex))
			return false;
		return true;
	}
}
