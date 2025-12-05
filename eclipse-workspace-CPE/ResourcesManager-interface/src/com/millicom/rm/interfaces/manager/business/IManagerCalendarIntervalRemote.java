/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.CalendarInterval;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerCalendarIntervalRemote extends IManagerPersistence<CalendarInterval> {

	/**
	 * Gets the interval of the base calendar according to its id
	 * @param calendarId
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<CalendarInterval> getIntervalByCalendarId(Long calendarId) throws BasePersistenceException;

}
