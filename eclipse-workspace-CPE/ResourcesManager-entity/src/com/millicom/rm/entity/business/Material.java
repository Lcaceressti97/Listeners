/*
 * Classname: Material
 * @version 3.4.1 6/07/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.MaterialTypeCategory;

// TODO: Auto-generated Javadoc
/**
 * The Class Material.
 */
@Entity
@Table(name = "RM_MATERIAL")
@Cacheable(false)
public class Material extends EntityBase implements Serializable {
	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -4490819062174135757L;
	
	/**
	 * The id.
	 */
	@Id
	@SequenceGenerator(name = "RM_MATERIAL_ID", sequenceName = "SEQ_MATERIAL", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_MATERIAL_ID")
	private Long id;
	

	/**
	 * The code.
	 */
	@Column(name = "CODE")
	private String code;

	/**
	 * The name.
	 */
	@Column(name = "NAME")
	private String name;

	/**
	 * The description.
	 */
	@Column(name = "DESCRIPTION")
	private String description;
	
	/**
	 * The type.
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "TYPE")
	private EnumMaterialType type;
	
	/**
	 * The measure.
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "MEASURE")
	private EnumMeasure measure;
	
	/**
	 * The material type category.
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "MATERIAL_TYPE_CATEGORY")
	private MaterialTypeCategory materialTypeCategory;
	
	/**
	 * The key.
	 */
	@Column(name = "key")
	private Long key;
	
	/**
	 * The external ref ID.
	 */
	@Column(name="EXTERNAL_REF_ID")
	private String externalRefID;

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	public Long getId() {
		return id;
	}

	
	/**
	 * Sets the id.
	 *
	 * @param id
	 *            the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

	
	/**
	 * Gets the code.
	 *
	 * @return the code
	 */
	public String getCode() {
		return code;
	}


	
	/**
	 * Sets the code.
	 *
	 * @param code
	 *            the new code
	 */
	public void setCode(String code) {
		this.code = code;
	}


	
	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}


	
	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(String name) {
		this.name = name;
	}


	
	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}


	
	/**
	 * Sets the description.
	 *
	 * @param description
	 *            the new description
	 */
	public void setDescription(String description) {
		this.description = description;
	}


	
	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public EnumMaterialType getType() {
		return type;
	}


	
	/**
	 * Sets the type.
	 *
	 * @param type
	 *            the new type
	 */
	public void setType(EnumMaterialType type) {
		this.type = type;
	}
	

	
	/**
	 * Gets the measure.
	 *
	 * @return the measure
	 */
	public EnumMeasure getMeasure() {
		return measure;
	}


	
	/**
	 * Sets the measure.
	 *
	 * @param measure
	 *            the new measure
	 */
	public void setMeasure(EnumMeasure measure) {
		this.measure = measure;
	}
	
	/**
	 * Gets the materialTypeCategory.
	 *
	 * @return the materialTypeCategory
	 */
	public MaterialTypeCategory getMaterialTypeCategory() {
		return materialTypeCategory;
	}

	/**
	 * Sets the materialTypeCategory.
	 *
	 * @param materialTypeCategory
	 *            the new materialTypeCategory
	 */
	public void setMaterialTypeCategory(MaterialTypeCategory materialTypeCategory) {
		this.materialTypeCategory = materialTypeCategory;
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
	 * @param key
	 *            the new key
	 */
	public void setKey(Long key) {
		this.key = key;
	}
	
	/**
	 * Gets the external ref ID.
	 *
	 * @return the external ref ID
	 */
	public String getExternalRefID() {
		return externalRefID;
	}


	/**
	 * Sets the external ref ID.
	 *
	 * @param externalRefID
	 *            the new external ref ID
	 */
	public void setExternalRefID(String externalRefID) {
		this.externalRefID = externalRefID;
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
		Material other = (Material) obj;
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
