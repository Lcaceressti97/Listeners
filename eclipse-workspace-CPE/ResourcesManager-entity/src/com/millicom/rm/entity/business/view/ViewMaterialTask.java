/*
 * Classname: ViewMaterialTask.java
 * @version 10/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business.view;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialReturnStatus;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.entity.annotation.Bundle;

/**
 * The Class ViewMaterialTask.
 */
@Entity
@Table(name = "RM_VW_MATERIAL_TASK")
@NamedQuery(name = "ViewMaterialTask.allSortMaterialCode", query = "SELECT v FROM ViewMaterialTask v ORDER BY v.materialCode")
public class ViewMaterialTask extends EntityBase {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 4301106718897682033L;

	/**
	 * The id.
	 */
	@Id
	@Column(name = "material_id")
	private Long id;

	/**
	 * The ot number.
	 */
	@Bundle(label = "bundle.warehouseMaterial.callId", columnOrder = "1")
	@Column(name = "ot_number", nullable = true, insertable = false, updatable = false)
	private String otNumber;

	/**
	 * The ot open date.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.opendate", columnOrder = "2")
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ot_open_date", nullable = true, insertable = false, updatable = false)
	private Date otOpenDate;

	/**
	 * The ot customer code.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.customer.code", columnOrder = "3")
	@Column(name = "ot_customer_code", nullable = true, insertable = false, updatable = false)
	private String otCustomerCode;

	/**
	 * The ot customer name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.customer", columnOrder = "4")
	@Column(name = "ot_customer_name", nullable = true, insertable = false, updatable = false)
	private String otCustomerName;

	/**
	 * The ot customer address.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.customer.address", columnOrder = "5")
	@Column(name = "ot_customer_address", nullable = true, insertable = false, updatable = false)
	private String otCustomerAddress;
	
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
	@Bundle(label = "bundle.warehouseMaterial.task.district", columnOrder = "6")
	@Column(name = "ot_district_name", nullable = true, insertable = false, updatable = false)
	private String otDistrictName;
	
	/**
	 * The ot node id.
	 */
	@Column(name = "ot_node_id", nullable = true, insertable = false, updatable = false)
	private Long otNodeId;

	/**
	 * The ot node name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.node", columnOrder = "7")
	@Column(name = "ot_node_name", nullable = true, insertable = false, updatable = false)
	private String otNodeName;

	/**
	 * The ot type category id.
	 */
	@Column(name = "ot_type_category_id", nullable = true, insertable = false, updatable = false)
	private Long otTypeCategoryId;

	/**
	 * The ot type category.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.category", columnOrder = "8")
	@Column(name = "ot_type_category", nullable = true, insertable = false, updatable = false)
	private String otTypeCategory;

	/**
	 * The ot type id.
	 */
	@Column(name = "ot_type_id", nullable = true, insertable = false, updatable = false)
	private Long otTypeId;

	/**
	 * The ot type.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.taskType.name", columnOrder = "9")
	@Column(name = "ot_type", nullable = true, insertable = false, updatable = false)
	private String otType;

	/**
	 * The ot crm description.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.crmDescription", columnOrder = "10")
	@Column(name = "ot_crm_description", nullable = true, insertable = false, updatable = false)
	private String otCrmDescription;
	
	/**
	 * The material supervisor id.
	 */
	@Column(name = "material_supervisor_id", nullable = true, insertable = false, updatable = false)
	private Long materialSupervisorId;

	/**
	 * The material supervisor name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.supervisorOwner", columnOrder = "11")
	@Column(name = "material_supervisor", nullable = true, insertable = false, updatable = false)
	private String materialSupervisorName;

	/**
	 * The material provider id.
	 */
	@Column(name = "material_provider_id", nullable = true, insertable = false, updatable = false)
	private Long materialProviderId;

	/**
	 * The material provider name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.providerOwner", columnOrder = "12")
	@Column(name = "material_provider", nullable = true, insertable = false, updatable = false)
	private String materialProviderName;

	/**
	 * The material rm engineer id.
	 */
	@Column(name = "material_rm_engineer_id", nullable = true, insertable = false, updatable = false)
	private Long materialRmEngineerId;

