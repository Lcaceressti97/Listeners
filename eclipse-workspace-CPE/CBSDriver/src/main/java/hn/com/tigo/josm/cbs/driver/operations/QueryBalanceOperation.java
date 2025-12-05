package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequestMsg;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceResult.AcctList;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceResult.AcctList.AccountCredit;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceResultMsg;
import com.huawei.cbs.ar.wsservice.arcommon.AcctBalance;
import com.huawei.cbs.ar.wsservice.arcommon.AcctBalance.BalanceDetail;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverUtil;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryBalance operation is
 * executed in the CBSInterface_AR_Services.wsdl file. This interface is used
 * for a subscriber or a account’s balance.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 25/04/2018 11:38:41 AM 2018
 */
public class QueryBalanceOperation extends AbstractDriver<QueryBalanceResultMsg> {

	/** Attribute that determine an instance of {@link QueryBalanceRequestMsg}. */
	private final QueryBalanceRequestMsg request;

	/**
	 * Instantiates a new query balance operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryBalanceOperation(final QueryBalanceRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType responseDriver = null;

		try {
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			final String result = cbsAr.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryBalanceResultMsg responseService = this.getResult(result, QueryBalanceResultMsg.class);

			if (responseService.getQueryBalanceResult() != null) {
				for (AcctList info : responseService.getQueryBalanceResult().getAcctList()) {
					for (AcctBalance balance : info.getBalanceResult()) {
						parameterArray.getParameter()
								.add(buildNewParameter(
										concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.BALANCE_TYPE_PARAM),
										balance.getBalanceType()));
						parameterArray.getParameter()
								.add(buildNewParameter(
										concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.TOTAL_AMOUNT_PARAM),
										CbsDriverUtil.toAdapterAmount(balance.getTotalAmount())));
						parameterArray.getParameter()
								.add(buildNewParameter(
										concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.DEPOSIT_FLAG_PARAM),
										balance.getDepositFlag()));
						parameterArray.getParameter()
								.add(buildNewParameter(
										concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.CURRENCY_ID_PARAM),
										String.valueOf(balance.getCurrencyID())));

						for (BalanceDetail detail : balance.getBalanceDetail()) {
							final SimpleDateFormat format = new SimpleDateFormat("yyyyMMddhhmmss",
									new Locale("es", "HN"));
							final Date expireTimeDetail = format.parse(detail.getExpireTime());
							if (detail.getAmount() > 0 && expireTimeDetail.after(Calendar.getInstance().getTime())) {
								parameterArray.getParameter()
										.add(buildNewParameter(
												concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
														CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
														CbsDriverConstants.SEPARATOR,
														CbsDriverConstants.BALANCE_INSTANCE_ID_PARAM),
												String.valueOf(detail.getBalanceInstanceID())));
								parameterArray.getParameter()
										.add(buildNewParameter(concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.INITIAL_AMOUNT_PARAM),
												CbsDriverUtil.toAdapterAmount(detail.getInitialAmount())));
								parameterArray.getParameter()
										.add(buildNewParameter(
												concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
														CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
														CbsDriverConstants.SEPARATOR, CbsDriverConstants.AMOUNT_PARAM),
												CbsDriverUtil.toAdapterAmount(detail.getAmount())));
								parameterArray.getParameter()
										.add(buildNewParameter(concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.EFFECTIVE_TIME_PARAM),
												detail.getEffectiveTime()));
								parameterArray.getParameter()
										.add(buildNewParameter(concatParam(CbsDriverConstants.BALANCE_RESULT_PARAM,
												CbsDriverConstants.SEPARATOR, balance.getBalanceType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.EXPIRE_TIME_PARAM),
												detail.getExpireTime()));
								break;
							}
						}
					}
					for (AccountCredit credit : info.getAccountCredit()) {
						parameterArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.ACCOUNT_CREDIT_PARAM,
										CbsDriverConstants.SEPARATOR, credit.getCreditLimitType(),
										CbsDriverConstants.SEPARATOR, CbsDriverConstants.CREDIT_LIMIT_TYPE_PARAM),
										credit.getCreditLimitType()));
						parameterArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.ACCOUNT_CREDIT_PARAM,
										CbsDriverConstants.SEPARATOR, credit.getCreditLimitType(),
										CbsDriverConstants.SEPARATOR, CbsDriverConstants.TOTAL_CREDIT_AMOUNT_PARAM),
										CbsDriverUtil.toAdapterAmount(credit.getTotalCreditAmount())));
						parameterArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.ACCOUNT_CREDIT_PARAM,
										CbsDriverConstants.SEPARATOR, credit.getCreditLimitType(),
										CbsDriverConstants.SEPARATOR, CbsDriverConstants.TOTAL_REMAIN_AMOUNT_PARAM),
										CbsDriverUtil.toAdapterAmount(credit.getTotalRemainAmount())));
						parameterArray.getParameter()
								.add(buildNewParameter(
										concatParam(CbsDriverConstants.ACCOUNT_CREDIT_PARAM,
												CbsDriverConstants.SEPARATOR, credit.getCreditLimitType(),
												CbsDriverConstants.SEPARATOR, CbsDriverConstants.CURRENCY_ID_PARAM),
										String.valueOf(credit.getCurrencyID())));
					}
				}
			}

			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);

		} catch (ParseException | HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_BALANCE_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return validateResponse(responseDriver);
	}

}
