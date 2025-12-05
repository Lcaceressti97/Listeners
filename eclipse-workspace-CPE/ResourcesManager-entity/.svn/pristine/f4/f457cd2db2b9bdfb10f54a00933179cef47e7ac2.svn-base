package com.millicom.rm.entity.business;

import java.io.Serializable;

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
import javax.persistence.Transient;

import com.millicom.rm.api.dto.TaskTypeMaterialSyncDTO;
import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * TaskTypeMaterial.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 08-jul-2016 10:06:08 2016
 */
@Entity
@Table(name = "RM_TASK_TYPE_MATERIAL")
public class TaskTypeMaterial extends EntityBase implements ISyncEntity,Serializable {

	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Id
	@SequenceGenerator(name = "TASK_TYPE_MATERIAL_ID", sequenceName = "SEQ_TASK_TYPE_MATERIAL", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_TYPE_MATERIAL_ID")
	private Long id;
	

	/** Attribute that determine externalRefId. */
	@Column(name = "EXTERNAL_REF_ID", nullable = true)
	private String externalRefId;
	
	/** Attribute that determine key. */
	@Column(name = "KEY", length = 128, nullable = false)
	private Long key;
	
	/** Attribute that determine taskType. */
	@ManyToOne(fetch = FetchType.EAGER, targetEntity=TaskType.class)
	@JoinColumn(name = "TASK_TYPE_ID",nullable=false)
	private TaskType taskType;
	
	/** Attribute that determine material. */
	@ManyToOne(fetch = FetchType.EAGER, targetEntity=Material.class)
	@JoinColumn(name = "MATERIAL_ID",nullable=false)
	private Material material;
	
	/** Attribute that determine quantity. */
	@Column(name = "QUANTITY", nullable = false)
	private Integer quantity;
	
	/** Attribute that determine taskTypeMaterilaSyncDTO. */
	@Transient
	private TaskTypeMaterialSyncDTO taskTypeMaterilaSyncDTO;
	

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

	/* (non-Javadoc)
	 * @see com.millicom.rm.entity.ISyncEntity#getKey()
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

	/**
	 * Gets the task type.
	 *
	 * @return the task type
	 */
	public TaskType getTaskType() {
		return taskType;
	}

	/**
	 * Sets the task type.
	 *
	 * @param taskType the new task type
	 */
	public void setTaskType(TaskType taskType) {
		this.taskType = taskType;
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
	 * Gets the task type materila sync dto.
	 *
	 * @return the task type materila sync dto
	 */
	public TaskTypeMaterialSyncDTO getTaskTypeMaterilaSyncDTO() {
		return taskTypeMaterilaSyncDTO;
	}

	/**
	 * Sets the task type materila sync dto.
	 *
	 * @param taskTypeMaterilaSyncDTO the new task type materila sync dto
	 */
	public void setTaskTypeMaterilaSyncDTO(TaskTypeMaterialSyncDTO taskTypeMaterilaSyncDTO) {
		this.taskTypeMaterilaSyncDTO = taskTypeMaterilaSyncDTO;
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
	 * @param externalRefId the new external ref id
	 */
	public void setExternalRefId(String externalRefId) {
		this.externalRefId = externalRefId;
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
		TaskTypeMaterial other = (TaskTypeMaterial) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "TaskTypeMaterial [id=" + id + ", externalRefId=" + externalRefId + ", key=" + key
				+ ", taskType=" + taskType + ", material=" + material + ", quantity=" + quantity
				+ ", taskTypeMaterilaSyncDTO=" + taskTypeMaterilaSyncDTO + "]";
	}
}
