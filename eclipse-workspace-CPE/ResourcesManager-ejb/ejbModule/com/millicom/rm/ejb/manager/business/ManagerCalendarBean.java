/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.entity.business.CalendarInterval;
import com.millicom.rm.interfaces.manager.business.IManagerCalendarRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerCalendarBean")
public class ManagerCalendarBean extends ManagerPersistence<Calendar> implements
		IManagerCalendarRemote {
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerCalendarBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.business.managers.IManagerCalendarRemote#
	 * getBaseCalendars()
	 */
	@Override
	public List<Calendar> getBaseCalendars() throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT calendar ");
		query.append("FROM Calendar calendar ");
		query.append("WHERE calendar.base = 1 ");
		query.append("AND calendar.status = :STATUS ");
		query.append("ORDER BY calendar.name");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the base calendar getBaseCalendars()", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.business.managers.IManagerCalendarRemote#
	 * existCalendarItem(com.millicom.rm.entity.business.Calendar,
	 * java.lang.String, java.lang.Object)
	 */
	@Override
	public Boolean existCalendarItem(Calendar calendar, String item, Serializable itemValue) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT calendar ");
		query.append("FROM Calendar calendar ");
		query.append("WHERE calendar.");
		query.append(item);
		query.append("= :CALENDAR_ITEM ");
		query.append("AND calendar.status = :STATUS ");

		if (calendar.getId() != null) {
			query.append("AND calendar.id <> :CALENDAR_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("CALENDAR_ITEM", itemValue);
		params.put("STATUS", EnumStatus.ACTIVE);

		if (calendar.getId() != null) {
			params.put("CALENDAR_ID", calendar.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the calendar existCalendarItem(" + calendar + ")", ex);
			throw ex;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerCalendarRemote#getNoBaseCalendars()
	 */
	@Override
	public List<Calendar> getNoBaseCalendars() throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT calendar ");
		query.append("FROM Calendar calendar ");
		query.append("WHERE calendar.base = 0 ");
		query.append("AND calendar.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the base calendar getBaseCalendars()", ex);
			throw ex;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Calendar update(Calendar entity) throws BasePersistenceException {
		List<CalendarInterval> intervals = new ArrayList<CalendarInterval>();		
		if(entity.getIntervalsAux() != null && !entity.getIntervalsAux().isEmpty()){
			intervals.addAll(entity.getIntervalsAux());			
		}
		entity = super.update(entity);
		entity.setIntervalsAux(intervals);
		
		
		return entity;
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerCalendarRemote#getCalendarByName()
	 */
	@Override
	public Calendar getCalendarByName(String name) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT calendar ");
		query.append("FROM Calendar calendar ");
		query.append("WHERE calendar.name = :CALENDAR_NAME ");
		query.append("AND calendar.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("CALENDAR_NAME", name);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the calendar by its name", ex);
			throw ex;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public DataQueryPage<Calendar> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<Calendar> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}

}
