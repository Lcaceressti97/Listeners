package hn.com.tigo.josm.orchestrator.adapter.notify;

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

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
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

@WebService
@Stateless(mappedName = "NotifyTriggerJsonTask")
public class NotifyTriggerJsonTask extends AbstractTask<NotifyMessageDTO, ApacheHttpUrlConnection> implements Task {

	private static final transient Logger LOGGER = Logger.getLogger(NotifyTriggerTask.class);
	private String _url;
	private String _json;
	@EJB
	private NotifyAdapter _notifyAdapter;

	public NotifyTriggerJsonTask() {
		super();
	}

	@Override
	protected NotifyMessageDTO createRequest(TaskRequestType taskType) throws AdapterException {
		final NotifyMessageDTO message = new NotifyMessageDTO();

		_url = NotifyAdapter.getParameterValue(NotifyAdapterConstants.URL, taskType);
		printParameterValue(NotifyAdapterConstants.URL, _url);
		message.setTransactionId(taskType.getTransactionId());

		_json = NotifyAdapter.getParameterValue(NotifyAdapterConstants.JSON, taskType);
		printParameterValue(NotifyAdapterConstants.JSON, _json);

		final String url = NotifyAdapter.getParameterValue(NotifyAdapterConstants.URL, taskType);
		validateParameter(NotifyAdapterConstants.URL, url, AdapterValidationType.ALFANUMERIC_EXTENDED, true);

		return message;
	}

	@Override
	protected TaskResponseType executeDriverTask(ApacheHttpUrlConnection driver) throws AdapterException {
		String response = null;
		try {
			final URL url = new URL(_url);
			final String host = url.getHost();
			final int portNumber = url.getPort();

			final HttpPost postRequest = new HttpPost(_url);
			final HttpEntity entity = new ByteArrayEntity(_json.getBytes(StandardCharsets.US_ASCII));

			postRequest.addHeader(EnumHeaderRequest.CONTEN_TYPE_TEXT.getKey(),
					EnumHeaderRequest.CONTEN_TYPE_TEXT.getValue());
			postRequest.addHeader(EnumHeaderRequest.SOAP_ACTION_EMPTY.getKey(),
					EnumHeaderRequest.SOAP_ACTION_EMPTY.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getKey(),
					EnumHeaderRequest.CONNECTION_KEEP_ALIVE.getValue());
			postRequest.addHeader(EnumHeaderRequest.CONTEN_LENGTH.getKey(), String.valueOf(_json.length()));
			postRequest.addHeader("Host", InetAddress.getLocalHost().getHostAddress());

			postRequest.setEntity(entity);

			response = driver.sendHttpRequest(host, portNumber, postRequest, NotifyAdapterConstants.HTTP_RESPONSE_200);

		} catch (MalformedURLException | UnknownHostException e1) {
			LOGGER.error(AdapterErrorCode.COMMUNICATION_ERROR.getMessage().concat(" : ").concat(e1.getMessage()), e1);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR.getError(), e1.getMessage());
		}
		return createResponse(response);
	}

	private TaskResponseType createResponse(final String response) {
		final TaskResponseType resType = new TaskResponseType();
		int codeStar = response.indexOf("\"code\":");
		codeStar = codeStar + ("\"code\":").length();
		int codeEnd = response.indexOf(",");
		String codeType = response.substring(codeStar, codeEnd);

		if (codeType.contains("0")) {

			verificationResponse(response, resType, Integer.parseInt(codeType), "HttpPost message has sent");
		} else {
			verificationResponse(response, resType, -1, "Time out Adpater");
		}
		return resType;
	}

	private void verificationResponse(final String response, final TaskResponseType resType, int code, String message) {
		resType.setResponseCode(code);
		LOGGER.info("ResponseCode: " + code);
		resType.setResponseDescription(message);
		LOGGER.info("ResponseDescription: " + message);
		ParameterArray parameter = new ParameterArray();
		ParameterType parameterType = new ParameterType();
		parameterType.setName("ResponseMessage: ");
		parameterType.setValue(response);
		parameter.getParameter().add(parameterType);
		resType.setParameters(parameter);
		LOGGER.info("ResponseMessage: " + response);
	}

	@Override
	protected AbstractAdapter<ApacheHttpUrlConnection> getSingletonAdapter() {
		return _notifyAdapter;
	}

}
