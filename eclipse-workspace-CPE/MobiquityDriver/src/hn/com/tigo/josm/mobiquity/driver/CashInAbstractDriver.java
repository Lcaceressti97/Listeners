package hn.com.tigo.josm.mobiquity.driver;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.log4j.Logger;

import com.comviva.mfs.eig.sample.webservices.CashIN;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.core.MobiquityCashInRequest;
import hn.com.tigo.josm.mobiquity.util.MobiquityConstants;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.HttpMobiquity;

/**
 * Class responsible for initializing the components needed to execute the cashIn method and handling the service response.
 *
 * @author Joseph Cooper (kcooper@hngsystems.com)
 * @version 1.0.0
 * @param <T> the generic type
 * @since Sep 7, 2017
 */
public abstract class CashInAbstractDriver<T> extends AbstractDriverBase {
	/** The logger. */
	private static final Logger LOGGER = Logger.getLogger(CashInAbstractDriver.class);
	/** The request. */
	protected T request;
	/** The http service. */
	protected HttpMobiquity httpServiceWb;
	/** The Constant patternStatus. */
	private static Pattern patternStatus;
	/** The Constant patternMessage. */
	private static Pattern patternMessage;

	/**
	 * Instantiates a new cash in abstract driver.
	 *
	 * @param request the request
	 */
	public CashInAbstractDriver(final T request) {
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
			LOGGER.error("Error al crear CashInHttpService: " + ex.getMessage(), ex);
		}
	}

	/**
	 * Method responsible for generating request for CashIn operation.
	 *
	 * @param request the request
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	protected String generarRequestCashIn(final MobiquityCashInRequest request) throws AdapterException {
		com.comviva.mfs.eig.sample.webservices.ObjectFactory factory = new com.comviva.mfs.eig.sample.webservices.ObjectFactory();
		CashIN cashInRequest = factory.createCashIN();
		String argCashIn = obtenerRequestStringCashIn(request);
		cashInRequest.setArg0(argCashIn);
		return crearRequestHttp(cashInRequest);
	}

	/**
	 * Method responsible to get string the request for Cashin.
	 *
	 * @param request the request
	 * @return the string
	 */
	private String obtenerRequestStringCashIn(final MobiquityCashInRequest request) {
		String argCashIn = "";
		if (request != null) {
			try {
				argCashIn = "<COMMAND>"
						+ "<TYPE>" + request.getType()+ "</TYPE>"
						+ "<MSISDN>" + request.getMsisdn()+ "</MSISDN>"
						+ "<MSISDN2>" + request.getMsisdn2()+ "</MSISDN2>"
						+ "<MSISDN3>" + request.getMsisdn3()+ "</MSISDN3>"
						+ "<REQUESTORID>" + request.getRequestorId()+ "</REQUESTORID>"
						+ "<AMOUNT>" + request.getAmount()+ "</AMOUNT>"
						+ "<PIN>" + request.getPin()+ "</PIN>"
						+ "</COMMAND>";

			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
		return argCashIn;
	}

	/**
	 * Method responsible for parsing the response of the invocation of CashIn operation.
	 *
	 * @param xmlStr the xml str
	 * @return the task response type
	 */
	protected TaskResponseType generateResponse(String xmlStr) {
		String output = StringEscapeUtils.unescapeXml(xmlStr);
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
		int statusCode = parseStatusCode(status);
		return createResponse(statusCode, message, null);
	}
}
