/*
 * Classname: ViewLaborTask.java
 * @version Mar 21, 2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business.view;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.entity.annotation.Bundle;

/**
 * The Class ViewLaborTask.
 */
@Entity
@Table(name = "RM_VW_LABOR_TASK")
@NamedQuery(name = "ViewLaborTask.allSortLaborCode", query = "SELECT v FROM ViewLaborTask v ORDER BY v.laborCode")
public class ViewLaborTask extends EntityBase {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -7169116518532675682L;

	/**
	 * The id.
	 */
	@Id
	@Column(name = "labor_id")
	private Long id;
	
	/**
	 * The ot number.
	 */
	@Bundle(label = "bundle.labor.task.callId", columnOrder = "1")
	@Column(name = "ot_number", nullable = true, insertable = false, updatable = false)
	private String otNumber;
	
	/**
	 * The open date.
	 */
	@Bundle(label = "bundle.labor.openDate", columnOrder = "2")
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ot_open_date", nullable = true, insertable = false, updatable = false)
	private Date openDate;
	
	/**
	 * The ot customer code.
	 */
	@Bundle(label = "bundle.labor.customerCode", columnOrder = "3")
	@Column(name = "ot_customer_code", nullable = true, insertable = false, updatable = false)
	private String otCustomerCode;
	
	/**
	 * The ot customer name.
	 */
	@Bundle(label = "bundle.labor.customerName", columnOrder = "4")
	@Column(name = "ot_customer_name", nullable = true, insertable = false, updatable = false)
	private String otCustomerName;
	
	/**
	 * The ot customer address.
	 */
	@Bundle(label = "bundle.labor.customerAddress", columnOrder = "5")
	@Column(name = "ot_customer_address", nullable = true, insertable = false, updatable = false)
	private String otCustomerAddress;
	
	/**
	 * The ot node id.
	 */
	@Column(name = "ot_node_id", nullable = true, insertable = false, updatable = false)
	private String otNodeId;
	
	/**
	 * The ot node name.
	 */
	@Bundle(label = "bundle.labor.node", columnOrder = "6")
	@Column(name = "ot_node_name", nullable = true, insertable = false, updatable = false)
	private String otNodeName;
	
	/**
	 * The task type category id.
	 */
	@Column(name = "ot_type_category_id", nullable = true, insertable = false, updatable = false)
	private String taskTypeCategoryId;
	
	/**
	 * The task type category.
	 */
	@Bundle(label = "bundle.labor.taskTypeCategory", columnOrder = "7")
	@Column(name = "ot_type_category", nullable = true, insertable = false, updatable = false)
	private String taskTypeCategory;
	
	/**
	 * The task type id.
	 */
	@Column(name = "ot_type_id", nullable = true, insertable = false, updatable = false)
	private String taskTypeId;
	
	/**
	 * The task type.
	 */
	@Bundle(label = "bundle.labor.taskType", columnOrder = "8")
	@Column(name = "ot_type", nullable = true, insertable = false, updatable = false)
	private String taskType;
	
	/**
	 * The crm description.
	 */
	@Bundle(label = "bundle.labor.crmDescription", columnOrder = "9")
	@Column(name = "ot_crm_description", nullable = true, insertable = false, updatable = false)
	private String crmDescription;
	
	/**
	 * The provider id.
	 */
	@Column(name = "ot_provider_id", nullable = true, insertable = false, updatable = false)
	private Long providerId;
	
	/**
	 * The provider name.
	 */
	@Bundle(label = "bundle.labor.providerName", columnOrder = "10")
	@Column(name = "ot_provider_name", nullable = true, insertable = false, updatable = false)
	private String providerName;
	
	/**
	 * The clic engineer id.
	 */
	@Bundle(label = "bundle.labor.clickEngineerId", columnOrder = "11")
	@Column(name = "ot_clic_engineer_id", nullable = true, insertable = false, updatable = false)
	private String clicEngineerId;
	
	/**
	 * The engineer id.
	 */
	@Column(name = "labor_engineer_id", nullable = true, insertable = false, updatable = false)
	private String engineerId;
	
