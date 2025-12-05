/*
 * Classname: WarehouseMaterial
 * @version 2 1/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialReturnStatus;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.entity.annotation.Bundle;
import com.millicom.rm.entity.annotation.FieldToExport;

/**
 * The Class WarehouseMaterial.
 */
@Entity
@Table(name = "RM_WAREHOUSE_MATERIAL")
@Cacheable(false)
public class WarehouseMaterial extends EntityBase {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = -5367437949044943198L;

    /**
     * The id.
     */
    @Id
    @SequenceGenerator(name = "RM_WAREHOUSE_MATERIAL_ID", sequenceName = "SEQ_WAREHOUSE_MATERIAL", initialValue = 1, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "RM_WAREHOUSE_MATERIAL_ID")
    private Long id;

    /**
     * The code.
     */
    @Column(name = "CODE")
    @Bundle(label = "bundle.warehouseMaterial.code", columnOrder = "5")
    @FieldToExport(label = "label_material_code", columnOrder = "1")
    private String code;

    /**
     * The name.
     */
    @Column(name = "NAME")
    @Bundle(label = "bundle.warehouseMaterial.name", columnOrder = "6")
    @FieldToExport(label = "label_common_name", columnOrder = "3")
    private String name;

    /**
     * The description.
     */
    @Column(name = "DESCRIPTION")
    @FieldToExport(label = "label_common_description", columnOrder = "4")
    private String description;

    /**
     * The serial.
     */
    @Column(name = "SERIAL")
    @Bundle(label = "bundle.warehouseMaterial.serial", columnOrder = "8")
    @FieldToExport(label = "label_material_serial", columnOrder = "5")
    private String serial;

    /**
     * The type.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE")
    @FieldToExport(label = "label_common_type", columnOrder = "2")
    private EnumMaterialType type;

    /**
     * The measure.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "MEASURE")
    @FieldToExport(label = "label_material_measure", columnOrder = "9")
    private EnumMeasure measure;

    /**
     * The available.
     */
    @Column(name = "AVAILABLE")
    @Bundle(label = "bundle.warehouseMaterial.available", columnOrder = "7")
    @FieldToExport(label = "label_material_available", columnOrder = "8")
    private Long available;

    /**
     * The quantity.
     */
    @Transient
    private Long quantity;

    /**
     * The material status.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "MATERIAL_STATUS")
    @FieldToExport(label = "label_common_status", columnOrder = "7")
    private EnumMaterialStatus materialStatus;

    /**
     * The owner type.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "OWNER_TYPE")
    private EnumMaterialOwner ownerType;

    /**
     * The supervisor owner.
     */
    @ManyToOne(targetEntity = Provider.class)
    @JoinColumn(name = "SUPERVISOR_OWNER")
    private Provider supervisorOwner;

    /**
     * The provider owner.
     */
    @ManyToOne(targetEntity = Provider.class)
    @JoinColumn(name = "PROVIDER_OWNER")
    private Provider providerOwner;

    /**
     * The technician owner.
     */
    @ManyToOne(targetEntity = Engineer.class)
    @JoinColumn(name = "TECHNICIAN_OWNER")
    private Engineer technicianOwner;

    /**
     * The external ref id.
     */
    @Column(name = "EXTERNAL_REF_ID", nullable = true)
    private String externalRefId;

    /**
     * The return status.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "MATERIAL_RETURN_STATUS")
    @FieldToExport(label = "label_common_return_status", columnOrder = "10")
    private EnumMaterialReturnStatus returnStatus;

    /**
     * The call id.
     */
    @Column(name = "CALL_ID")
    private String callId;

    /**
     * The task.
     */
    @ManyToOne(targetEntity = Task.class)
    @JoinColumn(name = "TASK")
    @Bundle(label = "bundle.warehouseMaterial.task", field = "task.callId-task.customer-task.taskType.name", complexRelation = true, columnOrder = "1,2,3")
    private Task task;

    /**
     * The exist.
     */
    @Transient
    private Boolean exist;

    /**
     * The provider name.
     */
    @Transient
    @Bundle(label = "bundle.warehouseMaterial.providerName", columnOrder = "4")
    private String providerName;

    /**
     * The material type category.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "MATERIAL_TYPE_CATEGORY")
    private MaterialTypeCategory materialTypeCategory;

    /** The identifier 1. */
    @FieldToExport(label = "label_common_identifier_1", columnOrder = "11")
    @Column(name = "IDENTIFIER_1")
    private String identifier_1;

