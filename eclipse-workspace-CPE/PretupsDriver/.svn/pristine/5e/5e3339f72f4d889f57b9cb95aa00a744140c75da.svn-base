package hn.com.tigo.josm.orchestrator.pretups.driver.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.pretups.driver.constants.PretupsConstantsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.ApplyRechargeRequest;

/**
 * This class ApplyRechargeOperation, makes use of the class ApplyRechargeRequest, 
 * to do an application recharge operation.
 * 
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class ApplyRechargeOperation extends AbstractDriver {

	/** Attribute that determine request. */
	private final ApplyRechargeRequest request;

	/**
	 * Instantiates a new apply recharge operation.
	 *
	 * @param request the request
	 */
	public ApplyRechargeOperation(final ApplyRechargeRequest request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		int code = 0;
		String description = null;
		try {
			final String requestStr = this.generateRequest().replaceAll("null", "");
			final String result = this.httpPretups.invoke(requestStr, StandardCharsets.UTF_8);
			int tnxStatusStartIndex = result.indexOf(PretupsConstantsDriver.TNXSTATUS_START_TAG);
			if (tnxStatusStartIndex >= 0) {
				// REVISANDO TNXSTATUS
				tnxStatusStartIndex = tnxStatusStartIndex
						+ PretupsConstantsDriver.TNXSTATUS_START_TAG.length();
				final int tnxStatusEndIndex = result.indexOf(PretupsConstantsDriver.TNXSTATUS_END_TAG);
				final String tnxStatus = result.substring(tnxStatusStartIndex, tnxStatusEndIndex);
				if (tnxStatus.equals(PretupsConstantsDriver.TNXSTATUS_SUCCESS)) {
					// TRANSACCION EXITOSA
					int indexStart = result.indexOf(PretupsConstantsDriver.APPLY_RECHARGE_MESSAGE_START_TAG);
					if (indexStart >= 0) {
						// OBTENIENDO EL VALOR DEL TAG MESSAGE
						code = PretupsConstantsDriver.SUCCESS_CODE;
						indexStart = indexStart + PretupsConstantsDriver.APPLY_RECHARGE_MESSAGE_START_TAG.length();
						int indexEnd = result.indexOf(PretupsConstantsDriver.APPLY_RECHARGE_MESSAGE_END_TAG);
						final String message = result.substring(indexStart, indexEnd);
						description = message;
					} else {
						// TAG MESSAGE NO ENCONTRADO
						code = PretupsConstantsDriver.ERROR_CODE_NO_TAG;
						description = PretupsConstantsDriver.APPLY_RECHARGE_ERROR_NO_TAG;
					}
					// GENERANDO RESPUESTA FINAL
					return super.createResponse(code, description, null);
				} else {
					// TRANSACCION EN ERROR
					String errorMessage = String.format(PretupsConstantsDriver.ERROR_MESSAGE_TNXSTATUS,
							tnxStatus);
					throw new AdapterException(PretupsConstantsDriver.ERROR_CODE_TNXSTATUS,
							errorMessage);
				}
			} else {
				// LANZANDO ERROR POR NO ENCONTRAR EL TNXSTATUS EN LA RESPUESTA
				throw new AdapterException(PretupsConstantsDriver.ERROR_CODE_NO_TAG,
						PretupsConstantsDriver.TNXSTATUS_ERROR);
			}
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver#generateRequest()
	 */
	@Override
	protected String generateRequest() throws AdapterException {
		final StringBuilder xmlCommand = new StringBuilder(PretupsConstantsDriver.XML_HEADER);
		xmlCommand.append(PretupsConstantsDriver.XML_APPLY_RECHARGE_BODY);
		return String.format(xmlCommand.toString(), request.getType(), request.getDate(), request.getExtnwCode(),
				request.getMsisdn(), request.getPin(), request.getLoginId(), request.getPassword(),
				request.getExtCode(), request.getExtRefNum(), request.getMsisdn2(), request.getAmount(),
				request.getSelector(), request.getLanguage1(), request.getLanguage2());
	}

}
