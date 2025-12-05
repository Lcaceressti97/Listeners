/**
 * 
 */
package hn.com.tigo.ac.listener;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.ws.BindingProvider;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.AdapterException_Exception;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.FeeDeductionTask;
import hn.com.tigo.josm.orchestrator.adapter.cbs.task.FeeDeductionTaskService;




/**
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 *
 */
public class FeeDeductionServiceProvider {
		
	private String endPoint;
	private final URL url;
	FeeDeductionTaskService webService = null;
	FeeDeductionTask webServicePort = null;
	
	/**
	 * 
	 * @param endPoint
	 * @throws MalformedURLException
	 */
	public FeeDeductionServiceProvider(String endPoint) throws MalformedURLException
	{
		this.endPoint = endPoint;
		this.url = new URL(endPoint + "?wsdl");
		webService = new FeeDeductionTaskService(this.url);
		webServicePort = webService.getFeeDeductionTaskPort();
		Map <String, Object> ctx= ((BindingProvider)webServicePort).getRequestContext();
		ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endPoint);
	}
	
	
	/**
	 * 
	 * @param TaskRequestType
	 * @return 
	 * @return
	 * @throws AdapterException_Exception 
	 * @throws FaultMsg
	 */
	public TaskResponseType excuteSimpleOrder(final TaskRequestType request) throws AdapterException_Exception {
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
