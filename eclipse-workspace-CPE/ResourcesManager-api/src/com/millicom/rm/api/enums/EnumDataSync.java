package com.millicom.rm.api.enums;

/**
 * 
 * @author stefanini
 *
 */
public enum EnumDataSync {
	
	SYNC_TASK_TYPE_CATEGORY(1L),
	SYNC_TASK_TYPE(2L),
	SYNC_CLOSING_REASON(3L),
	SYNC_SKILL(4L),	
	SYNC_AREA(5L),
	SYNC_REGION(6L),
	SYNC_DISTRICT(7L),
	SYNC_TASK_STATUS(8L),
	SYNC_CONTRACT_TYPE(9L),
	SYNC_NON_AVAILABILITY_TYPE(10L),	
	SYNC_ENGINEER(11L),
	SYNC_CALENDAR(12L),
	SYNC_LABOR_TYPE(13L),
	SYNC_MATERIAL(14L),
	SYNC_TASK_TYPE_MATERIAL(15L),
	SYNC_SHIPPING_TECHNICIAN(16L),
	SYNC_MATERIAL_TYPE_CATEGORY(17L),
	SYNC_MATERIAL_TYPE(18L),
	SYNC_GET_APPOINTMENT(19L),
	SYNC_PROCESS_TASK_EX(20L),
	SYNC_ENGINEER_TYPE(21L);
	
	/**
	 * 
	 */
	private Long id;
	
	/**
	 * @param id
	 */
	private EnumDataSync(Long id){
		this.id = id;
	}

	/**
	 * @return
	 */
	public Long getId() {
		return id;
	}

}
