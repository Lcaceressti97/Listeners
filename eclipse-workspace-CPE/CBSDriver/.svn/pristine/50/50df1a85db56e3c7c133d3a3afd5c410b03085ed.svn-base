package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryFreeUnit operation
 * is executed in the CBSInterface_BB_Services.wsdl file. This interface is used
 * for customer,subscriber or subscriber group’s current free resources.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:25 AM 2018
 */
public class QueryFreeUnitOperation extends AbstractDriver<QueryFreeUnitResultMsg> {

	/** Attribute that determine request. */
	private final QueryFreeUnitRequestMsg request;

	/**
	 * Instantiates a new query free unit operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryFreeUnitOperation(final QueryFreeUnitRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = null;

		try {
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBb.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final QueryFreeUnitResultMsg responseService = this.getResult(result, QueryFreeUnitResultMsg.class);

			if (responseService.getQueryFreeUnitResult() != null) {
				final List<FreeUnitItem> freeUnitItems = responseService.getQueryFreeUnitResult().getFreeUnitItem();
				for (FreeUnitItem freeUnitItem : freeUnitItems) {
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.QUERY_FREE_UNIT_BALANCE
									+ freeUnitItem.getFreeUnitType() + CbsDriverConstants.QUERY_FREE_UNIT_NAME,
									freeUnitItem.getFreeUnitType()));
					final List<FreeUnitItemDetail> freeUnitDetails = freeUnitItem.getFreeUnitItemDetail();
					long amount = 0;
					String expiracion = AdapterConstants.EMPTY;
					for (FreeUnitItemDetail freeUnitItemDetail : freeUnitDetails) {
						final SimpleDateFormat format = new SimpleDateFormat("yyyyMMddhhmmss");
						final Date fechaExpiracion = format.parse(freeUnitItemDetail.getExpireTime());
						if (fechaExpiracion.after(Calendar.getInstance().getTime())) {
							amount = amount + freeUnitItemDetail.getCurrentAmount();
							expiracion = freeUnitItemDetail.getExpireTime();
						}
					}
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.QUERY_FREE_UNIT_BALANCE
									+ freeUnitItem.getFreeUnitType() + CbsDriverConstants.QUERY_FREE_UNIT_AMOUNT,
									String.valueOf(amount)));
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.QUERY_FREE_UNIT_BALANCE
									+ freeUnitItem.getFreeUnitType() + CbsDriverConstants.QUERY_FREE_UNIT_EXPIRATION,
									expiracion));
				}
				parameterArray.getParameter()
						.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, jsonResponse.toString()));
			}
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException | ParseException e) {
			LOGGER.error(CbsDriverConstants.QUERY_FREE_UNIT_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		validateResponse(responseDriver);
		return responseDriver;
	}

}
