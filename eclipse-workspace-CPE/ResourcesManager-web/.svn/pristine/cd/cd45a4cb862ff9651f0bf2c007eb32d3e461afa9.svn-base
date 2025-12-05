/*
 * Classname: HandlerEnumValues
 * @version 3.4.1 4/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.handler;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumActionPersistence;
import com.millicom.rm.api.enums.EnumAsyncReportType;
import com.millicom.rm.api.enums.EnumAuthMode;
import com.millicom.rm.api.enums.EnumDataType;
import com.millicom.rm.api.enums.EnumDay;
import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.enums.EnumExecutionStatusJob;
import com.millicom.rm.api.enums.EnumExecutionType;
import com.millicom.rm.api.enums.EnumFileConfigType;
import com.millicom.rm.api.enums.EnumFileFormat;
import com.millicom.rm.api.enums.EnumIntervalType;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialReturnStatus;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumMeasureTime;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.EnumTaskErrorStatus;
import com.millicom.rm.api.enums.EnumWorkOrderRegistrationType;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.entity.enums.EnumPriority;

/**
 * The Class HandlerEnumValues.
 */
@ManagedBean(name = "handlerEnumValues")
@ViewScoped
public class HandlerEnumValues implements Serializable {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 1L;

    /**
     * The Constant TECHNICIAN_MATERIAL_STATUS_LIST.
     */
    public static final List<EnumMaterialStatus> TECHNICIAN_MATERIAL_STATUS_LIST = Arrays.asList(
	    EnumMaterialStatus.ACCEPTED, EnumMaterialStatus.RECOVERED, EnumMaterialStatus.DEFECTIVE,
	    EnumMaterialStatus.STOLEN);

    /**
     * The Constant PROVIDER_MATERIAL_STATUS_LIST.
     */
    public static final List<EnumMaterialStatus> PROVIDER_MATERIAL_STATUS_LIST = Arrays.asList(
	    EnumMaterialStatus.ACCEPTED, EnumMaterialStatus.RETURNED, EnumMaterialStatus.RECOVERED,
	    EnumMaterialStatus.DEFECTIVE, EnumMaterialStatus.STOLEN, EnumMaterialStatus.REJECTED);

    /**
     * The Constant SUPERVISOR_MATERIAL_STATUS_LIST.
     */
    public static final List<EnumMaterialStatus> SUPERVISOR_MATERIAL_STATUS_LIST = Arrays
	    .asList(EnumMaterialStatus.REJECTED, EnumMaterialStatus.RETURNED, EnumMaterialStatus.NEW);

    /**
     * Gets the status.
     *
     * @return the status
     */
    public EnumStatus[] getStatus() {
	return EnumStatus.values();
    }

    /**
     * Gets the day.
     *
     * @return the day
     */
    public EnumDay[] getDay() {
	return EnumDay.values();
    }

    /**
     * Gets the priority.
     *
     * @return the priority
     */
    public EnumPriority[] getPriority() {
	return EnumPriority.values();
    }

    /**
     * Gets the interval type.
     *
     * @return the interval type
     */
    public EnumIntervalType[] getIntervalType() {
	return EnumIntervalType.values();
    }

    /**
     * Gets the execution status.
     *
     * @return the execution status
     */
    public EnumExecutionStatus[] getExecutionStatus() {
	return EnumExecutionStatus.values();
    }

    /**
     * Gets the execution type.
     *
     * @return the execution type
     */
    public EnumExecutionType[] getExecutionType() {
	return EnumExecutionType.values();
    }

    /**
     * Gets the measure time.
     *
     * @return the measure time
     */
    public EnumMeasureTime[] getMeasureTime() {
	return EnumMeasureTime.values();
    }

    /**
     * Gets the execution status job.
     *
     * @return the execution status job
     */
    public EnumExecutionStatusJob[] getExecutionStatusJob() {
	return EnumExecutionStatusJob.values();
    }

