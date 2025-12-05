package hn.com.tigo.josm.orchestrator.adapter.tigoapi;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import hn.com.tigo.josm.tigoapi.constants.TigoApiAdapterConstants;
import hn.com.tigo.josm.tigoapi.operations.GotoMarketOperation;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import _17._159._168._192.AdditionalParameter;
import _17._159._168._192.Consultar;
import _17._159._168._192.ParameterType;

/**
 * The class TigoApiGotoMarketExecuterTask is used to retrieve information of go to market for TigoApiAdapter project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>, update ana.sorto
 * @version 1.0.0
 * @since 6-jun-2016
 */
@WebService()
@Stateless(mappedName = "TigoApiGotoMarketExecuterTask")
public class TigoApiGotoMarketExecuterTask extends AbstractTask<GotoMarketOperation, TigoApiDriver> implements Task {

	/**
	 * Inject TigoApiAdapter EJB.
	 */
	@EJB
	private TigoApiAdapter adapter;

	/**
	 * Instantiates a new TigoApi executes go to market Task.
	 */
	public TigoApiGotoMarketExecuterTask() {
		super();
	}

	/**
	 * Method responsible to create the request for execute the query on go to market.
	 * @param arg0 the arg0 is an object with a set of parameters with pair values.
	 * @return the Driver request with the data.
	 * @throws AdapterException exception controlled
	 */
	@Override
	protected GotoMarketOperation createRequest(TaskRequestType arg0) throws AdapterException {
		final String subscriberId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ID, subscriberId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ID, subscriberId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String channelId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_CHANNEL_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_CHANNEL_ID, channelId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_CHANNEL_ID, channelId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String externalTransaction = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_EXTERNAL_TRANSACTION, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_EXTERNAL_TRANSACTION, externalTransaction);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_EXTERNAL_TRANSACTION, externalTransaction, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String productId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PRODUCTID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PRODUCTID, productId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_PRODUCTID, productId, AdapterValidationType.ALFANUMERIC_ALL, true);

		final String paramValues = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PARAM_VALUES, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PARAM_VALUES, paramValues);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_PARAM_VALUES, paramValues, AdapterValidationType.ALFANUMERIC_ALL, false);

		final Consultar request = new Consultar();
		request.setChannelID(channelId);
		request.setExternalTransactionId(externalTransaction);
		request.setProduct(productId);

		if(paramValues != null){
			final AdditionalParameter parameters = new AdditionalParameter();
			ParameterType parameter;
			String[] values = paramValues.split(TigoApiAdapterConstants.SEPARATOR_COMMA);
			int index=1;
			for (String value : values) {
				parameter = new ParameterType();
				parameter.setParameterName(String.format(TigoApiAdapterConstants.ATTRIBUTE_PARAM_NAME, String.valueOf(index)));
				parameter.setParameterValue(value);
				parameters.getParameterType().add(parameter);
				index++;
			}
			request.setAdditionalParameters(parameters);
		}
		request.setSubscriberID(subscriberId);
		return new GotoMarketOperation(request);
	}

	/**
	 * Method main responsible to execute TigoApiGotoMarketExecuter task.
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TigoApiDriver driver) throws AdapterException  {
		return driver.executeDriver(request);
	}

	/**
	 * Method responsible for obtaining singleton instance that manages the adapter.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<TigoApiDriver> getSingletonAdapter() {
		return adapter;
	}
}
