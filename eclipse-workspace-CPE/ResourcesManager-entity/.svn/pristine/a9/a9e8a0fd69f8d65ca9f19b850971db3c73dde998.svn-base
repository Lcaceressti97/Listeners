package com.millicom.rm.entity.enums;

import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.WarehouseMaterial;

/**
 * EnumAsyncReportClasses.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 19-sep-2016 21:18:59 2016
 */
public enum EnumAsyncReportClasses {
	

	/** Attribute that determine LABOR_REPORT_TASK. */
	LABOR_REPORT_TASK(new Class<?>[]{Task.class},"task.callId,task.customer"),

	/** Attribute that determine LABOR_REPORT_TASK_TYPE. */
	LABOR_REPORT_TASK_TYPE(new Class<?>[]{Task.class,TaskType.class},"task.taskType.name"),

	/** Attribute that determine LABOR_REPORT_LABOR_TYPE. */
	LABOR_REPORT_LABOR_TYPE(new Class<?>[]{LaborType.class},"laborType.code,laborType.description"),
	

	/** Attribute that determine WAREHOUSEMATERIAL_REPORT_TASK. */
	WAREHOUSEMATERIAL_REPORT_TASK(new Class<?>[]{Task.class},"task.callId,task.customer"),
	

	/** Attribute that determine WAREHOUSEMATERIAL_REPORT_TASK_TYPE. */
	WAREHOUSEMATERIAL_REPORT_TASK_TYPE(new Class<?>[]{Task.class,TaskType.class},"task.taskType.name"),
	
	
	/** Attribute that determine SHIPPING_CONTRACTOR_TECHNICIAN_WAREHOUSEMATERIAL. */
	SHIPPING_CONTRACTOR_TECHNICIAN_WAREHOUSEMATERIAL(new Class<?>[]{WarehouseMaterial.class},"warehouseMaterial.code,warehouseMaterial.type,warehouseMaterial.name,warehouseMaterial.description,warehouseMaterial.serial,warehouseMaterial.materialStatus,warehouseMaterial.returnStatus");


	/** Attribute that determine value. */
	private Class<?>[] fieldClassPath;
	
	/** Attribute that determine attributeNames. */
	private String attributeNames;


	/**
	 * Instantiates a new enum async report status.
	 *
	 * @param fieldClassPath the field class path
	 * @param attributeNames the attribute names
	 */
	EnumAsyncReportClasses(Class<?>[] fieldClassPath,String attributeNames) {
		this.fieldClassPath = fieldClassPath;
		this.attributeNames = attributeNames;
	}


	/**
	 * Gets the field class path.
	 *
	 * @return the field class path
	 */
	public Class<?>[] getFieldClassPath() {
		return fieldClassPath;
	}


	/**
	 * Gets the attribute names.
	 *
	 * @return the attribute names
	 */
	public String getAttributeNames() {
		return attributeNames;
	}
	
	/**
	 * Gets the class.
	 *
	 * @param atributeName the atribute name
	 * @return the class
	 */
	public static Class<?>[] getClass(String atributeName) {
		if (LABOR_REPORT_TASK.attributeNames.contains(atributeName)) {
			return LABOR_REPORT_TASK.fieldClassPath;
		}
		
		if (LABOR_REPORT_TASK_TYPE.attributeNames.contains(atributeName)) {
			return LABOR_REPORT_TASK_TYPE.fieldClassPath;
		}
		
		if (LABOR_REPORT_LABOR_TYPE.attributeNames.contains(atributeName)) {
			return LABOR_REPORT_LABOR_TYPE.fieldClassPath;
		}
		
		if (WAREHOUSEMATERIAL_REPORT_TASK.attributeNames.contains(atributeName)) {
			return LABOR_REPORT_TASK.fieldClassPath;
		}
		
		if (WAREHOUSEMATERIAL_REPORT_TASK_TYPE.attributeNames.contains(atributeName)) {
			return LABOR_REPORT_TASK.fieldClassPath;
		}
		
		if (SHIPPING_CONTRACTOR_TECHNICIAN_WAREHOUSEMATERIAL.attributeNames.contains(atributeName)) {
			return SHIPPING_CONTRACTOR_TECHNICIAN_WAREHOUSEMATERIAL.fieldClassPath;
		}
		
		return new Class[0];
	
	}
}
