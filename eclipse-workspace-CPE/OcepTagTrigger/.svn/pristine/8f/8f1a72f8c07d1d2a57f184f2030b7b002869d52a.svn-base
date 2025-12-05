package hn.com.tigo.tigomoney.ocep.tagandtrigger.util;

import java.util.HashMap;
import java.util.List;

import hn.com.tigo.josm.adapter.util.AdapterValidationType;
import hn.com.tigo.josm.adapter.util.ValidateRequest;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.Parameter;
import hn.com.tigo.tigomoney.ocep.tagandtrigger.dto.SimpleOrderRequest;

/**
 * The Class ValidationUtil.
 */
public class ValidationUtil {

	/**
	 * Validate request.
	 *
	 * @param simpleOrderRequest the simple order request
	 * @return the string
	 */
	public static String validateParameteres(final SimpleOrderRequest simpleOrderRequest) {
		String messageError=null;
		if (simpleOrderRequest==null){
			messageError="Invalid Request";
		}else {
			messageError=ValidateRequest.validateParameterExecuteOrder("channelId", simpleOrderRequest.getChannelId(), AdapterValidationType.NUMERIC, true);
			if (messageError==null){
				messageError=ValidateRequest.validateParameterExecuteOrder("subscriberId", String.valueOf(simpleOrderRequest.getSubscriberId()), AdapterValidationType.NUMERIC, true);
				if (messageError==null){
					messageError=ValidateRequest.validateParameterExecuteOrder("productId", String.valueOf(simpleOrderRequest.getProductId()), AdapterValidationType.NUMERIC, true);
					if (messageError==null){
						messageError=ValidateRequest.validateParameterExecuteOrder("quantity", String.valueOf(simpleOrderRequest.getQuantity()), AdapterValidationType.NUMERIC, true);
						if (messageError==null){
							messageError=ValidateRequest.validateParameterExecuteOrder("externalTransacionId", String.valueOf(simpleOrderRequest.getExternalTransacionId()), AdapterValidationType.ALFANUMERIC_EXTENDED, true);
							if (messageError==null){
								messageError=validateAdittionalParam(simpleOrderRequest);
							}
						}
					}
				}
			}
		}
		return messageError;
	}

	/**
	 * Validate adittional param.
	 *
	 * @param simpleOrderRequest the simple order request
	 * @return the string
	 */
	private static String validateAdittionalParam(final SimpleOrderRequest simpleOrderRequest) {
		String messageError=null;
		if (simpleOrderRequest.getAdditionalParameters()==null || simpleOrderRequest.getAdditionalParameters().getParameter()==null){
			messageError="additionalParameters expected";
		}
		return messageError;
	}

	/**
	 * Gets the values.
	 *
	 * @param listParameter the list parameter
	 * @return the values
	 */
	public static HashMap<String, String> getValuesParams(List<Parameter> listParameter) {
		HashMap<String, String> values = new HashMap<>();
		for (Parameter param : listParameter) {
			values.put(param.getKey(), param.getValue());
		}
		return values;
	}
}
