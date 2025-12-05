package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.core.OrderedFreeUnitOffering;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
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
 * @since 25/04/2018 11:39:13 AM 2018
 */
public class QueryFreeUnitAcumulatedOperation extends AbstractDriver<QueryFreeUnitResultMsg> {

	/** Attribute that determine request. */
	private final QueryFreeUnitRequestMsg request;

	/** Attribute that determine offerings. */
	private final String offerings;

	/**
	 * Instantiates a new query free unit acumulated operation.
	 *
	 * @param request
	 *            the request
	 * @param offerings
	 *            the offerings
	 */
	public QueryFreeUnitAcumulatedOperation(final QueryFreeUnitRequestMsg request, final String offerings) {
		this.request = request;
		this.offerings = offerings;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = new TaskResponseType();

		try {
			final ParameterArray paramArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			final String soapBody = cbsBb.invoke(requestStr, StandardCharsets.UTF_8);
			final QueryFreeUnitResultMsg responseService = this.getResult(soapBody, QueryFreeUnitResultMsg.class);

			if (responseService != null && responseService.getQueryFreeUnitResult() != null
					&& responseService.getQueryFreeUnitResult().getFreeUnitItem() != null) {
				final List<OrderedFreeUnitOffering> offers = new ArrayList<OrderedFreeUnitOffering>();
				final Map<String, String> offeringsValidos = obtenerOfferingsValidos(offerings);
				for (FreeUnitItem item : responseService.getQueryFreeUnitResult().getFreeUnitItem()) {
					for (FreeUnitItemDetail detail : item.getFreeUnitItemDetail()) {
						final FreeUnitOrigin freeUnitOrigin = detail.getFreeUnitOrigin();
						if (freeUnitOrigin != null && freeUnitOrigin.getOfferingKey() != null && offeringsValidos.get(
								String.valueOf(freeUnitOrigin.getOfferingKey().getOfferingID().getValue())) != null) {
							// EL OFFERING_ID ESTA EN LA LISTA ENVIADA AL
							// ADAPTADOR
							final OrderedFreeUnitOffering unitOffering = new OrderedFreeUnitOffering();
							unitOffering.setType(item.getFreeUnitType());
							unitOffering.setItemInstanceId(String.valueOf(detail.getFreeUnitInstanceID()));
							unitOffering.setItemDetail("nombre");
							unitOffering.setEffectiveTime(detail.getEffectiveTime());
							offers.add(unitOffering);
						}
					}
				}
				if (!offers.isEmpty()) {
					Collections.sort(offers);
					if (offers.size() < 2) {
						// OMITIENDO EL PRIMER REGISTRO, ENTRA SI NO HAY MAS DE
						// UNO
						responseDriver = createDriverToAdapterResponse(CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT,
								CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT, paramArray);
					} else {
						// HAY MAS DE UNO, SELECCIONANDO ESTE (SEGUNDO)
						paramArray.getParameter().add(buildNewParameter(
								concatParam(CbsDriverConstants.FREE_UNIT_TYPE_PARAM), offers.get(1).getType()));
						paramArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.FREE_UNIT_INSTANCE_ID_PARAM),
										offers.get(1).getItemInstanceId()));
						paramArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.FREE_UNIT_OFFERING_NAME_PARAM),
										offers.get(1).getItemDetail()));
						paramArray.getParameter()
								.add(buildNewParameter(concatParam(CbsDriverConstants.FREE_UNIT_COUNT_DETAIL_PARAM),
										String.valueOf(offers.size() - 1)));
						responseDriver = createDriverToAdapterResponse(
								responseService.getResultHeader().getResultCode(),
								responseService.getResultHeader().getResultDesc(), paramArray);
					}
				} else {
					// NO SE ENCONTRARON OFFERS VALIDOS (NO RESPONDIÃƒâ€œ NINGUN
					// DETAIL O EL FILTRO DE OFFERINGS NO OBTUVO NINGUNO)
					responseDriver = createDriverToAdapterResponse(CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT,
							CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT, paramArray);
				}
			} else {
				// NO SE ENCONTRO LA ESTRUCTURA DE ITEMS EN EL RESPONSE
				responseDriver = createDriverToAdapterResponse(CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT,
						CbsDriverConstants.ERROR_MESSAGE_NO_DATA_FOUNT, paramArray);
			}
		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_FREE_UNIT_ACUMULATED_METHOD + CbsDriverConstants.ERROR_TOKEN
					+ e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}
		validateResponse(responseDriver);
		return responseDriver;
	}

}
