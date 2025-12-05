package hn.com.tigo.josm.orchestrator.adapter.notify;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.AttributeValuePair;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.http.ApacheHttpUrlConnection;
import hn.com.tigo.notifyadapter.utils.EnumHeaderRequest;
import hn.com.tigo.notifyadapter.utils.NotifyAdapterConstants;
import hn.com.tigo.notifyadapter.utils.NotifyMessageDTO;

import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * NotifyTriggerTask is used to send a notification by Http request with POST
 * method.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 8/04/2015 10:38:32 AM 2015
 */
@WebService
@Stateless(mappedName = "NotifyTriggerTask")
public class NotifyTriggerTask extends AbstractTask<NotifyMessageDTO, ApacheHttpUrlConnection> implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(NotifyTriggerTask.class);

	/** Attribute that determine the _url field. */
	private String _url;

	/** The _notify adapter. */
	@EJB
	private NotifyAdapter _notifyAdapter;

	/**
	 * Instantiates a new notify trigger task.
	 */
	public NotifyTriggerTask(){
		super();
	}

	/**
	 * Method main responsible to execute Notify Trigger Task . This method
	 * could get Notify commands tasks.
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final ApacheHttpUrlConnection driver) throws AdapterException {
		try {
			final URL url = new URL(_url);
			final String host = url.getHost();
			final int portNumber = url.getPort();

			final Gson gson = new GsonBuilder().create();
			String finalRequest = gson.toJson(_request);

			final HttpPost postRequest = new HttpPost(_url);
			final HttpEntity entity = new ByteArrayEntity(finalRequest.getBytes(StandardCharsets.US_ASCII));

			postRequest.addHeader(EnumHeaderRequest.CONTEN_TYPE_TEXT.getKey(), EnumHeaderRequest.CONTEN_TYPE_TEXT.getValue());
			postRequest.addHeader(EnumHeaderRequest.SOAP_ACTION_EMPTY.getKey(), EnumHeaderRequest.SOAP_ACTION_EMPTY.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getKey(), EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONTEN_LENGTH.getKey(), String.valueOf(finalRequest.length()));
			postRequest.addHeader("Host",InetAddress.getLocalHost().getHostAddress());

			postRequest.setEntity(entity);

			driver.sendHttpRequest(host,portNumber, postRequest, NotifyAdapterConstants.HTTP_RESPONSE_200);
		} catch (MalformedURLException | UnknownHostException e1) {
			LOGGER.error(AdapterErrorCode.COMMUNICATION_ERROR.getMessage().concat(" : ")
					.concat(e1.getMessage()), e1);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR.getError(), e1.getMessage());
		}
		return createResponse(0, "HttpPost message has sent");
	}

	/**
	 * Method responsible to create the request which is a list of
	 * {@link NameValuePair} for Notify Trigger task by setting the incoming
	 * parameter.
	 * 
	 * @param taskType
	 *            the task type is an object with a set of parameters with pair
	 *            values.
	 * @return the string with xml query type.
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected NotifyMessageDTO createRequest(TaskRequestType taskType) throws AdapterException {
		final NotifyMessageDTO message = new NotifyMessageDTO();
		final List<String> paramNameList = new ArrayList<String>();

		_url = NotifyAdapter.getParameterValue(NotifyAdapterConstants.URL, taskType);
		printParameterValue(NotifyAdapterConstants.URL, _url);
		paramNameList.add(NotifyAdapterConstants.URL);
		message.setTransactionId(taskType.getTransactionId());

		final String eventType = NotifyAdapter.getParameterValue(NotifyAdapterConstants.EVENT_TYPE, taskType);
		printParameterValue(NotifyAdapterConstants.EVENT_TYPE, eventType);
		validateParameter(NotifyAdapterConstants.EVENT_TYPE, eventType, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		message.setEventType(eventType);
		paramNameList.add(NotifyAdapterConstants.EVENT_TYPE);

		final String source = NotifyAdapter.getParameterValue(NotifyAdapterConstants.SOURCE, taskType);
		printParameterValue(NotifyAdapterConstants.SOURCE, source);
		validateParameter(NotifyAdapterConstants.SOURCE, source, AdapterValidationType.ALFANUMERIC, true);
		message.setChannelId(source);
		paramNameList.add(NotifyAdapterConstants.SOURCE);

		final String orderType = NotifyAdapter.getParameterValue(NotifyAdapterConstants.ORDER_TYPE, taskType);
		printParameterValue(NotifyAdapterConstants.ORDER_TYPE, orderType);
		validateParameter(NotifyAdapterConstants.ORDER_TYPE, orderType, AdapterValidationType.ALFANUMERIC, true);
		message.setOrderType(orderType);
		paramNameList.add(NotifyAdapterConstants.ORDER_TYPE);

		final String productId = NotifyAdapter.getParameterValue(NotifyAdapterConstants.PRODUCT_ID, taskType);
		printParameterValue(NotifyAdapterConstants.PRODUCT_ID, productId);
		validateParameter(NotifyAdapterConstants.PRODUCT_ID, productId, AdapterValidationType.NUMERIC, true);
		message.setProductId(Integer.valueOf(productId));
		paramNameList.add(NotifyAdapterConstants.PRODUCT_ID);

		final String subscriberId = NotifyAdapter.getParameterValue(NotifyAdapterConstants.SUBSCRIBER_ID, taskType);
		printParameterValue(NotifyAdapterConstants.SUBSCRIBER_ID, subscriberId);
		validateParameter(NotifyAdapterConstants.SUBSCRIBER_ID, subscriberId, AdapterValidationType.NUMERIC, true);
		message.setSubscriberId(subscriberId);
		paramNameList.add(NotifyAdapterConstants.SUBSCRIBER_ID);
		message.setDate(new Date());

		final String url = NotifyAdapter.getParameterValue(NotifyAdapterConstants.URL, taskType);
		validateParameter(NotifyAdapterConstants.URL, url, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		getAdditionalParameters(message, taskType, paramNameList);
		return message;
	}

	/**
	 * Gets the additional parameters.
	 *
	 * @param message the message
	 * @param taskType the task type
	 * @param paramNameList the param name list
	 * @return the additional parameters
	 */
	private void getAdditionalParameters(final NotifyMessageDTO message, final TaskRequestType taskType, final List<String> paramNameList) {
		for (ParameterType param : taskType.getParameters().getParameter()) {
			if (!paramNameList.contains(param.getName())) {
				final AttributeValuePair attribute = new AttributeValuePair();
				attribute.setAttribute(param.getName());
				attribute.setValue(getNormalizedString(param.getValue()));
				message.getAdditionalsParams().add(attribute);
			}
		}
	}
	
	/**
	 * Method responsible to gets the normalized string.
	 *
	 * @param value the value
	 * @return the normalized string
	 */
	private String getNormalizedString(final String value){
		return Normalizer.normalize(value, Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
	}

	/**
	 * Method used to get Singleton for NotifyAdapter.
	 *
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<ApacheHttpUrlConnection> getSingletonAdapter() {
		return _notifyAdapter;
	}

	/**
	 * Creates the response.
	 *
	 * @param code the code
	 * @param description the description
	 * @return the task response type
	 */
	private TaskResponseType createResponse(final Integer code, final String description){
		final TaskResponseType resType = new TaskResponseType();
		resType.setResponseCode(code);
		LOGGER.info("ResponseCode: " + code);
		resType.setResponseDescription(description);
		LOGGER.info("ResponseDescription: " + description);
		return resType;
	}
}