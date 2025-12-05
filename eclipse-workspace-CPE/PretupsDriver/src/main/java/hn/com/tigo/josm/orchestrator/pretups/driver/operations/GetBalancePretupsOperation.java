package hn.com.tigo.josm.orchestrator.pretups.driver.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.pretups.driver.constants.PretupsConstantsDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.pretups.driver.request.GetBalancePretupsRequest;

/**
 * GetBalancePretupsOperation class, makes use of the GetBalancePretupsRequest class,
 * Make a balance inquiry before performing a Simcard Prepaid Activation.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 01-09-2019 04:00:34 PM 2019
 */
public class GetBalancePretupsOperation extends AbstractDriver {

	/** Attribute that determine request. */
	private final GetBalancePretupsRequest request;

	/**
	 * Instantiates a new gets the balance pretups operation.
	 *
	 * @param request the request
	 */
	public GetBalancePretupsOperation(final GetBalancePretupsRequest request) {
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
				
				tnxStatusStartIndex = tnxStatusStartIndex + PretupsConstantsDriver.TNXSTATUS_START_TAG.length();
				final int tnxStatusEndIndex = result.indexOf(PretupsConstantsDriver.TNXSTATUS_END_TAG);
				final String tnxStatus = result.substring(tnxStatusStartIndex, tnxStatusEndIndex);
				if (tnxStatus.equals(PretupsConstantsDriver.TNXSTATUS_SUCCESS)) {
					
						code = PretupsConstantsDriver.SUCCESS_CODE;
						description = PretupsConstantsDriver.OPERATION_SUCCESSFULLY;
					
						ParameterArray param = new ParameterArray();
						
						ParameterType parameterTnxStatus = new ParameterType();
						parameterTnxStatus.setName(PretupsConstantsDriver.PARAMETER_TNXSTATUS);
						parameterTnxStatus.setValue(tnxStatus);
							
	                    ParameterType parameterType = new ParameterType();
						
						int typeStart = result.indexOf(PretupsConstantsDriver.TYPE_START_TAG);
						typeStart = typeStart + PretupsConstantsDriver.TYPE_START_TAG.length();
						int typeEnd = result.indexOf(PretupsConstantsDriver.TYPE_END_TAG);
						String valueType = result.substring(typeStart, typeEnd);
						
						parameterType.setName(PretupsConstantsDriver.PARAMETER_TYPE);
						parameterType.setValue(valueType);
						
						ParameterType parameterDate = new ParameterType();
						int dateStart = result.indexOf(PretupsConstantsDriver.DATE_START_TAG);
						dateStart = dateStart + PretupsConstantsDriver.DATE_START_TAG.length();
						int dateEnd = result.indexOf(PretupsConstantsDriver.DATE_END_TAG);
						String valueDate = result.substring(dateStart, dateEnd);
						
						parameterDate.setName(PretupsConstantsDriver.PARAMETER_DATE);
						parameterDate.setValue(valueDate);
						
						ParameterType parameterExtrefnum = new ParameterType();
						int extrefnumStart = result.indexOf(PretupsConstantsDriver.EXTREFNUM_START_TAG);
						extrefnumStart = extrefnumStart + PretupsConstantsDriver.EXTREFNUM_START_TAG.length();
						int extrefnumEnd = result.indexOf(PretupsConstantsDriver.EXTREFNUM_END_TAG);
						String valueExtrefnum = result.substring(extrefnumStart, extrefnumEnd);

						parameterExtrefnum.setName(PretupsConstantsDriver.PARAMETER_EXTREFNUM);
						parameterExtrefnum.setValue(valueExtrefnum);
						
						ParameterType parameterProductCode = new ParameterType();
						int productCodeStart = result.indexOf(PretupsConstantsDriver.PRODUCTCODE_START_TAG);
						productCodeStart = productCodeStart + PretupsConstantsDriver.PRODUCTCODE_START_TAG.length();
						int productCodeEnd = result.indexOf(PretupsConstantsDriver.PRODUCTCODE_END_TAG);
						String valueProductCode = result.substring(productCodeStart, productCodeEnd);

						parameterProductCode.setName(PretupsConstantsDriver.PARAMETER_PRODUCTCODE);
						parameterProductCode.setValue(valueProductCode);
						
						ParameterType parameterproductShortName = new ParameterType();
						int productShortNameStart = result.indexOf(PretupsConstantsDriver.PRODUCTSHORTNAME_START_TAG);
						productShortNameStart = productShortNameStart + PretupsConstantsDriver.PRODUCTSHORTNAME_START_TAG.length();
						int productShortNameEnd = result.indexOf(PretupsConstantsDriver.PRODUCTSHORTNAME_END_TAG);
						String valueProductShortName = result.substring(productShortNameStart, productShortNameEnd);

						parameterproductShortName.setName(PretupsConstantsDriver.PARAMETER_PRODUCTSHORTNAME);
						parameterproductShortName.setValue(valueProductShortName);
						
						ParameterType parameterBalance = new ParameterType();
						int balanceStart = result.indexOf(PretupsConstantsDriver.BALANCE_START_TAG);
						balanceStart = balanceStart + PretupsConstantsDriver.BALANCE_START_TAG.length();
						int balanceEnd = result.indexOf(PretupsConstantsDriver.BALANCE_END_TAG);
						String valueBalance = result.substring(balanceStart, balanceEnd);

						parameterBalance.setName(PretupsConstantsDriver.PARAMETER_BALANCE);
						parameterBalance.setValue(valueBalance);
						
						param.getParameter().add(parameterType);
						param.getParameter().add(parameterTnxStatus);
						param.getParameter().add(parameterDate);
						param.getParameter().add(parameterExtrefnum);
						param.getParameter().add(parameterProductCode);
						param.getParameter().add(parameterproductShortName);
						param.getParameter().add(parameterBalance);
						
												
					return super.createResponse(code, description, param);
				} else {
					
					String errorMessage = String.format(PretupsConstantsDriver.ERROR_MESSAGE_TNXSTATUS,
							tnxStatus);
					throw new AdapterException(PretupsConstantsDriver.ERROR_CODE_TNXSTATUS,
							errorMessage);
				}
			} else {
				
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
		xmlCommand.append(PretupsConstantsDriver.XML_GET_BALANCE_PRETUPS_BODY);
		return String.format(xmlCommand.toString(), request.getType(), request.getDate(), request.getExtnwCode(),
				request.getMsisdn(), request.getPin(), request.getLoginId(), request.getPassword(),
				request.getExtCode(), request.getExtRefNum());
	}

}
