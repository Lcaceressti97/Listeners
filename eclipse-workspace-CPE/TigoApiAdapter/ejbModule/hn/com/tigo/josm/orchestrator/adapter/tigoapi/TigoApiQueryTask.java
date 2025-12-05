package hn.com.tigo.josm.orchestrator.adapter.tigoapi;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest.RequestBody;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.GeneralConsumerInfoType;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.RequestHeader;
import hn.com.tigo.josm.tigoapi.constants.TigoApiAdapterConstants;
import hn.com.tigo.josm.tigoapi.operations.GetUserDetailOperation;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.ObjectFactory;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;
import javax.xml.bind.JAXBElement;


/**
 * The Class TigoApiQueryTask is used to retrieve information
 * The response is an error code and description error field.
 *
 * @author Laura Urrego, update ana.sorto
 * @version 1.0.0
 * @since 27-abr-2016
 */
@WebService()
@Stateless(mappedName = "TigoApiQueryTask")
public class TigoApiQueryTask extends	AbstractTask<GetUserDetailOperation, TigoApiDriver> implements Task {

	/**
	 * Inject  TigoMoneyConfigurationAdapter EJB.
	 */
	@EJB
	private TigoApiAdapter adapter;
	
	/**
	 * Instantiates a new TigoApi Get Info Task.
	 */
	public TigoApiQueryTask() {
		super();
	}

	/**
	 * Method responsible to create the request for execute queries.
	 * @param arg0
	 *            the arg0 is an object with a set of parameters with pair
	 *            values.
	 * @return the TigoApiRequest
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected GetUserDetailOperation createRequest(TaskRequestType arg0) throws AdapterException {
		final GetUserDetailsRequest request = new GetUserDetailsRequest();
		RequestBody body= new RequestBody() ;
		RequestHeader header= new RequestHeader();
		GeneralConsumerInfoType generalCostumer= new GeneralConsumerInfoType();
		final String transactionId = arg0.getTransactionId();
		final String subscriberAccount = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, arg0);
		final String country = TigoApiAdapterConstants.ATTRIBUTE_COUNTRY;
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, subscriberAccount);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_SUBSCRIBER_ACCOUNT, subscriberAccount, AdapterValidationType.NUMERIC, true);

		ObjectFactory of= new ObjectFactory();
		JAXBElement<String> valueCountry=  of.createGeneralConsumerInfoTypeCountry(country);
		generalCostumer.setCountry(valueCountry);
		JAXBElement<String> valueTransaction=  of.createGeneralConsumerInfoTypeTransactionID(transactionId);
		generalCostumer.setTransactionID(valueTransaction);
		generalCostumer.setConsumerID(of.createGeneralConsumerInfoTypeConsumerID(TigoApiAdapterConstants.EMPTY));
		generalCostumer.setCorrelationID(TigoApiAdapterConstants.EMPTY);
		header.setGeneralConsumerInformation(generalCostumer);
		body.setSubscriberAccount(subscriberAccount);
		request.setRequestBody(body);
		request.setRequestHeader(header);

		return new GetUserDetailOperation(request);
	}

	/**
	 * Method main responsible to execute TigoApiQuery task.
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description
	 *         attributes.
	 * @throws AdapterException             the adapter exception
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
