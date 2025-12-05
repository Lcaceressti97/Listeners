package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.CalendarInterval;
import com.millicom.rm.interfaces.manager.business.IManagerCalendarIntervalRemote;

/**
 * Session Bean implementation class ManagerCalendarIntervalBean
 * @author stefanini
 */
@Stateless(mappedName = "managerCalendarIntervalBean")
public class ManagerCalendarIntervalBean extends ManagerPersistence<CalendarInterval> implements IManagerCalendarIntervalRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerCalendarIntervalBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	/**
     * Default constructor. 
     */
    public ManagerCalendarIntervalBean() {
        super();
    }

    /*
     * (non-Javadoc)
     * @see com.millicom.rm.interfaces.manager.business.IManagerCalendarIntervalRemote#getIntervalByCalendarId(java.lang.Long)
     */
	@Override
	public List<CalendarInterval> getIntervalByCalendarId(Long calendarId) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT interval ");
		query.append("FROM CalendarInterval interval ");
		query.append("WHERE interval.calendar.id = :ID_CALENDAR ");
		query.append("AND interval.status = :STATUS ");
		query.append("AND interval.calendar.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ID_CALENDAR", calendarId);
		params.put("STATUS", EnumStatus.ACTIVE);		
		
		try {
			List<CalendarInterval> indexList = getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
			if(indexList != null){
				for(int i = 0; i<indexList.size(); i++){
					indexList.get(i).setIndex(i);
				}
			}			
			return indexList;
					
		} catch (BasePersistenceException ex) {
			logger.error(
					"Error getting the intervals's calendar getIntervalByCalendarId("
							+ calendarId + ")", ex);
			throw ex;
		}
	}

}