	/**
	 * The engineer name.
	 */
	@Bundle(label = "bundle.labor.engineerName", columnOrder = "12")
	@Column(name = "ot_engineer_name", nullable = true, insertable = false, updatable = false)
	private String engineerName;
	
	/**
	 * The task status.
	 */
	@Bundle(label = "bundle.labor.taskStatus", columnOrder = "13")
	@Column(name = "ot_task_status", nullable = true, insertable = false, updatable = false)
	private String taskStatus;
	
	/**
	 * The comment.
	 */
	@Bundle(label = "bundle.labor.clicComent", columnOrder = "14")
	@Column(name = "ot_clic_comment", nullable = true, insertable = false, updatable = false)
	private String comment;
	
	/**
	 * The task description.
	 */
	@Bundle(label = "bundle.labor.taskDescription", columnOrder = "15")
	@Column(name = "ot_description", nullable = true, insertable = false, updatable = false)
	private String taskDescription;
	
	/**
	 * The finish date.
	 */
	@Bundle(label = "bundle.labor.finishDate", columnOrder = "16")
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ot_finish_date", nullable = true, insertable = false, updatable = false)
	private Date finishDate;
	
	/**
	 * The ot closing reason.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.closingReason", columnOrder = "17")
	@Column(name = "ot_closing_reason", nullable = true, insertable = false, updatable = false)
	private String otClosingReason;
	
	/**
	 * The ot incomplete closing reason.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.incompleteReason", columnOrder = "18")
	@Column(name = "ot_incomplete_reason", nullable = true, insertable = false, updatable = false)
	private String otIncompleteClosingReason;
	
	/**
	 * The labor code.
	 */
	@Bundle(label = "bundle.labor.laborTypeCode", columnOrder = "19")
	@Column(name = "labor_code", nullable = true, insertable = false, updatable = false)
	private String laborCode;
	
	/**
	 * The labor description.
	 */
	@Bundle(label = "bundle.labor.description", columnOrder = "20")
	@Column(name = "labor_description", nullable = true, insertable = false, updatable = false)
	private String laborDescription;
	
	/**
	 * The unitary price.
	 */
	@Bundle(label = "bundle.labor.unitaryPrice", columnOrder = "21")
	@Column(name = "labor_unitary_price", nullable = true, insertable = false, updatable = false)
	private BigDecimal unitaryPrice;
	
	/**
	 * The quantity.
	 */
	@Bundle(label = "bundle.labor.quantity", columnOrder = "22")
	@Column(name = "labor_quantity", nullable = true, insertable = false, updatable = false)
	private Long quantity;
	
	/**
	 * The total price.
	 */
	@Bundle(label = "bundle.labor.totalPrice", columnOrder = "23")
	@Column(name = "labor_total_price", nullable = true, insertable = false, updatable = false)
	private BigDecimal totalPrice;
	
	/**
	 * The ot region id.
	 */
	@Column(name = "ot_region_id", nullable = true, insertable = false, updatable = false)
	private Long otRegionId;
	
	/**
	 * The ot district id.
	 */
	@Column(name = "ot_district_id", nullable = true, insertable = false, updatable = false)
	private Long otDistrictId;
	
	/**
	 * The ot district name.
	 */
	@Bundle(label = "bundle.labor.district", columnOrder = "24")
	@Column(name = "ot_district_name", nullable = true, insertable = false, updatable = false)
	private String otDistrictName;
	
	/**
	 * The creation labor date.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "labor_creation_date", nullable = true, insertable = false, updatable = false)
	private Date creationLaborDate;
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	@Override
	public Long getId() {
		return id;
	}


	/**
	 * Gets the ot number.
	 *
	 * @return the ot number
	 */
	public String getOtNumber() {
		return otNumber;
	}


	/**
	 * Gets the open date.
	 *
	 * @return the open date
	 */
	public Date getOpenDate() {
		return openDate;
	}


	/**
	 * Gets the ot customer code.
	 *
	 * @return the ot customer code
	 */
	public String getOtCustomerCode() {
		return otCustomerCode;
	}


