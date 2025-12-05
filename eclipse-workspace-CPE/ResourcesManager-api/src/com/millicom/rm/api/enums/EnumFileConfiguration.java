package com.millicom.rm.api.enums;

public enum EnumFileConfiguration {
	
	CALENDAR_FILE_CONFIG("calendarFileConfig"),
	CLOSING_REASON_FILE_CONFIG("closingReasonFileConfig"),
	ENGINEER_FILE_CONFIG("engineerFileConfig"),
	LOCATION_FILE_CONFIG("locationFileConfig"),
	NODE_FILE_CONFIG("nodeFileConfig"),
	PROVIDER_FILE_CONFIG("providerFileConfig"),
	SKILL_FILE_CONFIG("skillFileConfig"),
	TASK_TYPE_FILE_CONFIG("taskTypeFileConfig"),
	TASK_TYPE_CATG_FILE_CONFIG("taskTypeCatgFileConfig"),
	MATERIAL_FILE_CONFIG("materialFileConfig"),
	WAREHOUSE_MATERIAL_FILE_CONFIG("warehouseMaterialFileConfig");
	
	private String nameFileConfig;
	
	EnumFileConfiguration(String nameFileConfig){
		this.nameFileConfig = nameFileConfig;
	}

	public String getNameFileConfig() {
		return nameFileConfig;
	}
}
