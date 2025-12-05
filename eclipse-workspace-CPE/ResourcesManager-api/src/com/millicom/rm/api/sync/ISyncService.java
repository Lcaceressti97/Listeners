package com.millicom.rm.api.sync;

import java.util.List;
import java.util.Map;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;

/**
 * 
 * @author stefanini
 *
 */
public interface ISyncService {
	
	/**
	 * Creates an entity from a specified platform
	 * @param parameters
	 * @return
	 * @throws SyncActionException 
	 * @throws UnexpectedException 
	 * @throws SyncConnectionException 
	 */
	public SyncResponseDTO create(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException;
	
	/**
	 * Updates an entity from a specified platform
	 * @param parameters
	 * @return
	 * @throws SyncActionException 
	 * @throws SyncConnectionException 
	 * @throws UnexpectedException 
	 */
	public SyncResponseDTO edit(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException;
	
	
	/**
	 * @param parameters
	 * @return
	 * @throws SyncActionException
	 * @throws SyncConnectionException
	 * @throws UnexpectedException
	 */
	public SyncResponseDTO delete(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException;
	

	/**
	 * @param parameters
	 * @return
	 * @throws SyncActionException
	 * @throws SyncConnectionException
	 * @throws UnexpectedException
	 */
	public List<SyncResponseDTO> getData(Map<String, Object> parameters) throws SyncActionException, SyncConnectionException, UnexpectedException;
}
