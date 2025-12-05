package hn.com.tigo.josm.orchestrator.pretups.driver.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.pretups.driver.constants.PretupsConstantsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.dto.ValueDTO;
import hn.com.tigo.josm.orchestrator.pretups.driver.entity.ValueEntity;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.PretupsDirectTransferRequest;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class TransferPretupsOperation, makes use of the class PretupsDirectTransferRequest, 
 * creates a new transfer and generate the request.
 * 
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class TransferPretupsOperation extends AbstractDriver {

	/** Attribute that determine request. */
	private final PretupsDirectTransferRequest request;

	/**
	 * Instantiates a new transfer pretups operation.
	 *
	 * @param request
	 *            the request
	 */
	public TransferPretupsOperation(final PretupsDirectTransferRequest request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		try {
			final String requestStr = this.generateRequest().replaceAll("null", "");
			final String result = this.httpPretups.invoke(requestStr, StandardCharsets.UTF_8);
			final ParameterArray parameterArray = super.procesarRespuestaXMLAcreditacionUSSD(result);
			if (parameterArray.getParameter().size() > 0) {
				if (!"200".equals(parameterArray.getParameter().get(2).getValue())) {
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,
							parameterArray.getParameter().get(0).getValue(),
							parameterArray.getParameter().get(2).getValue(), null);
				}
			} else {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, PretupsConstantsDriver.ERROR_NO_DATA,
						PretupsConstantsDriver.CODE_ERROR, null);
			}
			return super.createResponse(0, "Success", parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
	}

	/**
	 * Generates an XML transfer request.
	 *
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String generateRequest() throws AdapterException {
		SessionBase sessionBase = null;
		try {
			sessionBase = this.serviceSession.getSessionBase(this.dataSource);
			final ValueEntity valueEntity = new ValueEntity(sessionBase);
			final ValueDTO dto = valueEntity.selectByValue(this.request.getExtSequenceName());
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
			xmlCommand.append(this.request.getExtprefix());
			xmlCommand.append(dto.getValue());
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
			xmlCommand.append("<REFNUMBER>");
			xmlCommand.append(this.request.getRefnumber());
			xmlCommand.append("</REFNUMBER>");
			xmlCommand.append(xmlCommand);
			xmlCommand.append("<PAYMENTDETAILS>");
			xmlCommand.append("<PAYMENTTYPE>");
			xmlCommand.append(this.request.getPaymentType());
			xmlCommand.append("</PAYMENTTYPE>");
			xmlCommand.append("<PAYMENTINSTNUMBER></PAYMENTINSTNUMBER>");
			xmlCommand.append("<PAYMENTDATE>");
			xmlCommand.append(this.request.getPaymentDate());
			xmlCommand.append("</PAYMENTDATE>");
			xmlCommand.append("</PAYMENTDETAILS>");
			xmlCommand.append("<REMARKS>");
			xmlCommand.append(this.request.getRemarks());
			xmlCommand.append("</REMARKS>");
			xmlCommand.append("</COMMAND>");
			return xmlCommand.toString();
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		} finally {
			try {
				if (sessionBase != null) {
					sessionBase.close();
				}
			} catch (PersistenceException e) {
				LOGGER.error(e.getMessage(), e);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
			}
		}
	}

}
