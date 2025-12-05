package hn.com.tigo.amsys.operations;

import hn.com.tigo.amsys.core.AbstractDBDriver;
import hn.com.tigo.amsys.manager.AmsysManager;
import hn.com.tigo.amsys.manager.dto.TagDTO;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.AmsysTagRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class obtains from the data obtained from the database: 
 * Pais, Cliente; generates exception by not obtaining data.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see 
 * @since 05-14-2018 10:37:30 AM 2018
 */

public class GetTagOperation extends AbstractDBDriver {

	/** Attribute that determine request. */
	private final AmsysTagRequest request;

	/**
	 * Instantiates a new gets the tag operation.
	 *
	 * @param request the request
	 */
	public GetTagOperation(final AmsysTagRequest request) {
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
			final TagDTO result = manager.getTag(this.request.getPais(), this.request.getCliente());
			
			if (result == null) {
				LOGGER.info(AmsysConstantsDriver.RESPONSE_TOKEN + AmsysConstantsDriver.MSJJSONERROR);
				return createResponse(AmsysConstantsDriver.CODE_ERROR, AmsysConstantsDriver.MSJJSONERROR, null);
			}
			
			LOGGER.info(AmsysConstantsDriver.RESPONSE_TOKEN + result.getTag());
			arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.TAGRESPONSE, result.getTag()));
			return createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL,
					arrayParam);

		} catch (PersistenceException e) {
			LOGGER.error(AmsysConstantsDriver.LOW_PROCESS_METHOD + AmsysConstantsDriver.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			closeSessionBase(this.sessionBase);
		}
	}

}