	/**
	 * The material clic engineer id.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.clicIdTechnician", columnOrder = "13")
	@Column(name = "material_clic_engineer_id", nullable = true, insertable = false, updatable = false)
	private String materialClicEngineerId;

	/**
	 * The material engineer name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.technicianOwner", columnOrder = "14")
	@Column(name = "material_engineer_name", nullable = true, insertable = false, updatable = false)
	private String materialEngineerName;

	/**
	 * The ot task status.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.status", columnOrder = "15")
	@Column(name = "ot_task_status", nullable = true, insertable = false, updatable = false)
	private String otTaskStatus;

	/**
	 * The ot custom seal.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.customsSeal", columnOrder = "16")
	@Column(name = "ot_custom_seal", nullable = true, insertable = false, updatable = false)
	private String otCustomSeal;

	/**
	 * The ot code bobina1.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.codeBobina1", columnOrder = "17")
	@Column(name = "ot_code_bobina1", nullable = true, insertable = false, updatable = false)
	private String otCodeBobina1;

	/**
	 * The ot code bobina2.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.codeBobina2", columnOrder = "18")
	@Column(name = "ot_code_bobina2", nullable = true, insertable = false, updatable = false)
	private String otCodeBobina2;

	/**
	 * The ot clic comment.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.clicComment", columnOrder = "19")
	@Column(name = "ot_clic_comment", nullable = true, insertable = false, updatable = false)
	private String otClicComment;

	/**
	 * The ot description.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.otDescription", columnOrder = "20")
	@Column(name = "ot_description", nullable = true, insertable = false, updatable = false)
	private String otDescription;

	/**
	 * The ot finish date.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.finishDate", columnOrder = "21")
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ot_finish_date", nullable = true, insertable = false, updatable = false)
	private Date otFinishDate;

	/**
	 * The material code.
	 */
	@Bundle(label = "bundle.warehouseMaterial.code", columnOrder = "22")
	@Column(name = "material_code", nullable = true, insertable = false, updatable = false)
	private String materialCode;

	/**
	 * The material type.
	 */
	@Bundle(label = "bundle.warehouseMaterial.type", columnOrder = "23")
	@Enumerated(EnumType.STRING)
	@Column(name = "material_type", nullable = true, insertable = false, updatable = false)
	private EnumMaterialType materialType;

	/**
	 * The material name.
	 */
	@Bundle(label = "bundle.warehouseMaterial.name", columnOrder = "24")
	@Column(name = "material_name", nullable = true, insertable = false, updatable = false)
	private String materialName;

	/**
	 * The material quantity.
	 */
	@Bundle(label = "bundle.warehouseMaterial.available", columnOrder = "25")
	@Column(name = "material_quantity", nullable = true, insertable = false, updatable = false)
	private String materialQuantity;

	/**
	 * The material serial.
	 */
	@Bundle(label = "bundle.warehouseMaterial.serial", columnOrder = "26")
	@Column(name = "material_serial", nullable = true, insertable = false, updatable = false)
	private String materialSerial;

	/**
	 * The ot closing reason.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.closingReason", columnOrder = "27")
	@Column(name = "ot_closing_reason", nullable = true, insertable = false, updatable = false)
	private String otClosingReason;
	
	/**
	 * The ot incomplete closing reason.
	 */
	@Bundle(label = "bundle.warehouseMaterial.task.incompleteReason", columnOrder = "28")
	@Column(name = "ot_incomplete_reason", nullable = true, insertable = false, updatable = false)
	private String otIncompleteClosingReason;

	/**
	 * The material status.
	 */
	@Bundle(label = "bundle.warehouseMaterial.materialStatus", columnOrder = "29")
	@Enumerated(EnumType.STRING)
	@Column(name = "material_status", nullable = true, insertable = false, updatable = false)
	private EnumMaterialStatus materialStatus;

	/**
	 * The material return status.
	 */
	@Bundle(label = "bundle.warehouseMaterial.returnStatus", columnOrder = "30")
	@Enumerated(EnumType.STRING)
	@Column(name = "material_return_status", nullable = true, insertable = false, updatable = false)
	private EnumMaterialReturnStatus materialReturnStatus;

