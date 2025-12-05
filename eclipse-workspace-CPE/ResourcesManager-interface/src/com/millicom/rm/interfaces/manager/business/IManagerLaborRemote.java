package com.millicom.rm.interfaces.manager.business;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * ILaborReportRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-sep-2016 18:55:47 2016
 */
@Remote
public interface IManagerLaborRemote extends IManagerPersistence<Labor> {

	
	/**
	 * Search work order labors.
	 *
	 * @param task the task
	 * @return the list
	 */
	List<Labor> searchWorkOrderLabors(Task task);
	
	/**
	 * Search labor type by task type category.
	 *
	 * @param task the task
	 * @return the list
	 */
	List<LaborType> searchLaborTypeByTaskTypeCategory(Task task);

	/**
	 * Gets the labor count.
	 *
	 * @param params the params
	 * @param limit the limit
	 * @return the labor count
	 * @throws SQLException the SQL exception
	 */
	Integer getLaborCount(Map<String, Object> params, Long limit) throws SQLException;

	/**
	 * Search labor data.
	 *
	 * @param params the params
	 * @return the list
	 * @throws SQLException the SQL exception
	 */
	List<Labor> searchLaborData(Map<String, Object> params) throws SQLException;
}
