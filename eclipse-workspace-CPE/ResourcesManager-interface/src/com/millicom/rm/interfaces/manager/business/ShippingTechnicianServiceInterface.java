/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.Map;

import javax.ejb.Local;

import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;

/**
 * @author Administrador
 *
 */
@Local
public interface ShippingTechnicianServiceInterface {

	SyncResponseDTO updateQuantityInStock(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException;
	
    SyncResponseDTO sendMaterialsToTechnician(Map<String, Object> parameters)
	    throws SyncActionException, SyncConnectionException, UnexpectedException;
}
