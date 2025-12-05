package hn.com.tigo.tigomoney.ocep.tagandtrigger.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.xml.ws.BindingProvider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigomoney.configuration.ws.AdapterException_Exception;
import hn.com.tigomoney.configuration.ws.ParameterArray;
import hn.com.tigomoney.configuration.ws.ParameterType;
import hn.com.tigomoney.configuration.ws.TigoMoneyQuery;
import hn.com.tigomoney.configuration.ws.TigoMoneyQueryService;

/**
 * The Class TigoMoneyConfigurationServiceProvider.
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 17/12/2018
*/
public class TigoMoneyConfigurationServiceProvider {
	private static final transient Logger LOGGER =LoggerFactory.getLogger(TigoMoneyConfigurationServiceProvider.class);
	private HashMap<String, String> configValues;
	private Map<String, String> valuesRequest;

	/**
	 * Instantiates a new tigo money configuration service provider.
	 *
	 * @param wsdl the wsdl
	 * @param configValues the config values
	 * @param valuesRequest the values request
	 */
	public TigoMoneyConfigurationServiceProvider(HashMap<String, String>  configValues,  Map<String, String>  valuesRequest){
		this.configValues=configValues;
		this.valuesRequest=valuesRequest;
	} 

	/**
	 * Execute.
	 *
	 * @return the task response type
	 */
	public  TaskResponseType execute() {
		TigoMoneyQuery port = null;
		TigoMoneyQueryService service=null;
		TaskResponseType response=null;
		try {
			service= new TigoMoneyQueryService();
			port= service.getTigoMoneyQuery();
			BindingProvider bindingProvider = (BindingProvider)port;
			Map <String, Object> ctx= bindingProvider.getRequestContext();
			ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, configValues.get("ENDPOINT_TIGOMONEY_CONFIGURATION"));
			ctx.put("com.sun.xml.ws.connect.timeout", Integer.parseInt(configValues.get("CONNECT_TIMEOUT_TM_CONF")));
			ctx.put("com.sun.xml.ws.request.timeout",  Integer.parseInt(configValues.get("REQUEST_TIMEOUT_TM_CONF")));
			TaskRequestType request = new TaskRequestType();
			ParameterArray listParam= new ParameterArray();
			for (Entry<String, String> entry  : valuesRequest.entrySet()) {
				ParameterType param= new ParameterType();
				param.setName(entry.getKey());
				param.setValue(entry.getValue());
				listParam.getParameter().add(param);
			}
			request.setParameters(listParam);
			response = port.execute(request);
		} catch (AdapterException_Exception e) {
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
