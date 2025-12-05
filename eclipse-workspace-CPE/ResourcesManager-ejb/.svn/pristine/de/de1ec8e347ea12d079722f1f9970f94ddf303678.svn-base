package com.millicom.rm.ejb.manager.business;

import java.util.Iterator;
import java.util.Map;

import javax.ejb.Stateless;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.SPNames;
import com.millicom.rm.api.webservices.util.WebServiceFactory;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.audit.IReExecuteRemote;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMRequest;
import com.millicom.rm.ws.reexecute.service.ReExecuteOMResponse;
import com.millicom.rm.ws.reexecute.service.ReexecuteOutgoingMessagesWS;

/**
 * ManagerReExecuteBean.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 27-abr-2016 14:19:06 2016
 */
@Stateless(mappedName = "reExecuteBean")
public class ManagerReExecuteBean implements IReExecuteRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger LOGGER = RMLoggerFactory.getLogger(ManagerReExecuteBean.class);

	/** Attribute that determine managerSystemParameter. */
	private IManagerSystemParameterRemote managerSystemParameter = HandlerLookupEjb
			.getSystemParameterManager();

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.audit.IReExecuteRemote#searchRecords(com.millicom
	 * .rm.ws.reexecute.service.ReExecuteOMRequest)
	 */
	@Override
	public ReExecuteOMResponse searchRecords(ReExecuteOMRequest request) throws UnexpectedException {

		ReExecuteOMResponse response = new ReExecuteOMResponse();

		try {

			ReexecuteOutgoingMessagesWS port = getRomPort();
			response = port.searchMesssages(request);

		} catch (BasePersistenceException e) {
			LOGGER.error("Error searching outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		} catch (ValidationException e) {
			LOGGER.error("Error searching outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		} catch (Exception e) {
			LOGGER.error("Error searching outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.audit.IReExecuteRemote#reExecuteRegisters(
	 * com.millicom.rm.ws.reexecute.service.ReExecuteOMRequest)
	 */
	@Override
	public ReExecuteOMResponse reExecuteRegisters(ReExecuteOMRequest request) throws UnexpectedException {
		ReExecuteOMResponse response = new ReExecuteOMResponse();

		try {

			ReexecuteOutgoingMessagesWS port = getRomPort();
			response = port.updateMessageStatus(request);

		} catch (BasePersistenceException e) {
			LOGGER.error("Error updating outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		} catch (ValidationException e) {
			LOGGER.error("Error updating outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		} catch (Exception e) {
			LOGGER.error("Error updating outgoing messages", e);
			throw new UnexpectedException(e.getMessage());
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.audit.IReExecuteRemote#validateSystemParameter
	 * (com.millicom.rm.entity.security.SystemParameter[])
	 */
	@SuppressWarnings("rawtypes")
	public void validateSystemParameter(Map<String, SystemParameter> systemParametersMap,
			SystemParameter singleParameter, String singleParamName) throws ValidationException {

		if (systemParametersMap != null) {

			Iterator it = systemParametersMap.entrySet().iterator();
			while (it.hasNext()) {
				Map.Entry pair = (Map.Entry) it.next();

				if (pair.getValue() == null || ((SystemParameter) pair.getValue()).getValue() == null) {

					LOGGER.error("Error, Check the system parameters");
					throw new ValidationException(KeyMessages.ERROR_RE_EXCUTE_SERVICE_MISSING_PARAMETER+pair.getKey());
				}
			}
		} else {
			if (singleParameter == null || singleParameter.getValue() == null) {
				LOGGER.error("Error, Check the system parameters");
				throw new ValidationException(KeyMessages.ERROR_RE_EXCUTE_SERVICE_MISSING_PARAMETER+singleParamName);
			}
		}

	}

	/**
	 * Gets the rom port.
	 *
	 * @return the rom port
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 * @throws ValidationException
	 *             the validation exception
	 */
	private ReexecuteOutgoingMessagesWS getRomPort() throws BasePersistenceException, ValidationException {

		SystemParameter serviceUrl;
		ReexecuteOutgoingMessagesWS port = null;
		try {
			serviceUrl = managerSystemParameter.getSystemParameter(EnumSystemParameterName.RE_EXECUTE_OM_SERVICE_URL);
			validateSystemParameter(null,serviceUrl,SPNames.RE_EXECUTE_OM_SERVICE_URL);
			port = WebServiceFactory.getPortRom(serviceUrl.getValue());

		} catch (BasePersistenceException e) {
			LOGGER.error("Error updating outgoing messages", e);
			throw e;
		} catch (ValidationException e) {
			LOGGER.error("Error updating outgoing messages", e);
			throw e;
		}

		return port;
	}

}
