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
import hn.com.tigo.josm.tigoapi.operations.ExistsOnTheFlyOperation;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest;
import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest.RequestBody;
import com.tigo.xmlns.requestheader.v3.GeneralConsumerInfoType;
import com.tigo.xmlns.requestheader.v3.RequestHeader;

/**
 * The class TigoApiExistsOnTheFlyTask is used to retrieve information of On the fly values of a subscriber for TigoApiAdapter project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>, update ana,sorto
 * @version 1.0.0
 * @since 12-oct-2018
 */
@WebService()
@Stateless(mappedName = "TigoApiExistsOnTheFlyTask")
public class TigoApiExistsOnTheFlyTask extends AbstractTask<ExistsOnTheFlyOperation, TigoApiDriver> implements Task {

	/**
	 * Inject TigoApiAdapter EJB.
	 */
	@EJB
	private TigoApiAdapter adapter;

	/**
	 * Instantiates a new TigoApi exists on the fly Task.
	 */
	public TigoApiExistsOnTheFlyTask() {
		super();
	}

	/**
	 * Method responsible to create the request for validate on the fly value.
	 * @param arg0 the arg0 is an object with a set of parameters with pair values.
	 * @return the Driver request with the data.
	 * @throws AdapterException exception controlled
	 */
	@Override
	protected ExistsOnTheFlyOperation createRequest(TaskRequestType arg0) throws AdapterException {
		final String subscriberAccount = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, subscriberAccount);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, subscriberAccount, AdapterValidationType.NUMERIC, true);

		final String userId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_USER_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_USER_ID, userId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_USER_ID, userId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String transactionId = arg0.getTransactionId();
		final String country = TigoApiAdapterConstants.ATTRIBUTE_COUNTRY;
		final String customerId = TigoApiAdapterConstants.ATTRIBUTE_CUSTOMERID;

		final GetOnTheFlyBalanceRequest request = new GetOnTheFlyBalanceRequest();
		RequestHeader header = new RequestHeader();
		GeneralConsumerInfoType customerInfo = new GeneralConsumerInfoType();

		customerInfo.setCountry(country);
		customerInfo.setTransactionID(transactionId);
		customerInfo.setCorrelationID(transactionId);
		customerInfo.setConsumerID(customerId);
		header.setGeneralConsumerInformation(customerInfo);

		RequestBody body = new RequestBody();
		body.setSubscriberAccount(subscriberAccount);
		body.setUserID(userId);
		request.setRequestHeader(header);
		request.setRequestBody(body);
		return new ExistsOnTheFlyOperation(request);
	}

	/**
	 * Method responsible for obtaining singleton instance that manages the adapter.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<TigoApiDriver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(TigoApiDriver driver)throws AdapterException {
		return driver.executeDriver(request);
	}
}
