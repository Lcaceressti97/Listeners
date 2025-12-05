package hn.com.tigo.josm.orchestrator.pretups.driver.core;

import java.io.StringReader;

import org.apache.log4j.Logger;
import org.xml.sax.InputSource;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.Xml;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * This class provides the necessary context and methods to execute the tasks for the PretupsDriver.
 * 
 *
 * @author erick.rapalo
 * @version 2.0.0
 * @see
 * @since 7/08/2018 09:44:53 AM 2018
 */
public abstract class AbstractDriver {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine httpPretups. */
	protected HttpPretups httpPretups;

	/** Attribute that determine the service session. */
	protected ServiceSession serviceSession;

	/** Attribute that determine dataSource. */
	protected String dataSource;

	/**
	 * Creates the response object.
	 * 
	 * @param responseCode
	 *            the response code
	 * @param responseDescription
	 *            the response description
	 * @param param
	 *            the buildParameterArray
	 * @return the task response type
	 */
	protected TaskResponseType createResponse(final int responseCode, final String responseDescription,
			final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	/**
	 * Procesar respuesta XML acreditacion USSD.
	 *
	 * @param resultado
	 *            the resultado
	 * @return the parameter array
	 * @throws AdapterException
	 */
	protected ParameterArray procesarRespuestaXMLAcreditacionUSSD(final String resultado) throws AdapterException {
		final ParameterArray parameterArray = new ParameterArray();
		final String newResultado = resultado
				.replace("<!DOCTYPE COMMAND PUBLIC \"-//Ocam//DTD XML Command 1.0//EN\" \"xml/command.dtd\">", "");

		final Xml doc = new Xml(new InputSource(new StringReader(newResultado)), "COMMAND");
		final String respuestaTrama = "MESSAGE_RETURN=" + doc.child("MESSAGE").content() + "&TXNID_RETURN="
				+ doc.child("TXNID").content() + "&TXNSTATUS_RETURN=" + doc.child("TXNSTATUS").content();

		final String[] responseArray = respuestaTrama.trim().split("&");
		for (int i = 0; i <= responseArray.length - 1; i++) {
			final String[] arrResult = responseArray[i].trim().split("=");
			final ParameterType parameterTypeReq = new ParameterType();
			if (arrResult.length >= 2) {
				parameterTypeReq.setName(arrResult[0].toString().trim());
				parameterTypeReq.setValue(arrResult[1].toString().trim());
				parameterArray.getParameter().add(parameterTypeReq);
			} else {
				parameterTypeReq.setName(arrResult[0].toString().trim());
				parameterTypeReq.setValue("");
				parameterArray.getParameter().add(parameterTypeReq);
			}
		}
		return parameterArray;
	}

	/**
	 * Execute.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Generate request.
	 *
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected abstract String generateRequest() throws AdapterException;

	/**
	 * Sets the http pretups.
	 *
	 * @param httpPretups
	 *            the new http pretups
	 */
	public void setHttpPretups(HttpPretups httpPretups) {
		this.httpPretups = httpPretups;
	}

	/**
	 * Sets the service session.
	 *
	 * @param serviceSession
	 *            the new service session
	 */
	public void setServiceSession(ServiceSession serviceSession) {
		this.serviceSession = serviceSession;
	}

	/**
	 * Sets the data source.
	 *
	 * @param dataSource
	 *            the new data source
	 */
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}

}
