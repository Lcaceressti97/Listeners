package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.dto.CalendarDTO;
import com.millicom.rm.api.dto.CalendarIntervalDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.entity.business.CalendarInterval;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.sync.ISyncCalendarRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "syncCalendarBean")
public class SyncCalendarBean extends Synchronizer<Calendar> implements ISyncCalendarRemote {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseCreate(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Calendar convertResponseCreate(Calendar entity, SyncResponseDTO syncResponse) {
		entity.setKey(Long.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_KEY))));
		entity.setRevision( Integer.valueOf(String.valueOf(syncResponse.getParams().get(SyncParameterKey.RESPONSE_REVISION))) );
		entity.setIntervals(null);
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseEdit(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Calendar convertResponseEdit(Calendar entity, SyncResponseDTO syncResponse) {		
		entity.setIntervals(null);
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseDelete(com.millicom.rm.api.entity.EntityBase, com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Calendar convertResponseDelete(Calendar entity, SyncResponseDTO syncResponse) {		
		entity.setIntervals(null);
		return entity;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#convertResponseGet(com.millicom.rm.api.sync.dto.SyncResponseDTO)
	 */
	@Override
	public Calendar convertResponseGet(SyncResponseDTO syncResponse) {
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#getManagerPersistence()
	 */
	@Override
	public IManagerPersistence<Calendar> getManagerPersistence() {
		return HandlerLookupEjb.getCalendarManager();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsCreate(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsCreate(Calendar entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		
		CalendarDTO calendarDTO = new CalendarDTO();
		
		calendarDTO.setName(entity.getName());
		if(entity.getBaseCalendar() != null){
			if(entity.getBaseCalendar().getName() != null){
				calendarDTO.setBaseCalendarName(entity.getBaseCalendar().getName());
			}else{
				calendarDTO.setBaseCalendarName("");
			}
			
		}else{
			calendarDTO.setBaseCalendarName("");
		}
		
		calendarDTO.setBaseCalendar(entity.getBase()?"true":"false");
		
		calendarDTO.setUseCalendarTimeZone(entity.isUseCalendarTimeZone()?"true":"false");
		
		if(entity.getBase()){
			
			List<CalendarIntervalDTO> intervalList = new ArrayList<CalendarIntervalDTO>();
			
			for(CalendarInterval interval : entity.getIntervalsAux()){
				CalendarIntervalDTO intervalDTO = new CalendarIntervalDTO();
				intervalDTO.setType(interval.getType().getValue());
				
				java.util.Calendar calendar = java.util.Calendar.getInstance();
				calendar.setTime(interval.getTimeIntervalStart());
				
				StringBuilder formatDate = new StringBuilder();
				if(calendar.get(java.util.Calendar.HOUR_OF_DAY) < 10){
					formatDate.append("0");				
				}
				formatDate.append(calendar.get(java.util.Calendar.HOUR_OF_DAY));
				
				formatDate.append(":");
				
				if(calendar.get(java.util.Calendar.MINUTE) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.MINUTE));
				formatDate.append(":00");
				intervalDTO.setStartHour(formatDate.toString());
				
				formatDate = new StringBuilder();				
			
				calendar.setTime(interval.getTimeIntervalFinish());
				
				if(calendar.get(java.util.Calendar.HOUR_OF_DAY) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.HOUR_OF_DAY));
				
				formatDate.append(":");
				
				if(calendar.get(java.util.Calendar.MINUTE) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.MINUTE));
				
				formatDate.append(":00");
				intervalDTO.setFinishHour(formatDate.toString());
				
				intervalDTO.setDay(interval.getStartDay().getValue());
				
				intervalList.add(intervalDTO);
			}
			
			calendarDTO.setIntervals(intervalList);			
		}
		
		parameters.put(SyncParameterKey.CALENDAR_INFO, calendarDTO);
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsEdit(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsEdit(Calendar entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		
		CalendarDTO calendarDTO = new CalendarDTO();
		
		calendarDTO.setKey(String.valueOf(entity.getKey()));
		calendarDTO.setName(entity.getName());
		if(entity.getBaseCalendar() != null){
			if(entity.getBaseCalendar().getName() != null){
				calendarDTO.setBaseCalendarName(entity.getBaseCalendar().getName());
			}else{
				calendarDTO.setBaseCalendarName("");
			}
			
		}else{
			calendarDTO.setBaseCalendarName("");
		}
		
		calendarDTO.setBaseCalendar(entity.getBase()?"true":"false");
		
		calendarDTO.setUseCalendarTimeZone(entity.isUseCalendarTimeZone()?"true":"false");
		
		if(entity.getBase()){
			
			List<CalendarIntervalDTO> intervalList = new ArrayList<CalendarIntervalDTO>();
			
			for(CalendarInterval interval : entity.getIntervalsAux()){
				CalendarIntervalDTO intervalDTO = new CalendarIntervalDTO();
				intervalDTO.setType(interval.getType().getValue());
				
				StringBuilder formatDate = new StringBuilder();				
				java.util.Calendar calendar = java.util.Calendar.getInstance();
				calendar.setTime(interval.getTimeIntervalStart());
				
				if(calendar.get(java.util.Calendar.HOUR_OF_DAY) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.HOUR_OF_DAY));
				formatDate.append(":");
				if(calendar.get(java.util.Calendar.MINUTE) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.MINUTE));
				formatDate.append(":00");
				intervalDTO.setStartHour(formatDate.toString());
				
				formatDate = new StringBuilder();
				calendar.setTime(interval.getTimeIntervalFinish());
				if(calendar.get(java.util.Calendar.HOUR_OF_DAY) < 10){
					formatDate.append("0");
				}				
				formatDate.append(calendar.get(java.util.Calendar.HOUR_OF_DAY));
				formatDate.append(":");
				if(calendar.get(java.util.Calendar.MINUTE) < 10){
					formatDate.append("0");
				}
				formatDate.append(calendar.get(java.util.Calendar.MINUTE));
				formatDate.append(":00");
				intervalDTO.setFinishHour(formatDate.toString());
				
				intervalDTO.setDay(interval.getStartDay().getValue());
				
				intervalList.add(intervalDTO);
			}
			
			calendarDTO.setIntervals(intervalList);			
		}
		
		parameters.put(SyncParameterKey.CALENDAR_INFO, calendarDTO);
		
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsDelete(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsDelete(Calendar entity) {
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put(SyncParameterKey.KEY, String.valueOf(entity.getKey()));
		parameters.put(SyncParameterKey.CALENDAR_NAME, entity.getName());
		return parameters;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.sync.Synchronizer#populateParamsGet(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Map<String, Object> populateParamsGet(Calendar entity) {		
		return new HashMap<String, Object>();
	}
}