	/**
	 * Gets the ot customer name.
	 *
	 * @return the ot customer name
	 */
	public String getOtCustomerName() {
		return otCustomerName;
	}


	/**
	 * Gets the ot customer address.
	 *
	 * @return the ot customer address
	 */
	public String getOtCustomerAddress() {
		return otCustomerAddress;
	}


	/**
	 * Gets the ot node id.
	 *
	 * @return the ot node id
	 */
	public String getOtNodeId() {
		return otNodeId;
	}


	/**
	 * Gets the ot node name.
	 *
	 * @return the ot node name
	 */
	public String getOtNodeName() {
		return otNodeName;
	}


	/**
	 * Gets the task type category id.
	 *
	 * @return the task type category id
	 */
	public String getTaskTypeCategoryId() {
		return taskTypeCategoryId;
	}


	/**
	 * Gets the task type category.
	 *
	 * @return the task type category
	 */
	public String getTaskTypeCategory() {
		return taskTypeCategory;
	}


	/**
	 * Gets the task type id.
	 *
	 * @return the task type id
	 */
	public String getTaskTypeId() {
		return taskTypeId;
	}


	/**
	 * Gets the task type.
	 *
	 * @return the task type
	 */
	public String getTaskType() {
		return taskType;
	}


	/**
	 * Gets the crm description.
	 *
	 * @return the crm description
	 */
	public String getCrmDescription() {
		return crmDescription;
	}


	/**
	 * Gets the provider id.
	 *
	 * @return the provider id
	 */
	public Long getProviderId() {
		return providerId;
	}


	/**
	 * Gets the provider name.
	 *
	 * @return the provider name
	 */
	public String getProviderName() {
		return providerName;
	}


	/**
	 * Gets the clic engineer id.
	 *
	 * @return the clic engineer id
	 */
	public String getClicEngineerId() {
		return clicEngineerId;
	}


	/**
	 * Gets the engineer id.
	 *
	 * @return the engineer id
	 */
	public String getEngineerId() {
		return engineerId;
	}


	/**
	 * Gets the engineer name.
	 *
	 * @return the engineer name
	 */
	public String getEngineerName() {
		return engineerName;
	}