    /**
     * Gets the file format.
     *
     * @return the file format
     */
    public EnumFileFormat[] getFileFormat() {
	return EnumFileFormat.values();
    }

    /**
     * Gets the auth mode.
     *
     * @return the auth mode
     */
    public EnumAuthMode[] getAuthMode() {
	return EnumAuthMode.values();
    }

    /**
     * Gets the file config type.
     *
     * @return the file config type
     */
    public EnumFileConfigType[] getFileConfigType() {
	return EnumFileConfigType.values();
    }

    /**
     * Gets the data type.
     *
     * @return the data type
     */
    public EnumDataType[] getDataType() {
	return EnumDataType.values();
    }

    /**
     * Gets the task error status.
     *
     * @return the task error status
     */
    public EnumTaskErrorStatus[] getTaskErrorStatus() {
	return EnumTaskErrorStatus.values();
    }

    /**
     * Gets the type action.
     *
     * @return the type action
     */
    public EnumActionPersistence[] getTypeAction() {
	return EnumActionPersistence.values();
    }

    /**
     * Gets the async report type.
     *
     * @return the async report type
     */
    public EnumAsyncReportType[] getAsyncReportType() {
	return EnumAsyncReportType.values();
    }

    /**
     * Gets the enum material type.
     *
     * @return the enum material type
     */
    public EnumMaterialType[] getEnumMaterialType() {
	return EnumMaterialType.values();
    }

    /**
     * Gets the enum measure.
     *
     * @return the enum measure
     */
    public EnumMeasure[] getEnumMeasure() {
	return EnumMeasure.values();
    }

    /**
     * Gets the enum material status.
     *
     * @return the enum material status
     */
    public EnumMaterialStatus[] getEnumMaterialStatus() {
	return EnumMaterialStatus.values();
    }

    /**
     * Gets the enum material owner.
     *
     * @return the enum material owner
     */
    public EnumMaterialOwner[] getEnumMaterialOwner() {
	return EnumMaterialOwner.values();
    }

    /**
     * Gets the enum material return status.
     *
     * @return the enum material return status
     */
    public EnumMaterialReturnStatus[] getEnumMaterialReturnStatus() {
	return EnumMaterialReturnStatus.values();
    }

    /**
     * Gets the material type category.
     *
     * @return the material type category
     */
    public MaterialTypeCategory[] getMaterialTypeCategory() {
	return MaterialTypeCategory.values();
    }

    /**
     * Gets the enum work order registration type.
     *
     * @return the enum work order registration type
     */
    public EnumWorkOrderRegistrationType[] getEnumWorkOrderRegistrationType() {
	return EnumWorkOrderRegistrationType.values();
    }

    /**
     * Gets the supervisor material status.
     *
     * @return the supervisor material status
     */
    public EnumMaterialStatus[] getSupervisorMaterialStatus() {
	return SUPERVISOR_MATERIAL_STATUS_LIST.toArray(new EnumMaterialStatus[SUPERVISOR_MATERIAL_STATUS_LIST.size()]);
    }

    /**
     * Gets the provider material status.
     *
     * @return the provider material status
     */
    public EnumMaterialStatus[] getProviderMaterialStatus() {
	return PROVIDER_MATERIAL_STATUS_LIST.toArray(new EnumMaterialStatus[PROVIDER_MATERIAL_STATUS_LIST.size()]);
    }

    /**
     * Gets the technician material status.
     *
     * @return the technician material status
     */
    public EnumMaterialStatus[] getTechnicianMaterialStatus() {
	return TECHNICIAN_MATERIAL_STATUS_LIST.toArray(new EnumMaterialStatus[TECHNICIAN_MATERIAL_STATUS_LIST.size()]);
    }

    /**
     * Gets the material status for material report.
     *
     * @return the material status for material report
     */
    public EnumMaterialStatus[] getMaterialStatusForMaterialReport() {
	return EnumMaterialStatus.getMaterialStatusForMaterialReport();
    }
}
