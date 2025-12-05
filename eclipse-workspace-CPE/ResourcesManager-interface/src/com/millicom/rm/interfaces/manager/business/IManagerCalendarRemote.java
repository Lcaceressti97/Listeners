/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.io.Serializable;
import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerCalendarRemote extends IManagerPersistence<Calendar> {

	/**
	 * Gets all the base calendars
	 * @return
	 * @throws BasePersistenceException 
	 */
	public List<Calendar> getBaseCalendars() throws BasePersistenceException;
	
	/**
	 * Gets all the no base calendars
	 * @return
	 * @throws BasePersistenceException 
	 */
	public List<Calendar> getNoBaseCalendars() throws BasePersistenceException;
	
	/**
	 * Validates if a calendar's item is used by another calendar
	 * @param calendar
	 * @param item
	 * @param itemValue
	 * @return
	 * @throws BasePersistenceException
	 */
	Boolean existCalendarItem(Calendar calendar, String item, Serializable itemValue) throws BasePersistenceException;

	/**
	 * Gets a calendar by its name
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	Calendar getCalendarByName(String name) throws BasePersistenceException;

}
