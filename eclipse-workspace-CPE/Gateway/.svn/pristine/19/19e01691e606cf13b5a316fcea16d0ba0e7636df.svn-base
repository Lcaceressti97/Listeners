/*
 * 
 */
package hn.com.tigo.josm.gateway.services.gateway.handler;

import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.order.OrderResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.ws.handler.MessageContext;


/**
 * ValidationConstants.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 14/05/2015 04:08:39 PM 2015
 */
public class ValidationConstants {
	
	/** Attribute that determine a Constant of GATEWAY_TOKEN_VALIDATION. */
	private static final String GATEWAY_TOKEN_VALIDATION = "TOKEN_VALIDATION";
	
	/**
	 * Instantiates a new validation constants.
	 */
	private ValidationConstants(){
		
		
	}
	
	/**
	 * Adds the token validation header.
	 *
	 * @param context the context
	 * @param message the message
	 */
	@SuppressWarnings("unchecked")
	public static void addTokenValidationHeader(final MessageContext context, final String message) {
		
		final Map<String, List<String>> map = (Map<String, List<String>>) context.get(MessageContext.HTTP_REQUEST_HEADERS);
		final List<String> messages = new ArrayList<String>(1);
		messages.add(message);
		map.put(GATEWAY_TOKEN_VALIDATION, messages);
	}
	
	
	/**
	 * Gets the token validation header.
	 *
	 * @param context the context
	 * @return the token validation header
	 */
	@SuppressWarnings("unchecked")
	public static OrderResponse getTokenValidationHeader(final MessageContext context) {
		
		final Map<String, List<String>> map = (Map<String, List<String>>) context.get(MessageContext.HTTP_REQUEST_HEADERS);
		List<String> messages = map.get(GATEWAY_TOKEN_VALIDATION);
		if(messages != null && !messages.isEmpty()){
			final OrderResponse orderResponse = new OrderResponse();
			orderResponse.setCode(EnumValidateResponse.HANDLER_VALIDATION.getCode());
			orderResponse.setMessage(messages.get(0));
			
			return orderResponse;
		}
		return null;
	}

}
