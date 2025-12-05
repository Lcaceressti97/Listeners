/**
 * 
 */
package hn.com.tigo.invoice.listener.notify;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.ws.BindingProvider;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.kannel.AdapterException_Exception;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelSendSMSTask;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelSendSMSTaskService;


/**
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 *
 */
public class KannelAdapterServiceProvider {
		
	private String endPoint;
	private final URL url;
	KannelSendSMSTaskService webService = null;
	KannelSendSMSTask webServicePort = null;
	
	/**
	 * 
	 * @param endPoint
	 * @throws MalformedURLException
	 */
	public KannelAdapterServiceProvider(String endPoint) throws MalformedURLException
	{
		this.endPoint = endPoint;
		this.url = new URL(endPoint + "?wsdl");
		webService = new KannelSendSMSTaskService(this.url);
		webServicePort = webService.getKannelSendSMSTaskPort();
		Map <String, Object> ctx= ((BindingProvider)webServicePort).getRequestContext();
		ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endPoint);
	}
	
	
	public boolean excuteKannelAdapter(final TaskRequestType request) throws AdapterException_Exception {
		webServicePort.executeTask(request);
		return true;
	}
	
	public TaskResponseType excuteKannelAdapterWResponse(final TaskRequestType request) throws AdapterException_Exception {
		return webServicePort.executeTask(request);
	}
	


	/**
	 * @return the url
	 */
	public URL getUrl() {
		return url;
	}

	/**
	 * @return the endPoint
	 */
	public String getEndPoint() {
		return endPoint;
	}

	/**
	 * @param endPoint the endPoint to set
	 */
	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}
	
}
