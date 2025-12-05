package hn.com.tigo.josm.orchestrator.adapter.tigoapi;


import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import hn.com.tigo.josm.tigoapi.operations.TagAndTriggerOperation;
import hn.tigo.money.tag.trigger.service.Execute;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.tigo.tigomoney.tagandtrigger.requesttype.v1.schema.TagAndTriggerRequestType;


/**
 * The Class TagAndTriggerTask send and get responses requested by the task flow .
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>,update ana.sorto
 * @version 1.0.0
 * @since 13-jul-2017
 */
@WebService
@Stateless(mappedName = "TagAndTriggerTask")
public class TagAndTriggerTask extends AbstractTask<TagAndTriggerOperation, TigoApiDriver> implements Task{

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(TagAndTriggerTask.class);

	/**
	 * Inject TigoApiAdapter EJB.
	 */
	@EJB
	private TigoApiAdapter adapter;

	/**
	 * Method responsible for obtaining singleton instance that manages the adapter.
	 * 
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<TigoApiDriver> getSingletonAdapter() {
		return adapter;
	}

	/**
	 * Method main responsible to execute TigoApiDriver.
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes and the response expected in the parameters of the adapter.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(TigoApiDriver driver)	throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Method responsible to create the request for TagAndTriggerRequest (TigoApiDriver)
	 * the incoming parameter.
	 * 
	 * @param taskType is a request parameter represented by a set of parameters.
	 * @return TagAndTriggerRequest request message is an object that include a Header and Body request for process method.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TagAndTriggerOperation createRequest(TaskRequestType taskType)	throws AdapterException {
		TagAndTriggerRequestType ttRequest= new  TagAndTriggerRequestType();
		Execute exeRequest= new Execute();
		final String transactionId = TigoApiAdapter.getParameterValue("TRANSACTION_ID", taskType);
		printParameterValue("TRANSACTION_ID", transactionId);
		validateParameter("TRANSACTION_ID", transactionId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String channelId = TigoApiAdapter.getParameterValue("CHANNEL_ID", taskType);
		printParameterValue("CHANNEL_ID", channelId);
		validateParameter("CHANNEL_ID", channelId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		final String subscriberId = TigoApiAdapter.getParameterValue("SUBSCRIBER_ID", taskType);
		printParameterValue("SUBSCRIBER_ID", subscriberId);
		validateParameter("SUBSCRIBER_ID", subscriberId, AdapterValidationType.NUMERIC, true);

		final String productId = TigoApiAdapter.getParameterValue("PRODUCT_ID", taskType);
		printParameterValue("PRODUCT_ID", productId);
		validateParameter("PRODUCT_ID", productId, AdapterValidationType.NUMERIC, true);

		final String amount = TigoApiAdapter.getParameterValue("AMOUNT", taskType);
		printParameterValue("AMOUNT", amount);
		validateParameter("AMOUNT", amount, AdapterValidationType.NUMERIC, false);

		final String serviceType = TigoApiAdapter.getParameterValue("SERVICE_TYPE", taskType);
		printParameterValue("SERVICE_TYPE", serviceType);
		validateParameter("SERVICE_TYPE", serviceType, AdapterValidationType.ALFANUMERIC_EXTENDED, false);

		ttRequest.setTransactionID(transactionId);
		ttRequest.setChannelID(channelId);
		ttRequest.setSubscriberID(subscriberId);
		ttRequest.setProductID(productId);
		ttRequest.setAmount(amount);
		ttRequest.setServiceType(serviceType);
		exeRequest.setArg0(ttRequest);
		return new TagAndTriggerOperation(exeRequest);
	}

}
