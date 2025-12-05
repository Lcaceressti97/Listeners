package com.millicom.rm.interfaces.audit;

import java.io.Serializable;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMRequest;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMResponse;

/**
 * IReExecuteRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 03-may-2016 1:01:55 2016
 */
@Remote
public interface IReExecuteRemote extends Serializable {

	/**
	 * Search records from outgoing messages into CLIC database through
	 * re-xecute service.
	 *
	 * @param request
	 *            the request
	 * @return the re execute om response
	 * @throws UnexpectedException
	 *             the unexpected exception
	 */
	ReExecuteOMResponse searchRecords(ReExecuteOMRequest request) throws UnexpectedException;

	/**
	 * Re execute registers. Update the outgoing messages status into CLIC
	 * database through re-xecute service.
	 *
	 * @param request
	 *            the request
	 * @return the re execute om response
	 * @throws UnexpectedException
	 *             the unexpected exception
	 */
	ReExecuteOMResponse reExecuteRegisters(ReExecuteOMRequest request) throws UnexpectedException;

	/**
	 * Validate system parameter.
	 *
	 * @param systemParametersMap
	 *            the system parameters map
	 * @param singleParameter
	 *            the single parameter
	 * @param singleParamName
	 *            the single param name
	 * @throws ValidationException
	 *             the validation exception
	 */
	void validateSystemParameter(Map<String, SystemParameter> systemParametersMap,
			SystemParameter singleParameter, String singleParamName) throws ValidationException;

}