    /** The identifier 2. */
    @FieldToExport(label = "label_common_identifier_2", columnOrder = "12")
    @Column(name = "IDENTIFIER_2")
    private String identifier_2;

    /** The identifier 3. */
    @Column(name = "IDENTIFIER_3")
    private String identifier_3;

    /** The identifier 4. */
    @Column(name = "IDENTIFIER_4")
    private String identifier_4;

    /** The identifier 5. */
    @Column(name = "IDENTIFIER_5")
    private String identifier_5;

    /** The identifier 6. */
    @Column(name = "IDENTIFIER_6")
    private String identifier_6;

    /** The identifier 7. */
    @Column(name = "IDENTIFIER_7")
    private String identifier_7;

    /** The identifier 8. */
    @Column(name = "IDENTIFIER_8")
    private String identifier_8;

    /** The identifier 9. */
    @Column(name = "IDENTIFIER_9")
    private String identifier_9;

    /**
     * The provisioning action.
     */
    @Column(name = "PROVISIONING_ACTION")
    private String provisioningAction;

    /**
     * The provisioning comment.
     */
    @Column(name = "PROVISIONING_COMMENT")
    private String provisioningComment;

    /**
     * The provisioning status.
     */
    @Column(name = "PROVISIONING_STATUS")
    private String provisioningStatus;

    /**
     * The material.
     */
    @Transient
    private Material material;

    /**
     * The owner name.
     */
    @Transient
    @FieldToExport(label = "label_material_owner", columnOrder = "6")
    private String ownerName;

    /**
     * The invalid avalaible.
     */
    @Transient
    private Boolean invalidAvalaible;

    /**
     * The return status label to filter.
     */
    @Transient
    private String returnStatusLabelToFilter;

    /**
     * The selected status to filter.
     */
    @Transient
    private Long selectedStatusToFilter = NumberUtils.LONG_ONE;

    // bi-directional many-to-one association to Provisioning
    /*
     * @OneToMany(mappedBy="WarehouseMaterial") private List<Provisioning>
     * Provisionings;
     */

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
     * Gets the serial.
     *
     * @return the serial
     */
    public String getSerial() {
	return serial;
    }

