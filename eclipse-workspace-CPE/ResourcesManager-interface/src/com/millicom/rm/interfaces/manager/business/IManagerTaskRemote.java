/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.dto.RestrictionsDto;
import com.millicom.rm.entity.dto.TaskDTO;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * IManagerTaskRemote.
 *
 * @author stefanini
 */
@Remote
public interface IManagerTaskRemote extends IManagerPersistence<Task> {

	/**
	 * Gets the task by call id.
	 *
	 * @param callId
	 *            the call id
	 * @return the task by call id
	 */
	Task getTaskByCallId(String callId);

	/**
	 * Builds the restrictions.
	 *
	 * @param taskFilter
	 *            the task filter
	 * @param searchEngineerSelectedList
	 *            the search engineer selected list
	 * @param provider
	 *            the provider
	 * @param providerType
	 *            the provider type
	 * @param userProvider
	 *            the user provider
	 * @param typeIds
	 *            the type ids
	 * @return the restrictions dto
	 */
	RestrictionsDto buildRestrictions(TaskDTO taskFilter,
			List<Long> searchEngineerSelectedList, Provider provider,
			EnumProviderType providerType, Provider userProvider,
			List<Long> typeIds);

	/**
	 * Gets the data for async report.
	 *
	 * @param restrictions
	 *            the restrictions
	 * @param params
	 *            the params
	 * @return the data for async report
	 */
	List<Task> getDataForAsyncReport(List<String> restrictions,
			Map<String, Object> params);

}
