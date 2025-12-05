package com.millicom.rm.ejb.manager.async;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.async.AsynchronousReport;
import com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote;

/**
 * ManagerAsyncReportBean.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-jun-2016 15:10:41 2016
 */
@Stateless(mappedName = "managerAsyncReportBean")
public class ManagerAsyncReportBean extends ManagerPersistence<AsynchronousReport> implements IManagerAsynchronousReportRemote {

	/** The serialVersionUID attribute. */
	private static final long serialVersionUID = 1L;

	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerAsyncReportBean.class);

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
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote#disable(com.millicom.rm.entity.async.AsynchronousReport)
	 */
	public AsynchronousReport disable(AsynchronousReport entity) throws BasePersistenceException{
		entity.setStatus(EnumStatus.INACTIVE);
		return super.update(entity, Boolean.TRUE, Boolean.TRUE);
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map, java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public DataQueryPage<AsynchronousReport> getDataPage(Map<String, Object> queryParams,
			List<String> restrictions, List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("id");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<AsynchronousReport> registers = super.loadDataPage(queryParams, restrictions,
				sortFields, firstResult, pageSize,fullRecords);

		return registers;
	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote#findLastRegister()
	 */
	public AsynchronousReport findLastRegister() throws BasePersistenceException {
		 Long id = null;
		try {
			 id = (Long) getEntityManager().createNativeQuery("SELECT MAX(ID) FROM RM_ASYNC_REPORT").getSingleResult();
			return (AsynchronousReport) getEntityManager().find(ReflectionUtil.getTypeSuperClass(this), id);
		} catch (Exception ex) {
			logger.error("Error consulting the las AsynchronousReport register",ex);
			throw new BasePersistenceException("Error consulting the entity " + ReflectionUtil.getTypeSuperClass(this)
					+ " with the ID=" + id, ex);
		}
	}
}
