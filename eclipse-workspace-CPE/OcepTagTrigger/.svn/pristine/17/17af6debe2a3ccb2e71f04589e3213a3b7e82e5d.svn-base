package hn.com.tigo.tigomoney.ocep.tagandtrigger.driver;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.base.GetParamsConfig;
import hn.com.tigo.josm.log.LogsServicesDTO;
import hn.com.tigo.josm.log.ServicesUtil;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.constants.OcepTagandTriggerConstants;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.OrderResponse;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.OrderResponseDetail;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.ParameterArray;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.SimpleOrderRequest;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.service.TagAndTriggerServiceProvider;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.service.TigoMoneyConfigurationServiceProvider;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.util.ValidationUtil;
import hn.com.tigomoney.configuration.ws.ParameterType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.tigo.tigomoney.tagandtrigger.responsetype.v1.schema.TagAndTriggerResponseType;

/**
 * The Class OcepTagAndTriggerDriver.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 14/12/2018
*/
@Stateless
public class OcepTagAndTriggerDriver{

	private static final String DATASOURCE="jdbc/tigomoney";

	/** The Constant ID_SERVICE. */
	private static final int ID_SERVICE=1000;

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER =LoggerFactory.getLogger(OcepTagAndTriggerDriver.class);

	/** The Constant CODE_ERROR. */
	private static final int CODE_ERROR=-7; 

	/** The Constant TASK_NAME. */
	private static final String TASK_NAME = "OcepTagAndTriggerService";

	/** The Constant ADAPTER_NAME. */
	private static final String ADAPTER_NAME = "OcepTagTriggerService";

	/** The message error. */
	private String messageError=null;

	/** The config values. */
	private HashMap<String, String> configValues;

	/** The active. */
	private int active=-1;

	/** The v notification type. */
	private int vNotificationType=0;

	/** The task values. */
	private HashMap<String, String> valuesRequest;

	/** The simple order request. */
	private SimpleOrderRequest simpleOrderRequest;


