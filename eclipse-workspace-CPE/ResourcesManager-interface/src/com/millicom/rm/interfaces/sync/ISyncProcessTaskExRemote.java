package com.millicom.rm.interfaces.sync;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.dto.ResponseAvailabilityAppointmentDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.entity.dto.GetAppointmentsDTO;
import com.millicom.rm.entity.dto.ProcessTaskExDTO;

@Remote
public interface ISyncProcessTaskExRemote {

	/**
	 * @param task
	 * @return
	 * @throws SynchronizationException
	 */
	public String createTask(ProcessTaskExDTO task) throws SynchronizationException;
	
	/**
	 * @param task
	 * @return
	 * @throws SynchronizationException
	 */
	public String editTask(ProcessTaskExDTO task) throws SynchronizationException;
	
	/**
	 * @param task
	 * @return
	 * @throws SynchronizationException
	 */
	public String cancelTask(ProcessTaskExDTO task) throws SynchronizationException;
	
	/**
	 * @param requestAppointmentDTO
	 * @throws SynchronizationException
	 */
	List<ResponseAvailabilityAppointmentDTO> getAppointments(GetAppointmentsDTO data)
			 throws SynchronizationException, BasePersistenceException;
	
}