	/**
	 * The material return identifier_1.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_1", columnOrder = "31")
	@Column(name = "identifier_1", nullable = true, insertable = false, updatable = false)
	private String identifier_1;
	
	/**
	 * The material return identifier_2.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_2", columnOrder = "32")
	@Column(name = "identifier_2", nullable = true, insertable = false, updatable = false)
	private String identifier_2;
	
	/**
	 * The material return identifier_3.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_3", columnOrder = "33")
	@Column(name = "identifier_3", nullable = true, insertable = false, updatable = false)
	private String identifier_3;
	
	/**
	 * The material return identifier_4.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_4", columnOrder = "34")
	@Column(name = "identifier_4", nullable = true, insertable = false, updatable = false)
	private String identifier_4;
	
	/**
	 * The material return identifier_5.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_5", columnOrder = "35")
	@Column(name = "identifier_5", nullable = true, insertable = false, updatable = false)
	private String identifier_5;
	
	/**
	 * The material return identifier_6.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_6", columnOrder = "36")
	@Column(name = "identifier_6", nullable = true, insertable = false, updatable = false)
	private String identifier_6;
	
	/**
	 * The material return identifier_7.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_7", columnOrder = "37")
	@Column(name = "identifier_7", nullable = true, insertable = false, updatable = false)
	private String identifier_7;
	
	/**
	 * The material return identifier_8.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_8", columnOrder = "38")
	@Column(name = "identifier_8", nullable = true, insertable = false, updatable = false)
	private String identifier_8;
	
	/**
	 * The material return identifier_9.
	 */
	@Bundle(label = "bundle.warehouseMaterial.identifier_9", columnOrder = "39")
	@Column(name = "identifier_9", nullable = true, insertable = false, updatable = false)
	private String identifier_9;
	
	/**
	 * The material return level_1.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_1", columnOrder = "40")
	@Column(name = "level_1", nullable = true, insertable = false, updatable = false)
	private String level_1;
	
	/**
	 * The material return level_2.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_2", columnOrder = "41")
	@Column(name = "level_2", nullable = true, insertable = false, updatable = false)
	private String level_2;
	
	/**
	 * The material return level_3.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_3", columnOrder = "42")
	@Column(name = "level_3", nullable = true, insertable = false, updatable = false)
	private String level_3;
	
	/**
	 * The material return level_4.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_4", columnOrder = "43")
	@Column(name = "level_4", nullable = true, insertable = false, updatable = false)
	private String level_4;
	
	/**
	 * The material return level_5.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_5", columnOrder = "44")
	@Column(name = "level_5", nullable = true, insertable = false, updatable = false)
	private String level_5;
	
	/**
	 * The material return level_6.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_6", columnOrder = "45")
	@Column(name = "level_6", nullable = true, insertable = false, updatable = false)
	private String level_6;
	
	/**
	 * The material return level_7.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_7", columnOrder = "46")
	@Column(name = "level_7", nullable = true, insertable = false, updatable = false)
	private String level_7;
	
	/**
	 * The material return level_8.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_8", columnOrder = "47")
	@Column(name = "level_8", nullable = true, insertable = false, updatable = false)
	private String level_8;
	
	/**
	 * The material return level_9.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_9", columnOrder = "48")
	@Column(name = "level_9", nullable = true, insertable = false, updatable = false)
	private String level_9;
	
	/**
	 * The material return level_10.
	 */
	@Bundle(label = "bundle.warehouseMaterial.level_10", columnOrder = "49")
	@Column(name = "level_10", nullable = true, insertable = false, updatable = false)
	private String level_10;
	
	/**
	 * The material owner type.
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "material_owner_type", nullable = true, insertable = false, updatable = false)
	private EnumMaterialOwner materialOwnerType;
	
	/**
	 * The material owner name.
	 */
	@Column(name = "material_owner_name", nullable = true, insertable = false, updatable = false)
	private String materialOwnerName;