	/**
	 * Gets the response.
	 *
	 * @param simpleOrderRequest the simple order request
	 * @return the response
	 */
	public OrderResponse getResponse(final SimpleOrderRequest simpleOrderRequest) {
		OrderResponse response= new OrderResponse();
		try {
			GetParamsConfig config = new GetParamsConfig();
			configValues = config.getTaskConfiguration(ADAPTER_NAME, TASK_NAME, false);
			messageError=ValidationUtil.validateParameteres(simpleOrderRequest);
			if (messageError==null){
				response=callServices(simpleOrderRequest);
			}else{
				response.setMessage(messageError);
				response.setCode(OcepTagandTriggerConstants.ERROR_PARAM);
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			ServicesUtil.createTaskLog(getDtoLog(simpleOrderRequest,response),DATASOURCE);
		}
		ServicesUtil.createTaskLog(getDtoLog(simpleOrderRequest,response),DATASOURCE);
		return response;
	}

	/**
	 * Gets the dto log.
	 *
	 * @param simpleOrderRequest2 the simple order request2
	 * @param response the response
	 * @return the dto log
	 */
	private LogsServicesDTO getDtoLog(final SimpleOrderRequest simpleOrderRequest2,OrderResponse response) {
		Gson gson = new Gson();
		LogsServicesDTO dto= new LogsServicesDTO();
		String requestStr = gson.toJson(simpleOrderRequest2);
		String responseStr = gson.toJson(response);
		dto.setCodeService(ID_SERVICE);
		dto.setSubscriber(simpleOrderRequest2.getSubscriberId());
		dto.setReferenceId(simpleOrderRequest2.getExternalTransacionId());
		dto.setRequest(requestStr);
		dto.setResponse(responseStr);
		dto.setProductId(String.valueOf(simpleOrderRequest2.getProductId()));
		return dto;
	}

	/**
	 * Call services.
	 *
	 * @param simpleOrderRequest the simple order request
	 * @return the order response
	 */
	private OrderResponse callServices(final SimpleOrderRequest simpleOrderRequest) {
		this.simpleOrderRequest=simpleOrderRequest;
		valuesRequest = ValidationUtil.getValuesParams(simpleOrderRequest.getAdditionalParameters().getParameter());
		valuesRequest.put("MSISDN", simpleOrderRequest.getSubscriberId());
		OrderResponse response =null;
		Map<String, String> valuesConf= new HashMap<String, String>();
		valuesConf.put("PRODUCT_EVENT_ID", valuesRequest.get("PRODUCT_EVENT_ID"));
		valuesConf.put("MSISDN", simpleOrderRequest.getSubscriberId());
		valuesConf.put("PRODUCTID",configValues.get("PRODUCTID_TM_CONF"));
		valuesConf.put("KEYWORD",configValues.get("KEYWORD_TM_CONF"));
		TigoMoneyConfigurationServiceProvider serviceConfiguration= new TigoMoneyConfigurationServiceProvider(configValues ,valuesConf);
		TaskResponseType responseConfiguration = serviceConfiguration.execute();
		if (responseConfiguration!=null && responseConfiguration.getParameters()!=null && responseConfiguration.getParameters().getParameter()!=null){
			List<ParameterType> listParamReturn = responseConfiguration.getParameters().getParameter();
			for (ParameterType parameterType : listParamReturn) {
				if (parameterType.getName().equalsIgnoreCase("ACTIVE")){
					active=Integer.parseInt(parameterType.getValue());
				}
				if (parameterType.getName().equalsIgnoreCase("NOTIFICATION_TYPE")){
					vNotificationType=Integer.parseInt(parameterType.getValue());
				}
			}
		}
		response = validateActiveConfiguration();
		return response;
	}

	/**
	 * Validate active configuration.
	 *
	 * @return the order response
	 */
	private OrderResponse validateActiveConfiguration() {
		OrderResponse response= new OrderResponse();
		if (active==-1){
			response.setCode(CODE_ERROR);
			response.setMessage(configValues.get("MSG_ERROR_ACTIVE"));
		}else if (active>0){
			response=validateNotificationType(response);
		}else{
			response.setCode(CODE_ERROR);
			response.setMessage(configValues.get("MSG_ERROR_NOTIFICATION"));
		}
		return response;
	}

	/**
	 * Validate notification type.
	 *
	 * @param response1 the response1
	 * @return the order response
	 */
	private OrderResponse validateNotificationType(final OrderResponse response1) {
		OrderResponse response= response1;
		if (vNotificationType==0){
			response.setCode(CODE_ERROR);
			response.setMessage(configValues.get("MSG_ERROR_CONF_TYPE"));
		}else if (vNotificationType==3){
			response=callTagTriggerService(response);
		}else {
			if ((valuesRequest.get("EVENT_STATUS").equals("0") || (vNotificationType == 2 && !valuesRequest.get("EVENT_STATUS").equals("0")))){
				response=callTagTriggerService(response);
			}else{
				response.setCode(CODE_ERROR);
				response.setMessage(configValues.get("MSG_ERROR_ENABLE_NOTIFICATION"));
			}

		}
		return response;
	}

	/**
	 * Call tag trigger service.
	 *
	 * @param response the response
	 * @return the order response
	 */
	private OrderResponse callTagTriggerService(final OrderResponse response) {
		valuesRequest.put("CHANNELID_OCEP_TAG_TRIGGER", simpleOrderRequest.getChannelId());
		valuesRequest.put("PRODUCTID_OCEP_TAG_TRIGGER", simpleOrderRequest.getProductId());
		valuesRequest.put("TRAXID_OCEP_TAG_TRIGGER", simpleOrderRequest.getExternalTransacionId());
		OrderResponse responseFinal = response;
		TagAndTriggerServiceProvider serviceProvider= new TagAndTriggerServiceProvider(configValues ,valuesRequest);
		TagAndTriggerResponseType responseTagTrigger = serviceProvider.execute();
		if ("0".equals(responseTagTrigger.getCode())){
			responseFinal.setCode(0);
			responseFinal.setMessage(configValues.get("MSG_SUCCESS"));
			OrderResponseDetail detail= new OrderResponseDetail();
			detail.setProductId(valuesRequest.get("PRODUCTID_OCEP_TAG_TRIGGER"));
			detail.setResponseCode(0);
			detail.setResponseDescription(configValues.get("MSG_SUCCESS"));
			ParameterArray paramsResponse= new ParameterArray();
			hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.ParameterType code= new hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.ParameterType();
			code.setName("RESPONSE_CODE");
			code.setValue("0");
			paramsResponse.getParameter().add(code);
			hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.ParameterType message= new hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.ParameterType();
			message.setName("RESPONSE_CODE");
			message.setValue(configValues.get("MSG_SUCCESS"));
			paramsResponse.getParameter().add(message);
			detail.setParameters(paramsResponse);
			responseFinal.getOrderResponseDetail().add(detail);
		}else{
			response.setCode(211);
			response.setMessage(responseTagTrigger.getMessage());
		}
		return responseFinal;
	}

}