    /**
     * Sets the serial.
     *
     * @param serial
     *            the new serial
     */
    public void setSerial(String serial) {
	this.serial = serial;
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
     * Gets the available.
     *
     * @return the available
     */
    public Long getAvailable() {
	return available;
    }

    /**
     * Sets the available.
     *
     * @param available
     *            the new available
     */
    public void setAvailable(Long available) {
	this.available = available;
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
     * @param quantity
     *            the new quantity
     */
    public void setQuantity(Long quantity) {
	this.quantity = quantity;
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
     * Gets the material status.
     *
     * @return the material status
     */
    public EnumMaterialStatus getMaterialStatus() {
	return materialStatus;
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
     * Gets the owner type.
     *
     * @return the owner type
     */
    public EnumMaterialOwner getOwnerType() {
	return ownerType;
    }

    /**
     * Sets the owner type.
     *
     * @param ownerType
     *            the new owner type
     */
    public void setOwnerType(EnumMaterialOwner ownerType) {
	this.ownerType = ownerType;
    }

    /**
     * Gets the supervisor owner.
     *
     * @return the supervisor owner
     */
    public Provider getSupervisorOwner() {
	return supervisorOwner;
    }

    /**
     * Sets the supervisor owner.
     *
     * @param supervisorOwner
     *            the new supervisor owner
     */
    public void setSupervisorOwner(Provider supervisorOwner) {
	this.supervisorOwner = supervisorOwner;
    }

    /**
     * Gets the provider owner.
     *
     * @return the provider owner
     */
    public Provider getProviderOwner() {
	return providerOwner;
    }

    /**
     * Sets the provider owner.
     *
     * @param providerOwner
     *            the new provider owner
     */
    public void setProviderOwner(Provider providerOwner) {
	this.providerOwner = providerOwner;
    }

    /**
     * Gets the technician owner.
     *
     * @return the technician owner
     */
    public Engineer getTechnicianOwner() {
	return technicianOwner;
    }

    /**
     * Sets the technician owner.
     *
     * @param technicianOwner
     *            the new technician owner
     */
    public void setTechnicianOwner(Engineer technicianOwner) {
	this.technicianOwner = technicianOwner;
    }

    /**
     * Gets the attribute that determine externalRefId.
     *
     * @return the attribute that determine externalRefId
     */
    public String getExternalRefId() {
	return externalRefId;
    }

    /**
     * Sets the attribute that determine externalRefId.
     *
     * @param externalRefId
     *            the new attribute that determine externalRefId
     */
    public void setExternalRefId(String externalRefId) {
	this.externalRefId = externalRefId;
    }

    /**
     * Gets the attribute that determine returnStatus.
     *
     * @return the attribute that determine returnStatus
     */
    public EnumMaterialReturnStatus getReturnStatus() {
	return returnStatus;
    }

    /**
     * Sets the attribute that determine returnStatus.
     *
     * @param returnStatus
     *            the new attribute that determine returnStatus
     */
    public void setReturnStatus(EnumMaterialReturnStatus returnStatus) {
	this.returnStatus = returnStatus;
    }

    /**
     * Gets the attribute that determine exist.
     *
     * @return the attribute that determine exist
     */
    public Boolean getExist() {
	return exist;
    }

    /**
     * Sets the attribute that determine exist.
     *
     * @param exist
     *            the new attribute that determine exist
     */
    public void setExist(Boolean exist) {
	this.exist = exist;
    }

    /**
     * Gets the technician owner.
     *
     * @return the technician owner
     */
    public Task getTask() {
	return task;
    }

    /**
     * Sets the technician owner.
     *
     * @param task
     *            the new technician owner
     */
    public void setTask(Task task) {
	this.task = task;
    }

    /**
     * Gets the description.
     *
     * @return the description
     */
    public String getCallId() {
	return callId;
    }

    /**
     * Sets the description.
     *
     * @param callId
     *            the new description
     */
    public void setCallId(String callId) {
	this.callId = callId;
    }

    /**
     * Gets the attribute that determine providerName.
     *
     * @return the attribute that determine providerName
     */
    public String getProviderName() {
	if (this.providerOwner != null && !(BooleanUtils.isTrue(providerOwner.getSupervisor()))) {
	    return this.providerOwner.getName();

	} else if (this.supervisorOwner != null) {
	    return supervisorOwner.getName();
	}
	return "";
    }

    /**
     * Sets the attribute that determine providerName.
     *
     * @param providerName
     *            the new attribute that determine providerName
     */
    public void setProviderName(String providerName) {
	this.providerName = providerName;
    }

    /**
     * Gets the material type category.
     *
     * @return the material type category
     */
    public MaterialTypeCategory getMaterialTypeCategory() {
	return materialTypeCategory;
    }

    /**
     * Sets the material type category.
     *
     * @param materialTypeCategory
     *            the new material type category
     */
    public void setMaterialTypeCategory(MaterialTypeCategory materialTypeCategory) {
	this.materialTypeCategory = materialTypeCategory;
    }

    /**
     * @return the identifier_1
     */
    public String getIdentifier_1() {
	return identifier_1;
    }

    /**
     * @param identifier_1
     *            the identifier_1 to set
     */
    public void setIdentifier_1(String identifier_1) {
	this.identifier_1 = identifier_1;
    }

    /**
     * @return the identifier_2
     */
    public String getIdentifier_2() {
	return identifier_2;
    }

    /**
     * @param identifier_2
     *            the identifier_2 to set
     */
    public void setIdentifier_2(String identifier_2) {
	this.identifier_2 = identifier_2;
    }

    /**
     * @return the identifier_3
     */
    public String getIdentifier_3() {
	return identifier_3;
    }

    /**
     * @param identifier_3
     *            the identifier_3 to set
     */
    public void setIdentifier_3(String identifier_3) {
	this.identifier_3 = identifier_3;
    }

    /**
     * @return the identifier_4
     */
    public String getIdentifier_4() {
	return identifier_4;
    }

    /**
     * @param identifier_4
     *            the identifier_4 to set
     */
    public void setIdentifier_4(String identifier_4) {
	this.identifier_4 = identifier_4;
    }

    /**
     * @return the identifier_5
     */
    public String getIdentifier_5() {
	return identifier_5;
    }

    /**
     * @param identifier_5
     *            the identifier_5 to set
     */
    public void setIdentifier_5(String identifier_5) {
	this.identifier_5 = identifier_5;
    }

    /**
     * @return the identifier_6
     */
    public String getIdentifier_6() {
	return identifier_6;
    }

    /**
     * @param identifier_6
     *            the identifier_6 to set
     */
    public void setIdentifier_6(String identifier_6) {
	this.identifier_6 = identifier_6;
    }

    /**
     * @return the identifier_7
     */
    public String getIdentifier_7() {
	return identifier_7;
    }

    /**
     * @param identifier_7
     *            the identifier_7 to set
     */
    public void setIdentifier_7(String identifier_7) {
	this.identifier_7 = identifier_7;
    }

    /**
     * @return the identifier_8
     */
    public String getIdentifier_8() {
	return identifier_8;
    }

    /**
     * @param identifier_8
     *            the identifier_8 to set
     */
    public void setIdentifier_8(String identifier_8) {
	this.identifier_8 = identifier_8;
    }

    /**
     * @return the identifier_9
     */
    public String getIdentifier_9() {
	return identifier_9;
    }

    /**
     * @param identifier_9
     *            the identifier_9 to set
     */
    public void setIdentifier_9(String identifier_9) {
	this.identifier_9 = identifier_9;
    }

    /**
     * Gets the provisioning action.
     *
     * @return the provisioningAction
     */
    public String getProvisioningAction() {
	return provisioningAction;
    }

    /**
     * Sets the provisioning action.
     *
     * @param provisioningAction
     *            the provisioningAction to set
     */
    public void setProvisioningAction(String provisioningAction) {
	this.provisioningAction = provisioningAction;
    }

    /**
     * Gets the provisioning comment.
     *
     * @return the provisioningComment
     */
    public String getProvisioningComment() {
	return provisioningComment;
    }

    /**
     * Sets the provisioning comment.
     *
     * @param provisioningComment
     *            the provisioningComment to set
     */
    public void setProvisioningComment(String provisioningComment) {
	this.provisioningComment = provisioningComment;
    }

    /**
     * Gets the provisioning status.
     *
     * @return the provisioningStatus
     */
    public String getProvisioningStatus() {
	return provisioningStatus;
    }

    /**
     * Sets the provisioning status.
     *
     * @param provisioningStatus
     *            the provisioningStatus to set
     */
    public void setProvisioningStatus(String provisioningStatus) {
	this.provisioningStatus = provisioningStatus;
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
     * @param material
     *            the new material
     */
    public void setMaterial(Material material) {
	this.material = material;
    }

    /**
     * Gets the invalid avalaible.
     *
     * @return the invalid avalaible
     */
    public Boolean getInvalidAvalaible() {
	return invalidAvalaible;
    }

    /**
     * Sets the invalid avalaible.
     *
     * @param invalidAvalaible
     *            the new invalid avalaible
     */
    public void setInvalidAvalaible(Boolean invalidAvalaible) {
	this.invalidAvalaible = invalidAvalaible;
    }

    /**
     * Gets the return status label to filter.
     *
     * @return the return status label to filter
     */
    public String getReturnStatusLabelToFilter() {
	this.returnStatusLabelToFilter = returnStatus == null ? "label_common_noStatus" : returnStatus.getLabel();
	return returnStatusLabelToFilter;
    }

    /**
     * Gets the owner name.
     *
     * @return the owner name
     */
    public String getOwnerName() {
	if (EnumMaterialOwner.WAREHOUSE_SUPERVISOR.equals(ownerType)) {
	    ownerName = supervisorOwner != null ? supervisorOwner.getName() : "";
	} else if (EnumMaterialOwner.PROVIDER.equals(ownerType)) {
	    ownerName = providerOwner != null ? providerOwner.getName() : "";
	} else {
	    ownerName = technicianOwner != null ? technicianOwner.getName() : "";
	}
	return ownerName;
    }

    /**
     * Sets the owner name.
     *
     * @param ownerName
     *            the new owner name
     */
    public void setOwnerName(String ownerName) {
	this.ownerName = ownerName;
    }

    /**
     * @return the provisionings
     */
    // public List<Provisioning> getProvisionings() {
    // return Provisionings;
    // }

    /**
     * @param provisionings
     *            the provisionings to set
     */
    // public void setProvisionings(List<Provisioning> provisionings) {
    // Provisionings = provisionings;
    // }

    /**
     * @return the taskServiceWhMaterials
     */
    // public List<TaskServiceWhMaterial> getTaskServiceWhMaterials() {
    // return TaskServiceWhMaterials;
    // }

    /**
     * @param taskServiceWhMaterials
     *            the taskServiceWhMaterials to set
     */
    // public void setTaskServiceWhMaterials(List<TaskServiceWhMaterial>
    // taskServiceWhMaterials) {
    // TaskServiceWhMaterials = taskServiceWhMaterials;
    // }

    /**
     * Gets the selected status to filter.
     *
     * @return the selected status to filter
     */
    public Long getSelectedStatusToFilter() {

	if (BooleanUtils.isTrue(getSelected())) {

	    if (BooleanUtils.isTrue(invalidAvalaible)) {
		selectedStatusToFilter = NumberUtils.LONG_MINUS_ONE;
	    } else {
		selectedStatusToFilter = NumberUtils.LONG_ZERO;
	    }

	} else {
	    selectedStatusToFilter = NumberUtils.LONG_ONE;
	}

	return selectedStatusToFilter;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.entity.EntityBase#clone()
     */
    public Object clone() {
	WarehouseMaterial warehouseMaterial = new WarehouseMaterial();

	warehouseMaterial.setId(this.id);
	warehouseMaterial.setCode(this.code);
	warehouseMaterial.setName(this.name);
	warehouseMaterial.setDescription(this.description);
	warehouseMaterial.setSerial(this.serial);
	warehouseMaterial.setType(this.type);
	warehouseMaterial.setMeasure(this.measure);
	warehouseMaterial.setAvailable(this.available);
	warehouseMaterial.setQuantity(this.quantity);
	warehouseMaterial.setMaterialStatus(this.materialStatus);
	warehouseMaterial.setOwnerType(this.ownerType);
	warehouseMaterial.setSupervisorOwner(this.supervisorOwner);
	warehouseMaterial.setProviderOwner(this.providerOwner);
	warehouseMaterial.setTechnicianOwner(this.technicianOwner);
	warehouseMaterial.setExternalRefId(this.externalRefId);
	warehouseMaterial.setReturnStatus(this.returnStatus);
	warehouseMaterial.setCallId(this.callId);
	warehouseMaterial.setTask(this.task);
	warehouseMaterial.setExist(this.exist);
	warehouseMaterial.setProviderName(this.providerName);
	warehouseMaterial.setMaterialTypeCategory(this.materialTypeCategory);
	warehouseMaterial.setMaterial(this.material);
	warehouseMaterial.setOwnerName(this.ownerName);
	warehouseMaterial.setStatus(this.status);
	warehouseMaterial.setIdentifier_1(this.identifier_1);
	warehouseMaterial.setIdentifier_2(this.identifier_2);
	warehouseMaterial.setIdentifier_3(this.identifier_3);
	warehouseMaterial.setIdentifier_4(this.identifier_4);
	warehouseMaterial.setIdentifier_5(this.identifier_5);
	warehouseMaterial.setIdentifier_6(this.identifier_6);
	warehouseMaterial.setIdentifier_7(this.identifier_7);
	warehouseMaterial.setIdentifier_8(this.identifier_8);
	warehouseMaterial.setIdentifier_9(this.identifier_9);

	return warehouseMaterial;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.entity.EntityBase#clone()
     */
    /**
     * Builds the new no serial.
     *
     * @param available
     *            the available
     * @return the warehouse material
     */
    public WarehouseMaterial buildNewNoSerial(Long available) {
	WarehouseMaterial warehouseMaterial = new WarehouseMaterial();

	warehouseMaterial.setCode(this.code);
	warehouseMaterial.setName(this.name);
	warehouseMaterial.setDescription(this.description);
	warehouseMaterial.setType(this.type);
	warehouseMaterial.setMeasure(this.measure);
	warehouseMaterial.setAvailable(available);
	warehouseMaterial.setQuantity(null);

	warehouseMaterial.setMaterialStatus(this.materialStatus);
	warehouseMaterial.setOwnerType(this.ownerType);
	warehouseMaterial.setSupervisorOwner(this.supervisorOwner);
	warehouseMaterial.setProviderOwner(this.providerOwner);
	warehouseMaterial.setTechnicianOwner(this.technicianOwner);
	warehouseMaterial.setProviderName(this.providerName);
	warehouseMaterial.setMaterialTypeCategory(this.materialTypeCategory);
	warehouseMaterial.setStatus(EnumStatus.ACTIVE);
	warehouseMaterial.setReturnStatus(this.returnStatus);

	return warehouseMaterial;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.entity.EntityBase#hashCode()
     */
    @Override
    public int hashCode() {
	final int prime = 31;
	int result = super.hashCode();
	result = prime * result + ((id == null) ? 0 : id.hashCode());
	return result;
    }

    /*
     * (non-Javadoc)
     * 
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
	WarehouseMaterial other = (WarehouseMaterial) obj;
	if (id == null) {
	    if (other.id != null)
		return false;
	} else if (!id.equals(other.id))
	    return false;
	return true;
    }

}
