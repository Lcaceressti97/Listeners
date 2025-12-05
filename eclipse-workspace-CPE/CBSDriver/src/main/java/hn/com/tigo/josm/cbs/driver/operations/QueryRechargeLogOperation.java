package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.List;

import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequestMsg;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogResult.RechargeInfo;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogResult.RechargeInfo.RechargeBonus.BalanceList;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogResultMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverUtil;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryRechargeLog
 * operation is executed in the CBSInterface_AR_Services.wsdl file. This
 * interface is used for query the recharge log.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:42 AM 2018
 */
public class QueryRechargeLogOperation extends AbstractDriver<QueryRechargeLogResultMsg> {

	/** Attribute that determine _request. */
	private QueryRechargeLogRequestMsg _request;

	/** Attribute that determine pdv. */
	private final String pdv;

	/** Attribute that determine flat. */
	private final long flat;

	/** Attribute that determine billetera. */
	private final String billetera;

	/** Attribute that determine rechargeType. */
	private final long rechargeType;

	/**
	 * Instantiates a new query recharge log operation.
	 *
	 * @param _request
	 *            the request
	 * @param pdv
	 *            the pdv
	 * @param flat
	 *            the flat
	 * @param billetera
	 *            the billetera
	 * @param rechargeType
	 *            the recharge type
	 */
	public QueryRechargeLogOperation(QueryRechargeLogRequestMsg _request, final String pdv, final long flat,
			final String billetera, final long rechargeType) {
		this._request = _request;
		this.pdv = pdv;
		this.flat = flat;
		this.billetera = billetera;
		this.rechargeType = rechargeType;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType responseDriver = null;
		String balance = CbsDriverConstants.BALANCE_NAME;
		try {

			if (billetera != null) {
				balance = billetera;
			}
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(_request);
			final String result = cbsAr.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryRechargeLogResultMsg responseService = this.getResult(result, QueryRechargeLogResultMsg.class);

			if (responseService.getQueryRechargeLogResult() != null) {
				final List<RechargeInfo> listRecharges = responseService.getQueryRechargeLogResult().getRechargeInfo();
				int count = 1;
				int contador = 1;
				if (flat == 0) {
					for (RechargeInfo rechargeInfo : listRecharges) {
						if (CbsDriverConstants.RECHARGE_TYPE_PARAM.equals(rechargeInfo.getRechargeType())
								&& (rechargeType == 0 || CbsDriverConstants.RECHARGE_TYPE_PARAM
										.equals(String.valueOf(rechargeType)))) {
							if (parameterArray.getParameter().isEmpty()) {
								parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.PRIMARY_IDENTITY,
										rechargeInfo.getPrimaryIdentity()));
								if (pdv != null) {
									parameterArray.getParameter()
											.add(buildNewParameter(CbsDriverConstants.PDV_PARAM, pdv));
								}
							}
							final List<SimpleProperty> additionalProperties = rechargeInfo.getAdditionalProperty();
							for (SimpleProperty simpleProperty : additionalProperties) {
								if (CbsDriverConstants.COMPARE_REMARK.equalsIgnoreCase(simpleProperty.getCode())) {
									if (pdv == null) {
										parameterArray.getParameter()
												.add(buildNewParameter(
														CbsDriverConstants.RECHARGE_AMOUNT_PARAM + "_" + contador,
														String.valueOf(CbsDriverUtil
																.toAdapterAmount(rechargeInfo.getRechargeAmount()))));
										parameterArray.getParameter()
												.add(buildNewParameter(
														CbsDriverConstants.RECHARGE_REMARK_PARAM + "_" + contador,
														simpleProperty.getValue()));
										if (rechargeInfo.getRechargeBonus() == null) {
											parameterArray.getParameter().add(buildNewParameter(
													CbsDriverConstants.RECHARGE_BONUS_PARAM + "_" + contador, "0.0"));
										} else {
											final List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
													.getBalanceList();
											for (BalanceList balanceList : listBalance) {
												if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
													final String bonus = String.valueOf(
															CbsDriverUtil.toAdapterAmount(balanceList.getBonusAmt()));
													parameterArray.getParameter().add(buildNewParameter(
															CbsDriverConstants.RECHARGE_BONUS_PARAM + "_" + contador,
															bonus));
													break;
												}
											}
										}
										contador += 1;
										count += 1;
									} else {
										final String[] pdvRemark = simpleProperty.getValue().trim().split("-");
										if (pdv.equals(pdvRemark[2].trim())) {
											parameterArray.getParameter().add(buildNewParameter(
													CbsDriverConstants.RECHARGE_AMOUNT_PARAM + "_" + contador,
													String.valueOf(CbsDriverUtil
															.toAdapterAmount(rechargeInfo.getRechargeAmount()))));
											parameterArray.getParameter()
													.add(buildNewParameter(
															CbsDriverConstants.RECHARGE_REMARK_PARAM + "_" + contador,
															simpleProperty.getValue()));
											if (rechargeInfo.getRechargeBonus() == null) {
												parameterArray.getParameter().add(buildNewParameter(
														CbsDriverConstants.RECHARGE_BONUS_PARAM + "_" + contador,
														"0.0"));
											} else {
												final List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
														.getBalanceList();
												for (BalanceList balanceList : listBalance) {
													if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
														final String bonus = String.valueOf(CbsDriverUtil
																.toAdapterAmount(balanceList.getBonusAmt()));
														parameterArray.getParameter()
																.add(buildNewParameter(
																		CbsDriverConstants.RECHARGE_BONUS_PARAM + "_"
																				+ contador,
																		bonus));
														break;
													}
												}
											}
											contador += 1;
											count += 1;
										}
									}
									break;
								}
							}
						} else {
							if (rechargeType == Long.parseLong(rechargeInfo.getRechargeType())) {
								if (parameterArray.getParameter().isEmpty()) {
									parameterArray.getParameter().add(buildNewParameter(
											CbsDriverConstants.PRIMARY_IDENTITY, rechargeInfo.getPrimaryIdentity()));
								}
								final List<SimpleProperty> simpleProperties = rechargeInfo.getAdditionalProperty();
								for (SimpleProperty simpleProperty : simpleProperties) {
									if (CbsDriverConstants.COMPARE_REMARK.equalsIgnoreCase(simpleProperty.getCode())) {
										parameterArray.getParameter()
												.add(buildNewParameter(
														CbsDriverConstants.RECHARGE_AMOUNT_PARAM + "_" + contador,
														String.valueOf(CbsDriverUtil
																.toAdapterAmount(rechargeInfo.getRechargeAmount()))));
										parameterArray.getParameter()
												.add(buildNewParameter(
														CbsDriverConstants.RECHARGE_REMARK_PARAM + "_" + contador,
														simpleProperty.getValue()));
										if (rechargeInfo.getRechargeBonus() == null) {
											parameterArray.getParameter().add(buildNewParameter(
													CbsDriverConstants.RECHARGE_BONUS_PARAM + "_" + contador, "0.0"));
										} else {
											final List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
													.getBalanceList();
											for (BalanceList balanceList : listBalance) {
												if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
													final String bonus = String.valueOf(
															CbsDriverUtil.toAdapterAmount(balanceList.getBonusAmt()));
													parameterArray.getParameter().add(buildNewParameter(
															CbsDriverConstants.RECHARGE_BONUS_PARAM + "_" + contador,
															bonus));
													break;
												}
											}
										}
										contador += 1;
										count += 1;
									}
								}
							}
						}
					}
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.COUNT_PARAM, String.valueOf(count - 1)));
				} else {
					String arreglo = AdapterConstants.EMPTY;
					for (RechargeInfo rechargeInfo : listRecharges) {
						if (CbsDriverConstants.RECHARGE_TYPE_PARAM.equals(rechargeInfo.getRechargeType())
								&& (rechargeType == 0 || CbsDriverConstants.RECHARGE_TYPE_PARAM
										.equals(String.valueOf(rechargeType)))) {
							if (parameterArray.getParameter().isEmpty()) {
								parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.PRIMARY_IDENTITY,
										rechargeInfo.getPrimaryIdentity()));
								if (pdv != null) {
									parameterArray.getParameter()
											.add(buildNewParameter(CbsDriverConstants.PDV_PARAM, pdv));
								}
							}
							String amount = String
									.valueOf(CbsDriverUtil.toAdapterAmount(rechargeInfo.getRechargeAmount()));
							List<SimpleProperty> param = rechargeInfo.getAdditionalProperty();
							for (SimpleProperty simpleProperty : param) {
								if (CbsDriverConstants.COMPARE_REMARK.equalsIgnoreCase(simpleProperty.getCode())) {
									if (pdv == null) {
										if (!"".equals(arreglo)) {
											arreglo = arreglo + "#";
										}
										arreglo = arreglo + amount + ";" + simpleProperty.getValue();
										if (rechargeInfo.getRechargeBonus() == null) {
											arreglo = arreglo + ";" + "0.0";
										} else {
											List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
													.getBalanceList();
											for (BalanceList balanceList : listBalance) {
												if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
													String bonus = String.valueOf(
															CbsDriverUtil.toAdapterAmount(balanceList.getBonusAmt()));
													arreglo = arreglo + ";" + bonus;
													break;
												}
											}
										}
										count += 1;
										break;
									} else {
										String[] pdvRemark = simpleProperty.getValue().trim().split("-");
										if (pdv.equals(pdvRemark[2].trim())) {
											if (!"".equals(arreglo)) {
												arreglo = arreglo + "#";
											}
											arreglo = arreglo + amount + ";" + simpleProperty.getValue();
											if (rechargeInfo.getRechargeBonus() == null) {
												arreglo = arreglo + ";" + "0.0";
											} else {
												List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
														.getBalanceList();
												for (BalanceList balanceList : listBalance) {
													if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
														String bonus = String.valueOf(CbsDriverUtil
																.toAdapterAmount(balanceList.getBonusAmt()));
														arreglo = arreglo + ";" + bonus;
														break;
													}
												}
											}
											count += 1;
											break;
										}
									}

								}
							}
						} else {
							if (rechargeType == Long.parseLong(rechargeInfo.getRechargeType())) {
								if (parameterArray.getParameter().isEmpty()) {
									parameterArray.getParameter().add(buildNewParameter(
											CbsDriverConstants.PRIMARY_IDENTITY, rechargeInfo.getPrimaryIdentity()));
								}
								String amount = String
										.valueOf(CbsDriverUtil.toAdapterAmount(rechargeInfo.getRechargeAmount()));
								List<SimpleProperty> param = rechargeInfo.getAdditionalProperty();
								for (SimpleProperty simpleProperty : param) {
									if (CbsDriverConstants.COMPARE_REMARK.equalsIgnoreCase(simpleProperty.getCode())) {
										if (!"".equals(arreglo)) {
											arreglo = arreglo + "#";
										}
										arreglo = arreglo + amount + ";" + simpleProperty.getValue();
										if (rechargeInfo.getRechargeBonus() == null) {
											arreglo = arreglo + ";" + "0.0";
										} else {
											List<BalanceList> listBalance = rechargeInfo.getRechargeBonus()
													.getBalanceList();
											for (BalanceList balanceList : listBalance) {
												if (balanceList.getBalanceType().equalsIgnoreCase(balance)) {
													String bonus = String.valueOf(
															CbsDriverUtil.toAdapterAmount(balanceList.getBonusAmt()));
													arreglo = arreglo + ";" + bonus;
													break;
												}
											}
										}
										count += 1;
										break;
									}
								}
							}
						}
					}
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.COUNT_PARAM, String.valueOf(count - 1)));
					parameterArray.getParameter().add(buildNewParameter(CbsDriverConstants.RECHARGE_PARAM, arreglo));
				}
			}
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(
					CbsDriverConstants.QUERY_RECHARGE_LOG_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		validateResponse(responseDriver);
		return responseDriver;
	}

}
