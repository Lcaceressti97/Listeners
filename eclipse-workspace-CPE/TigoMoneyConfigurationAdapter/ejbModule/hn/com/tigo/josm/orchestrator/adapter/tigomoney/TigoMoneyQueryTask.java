package hn.com.tigo.josm.orchestrator.adapter.tigomoney;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfiguration;
import hn.com.tigo.josm.tigomoneyconfiguration.core.TigoMoneyConfigurationRequest;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * The Class TigoMoneyQueryTask is used to retrieve information over entity
 * tables. The returned information depends on the statements executed by product and token sent.
 *
 * @author Carlos Bejarano, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 15, 2016
 */
@WebService()
@Stateless(mappedName = "TigoMoneyQueryTask")
public class TigoMoneyQueryTask extends	AbstractTask<TigoMoneyConfigurationRequest, TigoMoneyConfiguration> implements Task {

	/**
	 * Inject  TigoMoneyConfigurationAdapter EJB.
	 */
	@EJB
	private TigoMoneyConfigurationAdapter tigoMoneyAdapter;
	
	/**
	 * Instantiates a new TigoMoney Get Info Task.
	 */
	public TigoMoneyQueryTask() {
		super();
	}

	/**
	 * Method responsible to create the request for execute queries.
	 * @param arg0 the arg0 is an object with a set of parameters with pair values.
	 * @return the GotoMarketRequest
	 * @throws AdapterException exception controlled
	 */
	@Override
	protected TigoMoneyConfigurationRequest createRequest(final TaskRequestType arg0)throws AdapterException {
		final TigoMoneyConfigurationRequest request = new TigoMoneyConfigurationRequest();
		final String msisdn = TigoMoneyConfigurationAdapter.getParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_MSISDN, arg0);
		final String productId = TigoMoneyConfigurationAdapter.getParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_PRODUCTID, arg0);
		final String keyword = TigoMoneyConfigurationAdapter.getParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_KEYWORD, arg0);

		printParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_MSISDN, msisdn);
		validateParameter(TigoMoneyAdapterConstants.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);
		printParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_PRODUCTID, productId);
		validateParameter(TigoMoneyAdapterConstants.ATTRIBUTE_PRODUCTID, productId, AdapterValidationType.NUMERIC, true);
		printParameterValue(TigoMoneyAdapterConstants.ATTRIBUTE_KEYWORD, keyword);
		validateParameter(TigoMoneyAdapterConstants.ATTRIBUTE_KEYWORD, keyword, AdapterValidationType.ALFANUMERIC, true);

		request.setMsisdn(Long.parseLong(msisdn));
		request.setProductID(Long.parseLong(productId));
		request.setKeyword(keyword);

		request.setParameters(sendParams(arg0));
		return request;
	}

	/**
	 * Method main responsible to execute TigoMoneyQuery task. This method
	 * executes queries to retrieve a single message to deliver at subscriber
	 * @param driver the driver.
	 * @return taskResponse is a object response with Code and Description attributes.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TigoMoneyConfiguration driver) throws AdapterException  {
		return driver.executeQueries(request);
		
	}

	/**
	 * Method used to get Singleton for TigoMoneyAdapter.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<TigoMoneyConfiguration> getSingletonAdapter() {
		return tigoMoneyAdapter;
	}

	/**
	 * Send parameters. Convert a TaskRequestType parameters to a ParameterArray object.
	 * @param taskType is a object response with the necessary parameters what we need to send to driver
	 * @return ParameterArray a simplified array object with the parameters to consume
	 */
	private ParameterArray sendParams(final TaskRequestType taskType) {
		ParameterArray array = new ParameterArray();
		for (ParameterType param : taskType.getParameters().getParameter()) {
			array.getParameter().add(param);
		}
		return array;
	}
}