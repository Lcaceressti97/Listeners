package hn.com.tigo.josm.mobiquity.driver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.log4j.Logger;

import com.comviva.mfs.eig.sample.webservices.ReverseTransaction;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.util.MobiquityConstants;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.CommandResponseType;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.HttpMobiquity;

/**
 * Class responsible for initializing the components needed to execute the Reverse method and handling the service response.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @param <T> the generic type
 * @since Sep 7, 2017
 */
public abstract class ReverseAbstractDriver<T> extends AbstractDriverBase {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(ReverseAbstractDriver.class);
	/** The request. */
	protected T request;
	/** The http service. */
	protected HttpMobiquity httpServiceWb;
	/** The Constant patternStatus. */
	private static Pattern patternStatus;
	/** The Constant patternMessage. */
	private static Pattern patternMessage;

	/**
	 * Instantiates a new reverse abstract driver.
	 *
	 * @param request the request
	 */
	public ReverseAbstractDriver(final T request) {
		this.request = request;
		try {
			patternStatus = Pattern.compile(MobiquityConstants.MATCH_STATUS_UPPER);
			patternMessage = Pattern.compile(MobiquityConstants.MATCH_MESSAGE_UPPER);
			messageFactory = MessageFactory.newInstance();
			documentFac = DocumentBuilderFactory.newInstance();
		} catch (SOAPException ex) {
			LOGGER.error(ex.getMessage(), ex);
		}
	}

	/**
	 * Creates the http service and properties necessary for invoking the service.
	 *
	 * @param endpoint the endpoint
	 * @param connectionTimeout the connection timeout
	 * @param requestTimeout the request timeout
	 */
	protected void createHttpService(final String endpoint, final int connectionTimeout, final int requestTimeout) {
		try {
			final Map<String, String> httpProperties = new HashMap<String, String>();
			httpProperties.put("Content-Type", "text/xml; charset=utf-8");
			httpProperties.put("com.sun.xml.ws.connect.timeout", String.valueOf(connectionTimeout));
			httpProperties.put("com.sun.xml.ws.request.timeout", String.valueOf(requestTimeout));
			httpProperties.put("Connection", "Keep-Alive");
			httpServiceWb = new HttpMobiquity(endpoint, httpProperties);
		} catch (SOAPException ex) {
			LOGGER.error("Error al crear ReverseHttpService: " + ex.getMessage(), ex);
		}
	}

	/**
	 * Method responsible for generating request for Reverse operation.
	 *
	 * @param request the request
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	protected String generarRequestReverse(final String request) throws AdapterException {
		com.comviva.mfs.eig.sample.webservices.ObjectFactory factory = new com.comviva.mfs.eig.sample.webservices.ObjectFactory();
		ReverseTransaction reverseRequest = factory.createReverseTransaction();
		reverseRequest.setArg0(request);
		return crearRequestHttp(reverseRequest);
	}

	/**
	 * Method responsible for parsing the response of the invocation of Reverse operation.
	 *
	 * @param respuesta the respuesta
	 * @return the reverse response
	 */
	protected CommandResponseType getReverseResponse(final String respuesta) {
		String output = StringEscapeUtils.unescapeXml(respuesta);
		String status = matchPattern(output, patternStatus);
		if(status == null) {
			patternStatus = Pattern.compile(MobiquityConstants.MATCH_STATUS_LOWER);
			status = matchPattern(output, patternStatus);
		}
		String message = matchPattern(output, patternMessage);
		if(message == null) {
			patternMessage = Pattern.compile(MobiquityConstants.MATCH_MESSAGE_LOWER);
			message = matchPattern(output, patternMessage);
		}
		Pattern pattern =  Pattern.compile(MobiquityConstants.MATCH_TYPE_UPPER);
		String type = matchPattern(output, pattern);
		if(type == null) {
			pattern = Pattern.compile(MobiquityConstants.MATCH_TYPE_LOWER);
			type = matchPattern(output, pattern);
		}
		pattern =  Pattern.compile(MobiquityConstants.MATCH_TXNID_UPPER);
		String txnId = matchPattern(output, pattern);
		if(txnId == null) {
			pattern = Pattern.compile(MobiquityConstants.MATCH_TXNID_LOWER);
			txnId = matchPattern(output, pattern);
		}
		pattern =  Pattern.compile(MobiquityConstants.MATCH_REQUESTID_UPPER);
		String requestId = matchPattern(output, pattern);
		if(requestId == null) {
			pattern = Pattern.compile(MobiquityConstants.MATCH_REQUESTID_LOWER);
			requestId = matchPattern(output, pattern);
		}
		CommandResponseType command = new CommandResponseType();
		command.setTXNSTATUS(status);
		command.setMESSAGE(message);
		command.setREQUESTID(requestId);
		command.setTXNID(txnId);
		command.setTYPE(type);
		return command;
	}

	/**
	 * Method responsible for generate the parameters list of the request or response for the invocation of Reverse operation.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the list
	 */
	protected List<ParameterType> generarParametroReverse(final String name, final String value) {
		List<ParameterType> parametros = new ArrayList<>();
		if(value != null){
			parametros.add(buildNewParameter(name, value));
		}
		return parametros;
	}
}
