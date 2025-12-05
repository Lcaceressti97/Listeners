/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.huawei.bme.cbsinterface.arservices.AdjustmentRequestMsg;
import com.huawei.bme.cbsinterface.arservices.AdjustmentResultMsg;
import com.huawei.cbs.ar.wsservice.arcommon.BalanceChgInfo;
import com.huawei.cbs.ar.wsservice.arcommon.FreeUnitChgInfo;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * Adjustment refers to the process of adjusting account items on which the two
 * parties of a settlement cannot benefit equally. This topic describes the
 * WebService interfaces for account adjustment.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:37:03 AM 2018
 */
public class AdjustmentOperation extends AbstractDriver<AdjustmentResultMsg> {

	/** Attribute that determine request. */
	private final AdjustmentRequestMsg request;

	/**
	 * Instantiates a new adjustment operation.
	 *
	 * @param request
	 *            the request
	 */
	public AdjustmentOperation(final AdjustmentRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType response = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsAr.invoke(requestStr, StandardCharsets.UTF_8);
			final AdjustmentResultMsg responseService = this.getResult(result, AdjustmentResultMsg.class);
			final ParameterArray parameterArray = new ParameterArray();

			if (responseService.getAdjustmentResult() != null && responseService.getAdjustmentResult().getAdjustmentInfo() != null) {
				parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.ACCKEY_PARAM, responseService.getAdjustmentResult().getAcctKey()));
				parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.ADJUSTMENT_SERIAL_PARAM, responseService.getAdjustmentResult().getAdjustmentSerialNo()));
				
				if (!responseService.getAdjustmentResult().getAdjustmentInfo().isEmpty()) {
					final List<BalanceChgInfo> adjustmentInfoList = responseService.getAdjustmentResult().getAdjustmentInfo();
					parameterArray.getParameter().addAll(getBalancesParameterType(adjustmentInfoList));
				} else if(!responseService.getAdjustmentResult().getFreeUnitAdjustmentInfo().isEmpty()) {
					final List<FreeUnitChgInfo> adjustmentInfoList = responseService.getAdjustmentResult().getFreeUnitAdjustmentInfo();
					parameterArray.getParameter().addAll(getFreeUnitsParameterType(adjustmentInfoList));
				}
			}
			response = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}
	
	/**
	 * Gets the balances in a list of {@link ParameterType} instance.
	 *
	 * @param balanceChgInfoList a list of {@link BalanceChgInfo}
	 * @return the balances in the CPE parameter format
	 */
	private List<ParameterType> getBalancesParameterType(final List<BalanceChgInfo> balanceChgInfoList) {
		final List<ParameterType> parameterType = new ArrayList<>();

		for (int i = 0; i < balanceChgInfoList.size(); i++) {
			final BalanceChgInfo info = balanceChgInfoList.get(i);
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.BALANCEID_PARAM, i),
							String.valueOf(info.getBalanceID())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.AMOUNT_OLD_PARAM, i),
							String.valueOf(info.getOldBalanceAmt())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.AMOUNT_NEW_PARAM, i),
							String.valueOf(info.getNewBalanceAmt())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.CURRENCY_PARAM, i),
							info.getCurrencyID().toString()));
		}
		
		return parameterType;
	}
	
	/**
	 * Gets the free units a list {@link ParameterType} instance.
	 *
	 * @param freeUnitChgInfoList a list of {@link FreeUnitChgInfo}
	 * @return the free units in the CPE parameter format
	 */
	private List<ParameterType> getFreeUnitsParameterType(final List<FreeUnitChgInfo> freeUnitChgInfoList) {
		final List<ParameterType> parameterType = new ArrayList<>();

		for (int i = 0; i < freeUnitChgInfoList.size(); i++) {
			final FreeUnitChgInfo info = freeUnitChgInfoList.get(i);
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.FREEUNITINSTANCEID_PARAM, i),
							String.valueOf(info.getFreeUnitInstanceID())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.AMOUNT_OLD_PARAM, i),
							String.valueOf(info.getOldAmt())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.AMOUNT_NEW_PARAM, i),
							String.valueOf(info.getNewAmt())));
			parameterType.add(buildNewParameter(concatParam(CbsDriverConstants.MEASUREUNIT_PARAM, i),
							info.getMeasureUnitName()));
		}
		
		return parameterType;
	}

}