	/**
	 * The ot start assignment.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ot_start_assignment", nullable = true, insertable = false, updatable = false)
	private Date otStartAssignment;

	/*
	 * (non-Javadoc)
	 * 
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
	 * Gets the ot open date.
	 *
	 * @return the ot open date
	 */
	public Date getOtOpenDate() {
		return otOpenDate;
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
	 * Gets the ot district name.
	 *
	 * @return the ot district name
	 */
	public String getOtDistrictName() {
		return otDistrictName;
	}

	/**
	 * Gets the ot node id.
	 *
	 * @return the ot node id
	 */
	public Long getOtNodeId() {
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
	 * Gets the ot type category id.
	 *
	 * @return the ot type category id
	 */
	public Long getOtTypeCategoryId() {
		return otTypeCategoryId;
	}

	/**
	 * Gets the ot type category.
	 *
	 * @return the ot type category
	 */
	public String getOtTypeCategory() {
		return otTypeCategory;
	}

	/**
	 * Gets the ot type id.
	 *
	 * @return the ot type id
	 */
	public Long getOtTypeId() {
		return otTypeId;
	}

	/**
	 * Gets the ot type.
	 *
	 * @return the ot type
	 */
	public String getOtType() {
		return otType;
	}

	/**
	 * Gets the ot crm description.
	 *
	 * @return the ot crm description
	 */
	public String getOtCrmDescription() {
		return otCrmDescription;
	}

	/**
	 * Gets the material supervisor id.
	 *
	 * @return the material supervisor id
	 */
	public Long getMaterialSupervisorId() {
		return materialSupervisorId;
	}

	/**
	 * Gets the material supervisor name.
	 *
	 * @return the material supervisor name
	 */
	public String getMaterialSupervisorName() {
		return materialSupervisorName;
	}

	/**
	 * Gets the material provider id.
	 *
	 * @return the material provider id
	 */
	public Long getMaterialProviderId() {
		return materialProviderId;
	}

	/**
	 * Gets the material provider name.
	 *
	 * @return the material provider name
	 */
	public String getMaterialProviderName() {
		return materialProviderName;
	}

	/**
	 * Gets the material rm engineer id.
	 *
	 * @return the material rm engineer id
	 */
	public Long getMaterialRmEngineerId() {
		return materialRmEngineerId;
	}

	/**
	 * Gets the material clic engineer id.
	 *
	 * @return the material clic engineer id
	 */
	public String getMaterialClicEngineerId() {
		return materialClicEngineerId;
	}

	/**
	 * Gets the material engineer name.
	 *
	 * @return the material engineer name
	 */
	public String getMaterialEngineerName() {
		return materialEngineerName;
	}

	/**
	 * Gets the ot task status.
	 *
	 * @return the ot task status
	 */
	public String getOtTaskStatus() {
		return otTaskStatus;
	}

	/**
	 * Gets the ot custom seal.
	 *
	 * @return the ot custom seal
	 */
	public String getOtCustomSeal() {
		return otCustomSeal;
	}

	/**
	 * Gets the ot code bobina1.
	 *
	 * @return the ot code bobina1
	 */
	public String getOtCodeBobina1() {
		return otCodeBobina1;
	}

	/**
	 * Gets the ot code bobina2.
	 *
	 * @return the ot code bobina2
	 */
	public String getOtCodeBobina2() {
		return otCodeBobina2;
	}

	/**
	 * Gets the ot clic comment.
	 *
	 * @return the ot clic comment
	 */
	public String getOtClicComment() {
		return otClicComment;
	}

	/**
	 * Gets the ot description.
	 *
	 * @return the ot description
	 */
	public String getOtDescription() {
		return otDescription;
	}

	/**
	 * Gets the ot finish date.
	 *
	 * @return the ot finish date
	 */
	public Date getOtFinishDate() {
		return otFinishDate;
	}

	/**
	 * Gets the material code.
	 *
	 * @return the material code
	 */
	public String getMaterialCode() {
		return materialCode;
	}

	/**
	 * Gets the material type.
	 *
	 * @return the material type
	 */
	public EnumMaterialType getMaterialType() {
		return materialType;
	}

	/**
	 * Gets the material name.
	 *
	 * @return the material name
	 */
	public String getMaterialName() {
		return materialName;
	}

	/**
	 * Gets the material quantity.
	 *
	 * @return the material quantity
	 */
	public String getMaterialQuantity() {
		return materialQuantity;
	}

	/**
	 * Gets the material serial.
	 *
	 * @return the material serial
	 */
	public String getMaterialSerial() {
		return materialSerial;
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
	 * Gets the ot closing reason.
	 *
	 * @return the ot closing reason
	 */
	public String getOtIncompleteClosingReason() {
		return otIncompleteClosingReason;
	}

	/**
	 * Gets the material status.
	 *
	 * @return the material status
	 */
	public EnumMaterialStatus getMaterialStatus() {
		return materialStatus;
	}

	/**
	 * Gets the material return status.
	 *
	 * @return the material return status
	 */
	public EnumMaterialReturnStatus getMaterialReturnStatus() {
		return materialReturnStatus;
	}

	/**
	 * @return the identifier_1
	 */
	public String getIdentifier_1() {
		return identifier_1;
	}

	/**
	 * @return the identifier_2
	 */
	public String getIdentifier_2() {
		return identifier_2;
	}

	/**
	 * @return the identifier_3
	 */
	public String getIdentifier_3() {
		return identifier_3;
	}

	/**
	 * @return the identifier_4
	 */
	public String getIdentifier_4() {
		return identifier_4;
	}

	/**
	 * @return the identifier_5
	 */
	public String getIdentifier_5() {
		return identifier_5;
	}

	/**
	 * @return the identifier_6
	 */
	public String getIdentifier_6() {
		return identifier_6;
	}

	/**
	 * @return the identifier_7
	 */
	public String getIdentifier_7() {
		return identifier_7;
	}

	/**
	 * @return the identifier_8
	 */
	public String getIdentifier_8() {
		return identifier_8;
	}

	/**
	 * @return the identifier_9
	 */
	public String getIdentifier_9() {
		return identifier_9;
	}
	
	/**
	 * @return the level_1
	 */
	public String getLevel_1() {
		return level_1;
	}

	/**
	 * @return the level_2
	 */
	public String getLevel_2() {
		return level_2;
	}

	/**
	 * @return the level_3
	 */
	public String getLevel_3() {
		return level_3;
	}

	/**
	 * @return the level_4
	 */
	public String getLevel_4() {
		return level_4;
	}

	/**
	 * @return the level_5
	 */
	public String getLevel_5() {
		return level_5;
	}

	/**
	 * @return the level_6
	 */
	public String getLevel_6() {
		return level_6;
	}

	/**
	 * @return the level_7
	 */
	public String getLevel_7() {
		return level_7;
	}

	/**
	 * @return the level_8
	 */
	public String getLevel_8() {
		return level_8;
	}

	/**
	 * @return the level_9
	 */
	public String getLevel_9() {
		return level_9;
	}

	/**
	 * @return the level_10
	 */
	public String getLevel_10() {
		return level_10;
	}

	/**
	 * Gets the material owner type.
	 *
	 * @return the material owner type
	 */
	public EnumMaterialOwner getMaterialOwnerType() {
		return materialOwnerType;
	}

	/**
	 * Gets the material owner name.
	 *
	 * @return the material owner name
	 */
	public String getMaterialOwnerName() {
		return materialOwnerName;
	}

	/**
	 * Gets the ot start assignment.
	 *
	 * @return the ot start assignment
	 */
	public Date getOtStartAssignment() {
		return otStartAssignment;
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
	 * Sets the ot open date.
	 *
	 * @param otOpenDate
	 *            the new ot open date
	 */
	public void setOtOpenDate(Date otOpenDate) {
		this.otOpenDate = otOpenDate;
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
	 * Sets the ot district name.
	 *
	 * @param otDistrictName
	 *            the new ot district name
	 */
	public void setOtDistrictName(String otDistrictName) {
		this.otDistrictName = otDistrictName;
	}

	/**
	 * Sets the ot node id.
	 *
	 * @param otNodeId
	 *            the new ot node id
	 */
	public void setOtNodeId(Long otNodeId) {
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
	 * Sets the ot type category id.
	 *
	 * @param otTypeCategoryId
	 *            the new ot type category id
	 */
	public void setOtTypeCategoryId(Long otTypeCategoryId) {
		this.otTypeCategoryId = otTypeCategoryId;
	}

	/**
	 * Sets the ot type category.
	 *
	 * @param otTypeCategory
	 *            the new ot type category
	 */
	public void setOtTypeCategory(String otTypeCategory) {
		this.otTypeCategory = otTypeCategory;
	}

	/**
	 * Sets the ot type id.
	 *
	 * @param otTypeId
	 *            the new ot type id
	 */
	public void setOtTypeId(Long otTypeId) {
		this.otTypeId = otTypeId;
	}

	/**
	 * Sets the ot type.
	 *
	 * @param otType
	 *            the new ot type
	 */
	public void setOtType(String otType) {
		this.otType = otType;
	}

	/**
	 * Sets the ot crm description.
	 *
	 * @param otCrmDescription
	 *            the new ot crm description
	 */
	public void setOtCrmDescription(String otCrmDescription) {
		this.otCrmDescription = otCrmDescription;
	}

	/**
	 * Sets the material supervisor id.
	 *
	 * @param materialSupervisorId
	 *            the new material supervisor id
	 */
	public void setMaterialSupervisorId(Long materialSupervisorId) {
		this.materialSupervisorId = materialSupervisorId;
	}

	/**
	 * Sets the material supervisor name.
	 *
	 * @param materialSupervisorName
	 *            the new material supervisor name
	 */
	public void setMaterialSupervisorName(String materialSupervisorName) {
		this.materialSupervisorName = materialSupervisorName;
	}

	/**
	 * Sets the material provider id.
	 *
	 * @param materialProviderId
	 *            the new material provider id
	 */
	public void setMaterialProviderId(Long materialProviderId) {
		this.materialProviderId = materialProviderId;
	}

	/**
	 * Sets the material provider name.
	 *
	 * @param materialProviderName
	 *            the new material provider name
	 */
	public void setMaterialProviderName(String materialProviderName) {
		this.materialProviderName = materialProviderName;
	}

	/**
	 * Sets the material rm engineer id.
	 *
	 * @param materialRmEngineerId
	 *            the new material rm engineer id
	 */
	public void setMaterialRmEngineerId(Long materialRmEngineerId) {
		this.materialRmEngineerId = materialRmEngineerId;
	}

	/**
	 * Sets the material clic engineer id.
	 *
	 * @param materialClicEngineerId
	 *            the new material clic engineer id
	 */
	public void setMaterialClicEngineerId(String materialClicEngineerId) {
		this.materialClicEngineerId = materialClicEngineerId;
	}

	/**
	 * Sets the material engineer name.
	 *
	 * @param materialEngineerName
	 *            the new material engineer name
	 */
	public void setMaterialEngineerName(String materialEngineerName) {
		this.materialEngineerName = materialEngineerName;
	}

	/**
	 * Sets the ot task status.
	 *
	 * @param otTaskStatus
	 *            the new ot task status
	 */
	public void setOtTaskStatus(String otTaskStatus) {
		this.otTaskStatus = otTaskStatus;
	}

	/**
	 * Sets the ot custom seal.
	 *
	 * @param otCustomSeal
	 *            the new ot custom seal
	 */
	public void setOtCustomSeal(String otCustomSeal) {
		this.otCustomSeal = otCustomSeal;
	}

	/**
	 * Sets the ot code bobina1.
	 *
	 * @param otCodeBobina1
	 *            the new ot code bobina1
	 */
	public void setOtCodeBobina1(String otCodeBobina1) {
		this.otCodeBobina1 = otCodeBobina1;
	}

	/**
	 * Sets the ot code bobina2.
	 *
	 * @param otCodeBobina2
	 *            the new ot code bobina2
	 */
	public void setOtCodeBobina2(String otCodeBobina2) {
		this.otCodeBobina2 = otCodeBobina2;
	}

	/**
	 * Sets the ot clic comment.
	 *
	 * @param otClicComment
	 *            the new ot clic comment
	 */
	public void setOtClicComment(String otClicComment) {
		this.otClicComment = otClicComment;
	}

	/**
	 * Sets the ot description.
	 *
	 * @param otDescription
	 *            the new ot description
	 */
	public void setOtDescription(String otDescription) {
		this.otDescription = otDescription;
	}

	/**
	 * Sets the ot finish date.
	 *
	 * @param otFinishDate
	 *            the new ot finish date
	 */
	public void setOtFinishDate(Date otFinishDate) {
		this.otFinishDate = otFinishDate;
	}

	/**
	 * Sets the material code.
	 *
	 * @param materialCode
	 *            the new material code
	 */
	public void setMaterialCode(String materialCode) {
		this.materialCode = materialCode;
	}

	/**
	 * Sets the material type.
	 *
	 * @param materialType
	 *            the new material type
	 */
	public void setMaterialType(EnumMaterialType materialType) {
		this.materialType = materialType;
	}

	/**
	 * Sets the material name.
	 *
	 * @param materialName
	 *            the new material name
	 */
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}

	/**
	 * Sets the material quantity.
	 *
	 * @param materialQuantity
	 *            the new material quantity
	 */
	public void setMaterialQuantity(String materialQuantity) {
		this.materialQuantity = materialQuantity;
	}

	/**
	 * Sets the material serial.
	 *
	 * @param materialSerial
	 *            the new material serial
	 */
	public void setMaterialSerial(String materialSerial) {
		this.materialSerial = materialSerial;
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
	 * Sets the ot closing reason.
	 *
	 * @param otIncompleteClosingReason
	 *            the new ot closing reason
	 */
	public void setOtIncompleteClosingReason(String otIncompleteClosingReason) {
		this.otIncompleteClosingReason = otIncompleteClosingReason;
	}

	/**
	 * Sets the material status.
	 *
	 * @param materialStatus
	 *            the new material status
	 */
	public void setMaterialStatus(EnumMaterialStatus materialStatus) {
		this.materialStatus = materialStatus;
	}

	/**
	 * Sets the material return status.
	 *
	 * @param materialReturnStatus
	 *            the new material return status
	 */
	public void setMaterialReturnStatus(
			EnumMaterialReturnStatus materialReturnStatus) {
		this.materialReturnStatus = materialReturnStatus;
	}
	
	/**
	 * @param identifier_1 the identifier_1 to set
	 */
	public void setIdentifier_1(String identifier_1) {
		this.identifier_1 = identifier_1;
	}

	/**
	 * @param identifier_2 the identifier_2 to set
	 */
	public void setIdentifier_2(String identifier_2) {
		this.identifier_2 = identifier_2;
	}
	
	/**
	 * @param identifier_3 the identifier_3 to set
	 */
	public void setIdentifier_3(String identifier_3) {
		this.identifier_3 = identifier_3;
	}

	/**
	 * @param identifier_4 the identifier_4 to set
	 */
	public void setIdentifier_4(String identifier_4) {
		this.identifier_4 = identifier_4;
	}

	/**
	 * @param identifier_5 the identifier_5 to set
	 */
	public void setIdentifier_5(String identifier_5) {
		this.identifier_5 = identifier_5;
	}

	/**
	 * @param identifier_6 the identifier_6 to set
	 */
	public void setIdentifier_6(String identifier_6) {
		this.identifier_6 = identifier_6;
	}

	/**
	 * @param identifier_7 the identifier_7 to set
	 */
	public void setIdentifier_7(String identifier_7) {
		this.identifier_7 = identifier_7;
	}

	/**
	 * @param identifier_8 the identifier_8 to set
	 */
	public void setIdentifier_8(String identifier_8) {
		this.identifier_8 = identifier_8;
	}

	/**
	 * @param identifier_9 the identifier_9 to set
	 */
	public void setIdentifier_9(String identifier_9) {
		this.identifier_9 = identifier_9;
	}

	/**
	 * @param level_1 the level_1 to set
	 */
	public void setLevel_1(String level_1) {
		this.level_1 = level_1;
	}

	/**
	 * @param level_2 the level_2 to set
	 */
	public void setLevel_2(String level_2) {
		this.level_2 = level_2;
	}

	/**
	 * @param level_3 the level_3 to set
	 */
	public void setLevel_3(String level_3) {
		this.level_3 = level_3;
	}

	/**
	 * @param level_4 the level_4 to set
	 */
	public void setLevel_4(String level_4) {
		this.level_4 = level_4;
	}

	/**
	 * @param level_5 the level_5 to set
	 */
	public void setLevel_5(String level_5) {
		this.level_5 = level_5;
	}

	/**
	 * @param level_6 the level_6 to set
	 */
	public void setLevel_6(String level_6) {
		this.level_6 = level_6;
	}

	/**
	 * @param level_7 the level_7 to set
	 */
	public void setLevel_7(String level_7) {
		this.level_7 = level_7;
	}

	/**
	 * @param level_8 the level_8 to set
	 */
	public void setLevel_8(String level_8) {
		this.level_8 = level_8;
	}

	/**
	 * @param level_9 the level_9 to set
	 */
	public void setLevel_9(String level_9) {
		this.level_9 = level_9;
	}

	/**
	 * @param level_10 the level_10 to set
	 */
	public void setLevel_10(String level_10) {
		this.level_10 = level_10;
	}

	/**
	 * Sets the material owner type.
	 *
	 * @param materialOwnerType
	 *            the new material owner type
	 */
	public void setMaterialOwnerType(EnumMaterialOwner materialOwnerType) {
		this.materialOwnerType = materialOwnerType;
	}

	/**
	 * Sets the material owner name.
	 *
	 * @param materialOwnerName
	 *            the new material owner name
	 */
	public void setMaterialOwnerName(String materialOwnerName) {
		this.materialOwnerName = materialOwnerName;
	}

	/**
	 * Sets the ot start assignment.
	 *
	 * @param otStartAssignment
	 *            the new ot start assignment
	 */
	public void setOtStartAssignment(Date otStartAssignment) {
		this.otStartAssignment = otStartAssignment;
	}
	
}
