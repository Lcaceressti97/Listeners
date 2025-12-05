package hn.com.tigo.josm.orchestrator.adapter.notify;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.http.ApacheHttpUrlConnection;
import hn.com.tigo.notifyadapter.utils.EnumHeaderRequest;
import hn.com.tigo.notifyadapter.utils.NotifyAdapterConstants;

import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.log4j.Logger;

/**
 * The class NotifyRechargeTask is used to send HTTP notifications with an XML request to OCEP gateway service.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Aug 5, 2016
 */
@WebService
@Stateless(mappedName = "NotifyRechargeTask")
public class NotifyRechargeTask extends AbstractTask<String, ApacheHttpUrlConnection> implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(NotifyRechargeTask.class);

	/** The notify adapter. */
	@EJB
	private NotifyAdapter notifyAdapter;

	/**
	 * Instantiates a new notify recharges task.
	 */
	public NotifyRechargeTask(){
		super();
	}

	/**
	 *  
	 * Method main responsible to execute NotifyRecharges task. This method
	 * executes a rest service to notify a recharges event. 
	 *
	 * @param driver the driver object to call.
	 * @return the task response type with the rest service response.
	 * @throws AdapterException the adapter exception
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ApacheHttpUrlConnection driver) throws AdapterException {
		String response = "";
		try {
			final String endpointUrl = notifyAdapter.getAdapterConfig().getDriverConfig().getEndPoint();
			final URL url = new URL(endpointUrl);
			final String host = url.getHost();
			final int portNumber = url.getPort();
			final HttpPost postRequest = new HttpPost(endpointUrl);
			LOGGER.info("NotifyRecharge Request:"+_request);
			LOGGER.info("NotifyRecharge url:"+endpointUrl);
			final HttpEntity entity = new ByteArrayEntity(_request.getBytes(StandardCharsets.UTF_8));

			postRequest.addHeader(EnumHeaderRequest.CONTENT_TYPE.getKey(), EnumHeaderRequest.CONTENT_TYPE.getValue());
			postRequest.addHeader(EnumHeaderRequest.SOAP_ACTION_EMPTY.getKey(), EnumHeaderRequest.SOAP_ACTION_EMPTY.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getKey(), EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONTEN_LENGTH.getKey(), String.valueOf(_request.length()));
			postRequest.addHeader(NotifyAdapterConstants.HOST_REQUEST_KEY, InetAddress.getLocalHost().getHostAddress());

			postRequest.setEntity(entity);
			response = driver.sendHttpRequest(host,portNumber, postRequest, NotifyAdapterConstants.HTTP_RESPONSE_200);
		} catch (MalformedURLException | UnknownHostException e1) {
			LOGGER.error(AdapterErrorCode.COMMUNICATION_ERROR.getMessage().concat(" : ").concat(e1.getMessage()), e1);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR.getError(), e1.getMessage());
		}
		return createSuccessResponse(response);
	}

	/**
	 * Creates the service request.
	 *
	 * @param taskType the task type
	 * @return the request string.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected String createRequest(TaskRequestType taskType) throws AdapterException {
		StringBuilder xmlTags = new StringBuilder();
		StringBuilder completeRequest = new StringBuilder(NotifyAdapterConstants.COMPLETE_XML_REQUEST);
		//PARAMETER SERVICE_TYPE
		final String serviceType = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_SERVICE_TYPE, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_SERVICE_TYPE, serviceType);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_SERVICE_TYPE, serviceType, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_SERVICE_TYPE, serviceType));

		//PARAMETER TXN_ID
		final String tnxId = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_TXN_ID, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_TXN_ID, tnxId);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_TXN_ID, tnxId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_TXN_ID, tnxId));

		//PARAMETER SENDER_MSISDN
		final String senderMsisdn = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_SENDER_MSISDN, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_SENDER_MSISDN, senderMsisdn);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_SENDER_MSISDN, senderMsisdn, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_SENDER_MSISDN, senderMsisdn));

		//PARAMETER RETAILER_ID
		final String retailerId = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_ID, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_ID, retailerId);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_RETAILER_ID, retailerId, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_RETAILER_ID, retailerId));

		//PARAMETER SUBSCRIBER_MSISDN
		final String subscriberMsisdn = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_SUBSCRIBER_MSISDN, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_SUBSCRIBER_MSISDN, subscriberMsisdn);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_SUBSCRIBER_MSISDN, subscriberMsisdn, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_SUBSCRIBER_MSISDN, subscriberMsisdn));

		//PARAMETER REQUESTED_AMOUNT
		final String requestedAmount = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_REQUESTED_AMOUNT, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_REQUESTED_AMOUNT, requestedAmount);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_REQUESTED_AMOUNT, requestedAmount, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_REQUESTED_AMOUNT, requestedAmount));

		//PARAMETER RETAILER_DOMAIN
		final String retailerDomain = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_DOMAIN, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_DOMAIN, retailerDomain);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_RETAILER_DOMAIN, retailerDomain, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_RETAILER_DOMAIN, retailerDomain));

		//PARAMETER C2S_DATETIME
		final String c2sDatetime = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_C2S_DATETIME, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_C2S_DATETIME, c2sDatetime);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_C2S_DATETIME, c2sDatetime, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_C2S_DATETIME, c2sDatetime));

		//PARAMETER RETAILER_HIERARCHY
		final String retailerHierarchy = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_HIERARCHY, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_HIERARCHY, retailerHierarchy);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_RETAILER_HIERARCHY, retailerHierarchy, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_RETAILER_HIERARCHY, retailerHierarchy));

		//PARAMETER RETAILER_PREV_BALANCE
		final String retailerPrevBalance = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_PREV_BALANCE, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_PREV_BALANCE, retailerPrevBalance);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_RETAILER_PREV_BALANCE, retailerPrevBalance, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_RETAILER_PREV_BALANCE, retailerPrevBalance));

		//PARAMETER RETAILER_POST_BALANCE
		final String retailerPostBalance = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_POST_BALANCE, taskType);
		printParameterValue(NotifyAdapterConstants.ATTRIBUTE_RETAILER_POST_BALANCE, retailerPostBalance);
		validateParameter(NotifyAdapterConstants.ATTRIBUTE_RETAILER_POST_BALANCE, retailerPostBalance, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		xmlTags.append(createRequestTag(NotifyAdapterConstants.ATTRIBUTE_RETAILER_POST_BALANCE, retailerPostBalance));

		final int startIndex=completeRequest.indexOf(NotifyAdapterConstants.BODY_XML);
		final int endIndex=startIndex + NotifyAdapterConstants.BODY_XML.length();
		return completeRequest.replace(startIndex, endIndex, xmlTags.toString()).toString();
	}

	/**
	 * Creates a new XML request tag.
	 *
	 * @param name the tag name.
	 * @param value the tag value.
	 * @return the string with the new tag XML
	 */
	private String createRequestTag(final String name, final String value) {
		String tag = new String(NotifyAdapterConstants.REQUEST_TAG);
		tag = tag.replace(NotifyAdapterConstants.TAG_NAME, name);
		tag = tag.replace(NotifyAdapterConstants.TAG_VALUE, value);
		return tag;
	}

	/**
	 * Method used to get Singleton for NotifyAdapter.
	 *
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<ApacheHttpUrlConnection> getSingletonAdapter() {
		return notifyAdapter;
	}

	/**
	 * Creates the response adapter object.
	 *
	 * @return the task response type
	 */
	private TaskResponseType createSuccessResponse(final String responseMessage){
		final TaskResponseType resType = new TaskResponseType();
		resType.setResponseCode(NotifyAdapterConstants.RESPONSE_CODE_SUCCECSS);
		resType.setResponseDescription(responseMessage);
		return resType;
	}
}