	/**
	 * Gets the task status.
	 *
	 * @return the task status
	 */
	public String getTaskStatus() {
		return taskStatus;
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
	 * Gets the task description.
	 *
	 * @return the task description
	 */
	public String getTaskDescription() {
		return taskDescription;
	}


	/**
	 * Gets the finish date.
	 *
	 * @return the finish date
	 */
	public Date getFinishDate() {
		return finishDate;
	}


	/**
	 * Gets the ot closing reason.
	 *
	 * @return the ot closing reason
	 */
	public String getOtClosingReason() {
		return otClosingReason;
	}


	/**
	 * Gets the ot incomplete closing reason.
	 *
	 * @return the ot incomplete closing reason
	 */
	public String getOtIncompleteClosingReason() {
		return otIncompleteClosingReason;
	}


	/**
	 * Gets the labor code.
	 *
	 * @return the labor code
	 */
	public String getLaborCode() {
		return laborCode;
	}


	/**
	 * Gets the labor description.
	 *
	 * @return the labor description
	 */
	public String getLaborDescription() {
		return laborDescription;
	}


	/**
	 * Gets the unitary price.
	 *
	 * @return the unitary price
	 */
	public BigDecimal getUnitaryPrice() {
		return unitaryPrice;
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
	 * Gets the total price.
	 *
	 * @return the total price
	 */
	public BigDecimal getTotalPrice() {
		return totalPrice;
	}


	/**
	 * Gets the ot region id.
	 *
	 * @return the ot region id
	 */
	public Long getOtRegionId() {
		return otRegionId;
	}


	/**
	 * Gets the ot district id.
	 *
	 * @return the ot district id
	 */
	public Long getOtDistrictId() {
		return otDistrictId;
	}


	/**
	 * Gets the ot district id.
	 *
	 * @return the ot district id
	 */
	public String getOtDistrictName() {
		return otDistrictName;
	}


	/**
	 * Gets the finish date.
	 *
	 * @return the finish date
	 */
	public Date getCreationLaborDate() {
		return creationLaborDate;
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
	 * Sets the ot number.
	 *
	 * @param otNumber
	 *            the new ot number
	 */
	public void setOtNumber(String otNumber) {
		this.otNumber = otNumber;
	}


	/**
	 * Sets the open date.
	 *
	 * @param openDate
	 *            the new open date
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}


	/**
	 * Sets the ot customer code.
	 *
	 * @param otCustomerCode
	 *            the new ot customer code
	 */
	public void setOtCustomerCode(String otCustomerCode) {
		this.otCustomerCode = otCustomerCode;
	}


	/**
	 * Sets the ot customer name.
	 *
	 * @param otCustomerName
	 *            the new ot customer name
	 */
	public void setOtCustomerName(String otCustomerName) {
		this.otCustomerName = otCustomerName;
	}


	/**
	 * Sets the ot customer address.
	 *
	 * @param otCustomerAddress
	 *            the new ot customer address
	 */
	public void setOtCustomerAddress(String otCustomerAddress) {
		this.otCustomerAddress = otCustomerAddress;
	}


	/**
	 * Sets the ot node id.
	 *
	 * @param otNodeId
	 *            the new ot node id
	 */
	public void setOtNodeId(String otNodeId) {
		this.otNodeId = otNodeId;
	}


	/**
	 * Sets the ot node name.
	 *
	 * @param otNodeName
	 *            the new ot node name
	 */
	public void setOtNodeName(String otNodeName) {
		this.otNodeName = otNodeName;
	}


	/**
	 * Sets the task type category id.
	 *
	 * @param taskTypeCategoryId
	 *            the new task type category id
	 */
	public void setTaskTypeCategoryId(String taskTypeCategoryId) {
		this.taskTypeCategoryId = taskTypeCategoryId;
	}


	/**
	 * Sets the task type category.
	 *
	 * @param taskTypeCategory
	 *            the new task type category
	 */
	public void setTaskTypeCategory(String taskTypeCategory) {
		this.taskTypeCategory = taskTypeCategory;
	}


	/**
	 * Sets the task type id.
	 *
	 * @param taskTypeId
	 *            the new task type id
	 */
	public void setTaskTypeId(String taskTypeId) {
		this.taskTypeId = taskTypeId;
	}


	/**
	 * Sets the task type.
	 *
	 * @param taskType
	 *            the new task type
	 */
	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}


	/**
	 * Sets the crm description.
	 *
	 * @param crmDescription
	 *            the new crm description
	 */
	public void setCrmDescription(String crmDescription) {
		this.crmDescription = crmDescription;
	}


	/**
	 * Sets the provider id.
	 *
	 * @param providerId
	 *            the new provider id
	 */
	public void setProviderId(Long providerId) {
		this.providerId = providerId;
	}


	/**
	 * Sets the provider name.
	 *
	 * @param providerName
	 *            the new provider name
	 */
	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}


	/**
	 * Sets the clic engineer id.
	 *
	 * @param clicEngineerId
	 *            the new clic engineer id
	 */
	public void setClicEngineerId(String clicEngineerId) {
		this.clicEngineerId = clicEngineerId;
	}


	/**
	 * Sets the engineer id.
	 *
	 * @param engineerId
	 *            the new engineer id
	 */
	public void setEngineerId(String engineerId) {
		this.engineerId = engineerId;
	}


	/**
	 * Sets the engineer name.
	 *
	 * @param engineerName
	 *            the new engineer name
	 */
	public void setEngineerName(String engineerName) {
		this.engineerName = engineerName;
	}


	/**
	 * Sets the task status.
	 *
	 * @param taskStatus
	 *            the new task status
	 */
	public void setTaskStatus(String taskStatus) {
		this.taskStatus = taskStatus;
	}


	/**
	 * Sets the comment.
	 *
	 * @param comment
	 *            the new comment
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}


	/**
	 * Sets the task description.
	 *
	 * @param taskDescription
	 *            the new task description
	 */
	public void setTaskDescription(String taskDescription) {
		this.taskDescription = taskDescription;
	}


	/**
	 * Sets the finish date.
	 *
	 * @param finishDate
	 *            the new finish date
	 */
	public void setFinishDate(Date finishDate) {
		this.finishDate = finishDate;
	}


	/**
	 * Sets the ot closing reason.
	 *
	 * @param otClosingReason
	 *            the new ot closing reason
	 */
	public void setOtClosingReason(String otClosingReason) {
		this.otClosingReason = otClosingReason;
	}


	/**
	 * Sets the ot incomplete closing reason.
	 *
	 * @param otIncompleteClosingReason
	 *            the new ot incomplete closing reason
	 */
	public void setOtIncompleteClosingReason(String otIncompleteClosingReason) {
		this.otIncompleteClosingReason = otIncompleteClosingReason;
	}


	/**
	 * Sets the labor code.
	 *
	 * @param laborCode
	 *            the new labor code
	 */
	public void setLaborCode(String laborCode) {
		this.laborCode = laborCode;
	}


	/**
	 * Sets the labor description.
	 *
	 * @param laborDescription
	 *            the new labor description
	 */
	public void setLaborDescription(String laborDescription) {
		this.laborDescription = laborDescription;
	}


	/**
	 * Sets the unitary price.
	 *
	 * @param unitaryPrice
	 *            the new unitary price
	 */
	public void setUnitaryPrice(BigDecimal unitaryPrice) {
		this.unitaryPrice = unitaryPrice;
	}


	/**
	 * Sets the quantity.
	 *
	 * @param quantity
	 *            the new quantity
	 */
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}


