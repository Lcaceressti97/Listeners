package hn.com.tigo.amsys.operations;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.amsys.core.AbstractDBDriver;
import hn.com.tigo.amsys.manager.AmsysManager;
import hn.com.tigo.amsys.manager.dto.DataDTO;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.AmsysContractRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class obtains from the data obtained from the database: 
 * Servicio, Cliente, IdProducto.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see 
 * @since 05-14-2018 10:33:38 AM 2018
 */
public class GetContractsOperation extends AbstractDBDriver {

	/** Attribute that determine request. */
	private final AmsysContractRequest request;

	/**
	 * Instantiates a new gets the contracts operation.
	 *
	 * @param request the request
	 */
	public GetContractsOperation(final AmsysContractRequest request) {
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
			final List<DataDTO> result = manager.getData(this.request.getServicio(), this.request.getIdProducto(),
					this.request.getCliente(), this.withSchema);

			if (result.isEmpty()) {
				LOGGER.info(AmsysConstantsDriver.RESPONSE_TOKEN + AmsysConstantsDriver.MSJJSONERROR);
				return createResponse(AmsysConstantsDriver.CODE_ERROR, AmsysConstantsDriver.MSJJSONERROR, null);
			}

			final String json = objectFactoryCache.getObjectMapper().writeValueAsString(result);
			LOGGER.info(AmsysConstantsDriver.RESPONSE_TOKEN + json);
			arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.JSONRESPONSE, json));
			return createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL,
					arrayParam);

		} catch (PersistenceException | JsonProcessingException e) {
			LOGGER.error(AmsysConstantsDriver.LOW_PROCESS_METHOD + AmsysConstantsDriver.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			closeSessionBase(sessionBase);
		}
	}

}
