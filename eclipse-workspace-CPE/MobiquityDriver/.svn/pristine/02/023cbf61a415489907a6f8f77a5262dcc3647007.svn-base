package hn.com.tigo.josm.mobiquity.executor;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CODIGO_ERROR;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.CODIGO_ERROR_REVERSION;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.ERROR_NO_RESPUESTA;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.LOGGER_TAG;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.MESSAGE_PARAM;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.REQUESTID_PARAM;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.RESPONSE_CODE_DRIVER_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.RESPONSE_CODE_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.RESPONSE_TEXT_DRIVER_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.RESPONSE_TEXT_OK;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.STRING_EMPTY;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.TXNID_PARAM;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.TXNSTATUS_PARAM;
import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.TYPE_PARAM;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.comviva.mfs.eig.sample.webservices.ReverseTransaction;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.driver.ReverseAbstractDriver;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.CommandResponseType;

/**
 * Class responsible for executing the Reverse operation invoking the web service.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @since Sep 7, 2017
 */
public class ReverseExecutor extends ReverseAbstractDriver<ReverseTransaction> {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(ReverseExecutor.class);

	/**
	 * Instantiates a new reverse executor.
	 *
	 * @param request the request
	 */
	public ReverseExecutor(final ReverseTransaction request) {
		super(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.mobiquity.driver.AbstractDriverBase#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = new TaskResponseType();
		ParameterArray arrayParam = new ParameterArray();
		try {
			String finalRequest = generarRequestReverse(request.getArg0());
			String respuesta = httpServiceWb.invoke(finalRequest, StandardCharsets.UTF_8);
			LOGGER.info(LOGGER_TAG + " Request: " + request.getArg0() + " Response: " + respuesta);
			CommandResponseType commandResponse = getReverseResponse(respuesta);
			String codigoRespuesta = STRING_EMPTY;
			String status = STRING_EMPTY;
			String mensajeRespuesta = STRING_EMPTY;
			String messageParam = STRING_EMPTY;
			if(commandResponse == null) {
				throw new Exception(ERROR_NO_RESPUESTA);
			}else{
				if(commandResponse.getTXNSTATUS().equals(RESPONSE_CODE_OK)) {
					status = RESPONSE_CODE_DRIVER_OK;
					codigoRespuesta = RESPONSE_CODE_DRIVER_OK;
					mensajeRespuesta = RESPONSE_TEXT_OK;
					messageParam = RESPONSE_TEXT_DRIVER_OK;
				}else{
					status = commandResponse.getTXNSTATUS();
					messageParam = commandResponse.getMESSAGE();
					codigoRespuesta = CODIGO_ERROR_REVERSION;
					mensajeRespuesta = commandResponse.getMESSAGE();
				}
				List<ParameterType> parametrosResponse = new ArrayList<>();
				parametrosResponse.addAll(generarParametroReverse(TYPE_PARAM, commandResponse.getTYPE()));
				parametrosResponse.addAll(generarParametroReverse(TXNSTATUS_PARAM, status));
				parametrosResponse.addAll(generarParametroReverse(TXNID_PARAM, commandResponse.getTXNID()));
				parametrosResponse.addAll(generarParametroReverse(MESSAGE_PARAM, messageParam));
				parametrosResponse.addAll(generarParametroReverse(REQUESTID_PARAM, commandResponse.getREQUESTID()));
				arrayParam.getParameter().addAll(parametrosResponse);
				response = createDriverToAdapterResponse(codigoRespuesta, mensajeRespuesta, arrayParam);
			}
		} catch (Exception e) {
			LOGGER.error(LOGGER_TAG + " Error parseando response: " + e.getMessage(), e);
			response.setResponseCode(CODIGO_ERROR);
			response.setResponseDescription(e.getMessage());
		}
		if(response.getResponseCode() != 0){
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(), String.valueOf(response.getResponseCode()), null);
		}
		return response;
	}
}
