package hn.com.tigo.josm.orchestrator.adapter.cbs;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * The CbsAdapteUtils class contains utilities methods for CBSAdapter.
 *
 * @author Joseph Cooper
 * @version 1.0
 * @since 21/10/2015
 */
public final class CbsAdapteUtils {

	/**
	 * This attribute will store an instance of log4j for CbsAdapter class.
	 */
	private static final Logger LOGGER = Logger.getLogger(CbsAdapteUtils.class);

	/**
	 * Instantiates a new cbs adapte utils.
	 */
	private CbsAdapteUtils() {

	}

	/**
	 * Convert amount expected by the service.
	 *
	 * @param montoOriginal            the monto original (Decimal)
	 * @return the amount converted to the format (d*)(f[6]).
	 * @throws AdapterException the adapter exception
	 */
	public static final long toServiceAmount(final String montoOriginal) throws AdapterException {
		long nuevoMonto = 0;
		if (montoOriginal.contains(CbsAdapterConstants.DECIMAL_SEPARATOR)) {
			String[] datosMonto = montoOriginal.split(Pattern.quote(CbsAdapterConstants.DECIMAL_SEPARATOR));
			String enteros = datosMonto[0];
			if (datosMonto.length > 0) {
				String decimales = datosMonto[1];
				int cantidadDecimales = decimales.length();
				String montoServicio = "";
				montoServicio = buildMontoServicio(enteros, decimales, cantidadDecimales);
				CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.AMOUNT_PARAM, montoServicio, Long.MAX_VALUE);
				nuevoMonto = Long.parseLong(montoServicio.toString());
			} else {
				CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.AMOUNT_PARAM, enteros, Long.MAX_VALUE);
				nuevoMonto = Long.parseLong(enteros);
			}
		} else {
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.AMOUNT_PARAM, montoOriginal, Long.MAX_VALUE);
			nuevoMonto = Long.parseLong(montoOriginal);
		}
		return nuevoMonto;
	}

	/**
	 * Builds the monto servicio.
	 *
	 * @param enteros
	 *            the enteros
	 * @param decimales
	 *            the decimales
	 * @param cantidadDecimales
	 *            the cantidad decimales
	 * @return the string
	 */
	private static String buildMontoServicio(String enteros, String decimales, int cantidadDecimales) {
		String montoServicio;
		if (cantidadDecimales == CbsAdapterConstants.DECIMAL_POSITIONS) {
			// VIENEN EXACTAMENTE 6 DIGITOS. DEJAR COMO ESTA
			montoServicio = enteros + decimales;
		} else if (cantidadDecimales < CbsAdapterConstants.DECIMAL_POSITIONS) {
			// VIENEN MENOS DE 6 DIGITOS, RELLENAR
			String decimalesServicio = "";
			for (int i = 0; i < (CbsAdapterConstants.DECIMAL_POSITIONS - cantidadDecimales); i++) {
				decimalesServicio = decimalesServicio + CbsAdapterConstants.CHARACTHER_TO_APPEND_AMOUNT;
			}
			montoServicio = enteros + decimales + decimalesServicio;
		} else {
			// VIENEN MÃ�S DE 6 DIGITOS, RECORTAR
			montoServicio = enteros + decimales.substring(0, CbsAdapterConstants.DECIMAL_POSITIONS);
		}
		return montoServicio;
	}

	/**
	 * Gets the parameter list by name.
	 *
	 * @param parameterName
	 *            the parameter name
	 * @param taskReq
	 *            the task req
	 * @param deleteToken
	 *            the delete token
	 * @return the parameter list by name
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static final List<ParameterFilter> getParameterListByName(final String parameterName,
			final TaskRequestType taskReq, final boolean deleteToken) throws AdapterException {
		final List<ParameterFilter> parametersFind = new ArrayList<ParameterFilter>();
		ParameterFilter filtered;
		for (ParameterType param : taskReq.getParameters().getParameter()) {
			if (param.getName() != null && param.getName().startsWith(parameterName) && param.getValue() != null) {
				filtered = new ParameterFilter();
				if (deleteToken) {
					filtered.setName(param.getName().replaceFirst(parameterName, CbsAdapterConstants.STRING_EMPTY));
					filtered.setToken(param.getName());
				} else {
					filtered.setToken(param.getName());
					filtered.setName(param.getName());
				}
				filtered.setValue(param.getValue());
				parametersFind.add(filtered);
			}
		}
		return parametersFind;
	}

	/**
	 * Gets the parameter list filtered.
	 *
	 * @param name
	 *            the name
	 * @param originalList
	 *            the original list
	 * @return the parameter list filtered
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static final List<ParameterFilter> getParameterListFiltered(final String name,
			final List<ParameterFilter> originalList) throws AdapterException {
		final List<ParameterFilter> parametersFind = new ArrayList<ParameterFilter>();
		ParameterFilter filtered;
		for (ParameterFilter param : originalList) {
			if (param.getToken() != null && param.getValue() != null) {
				if (param.getToken().startsWith(name)) {
					filtered = new ParameterFilter();
					filtered.setToken(param.getToken());
					filtered.setValue(param.getValue());
					parametersFind.add(filtered);
				}
			}
		}
		return parametersFind;
	}



	/**
	 * Validate parameter length.
	 *
	 * @param paramName
	 *            the param name
	 * @param paramValue
	 *            the param value
	 * @param paramSize
	 *            the param size
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void validateParameterLength(final String paramName, final String paramValue, final long paramSize)
			throws AdapterException {
		try {
			Long.parseLong(paramValue);
		} catch (NumberFormatException e) {
			final String msg = String.format("Maximum value is %s for %s parameter", paramSize, paramName);
			LOGGER.error(msg);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, msg);
		}		
	}
	
	/**
	 * Validate parameter length.
	 *
	 * @param paramName the param name
	 * @param paramValue the param value
	 * @param paramSize the param size
	 * @throws AdapterException the adapter exception
	 */
	public static void validateParameterLength(final String paramName, final String paramValue, final int paramSize)
			throws AdapterException {
		try {
			Integer.parseInt(paramValue);
		} catch (NumberFormatException e) {
			final String msg = String.format("Maximum value is %s for %s parameter", paramSize, paramName);
			LOGGER.error(msg);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, msg);
		}		
	}

}
