package hn.com.tigo.tigomoney.ocep.tagandtrigger.service;

import java.util.HashMap;
import java.util.Map;
import javax.xml.ws.BindingProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import com.tigo.tigomoney.tagandtrigger.requesttype.v1.schema.TagAndTriggerRequestType;
import com.tigo.tigomoney.tagandtrigger.responsetype.v1.schema.TagAndTriggerResponseType;
import hn.tigo.money.tag.trigger.service.TagAndTrigger;
import hn.tigo.money.tag.trigger.service.TagAndTriggerException_Exception;
import hn.tigo.money.tag.trigger.service.TagAndTriggerService;

/**
 * The Class TigoMoneyConfigurationServiceProvider.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 17/12/2018
*/
public class TagAndTriggerServiceProvider {
	private static final transient Logger LOGGER =LoggerFactory.getLogger(TagAndTriggerServiceProvider.class);
	private HashMap<String, String> configValues;
	private Map<String, String> valuesRequest;
	private String regexNumerical="^[0-9][\\.\\d]*(,\\d+)?$";

	/**
	 * Instantiates a new tigo money configuration service provider.
	 *
	 * @param wsdl the wsdl
	 * @param configValues the config values
	 * @param valuesRequest the values request
	 */
	public TagAndTriggerServiceProvider(HashMap<String, String>  configValues,  HashMap<String, String>  valuesRequest){
		this.configValues=configValues;
		this.valuesRequest=valuesRequest;
	} 

	/**
	 * Execute.
	 *
	 * @return the task response type
	 * @throws TagAndTriggerException_Exception 
	 */
	public  TagAndTriggerResponseType execute() {
		TagAndTrigger port = null;
		TagAndTriggerService service=null;
		TagAndTriggerResponseType response=null;
		try {
			service= new TagAndTriggerService();
			port= service.getTagAndTriggerPort();
			BindingProvider bindingProvider = (BindingProvider)port;
			Map <String, Object> ctx= bindingProvider.getRequestContext();
			ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, configValues.get("ENDPOINT_TAG_TRIGGER_SERVICE"));
			ctx.put("com.sun.xml.ws.connect.timeout", Integer.parseInt(configValues.get("CONNECT_TIMEOUT_TT")));
			ctx.put("com.sun.xml.ws.request.timeout",  Integer.parseInt(configValues.get("REQUEST_TIMEOUT_TT")));
			//Build request
			TagAndTriggerRequestType request= new TagAndTriggerRequestType();
			request.setTransactionID(valuesRequest.get("TRAXID_OCEP_TAG_TRIGGER"));
			request.setChannelID(valuesRequest.get("CHANNELID_OCEP_TAG_TRIGGER"));
			request.setSubscriberID(valuesRequest.get("MSISDN"));
			request.setProductID(valuesRequest.get("PRODUCT_EVENT_ID"));
			String amount=valuesRequest.get("AMOUNT");
			// en caso de recarga
			if (amount!=null && !amount.isEmpty() && amount.matches(regexNumerical)){
				request.setAmount(amount);
			}else{
				//en caso de superrecarga
				String serviceType=valuesRequest.get("EVENT_TYPE");
				if (serviceType!=null){
					String[] arrayServiceType = serviceType.split(configValues.get("SEPARATOR_SERVICE_TYPE"));
					if (arrayServiceType.length==2 && arrayServiceType[1].matches(regexNumerical)){
						amount=arrayServiceType[1];
						request.setAmount(amount);
					}
				}
			}
			request.setServiceType(valuesRequest.get("SERVICE_TYPE"));
			//Añade el PDV en parametros adicionales.
			ParameterType paramPdv = new ParameterType();
			paramPdv.setName("SENDER_MSISDN");
			paramPdv.setValue(valuesRequest.get("SENDER_MSISDN"));
			request.setParameters(new ParameterArray());			
			request.getParameters().getParameter().add(paramPdv);
			
			response = port.execute(request);
			response = port.execute(request);
		} catch (TagAndTriggerException_Exception e) {
			LOGGER.error(e.getMessage(),e );
		}
		return response;
	}

	/**
	 * @return the configValues
	 */
	public final HashMap<String, String> getConfigValues() {
		return configValues;
	}

	/**
	 * @param configValues the configValues to set
	 */
	public final void setConfigValues(final HashMap<String, String> configValues) {
		this.configValues = configValues;
	}

}