	/**
	 * Sets the total price.
	 *
	 * @param totalPrice
	 *            the new total price
	 */
	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}


	/**
	 * Sets the ot region id.
	 *
	 * @param otRegionId
	 *            the new ot region id
	 */
	public void setOtRegionId(Long otRegionId) {
		this.otRegionId = otRegionId;
	}


	/**
	 * Sets the ot district id.
	 *
	 * @param otDistrictId
	 *            the new ot district id
	 */
	public void setOtDistrictId(Long otDistrictId) {
		this.otDistrictId = otDistrictId;
	}


	/**
	 * Sets the ot district id.
	 *
	 * @param otDistrictName
	 *            the new ot district id
	 */
	public void setOtDistrictName(String otDistrictName) {
		this.otDistrictName = otDistrictName;
	}


	/**
	 * Sets the finish date.
	 *
	 * @param creationLaborDate
	 *            the new finish date
	 */
	public void setCreationLaborDate(Date creationLaborDate) {
		this.creationLaborDate = creationLaborDate;
	}


	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ViewLaborTask [id=" + id + ", otNumber=" + otNumber
				+ ", openDate=" + openDate + ", otCustomerCode="
				+ otCustomerCode + ", otCustomerName=" + otCustomerName
				+ ", otCustomerAddress=" + otCustomerAddress + ", otNodeId="
				+ otNodeId + ", otNodeName=" + otNodeName
				+ ", taskTypeCategoryId=" + taskTypeCategoryId
				+ ", taskTypeCategory=" + taskTypeCategory + ", taskTypeId="
				+ taskTypeId + ", taskType=" + taskType + ", crmDescription="
				+ crmDescription + ", providerId=" + providerId
				+ ", providerName=" + providerName + ", clicEngineerId="
				+ clicEngineerId + ", engineerId=" + engineerId
				+ ", engineerName=" + engineerName + ", taskStatus="
				+ taskStatus + ", comment=" + comment + ", taskDescription="
				+ taskDescription + ", finishDate=" + finishDate
				+ ", otClosingReason=" + otClosingReason
				+ ", otIncompleteClosingReason=" + otIncompleteClosingReason
				+ ", laborCode=" + laborCode + ", laborDescription="
				+ laborDescription + ", unitaryPrice=" + unitaryPrice
				+ ", quantity=" + quantity + ", totalPrice=" + totalPrice
				+ ", otRegionId=" + otRegionId + ", otDistrictId="
				+ otDistrictId + ", otDistrictName=" + otDistrictName
				+ ", creationLaborDate=" + creationLaborDate + "]";
	}
	
	
}
