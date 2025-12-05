package hn.com.tigo.josm.orchestrator.pretups.driver.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.PretupsUSSDRequest;

/**
 * This class AcreditPretupsOperation, makes use of the class PretupsUSSDRequest,
 *  to make the operation of the application for the USSD Credit
 *
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class AcreditPretupsOperation extends AbstractDriver {

	/** Attribute that determine request. */
	private final PretupsUSSDRequest request;

	/**
	 * Instantiates a new acredit pretups operation.
	 *
	 * @param request
	 *            the request
	 */
	public AcreditPretupsOperation(final PretupsUSSDRequest request) {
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
			final ParameterArray parameterArray = super.procesarRespuestaXMLAcreditacionUSSD(result);
			if (parameterArray.getParameter().size() > 0) {
				if ("0".equals(parameterArray.getParameter().get(2).getValue())) {
					description = "Success";
				} else {
					code = 1;
					description = "Error";
				}
			} else {
				code = 1;
				description = "Error";
			}
			
			return super.createResponse(code, description, parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 */
	protected String generateRequest() {
		final StringBuilder xmlCommand = new StringBuilder();
		xmlCommand.append("<?xml version=\"1.0\"?>");
		xmlCommand.append("<!DOCTYPE COMMAND PUBLIC \"-//Ocam//DTD XML Command1.0//EN\"\"xml/command.dtd\">");
		xmlCommand.append("<COMMAND>");
		xmlCommand.append("<TYPE>");
		xmlCommand.append(this.request.getType());
		xmlCommand.append("</TYPE>");
		xmlCommand.append("<EXTNWCODE>");
		xmlCommand.append(this.request.getExtnwCode());
		xmlCommand.append("</EXTNWCODE>");
		xmlCommand.append("<MSISDN>");
		xmlCommand.append(this.request.getMsisdn());
		xmlCommand.append("</MSISDN>");
		xmlCommand.append("<PIN></PIN>");
		xmlCommand.append("<EXTCODE>");
		xmlCommand.append(this.request.getExtCode());
		xmlCommand.append("</EXTCODE>");
		xmlCommand.append("<EXTTXNNUMBER>");
		xmlCommand.append(this.request.getExtTxnNumber());
		xmlCommand.append("</EXTTXNNUMBER>");
		xmlCommand.append("<EXTTXNDATE>");
		xmlCommand.append(this.request.getExtTxnDate());
		xmlCommand.append("</EXTTXNDATE>");
		xmlCommand.append("<PRODUCTS>");
		xmlCommand.append("<PRODUCTCODE>");
		xmlCommand.append(this.request.getProductCode());
		xmlCommand.append("</PRODUCTCODE>");
		xmlCommand.append("<QTY>");
		xmlCommand.append(this.request.getQty());
		xmlCommand.append("</QTY>");
		xmlCommand.append("</PRODUCTS>");
		xmlCommand.append("<TRFCATEGORY>");
		xmlCommand.append(this.request.getTrfCategory());
		xmlCommand.append("</TRFCATEGORY>");
		if (this.request.getRefNumberenable() == 1) {
			xmlCommand.append("<REFNUMBER>");
			xmlCommand.append(this.request.getRefnumber());
			xmlCommand.append("</REFNUMBER>");
		}
		xmlCommand.append("<PAYMENTDETAILS>");
		xmlCommand.append("<PAYMENTTYPE>");
		xmlCommand.append(this.request.getPaymentType());
		xmlCommand.append("</PAYMENTTYPE>");
		xmlCommand.append("<PAYMENTINSTNUMBER></PAYMENTINSTNUMBER>");
		xmlCommand.append("<PAYMENTDATE>");
		xmlCommand.append(this.request.getPaymentDate());
		xmlCommand.append("</PAYMENTDATE>");
		xmlCommand.append("</PAYMENTDETAILS>");
		if (this.request.getRemarksanable() == 1) {
			xmlCommand.append("<REMARKS>");
			xmlCommand.append(this.request.getRemarks());
			xmlCommand.append("</REMARKS>");
		}
		xmlCommand.append("</COMMAND>");
		return xmlCommand.toString();
	}

}
