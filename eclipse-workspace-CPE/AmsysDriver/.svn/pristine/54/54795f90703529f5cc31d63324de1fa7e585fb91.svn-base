package hn.com.tigo.amsys.operations;

import hn.com.tigo.amsys.core.AbstractDBDriver;
import hn.com.tigo.amsys.manager.AmsysManager;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.AmsysLogRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * This class create response with the Amsys controllers constans
 * generates exception.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see 
 * @since 05-14-2018 08:50:01 AM 2018
 */
public class LogRechargeOperation extends AbstractDBDriver {

	/** Attribute that determine request. */
	private final AmsysLogRequest request;

	/**
	 * Instantiates a new log recharge operation.
	 *
	 * @param request the request
	 */
	public LogRechargeOperation(final AmsysLogRequest request) {
		super();
		this.request = request;
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.amsys.core.AbstractDBDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		try {
			final ParameterArray arrayParam = new ParameterArray();
			final AmsysManager manager = new AmsysManager(this.sessionBase);
			if (!manager.insertLog(this.request)) {
				return createResponse(AmsysConstantsDriver.CODE_ERROR, AmsysConstantsDriver.MSJJSONERROR, null);
			}
			arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.TAGRESPONSE, "0"));
			return createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL,
					arrayParam);

		} finally {
			closeSessionBase(this.sessionBase);
		}
	}

}
