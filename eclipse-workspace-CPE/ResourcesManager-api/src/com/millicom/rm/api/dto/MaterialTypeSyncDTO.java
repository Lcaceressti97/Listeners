package com.millicom.rm.api.dto;

import java.io.Serializable;

import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumStatus;

/**
 * The Class MaterialTypeSyncDTO.
 */
public class MaterialTypeSyncDTO implements Serializable{

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The id.
	 */
	private Long id;
	
	/**
	 * The key.
	 */
	private Long key;
	
	/**
	 * The code.
	 */
	private String code;
	
	/**
	 * The name.
	 */
	private String name;
	
	/**
	 * The description.
	 */
	private String description;
	
	/**
	 * The type.
	 */
	private EnumMaterialType type;
	
	/**
	 * The measure.
	 */
	private EnumMeasure measure;
	
	/**
	 * The status.
	 */
	private EnumStatus status;
	
	/**
	 * The version.
	 */
	private Long version;
	
	/**
	 * The material type category.
	 */
	private String materialTypeCategory;
	
	/**
	 * The show meter start finish.
	 */
	private boolean showMeterStartFinish;
	
	/**
	 * The external ref id.
	 */
	private String externalRefId;
		
	/**
	 * Instantiates a new material type sync DTO.
	 */
	public MaterialTypeSyncDTO() {
		super();
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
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
	 * Gets the status.
	 *
	 * @return the status
	 */
	public EnumStatus getStatus() {
		return status;
	}

	/**
	 * Sets the status.
	 *
	 * @param status
	 *            the new status
	 */
	public void setStatus(EnumStatus status) {
		this.status = status;
	}

	/**
	 * Gets the version.
	 *
	 * @return the version
	 */
	public Long getVersion() {
		return version;
	}

	/**
	 * Sets the version.
	 *
	 * @param version
	 *            the new version
	 */
	public void setVersion(Long version) {
		this.version = version;
	}

	/**
	 * Gets the material_type_category.
	 *
	 * @return the material_type_category
	 */
	public String getMaterialTypeCategory() {
		return materialTypeCategory;
	}

	/**
	 * Sets the material_type_category.
	 *
	 * @param materialTypeCategory
	 *            the new material_type_category
	 */
	public void setMaterialTypeCategory(String materialTypeCategory) {
		this.materialTypeCategory = materialTypeCategory;
	}
	
	/**
	 * Gets the showMeterStartFinish.
	 *
	 * @return the showMeterStartFinish
	 */
	public boolean getShowMeterStartFinish() {
		return showMeterStartFinish;
	}
	
	/**
	 * Sets the showMeterStartFinish.
	 *
	 * @param showMeterStartFinish
	 *            the new showMeterStartFinish
	 */
	public void setShowMeterStartFinish(boolean showMeterStartFinish) {
		this.showMeterStartFinish = showMeterStartFinish;
	}

	/**
	 * Gets the external ref id.
	 *
	 * @return the external ref id
	 */
	public String getExternalRefId() {
		return externalRefId;
	}

	/**
	 * Sets the external ref id.
	 *
	 * @param externalRefId
	 *            the new external ref id
	 */
	public void setExternalRefId(String externalRefId) {
		this.externalRefId = externalRefId;
	}

	
	
	
}
