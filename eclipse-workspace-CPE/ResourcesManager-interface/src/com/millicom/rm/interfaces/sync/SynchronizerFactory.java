package com.millicom.rm.interfaces.sync;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;


/**
 * @author gquinones
 *
 */
public class SynchronizerFactory {
	
	/**
	 * 
	 */
	private static SynchronizerFactory instance;
	
	/**
	 * 
	 */
	private SynchronizerFactory(){
		
	}
	
	/**
	 * @return
	 */
	public static SynchronizerFactory getInstance(){
		if(instance == null){
			instance = new SynchronizerFactory();
		}
		return instance;
	}
	
	/**
	 * @param sync
	 * @return
	 */
	public ISynchronizer<?> getSynchronizer(EnumDataSync sync){
		
		switch (sync) {
		
		case SYNC_TASK_TYPE_CATEGORY:			
			return HandlerLookupEjb.getSyncTaskTypeCategory();
			
		case SYNC_TASK_TYPE:
			return HandlerLookupEjb.getSyncTaskType();
			
		case SYNC_CLOSING_REASON:
			return HandlerLookupEjb.getSyncClosingReason();
			
		case SYNC_SKILL:
			return HandlerLookupEjb.getSyncSkill();
			
		case SYNC_AREA:
			return HandlerLookupEjb.getSyncArea();
			
		case SYNC_REGION:
			return HandlerLookupEjb.getSyncRegion();
			
		case SYNC_DISTRICT:
			return HandlerLookupEjb.getSyncDisctrict();
			
		case SYNC_TASK_STATUS:
			return HandlerLookupEjb.getSyncTaskStatus();
			
		case SYNC_CONTRACT_TYPE:
			return HandlerLookupEjb.getSyncContractType();
			
		case SYNC_NON_AVAILABILITY_TYPE:
			return HandlerLookupEjb.getSyncNonAvailabilityType();
			
		case SYNC_ENGINEER:
			return HandlerLookupEjb.getSyncEngineer();
			
		case SYNC_CALENDAR:
			return HandlerLookupEjb.getSyncCalendar();
			
		case SYNC_LABOR_TYPE:
			return HandlerLookupEjb.getSyncLaborType();
			
		case SYNC_TASK_TYPE_MATERIAL:
			return HandlerLookupEjb.getSyncTaskTypeMaterial();
			
		case SYNC_ENGINEER_TYPE:
			return HandlerLookupEjb.getSyncEngineerType();
		
		default:
			return null;
		}		
	}

}
