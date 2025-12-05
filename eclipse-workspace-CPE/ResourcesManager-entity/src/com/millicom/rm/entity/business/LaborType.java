package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.ISyncEntity;

/**
 * The persistent class for the RM_LABOR_TYPE database table.
 * 
 * @author stefanini
 */
@Entity
@Table(name = "RM_LABOR_TYPE")
public class LaborType extends EntityBase implements Serializable {

	/**
	 * Serialization version number
	 */
	private static final long serialVersionUID = -4670623347514718366L;

	/**
	 * Id
	 */
	@Id
	@SequenceGenerator(name = "RM_LABOR_TYPE_ID", sequenceName = "SQ_LABOR_TYPE", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_LABOR_TYPE_ID")
	private Long id;

	@Column(name = "CODE")
	private String code;

	@Column(name = "NAME")
	private String name;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "PRICE")
	private BigDecimal price;
	
	@Column(name = "REVISION")
	private Integer revision;
	
	@Transient
	private List<Provider> providers;

	@Transient
	private List<TaskTypeCategory> taskTypeCategories;
	
	@Transient
	private List<LaborTypeTaskTypeCat> laborTypeTaskTypeCategories;
	
	@Transient
	private List<LaborTypeTaskTypeCat> laborTypeTaskTypeCategoriesDelete;

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	
	public List<Provider> getProviders() {
		return providers;
	}
	
	public void setProviders(List<Provider> providers) {
		this.providers = providers;
	}
	
	public List<TaskTypeCategory> getTaskTypeCategories() {
		return taskTypeCategories;
	}
	
	public void setTaskTypeCategories(List<TaskTypeCategory> taskTypeCategories) {
		this.taskTypeCategories = taskTypeCategories;
	}

	public Integer getRevision() {
		return revision;
	}

	public void setRevision(Integer revision) {
		this.revision = revision;
	}
	
	public List<LaborTypeTaskTypeCat> getLaborTypeTaskTypeCategories() {
		return laborTypeTaskTypeCategories;
	}

	public void setLaborTypeTaskTypeCategories(List<LaborTypeTaskTypeCat> laborTypeTaskTypeCategories) {
		this.laborTypeTaskTypeCategories = laborTypeTaskTypeCategories;
	}
	
	public List<LaborTypeTaskTypeCat> getLaborTypeTaskTypeCategoriesDelete() {
		return laborTypeTaskTypeCategoriesDelete;
	}

	public void setLaborTypeTaskTypeCategoriesDelete(List<LaborTypeTaskTypeCat> laborTypeTaskTypeCategoriesDelete) {
		this.laborTypeTaskTypeCategoriesDelete = laborTypeTaskTypeCategoriesDelete;
	}
	
	@Override
	public String toString() {
		return "LaborType [id=" + id + ", code=" + code + ", name=" + name + ", description="
				+ description + ", price=" + price + ", revision=" + revision + "]";
	}

}
