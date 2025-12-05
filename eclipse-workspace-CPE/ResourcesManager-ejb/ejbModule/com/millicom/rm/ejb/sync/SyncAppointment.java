package com.millicom.rm.ejb.sync;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.dto.RequestGetAvailabilityAppointmentDTO;
import com.millicom.rm.api.dto.ResponseAvailabilityAppointmentDTO;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.sync.client.AppointmentService;


public class SyncAppointment {
	
	/**
	 * The logger
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(SyncAppointment.class);

	
	/**
	 * @return
	 * @throws SynchronizationException
	 */
	private Map<String, Object> getServiceSyncParameters() throws SynchronizationException {
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		ServiceSync serviceSync = null;
		List<ServiceParamSync> listServiceParamSync = null;
		
		try {
			serviceSync = HandlerLookupEjb.getServiceSyncManager().findById(EnumDataSync.SYNC_GET_APPOINTMENT.getId());
			listServiceParamSync = HandlerLookupEjb.getServiceParamSyncManager().getListServiceParamsSync(EnumDataSync.SYNC_GET_APPOINTMENT.getId());
		} catch (BasePersistenceException e) {
			logger.error("Error getting synchronization service data", e);
			throw new SynchronizationException("Error getting synchronization service data");
		}
		
		if(serviceSync == null){
			logger.error("Synchronization service not found id=" + EnumDataSync.SYNC_GET_APPOINTMENT.getId());
			throw new SynchronizationException("Synchronization service not found id=" + EnumDataSync.SYNC_GET_APPOINTMENT.getId());
		}
		
		if(listServiceParamSync != null) {
			for(ServiceParamSync paramSync : listServiceParamSync) {
				params.put(paramSync.getName(), paramSync.getValue());							
			}
		}
		return params;
	}
	
	

	public List<ResponseAvailabilityAppointmentDTO> getAppointments(RequestGetAvailabilityAppointmentDTO requestAppointmentDTO) throws SynchronizationException  {
		
		Map<String, Object> params = new HashMap<String, Object>();
		
		AppointmentService appointmentService = new AppointmentService();
		
		List<ResponseAvailabilityAppointmentDTO> listResponseDTO = new ArrayList<ResponseAvailabilityAppointmentDTO>();
		
		try {
			params = getServiceSyncParameters();
			
			params.put(SyncParameterKey.APPOINTMENT_DTO, requestAppointmentDTO);
			listResponseDTO = appointmentService.getAppointmentAvailability(params);
		} catch (SynchronizationException e) {
			logger.error("Error ", e);
		} catch (SyncActionException e) {
			logger.error("Error synchronization, error invoking la operation get data:", e);
			throw new SynchronizationException(e.getMessage(), e);
		} catch (SyncConnectionException e) {
			logger.error("Error synchronization, error connecting to the service", e);
			throw new SynchronizationException(e.getMessage(), e);
		} catch (UnexpectedException e) {
			logger.error("Error synchronization, error unexpected ", e);
			throw new SynchronizationException(e.getMessage(), e);
		}
		
		return listResponseDTO;
		
	}
	
}
